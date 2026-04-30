package org.greenrobot.eclipse.osgi.internal.permadmin;

import java.security.Permission;
import java.security.PermissionCollection;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil extends PermissionCollection {
    private static final long serialVersionUID = 3258408426341284153L;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Hashtable f18883ill = new Hashtable(8);

    @Override // java.security.PermissionCollection
    public Enumeration elements() {
        return this.f18883ill.keys();
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        Permission permission2 = (Permission) this.f18883ill.get(permission);
        if (permission2 != null && permission2.implies(permission)) {
            return true;
        }
        Enumeration enumerationElements = elements();
        while (enumerationElements.hasMoreElements()) {
            if (((Permission) enumerationElements.nextElement()).implies(permission)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        if (!isReadOnly()) {
            this.f18883ill.put(permission, permission);
            return;
        }
        throw new SecurityException();
    }
}
