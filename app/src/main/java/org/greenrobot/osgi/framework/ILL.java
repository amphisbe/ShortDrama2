package org.greenrobot.osgi.framework;

import androidx.webkit.ProxyConfig;
import com.thinkup.core.common.n.mo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.security.Permission;
import java.security.PermissionCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ILL extends PermissionCollection {
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("permissions", Hashtable.class), new ObjectStreamField("all_allowed", Boolean.TYPE), new ObjectStreamField("filterPermissions", HashMap.class)};
    static final long serialVersionUID = 662615640374640621L;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Map f18898L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public transient Map f18899ill = new HashMap();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f18900 = false;

    private synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = objectInputStream.readFields();
        this.f18899ill = new HashMap((Hashtable) fields.get("permissions", (Object) null));
        this.f18900 = fields.get("all_allowed", false);
        this.f18898L11 = (HashMap) fields.get("filterPermissions", (Object) null);
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Hashtable hashtable = new Hashtable(this.f18899ill);
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("permissions", hashtable);
        putFieldPutFields.put("all_allowed", this.f18900);
        putFieldPutFields.put("filterPermissions", this.f18898L11);
        objectOutputStream.writeFields();
    }

    @Override // java.security.PermissionCollection
    public synchronized Enumeration elements() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f18899ill.values());
            Map map = this.f18898L11;
            if (map != null) {
                arrayList.addAll(map.values());
            }
        } catch (Throwable th) {
            throw th;
        }
        return Collections.enumeration(arrayList);
    }

    public final int IL1Iii(String str, int i, int i2) {
        Map map = this.f18899ill;
        ServicePermission servicePermission = (ServicePermission) map.get(str);
        if (servicePermission != null) {
            i2 |= servicePermission.action_mask;
            if ((i2 & i) == i) {
                return i2;
            }
        }
        int length = str.length();
        while (true) {
            length = str.lastIndexOf(mo.ono, length - 1);
            if (length == -1) {
                return i2;
            }
            str = String.valueOf(str.substring(0, length + 1)) + ProxyConfig.MATCH_ALL_SCHEMES;
            ServicePermission servicePermission2 = (ServicePermission) map.get(str);
            if (servicePermission2 != null) {
                i2 |= servicePermission2.action_mask;
                if ((i2 & i) == i) {
                    return i2;
                }
            }
        }
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        Map map;
        if (!(permission instanceof ServicePermission)) {
            throw new IllegalArgumentException("invalid permission: " + permission);
        }
        if (isReadOnly()) {
            throw new SecurityException("attempt to add a Permission to a readonly PermissionCollection");
        }
        ServicePermission servicePermission = (ServicePermission) permission;
        servicePermission.getClass();
        String name = servicePermission.getName();
        IiL iiL = servicePermission.filter;
        synchronized (this) {
            try {
                if (iiL != null) {
                    map = this.f18898L11;
                    if (map == null) {
                        map = new HashMap();
                        this.f18898L11 = map;
                    }
                } else {
                    map = this.f18899ill;
                }
                ServicePermission servicePermission2 = (ServicePermission) map.get(name);
                if (servicePermission2 != null) {
                    int i = servicePermission2.action_mask;
                    int i2 = servicePermission.action_mask;
                    if (i != i2) {
                        map.put(name, new ServicePermission(name, i2 | i));
                    }
                } else {
                    map.put(name, servicePermission);
                }
                if (!this.f18900 && name.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    this.f18900 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        int iIL1Iii;
        ServicePermission servicePermission;
        if (!(permission instanceof ServicePermission)) {
            return false;
        }
        ServicePermission servicePermission2 = (ServicePermission) permission;
        if (servicePermission2.filter != null) {
            return false;
        }
        synchronized (this) {
            try {
                int i = servicePermission2.action_mask;
                if (!this.f18900 || (servicePermission = (ServicePermission) this.f18899ill.get(ProxyConfig.MATCH_ALL_SCHEMES)) == null) {
                    iIL1Iii = 0;
                } else {
                    iIL1Iii = servicePermission.action_mask;
                    if ((iIL1Iii & i) == i) {
                        return true;
                    }
                }
                String[] strArr = servicePermission2.objectClass;
                if (strArr == null) {
                    iIL1Iii |= IL1Iii(servicePermission2.getName(), i, iIL1Iii);
                    if ((iIL1Iii & i) == i) {
                        return true;
                    }
                } else {
                    for (String str : strArr) {
                        if ((IL1Iii(str, i, iIL1Iii) & i) == i) {
                            return true;
                        }
                    }
                }
                Map map = this.f18898L11;
                if (map == null) {
                    return false;
                }
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    if (((ServicePermission) it.next()).implies0(servicePermission2, iIL1Iii)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
