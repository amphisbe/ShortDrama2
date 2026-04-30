package p017IiLi;

/* JADX INFO: renamed from: Ii丨丨Li.LlLiL丨L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class LlLiLL extends i1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f21486I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21487IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f21488ILil;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i1) {
            i1 i1Var = (i1) obj;
            String str = this.f21487IL1Iii;
            if (str != null ? str.equals(i1Var.mo461IL()) : i1Var.mo461IL() == null) {
                String str2 = this.f21488ILil;
                if (str2 != null ? str2.equals(i1Var.ILil()) : i1Var.ILil() == null) {
                    String str3 = this.f21486I1I;
                    if (str3 != null ? str3.equals(i1Var.I1I()) : i1Var.I1I() == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public LlLiLL(String str, String str2, String str3) {
        this.f21487IL1Iii = str;
        this.f21488ILil = str2;
        this.f21486I1I = str3;
    }

    @Override // p017IiLi.i1
    public final String I1I() {
        return this.f21486I1I;
    }

    @Override // p017IiLi.i1
    public final String ILil() {
        return this.f21488ILil;
    }

    @Override // p017IiLi.i1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String mo461IL() {
        return this.f21487IL1Iii;
    }

    public final int hashCode() {
        String str = this.f21487IL1Iii;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f21488ILil;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f21486I1I;
        return iHashCode2 ^ (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "AttestationResult{recaptchaV2Token=" + this.f21487IL1Iii + ", playIntegrityToken=" + this.f21488ILil + ", recaptchaEnterpriseToken=" + this.f21486I1I + "}";
    }
}
