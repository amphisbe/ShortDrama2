package p2671;

import p2671.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ILil extends lLi1LL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f33981I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f33982IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f33983ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f33984Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f20342IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lILi1lLl.lLi1LL f20343lLi1LL;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lLi1LL.IL1Iii) {
            lLi1LL.IL1Iii iL1Iii = (lLi1LL.IL1Iii) obj;
            if (this.f33982IL1Iii.equals(iL1Iii.IL1Iii()) && this.f33983ILil.equals(iL1Iii.mo17021lLi1LL()) && this.f33981I1I.equals(iL1Iii.mo17020iILLL1()) && this.f20342IL.equals(iL1Iii.Ilil()) && this.f33984Ilil == iL1Iii.I1I() && this.f20343lLi1LL.equals(iL1Iii.mo17019IL())) {
                return true;
            }
        }
        return false;
    }

    @Override // p2671.lLi1LL.IL1Iii
    public int I1I() {
        return this.f33984Ilil;
    }

    @Override // p2671.lLi1LL.IL1Iii
    public String IL1Iii() {
        return this.f33982IL1Iii;
    }

    @Override // p2671.lLi1LL.IL1Iii
    public String Ilil() {
        return this.f20342IL;
    }

    @Override // p2671.lLi1LL.IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lILi1lLl.lLi1LL mo17019IL() {
        return this.f20343lLi1LL;
    }

    public int hashCode() {
        return ((((((((((this.f33982IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f33983ILil.hashCode()) * 1000003) ^ this.f33981I1I.hashCode()) * 1000003) ^ this.f20342IL.hashCode()) * 1000003) ^ this.f33984Ilil) * 1000003) ^ this.f20343lLi1LL.hashCode();
    }

    @Override // p2671.lLi1LL.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String mo17020iILLL1() {
        return this.f33981I1I;
    }

    @Override // p2671.lLi1LL.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String mo17021lLi1LL() {
        return this.f33983ILil;
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f33982IL1Iii + ", versionCode=" + this.f33983ILil + ", versionName=" + this.f33981I1I + ", installUuid=" + this.f20342IL + ", deliveryMechanism=" + this.f33984Ilil + ", developmentPlatformProvider=" + this.f20343lLi1LL + "}";
    }

    public ILil(String str, String str2, String str3, String str4, int i, lILi1lLl.lLi1LL lli1ll) {
        if (str != null) {
            this.f33982IL1Iii = str;
            if (str2 != null) {
                this.f33983ILil = str2;
                if (str3 != null) {
                    this.f33981I1I = str3;
                    if (str4 != null) {
                        this.f20342IL = str4;
                        this.f33984Ilil = i;
                        if (lli1ll != null) {
                            this.f20343lLi1LL = lli1ll;
                            return;
                        }
                        throw new NullPointerException("Null developmentPlatformProvider");
                    }
                    throw new NullPointerException("Null installUuid");
                }
                throw new NullPointerException("Null versionName");
            }
            throw new NullPointerException("Null versionCode");
        }
        throw new NullPointerException("Null appIdentifier");
    }
}
