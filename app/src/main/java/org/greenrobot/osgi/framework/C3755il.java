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

/* JADX INFO: renamed from: org.greenrobot.osgi.framework.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C3755il extends PermissionCollection {
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("permissions", Hashtable.class), new ObjectStreamField("all_allowed", Boolean.TYPE), new ObjectStreamField("filterPermissions", HashMap.class)};
    static final long serialVersionUID = -3350758995234427603L;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Map f18914L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public transient Map f18915ill = new HashMap();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f18916 = false;

    private synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = objectInputStream.readFields();
        this.f18915ill = new HashMap((Hashtable) fields.get("permissions", (Object) null));
        this.f18916 = fields.get("all_allowed", false);
        this.f18914L11 = (HashMap) fields.get("filterPermissions", (Object) null);
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Hashtable hashtable = new Hashtable(this.f18915ill);
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("permissions", hashtable);
        putFieldPutFields.put("all_allowed", this.f18916);
        putFieldPutFields.put("filterPermissions", this.f18914L11);
        objectOutputStream.writeFields();
    }

    @Override // java.security.PermissionCollection
    public synchronized Enumeration elements() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f18915ill.values());
            Map map = this.f18914L11;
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
        if (!(permission instanceof PackagePermission)) {
            throw new IllegalArgumentException("invalid permission: " + permission);
        }
        if (isReadOnly()) {
            throw new SecurityException("attempt to add a Permission to a readonly PermissionCollection");
        }
        PackagePermission packagePermission = (PackagePermission) permission;
        packagePermission.getClass();
        String name = packagePermission.getName();
        IiL iiL = packagePermission.filter;
        synchronized (this) {
            try {
                if (iiL != null) {
                    map = this.f18914L11;
                    if (map == null) {
                        map = new HashMap();
                        this.f18914L11 = map;
                    }
                } else {
                    map = this.f18915ill;
                }
                PackagePermission packagePermission2 = (PackagePermission) map.get(name);
                if (packagePermission2 != null) {
                    int i = packagePermission2.action_mask;
                    int i2 = packagePermission.action_mask;
                    if (i != i2) {
                        map.put(name, new PackagePermission(name, i2 | i));
                    }
                } else {
                    map.put(name, packagePermission);
                }
                if (!this.f18916 && name.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    this.f18916 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        int i;
        PackagePermission packagePermission;
        if (!(permission instanceof PackagePermission)) {
            return false;
        }
        PackagePermission packagePermission2 = (PackagePermission) permission;
        if (packagePermission2.filter != null) {
            return false;
        }
        String name = packagePermission2.getName();
        int i2 = packagePermission2.action_mask;
        synchronized (this) {
            try {
                Map map = this.f18915ill;
                if (!this.f18916 || (packagePermission = (PackagePermission) map.get(ProxyConfig.MATCH_ALL_SCHEMES)) == null) {
                    i = 0;
                } else {
                    i = packagePermission.action_mask;
                    if ((i & i2) == i2) {
                        return true;
                    }
                }
                PackagePermission packagePermission3 = (PackagePermission) map.get(name);
                if (packagePermission3 != null) {
                    i |= packagePermission3.action_mask;
                    if ((i & i2) == i2) {
                        return true;
                    }
                }
                int length = name.length() - 1;
                while (true) {
                    int iLastIndexOf = name.lastIndexOf(mo.ono, length);
                    if (iLastIndexOf == -1) {
                        Map map2 = this.f18914L11;
                        if (map2 == null) {
                            return false;
                        }
                        Iterator it = map2.values().iterator();
                        while (it.hasNext()) {
                            if (((PackagePermission) it.next()).implies0(packagePermission2, i)) {
                                return true;
                            }
                        }
                        return false;
                    }
                    name = String.valueOf(name.substring(0, iLastIndexOf + 1)) + ProxyConfig.MATCH_ALL_SCHEMES;
                    PackagePermission packagePermission4 = (PackagePermission) map.get(name);
                    if (packagePermission4 != null) {
                        i |= packagePermission4.action_mask;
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
