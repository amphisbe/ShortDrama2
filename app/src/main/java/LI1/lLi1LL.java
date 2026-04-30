package LI1;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: renamed from: LI1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class lLi1LL extends I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f22374I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f22375IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f22376ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f22377Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f1251IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final PendingIntent f1252IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List f1253L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final List f1254iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List f1255lLi1LL;

    public final boolean equals(Object obj) {
        List list;
        List list2;
        PendingIntent pendingIntent;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof I1I) {
            I1I i1i = (I1I) obj;
            if (this.f22375IL1Iii == i1i.mo1811iILLL1() && this.f22376ILil == i1i.mo1808IiL() && this.f22374I1I == i1i.ILil() && this.f1251IL == i1i.IL1Iii() && this.f22377Ilil == i1i.mo1810L11I() && ((list = this.f1255lLi1LL) != null ? list.equals(i1i.ILL()) : i1i.ILL() == null) && ((list2 = this.f1254iILLL1) != null ? list2.equals(i1i.mo1813il()) : i1i.mo1813il() == null) && ((pendingIntent = this.f1252IiL) != null ? pendingIntent.equals(i1i.mo1812lLi1LL()) : i1i.mo1812lLi1LL() == null) && ((list3 = this.f1253L11I) != null ? list3.equals(i1i.mo1809Ll1()) : i1i.mo1809Ll1() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // LI1.I1I
    public final long IL1Iii() {
        return this.f1251IL;
    }

    @Override // LI1.I1I
    public final List ILL() {
        return this.f1255lLi1LL;
    }

    @Override // LI1.I1I
    public final int ILil() {
        return this.f22374I1I;
    }

    @Override // LI1.I1I
    /* JADX INFO: renamed from: I丨iL */
    public final int mo1808IiL() {
        return this.f22376ILil;
    }

    @Override // LI1.I1I
    /* JADX INFO: renamed from: Ll丨1 */
    public final List mo1809Ll1() {
        return this.f1253L11I;
    }

    @Override // LI1.I1I
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public final long mo1810L11I() {
        return this.f22377Ilil;
    }

    public final int hashCode() {
        int i = ((((this.f22375IL1Iii ^ 1000003) * 1000003) ^ this.f22376ILil) * 1000003) ^ this.f22374I1I;
        long j = this.f1251IL;
        long j2 = j ^ (j >>> 32);
        long j3 = this.f22377Ilil;
        long j4 = j3 ^ (j3 >>> 32);
        List list = this.f1255lLi1LL;
        int iHashCode = ((((((i * 1000003) ^ ((int) j2)) * 1000003) ^ ((int) j4)) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f1254iILLL1;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PendingIntent pendingIntent = this.f1252IiL;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 1000003;
        List list3 = this.f1253L11I;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // LI1.I1I
    /* JADX INFO: renamed from: iI丨LLL1 */
    public final int mo1811iILLL1() {
        return this.f22375IL1Iii;
    }

    @Override // LI1.I1I
    /* JADX INFO: renamed from: l丨Li1LL */
    public final PendingIntent mo1812lLi1LL() {
        return this.f1252IiL;
    }

    public final String toString() {
        return "SplitInstallSessionState{sessionId=" + this.f22375IL1Iii + ", status=" + this.f22376ILil + ", errorCode=" + this.f22374I1I + ", bytesDownloaded=" + this.f1251IL + ", totalBytesToDownload=" + this.f22377Ilil + ", moduleNamesNullable=" + String.valueOf(this.f1255lLi1LL) + ", languagesNullable=" + String.valueOf(this.f1254iILLL1) + ", resolutionIntent=" + String.valueOf(this.f1252IiL) + ", splitFileIntents=" + String.valueOf(this.f1253L11I) + "}";
    }

    @Override // LI1.I1I
    /* JADX INFO: renamed from: 丨il */
    public final List mo1813il() {
        return this.f1254iILLL1;
    }

    public lLi1LL(int i, int i2, int i3, long j, long j2, List list, List list2, PendingIntent pendingIntent, List list3) {
        this.f22375IL1Iii = i;
        this.f22376ILil = i2;
        this.f22374I1I = i3;
        this.f1251IL = j;
        this.f22377Ilil = j2;
        this.f1255lLi1LL = list;
        this.f1254iILLL1 = list2;
        this.f1252IiL = pendingIntent;
        this.f1253L11I = list3;
    }
}
