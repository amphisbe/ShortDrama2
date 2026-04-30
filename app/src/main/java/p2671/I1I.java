package p2671;

import p2671.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class I1I extends lLi1LL.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f33974I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f33975IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f33976ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f33977Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f20337IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f20338IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String f20339L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f20340iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f20341lLi1LL;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lLi1LL.ILil) {
            lLi1LL.ILil iLil = (lLi1LL.ILil) obj;
            if (this.f33975IL1Iii == iLil.IL1Iii() && this.f33976ILil.equals(iLil.mo17015iILLL1()) && this.f33974I1I == iLil.ILil() && this.f20337IL == iLil.mo17017il() && this.f33977Ilil == iLil.mo17012IL() && this.f20341lLi1LL == iLil.Ilil() && this.f20340iILLL1 == iLil.mo17014L11I() && this.f20338IiL.equals(iLil.mo17016lLi1LL()) && this.f20339L11I.equals(iLil.mo17013IiL())) {
                return true;
            }
        }
        return false;
    }

    @Override // p2671.lLi1LL.ILil
    public int IL1Iii() {
        return this.f33975IL1Iii;
    }

    @Override // p2671.lLi1LL.ILil
    public int ILil() {
        return this.f33974I1I;
    }

    @Override // p2671.lLi1LL.ILil
    public boolean Ilil() {
        return this.f20341lLi1LL;
    }

    @Override // p2671.lLi1LL.ILil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long mo17012IL() {
        return this.f33977Ilil;
    }

    @Override // p2671.lLi1LL.ILil
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String mo17013IiL() {
        return this.f20339L11I;
    }

    @Override // p2671.lLi1LL.ILil
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int mo17014L11I() {
        return this.f20340iILLL1;
    }

    public int hashCode() {
        int iHashCode = (((((this.f33975IL1Iii ^ 1000003) * 1000003) ^ this.f33976ILil.hashCode()) * 1000003) ^ this.f33974I1I) * 1000003;
        long j = this.f20337IL;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f33977Ilil;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f20341lLi1LL ? 1231 : 1237)) * 1000003) ^ this.f20340iILLL1) * 1000003) ^ this.f20338IiL.hashCode()) * 1000003) ^ this.f20339L11I.hashCode();
    }

    @Override // p2671.lLi1LL.ILil
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String mo17015iILLL1() {
        return this.f33976ILil;
    }

    @Override // p2671.lLi1LL.ILil
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String mo17016lLi1LL() {
        return this.f20338IiL;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f33975IL1Iii + ", model=" + this.f33976ILil + ", availableProcessors=" + this.f33974I1I + ", totalRam=" + this.f20337IL + ", diskSpace=" + this.f33977Ilil + ", isEmulator=" + this.f20341lLi1LL + ", state=" + this.f20340iILLL1 + ", manufacturer=" + this.f20338IiL + ", modelClass=" + this.f20339L11I + "}";
    }

    @Override // p2671.lLi1LL.ILil
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long mo17017il() {
        return this.f20337IL;
    }

    public I1I(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.f33975IL1Iii = i;
        if (str != null) {
            this.f33976ILil = str;
            this.f33974I1I = i2;
            this.f20337IL = j;
            this.f33977Ilil = j2;
            this.f20341lLi1LL = z;
            this.f20340iILLL1 = i3;
            if (str2 != null) {
                this.f20338IiL = str2;
                if (str3 != null) {
                    this.f20339L11I = str3;
                    return;
                }
                throw new NullPointerException("Null modelClass");
            }
            throw new NullPointerException("Null manufacturer");
        }
        throw new NullPointerException("Null model");
    }
}
