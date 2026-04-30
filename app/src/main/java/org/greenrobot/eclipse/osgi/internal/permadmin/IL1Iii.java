package org.greenrobot.eclipse.osgi.internal.permadmin;

import java.security.Permission;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Permission f32818IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final BundlePermissions f32819ILil;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            IL1Iii iL1Iii = (IL1Iii) obj;
            if (this.f32819ILil == iL1Iii.f32819ILil && Objects.equals(this.f32818IL1Iii, iL1Iii.f32818IL1Iii)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f32819ILil, this.f32818IL1Iii);
    }

    public IL1Iii(BundlePermissions bundlePermissions, Permission permission) {
        this.f32818IL1Iii = permission;
        this.f32819ILil = bundlePermissions;
    }
}
