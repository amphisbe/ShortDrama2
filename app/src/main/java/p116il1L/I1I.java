package p116il1L;

import p116il1L.IIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class I1I extends IIi.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30325I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30326IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30327ILil;

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IIi.IL1Iii) {
            IIi.IL1Iii iL1Iii = (IIi.IL1Iii) obj;
            if (this.f30326IL1Iii.equals(iL1Iii.I1I()) && ((str = this.f30327ILil) != null ? str.equals(iL1Iii.Ilil()) : iL1Iii.Ilil() == null) && ((str2 = this.f30325I1I) != null ? str2.equals(iL1Iii.mo10554IL()) : iL1Iii.mo10554IL() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p116il1L.IIi.IL1Iii
    public String I1I() {
        return this.f30326IL1Iii;
    }

    @Override // p116il1L.IIi.IL1Iii
    public String Ilil() {
        return this.f30327ILil;
    }

    @Override // p116il1L.IIi.IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String mo10554IL() {
        return this.f30325I1I;
    }

    public int hashCode() {
        int iHashCode = (this.f30326IL1Iii.hashCode() ^ 1000003) * 1000003;
        String str = this.f30327ILil;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f30325I1I;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f30326IL1Iii + ", firebaseInstallationId=" + this.f30327ILil + ", firebaseAuthenticationToken=" + this.f30325I1I + "}";
    }

    public I1I(String str, String str2, String str3) {
        if (str != null) {
            this.f30326IL1Iii = str;
            this.f30327ILil = str2;
            this.f30325I1I = str3;
            return;
        }
        throw new NullPointerException("Null crashlyticsInstallId");
    }
}
