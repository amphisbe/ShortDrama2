package org.greenrobot.osgi.framework;

import androidx.webkit.ProxyConfig;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILil extends PermissionCollection {
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("permissions", Hashtable.class), new ObjectStreamField("all_allowed", Boolean.TYPE)};
    private static final long serialVersionUID = 3906372644575328048L;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public transient Map f18901ill = new HashMap();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f18902;

    private synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = objectInputStream.readFields();
        this.f18901ill = new HashMap((Hashtable) fields.get("permissions", (Object) null));
        this.f18902 = fields.get("all_allowed", false);
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Hashtable hashtable = new Hashtable(this.f18901ill);
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("permissions", hashtable);
        putFieldPutFields.put("all_allowed", this.f18902);
        objectOutputStream.writeFields();
    }

    @Override // java.security.PermissionCollection
    public synchronized Enumeration elements() {
        return Collections.enumeration(new ArrayList(this.f18901ill.values()));
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        if (!(permission instanceof AdminPermission)) {
            throw new IllegalArgumentException("invalid permission: " + permission);
        }
        if (isReadOnly()) {
            throw new SecurityException("attempt to add a Permission to a readonly PermissionCollection");
        }
        AdminPermission adminPermission = (AdminPermission) permission;
        adminPermission.getClass();
        String name = adminPermission.getName();
        synchronized (this) {
            try {
                Map map = this.f18901ill;
                AdminPermission adminPermission2 = (AdminPermission) map.get(name);
                if (adminPermission2 != null) {
                    int i = adminPermission2.action_mask;
                    int i2 = adminPermission.action_mask;
                    if (i != i2) {
                        map.put(name, new AdminPermission(adminPermission2.filter, i2 | i));
                    }
                } else {
                    map.put(name, adminPermission);
                }
                if (!this.f18902 && name.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    this.f18902 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        int i;
        AdminPermission adminPermission;
        if (!(permission instanceof AdminPermission)) {
            return false;
        }
        AdminPermission adminPermission2 = (AdminPermission) permission;
        if (adminPermission2.filter != null) {
            return false;
        }
        synchronized (this) {
            try {
                Map map = this.f18901ill;
                if (!this.f18902 || (adminPermission = (AdminPermission) map.get(ProxyConfig.MATCH_ALL_SCHEMES)) == null) {
                    i = 0;
                } else {
                    i = adminPermission.action_mask;
                    int i2 = adminPermission2.action_mask;
                    if ((i & i2) == i2) {
                        return true;
                    }
                }
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    if (((AdminPermission) it.next()).implies0(adminPermission2, i)) {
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
