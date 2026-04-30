package p034Il;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I丨l.l丨liiI1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class lliiI1 extends AbstractC1212i {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f893L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f894LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f895ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public long f896;

    public final void I1I(long j) {
        this.f896 = j;
    }

    public final int IL1Iii() {
        return this.f893L11;
    }

    public final boolean ILL() {
        int i = this.f893L11;
        if ((i & 8) != 0) {
            return true;
        }
        return (i & 2) != 0 && this.f894LlIl > 0;
    }

    public final void ILil(int i) {
        this.f893L11 = i;
    }

    public final void Ilil(String str) {
        this.f895ill = str;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1233IL(PackageInfo packageInfo) {
        this.f895ill = packageInfo.packageName;
        this.f896 = packageInfo.firstInstallTime;
        ApplicationInfo appInfo = packageInfo.applicationInfo;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        if ((appInfo.flags & 1) != 0) {
            this.f893L11 |= 4;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final long m1234IiL() {
        return this.f894LlIl;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String m1235L11I() {
        return this.f895ill;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lliiI1.class != obj.getClass()) {
            return false;
        }
        lliiI1 lliii1 = (lliiI1) obj;
        if (this.f896 != lliii1.f896) {
            return false;
        }
        return this.f895ill.equals(lliii1.f895ill);
    }

    public final int hashCode() {
        int iHashCode = this.f895ill.hashCode() * 31;
        long j = this.f896;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1236iILLL1(long j) {
        this.f894LlIl = j;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long m1237lLi1LL() {
        return this.f896;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m1238il() {
        return (this.f893L11 & 1) != 0;
    }

    public final String toString() {
        return super.toString();
    }
}
