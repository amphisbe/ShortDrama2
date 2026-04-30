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
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL1Iii extends PermissionCollection {
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("permissions", HashMap.class), new ObjectStreamField("all_allowed", Boolean.TYPE)};
    static final long serialVersionUID = -3350758995234427603L;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Map f18896ill = new HashMap();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f18897 = false;

    private synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = objectInputStream.readFields();
        this.f18896ill = (HashMap) fields.get("permissions", (Object) null);
        this.f18897 = fields.get("all_allowed", false);
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("permissions", this.f18896ill);
        putFieldPutFields.put("all_allowed", this.f18897);
        objectOutputStream.writeFields();
    }

    @Override // java.security.PermissionCollection
    public synchronized Enumeration elements() {
        return Collections.enumeration(new ArrayList(this.f18896ill.values()));
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        if (!(permission instanceof AdaptPermission)) {
            throw new IllegalArgumentException("invalid permission: " + permission);
        }
        if (isReadOnly()) {
            throw new SecurityException("attempt to add a Permission to a readonly PermissionCollection");
        }
        AdaptPermission adaptPermission = (AdaptPermission) permission;
        adaptPermission.getClass();
        String name = adaptPermission.getName();
        synchronized (this) {
            try {
                Map map = this.f18896ill;
                AdaptPermission adaptPermission2 = (AdaptPermission) map.get(name);
                if (adaptPermission2 != null) {
                    int i = adaptPermission2.action_mask;
                    int i2 = adaptPermission.action_mask;
                    if (i != i2) {
                        map.put(name, new AdaptPermission(adaptPermission2.filter, i2 | i));
                    }
                } else {
                    map.put(name, adaptPermission);
                }
                if (!this.f18897 && name.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    this.f18897 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        int i;
        AdaptPermission adaptPermission;
        if (!(permission instanceof AdaptPermission)) {
            return false;
        }
        AdaptPermission adaptPermission2 = (AdaptPermission) permission;
        if (adaptPermission2.filter != null) {
            return false;
        }
        synchronized (this) {
            try {
                Map map = this.f18896ill;
                if (!this.f18897 || (adaptPermission = (AdaptPermission) map.get(ProxyConfig.MATCH_ALL_SCHEMES)) == null) {
                    i = 0;
                } else {
                    i = adaptPermission.action_mask;
                    int i2 = adaptPermission2.action_mask;
                    if ((i & i2) == i2) {
                        return true;
                    }
                }
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    if (((AdaptPermission) it.next()).implies0(adaptPermission2, i)) {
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
