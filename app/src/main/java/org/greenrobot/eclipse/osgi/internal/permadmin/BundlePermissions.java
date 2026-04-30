package org.greenrobot.eclipse.osgi.internal.permadmin;

import java.security.Permission;
import java.security.PermissionCollection;
import java.security.Permissions;
import java.util.Enumeration;
import java.util.NoSuchElementException;
import org.greenrobot.osgi.framework.PackagePermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class BundlePermissions extends PermissionCollection {
    static final Enumeration<Permission> EMPTY_ENUMERATION = new IL1Iii();
    private static final long serialVersionUID = -5443618108312606612L;
    private final org.greenrobot.osgi.framework.I1I bundle;
    private final PermissionInfoCollection impliedPermissions;
    private final PermissionInfoCollection restrictedPermissions;
    private final I1I securityAdmin;
    private final Permissions wovenPermissions = new Permissions();

    public class IL1Iii implements Enumeration {
        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return false;
        }

        @Override // java.util.Enumeration
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Permission nextElement() {
            throw new NoSuchElementException();
        }
    }

    public org.greenrobot.osgi.framework.I1I getBundle() {
        return null;
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        throw new SecurityException();
    }

    public void clearPermissionCache() {
        PermissionInfoCollection permissionInfoCollection = this.impliedPermissions;
        if (permissionInfoCollection != null) {
            permissionInfoCollection.clearPermissionCache();
        }
        PermissionInfoCollection permissionInfoCollection2 = this.restrictedPermissions;
        if (permissionInfoCollection2 != null) {
            permissionInfoCollection2.clearPermissionCache();
        }
    }

    @Override // java.security.PermissionCollection
    public Enumeration<Permission> elements() {
        return EMPTY_ENUMERATION;
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        PermissionInfoCollection permissionInfoCollection = this.impliedPermissions;
        if ((permissionInfoCollection != null && permissionInfoCollection.implies(permission)) || this.wovenPermissions.implies(permission)) {
            return true;
        }
        PermissionInfoCollection permissionInfoCollection2 = this.restrictedPermissions;
        if (permissionInfoCollection2 == null || permissionInfoCollection2.implies(permission)) {
            throw null;
        }
        return false;
    }

    public BundlePermissions(org.greenrobot.osgi.framework.I1I i1i, I1I i1i2, PermissionInfoCollection permissionInfoCollection, PermissionInfoCollection permissionInfoCollection2) {
        this.impliedPermissions = permissionInfoCollection;
        this.restrictedPermissions = permissionInfoCollection2;
        setReadOnly();
    }

    public void addWovenPermission(PackagePermission packagePermission) {
        if (packagePermission.getActions().equals(PackagePermission.IMPORT)) {
            this.wovenPermissions.add(packagePermission);
            return;
        }
        throw new SecurityException();
    }
}
