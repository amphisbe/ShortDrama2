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
import java.util.Map;

/* JADX INFO: renamed from: org.greenrobot.osgi.framework.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lLi1LL extends PermissionCollection {
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("permissions", Hashtable.class), new ObjectStreamField("all_allowed", Boolean.TYPE)};
    private static final long serialVersionUID = 3258407326846433079L;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public transient Map f18912ill = new HashMap();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f18913 = false;

    private synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = objectInputStream.readFields();
        this.f18912ill = new HashMap((Hashtable) fields.get("permissions", (Object) null));
        this.f18913 = fields.get("all_allowed", false);
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Hashtable hashtable = new Hashtable(this.f18912ill);
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("permissions", hashtable);
        putFieldPutFields.put("all_allowed", this.f18913);
        objectOutputStream.writeFields();
    }

    @Override // java.security.PermissionCollection
    public synchronized Enumeration elements() {
        return Collections.enumeration(new ArrayList(this.f18912ill.values()));
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        if (!(permission instanceof BundlePermission)) {
            throw new IllegalArgumentException("invalid permission: " + permission);
        }
        if (isReadOnly()) {
            throw new SecurityException("attempt to add a Permission to a readonly PermissionCollection");
        }
        BundlePermission bundlePermission = (BundlePermission) permission;
        String name = bundlePermission.getName();
        synchronized (this) {
            try {
                Map map = this.f18912ill;
                BundlePermission bundlePermission2 = (BundlePermission) map.get(name);
                if (bundlePermission2 != null) {
                    int actionsMask = bundlePermission2.getActionsMask();
                    int actionsMask2 = bundlePermission.getActionsMask();
                    if (actionsMask != actionsMask2) {
                        map.put(name, new BundlePermission(name, actionsMask2 | actionsMask));
                    }
                } else {
                    map.put(name, bundlePermission);
                }
                if (!this.f18913 && name.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    this.f18913 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        int actionsMask;
        BundlePermission bundlePermission;
        if (!(permission instanceof BundlePermission)) {
            return false;
        }
        BundlePermission bundlePermission2 = (BundlePermission) permission;
        String name = bundlePermission2.getName();
        int actionsMask2 = bundlePermission2.getActionsMask();
        synchronized (this) {
            try {
                Map map = this.f18912ill;
                if (!this.f18913 || (bundlePermission = (BundlePermission) map.get(ProxyConfig.MATCH_ALL_SCHEMES)) == null) {
                    actionsMask = 0;
                } else {
                    actionsMask = bundlePermission.getActionsMask();
                    if ((actionsMask & actionsMask2) == actionsMask2) {
                        return true;
                    }
                }
                BundlePermission bundlePermission3 = (BundlePermission) map.get(name);
                if (bundlePermission3 != null) {
                    actionsMask |= bundlePermission3.getActionsMask();
                    if ((actionsMask & actionsMask2) == actionsMask2) {
                        return true;
                    }
                }
                int length = name.length() - 1;
                while (true) {
                    int iLastIndexOf = name.lastIndexOf(mo.ono, length);
                    if (iLastIndexOf == -1) {
                        return false;
                    }
                    name = String.valueOf(name.substring(0, iLastIndexOf + 1)) + ProxyConfig.MATCH_ALL_SCHEMES;
                    BundlePermission bundlePermission4 = (BundlePermission) map.get(name);
                    if (bundlePermission4 != null) {
                        actionsMask |= bundlePermission4.getActionsMask();
                        if ((actionsMask & actionsMask2) == actionsMask2) {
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
