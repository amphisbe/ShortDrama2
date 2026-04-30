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
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: org.greenrobot.osgi.framework.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class iILLL1 extends PermissionCollection {
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("permissions", HashMap.class), new ObjectStreamField("all_allowed", Boolean.TYPE), new ObjectStreamField("filterPermissions", HashMap.class)};
    static final long serialVersionUID = -615322242639008920L;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Map f18903L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Map f18904ill = new HashMap();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f18905 = false;

    private synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = objectInputStream.readFields();
        this.f18904ill = (HashMap) fields.get("permissions", (Object) null);
        this.f18905 = fields.get("all_allowed", false);
        this.f18903L11 = (HashMap) fields.get("filterPermissions", (Object) null);
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("permissions", this.f18904ill);
        putFieldPutFields.put("all_allowed", this.f18905);
        putFieldPutFields.put("filterPermissions", this.f18903L11);
        objectOutputStream.writeFields();
    }

    @Override // java.security.PermissionCollection
    public synchronized Enumeration elements() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f18904ill.values());
            Map map = this.f18903L11;
            if (map != null) {
                arrayList.addAll(map.values());
            }
        } catch (Throwable th) {
            throw th;
        }
        return Collections.enumeration(arrayList);
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        Map map;
        if (!(permission instanceof CapabilityPermission)) {
            throw new IllegalArgumentException("invalid permission: " + permission);
        }
        if (isReadOnly()) {
            throw new SecurityException("attempt to add a Permission to a readonly PermissionCollection");
        }
        CapabilityPermission capabilityPermission = (CapabilityPermission) permission;
        capabilityPermission.getClass();
        String name = capabilityPermission.getName();
        IiL iiL = capabilityPermission.filter;
        synchronized (this) {
            try {
                if (iiL != null) {
                    map = this.f18903L11;
                    if (map == null) {
                        map = new HashMap();
                        this.f18903L11 = map;
                    }
                } else {
                    map = this.f18904ill;
                }
                CapabilityPermission capabilityPermission2 = (CapabilityPermission) map.get(name);
                if (capabilityPermission2 != null) {
                    int i = capabilityPermission2.action_mask;
                    int i2 = capabilityPermission.action_mask;
                    if (i != i2) {
                        map.put(name, new CapabilityPermission(name, i2 | i));
                    }
                } else {
                    map.put(name, capabilityPermission);
                }
                if (!this.f18905 && name.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    this.f18905 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        int i;
        CapabilityPermission capabilityPermission;
        if (!(permission instanceof CapabilityPermission)) {
            return false;
        }
        CapabilityPermission capabilityPermission2 = (CapabilityPermission) permission;
        if (capabilityPermission2.filter != null) {
            return false;
        }
        String name = capabilityPermission2.getName();
        int i2 = capabilityPermission2.action_mask;
        synchronized (this) {
            try {
                Map map = this.f18904ill;
                if (!this.f18905 || (capabilityPermission = (CapabilityPermission) map.get(ProxyConfig.MATCH_ALL_SCHEMES)) == null) {
                    i = 0;
                } else {
                    i = capabilityPermission.action_mask;
                    if ((i & i2) == i2) {
                        return true;
                    }
                }
                CapabilityPermission capabilityPermission3 = (CapabilityPermission) map.get(name);
                if (capabilityPermission3 != null) {
                    i |= capabilityPermission3.action_mask;
                    if ((i & i2) == i2) {
                        return true;
                    }
                }
                int length = name.length() - 1;
                while (true) {
                    int iLastIndexOf = name.lastIndexOf(mo.ono, length);
                    if (iLastIndexOf == -1) {
                        Map map2 = this.f18903L11;
                        if (map2 == null) {
                            return false;
                        }
                        Iterator it = map2.values().iterator();
                        while (it.hasNext()) {
                            if (((CapabilityPermission) it.next()).implies0(capabilityPermission2, i)) {
                                return true;
                            }
                        }
                        return false;
                    }
                    name = String.valueOf(name.substring(0, iLastIndexOf + 1)) + ProxyConfig.MATCH_ALL_SCHEMES;
                    CapabilityPermission capabilityPermission4 = (CapabilityPermission) map.get(name);
                    if (capabilityPermission4 != null) {
                        i |= capabilityPermission4.action_mask;
                        if ((i & i2) == i2) {
                            return true;
                        }
                    }
                    length = iLastIndexOf - 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
