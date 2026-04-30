package lli;

/* JADX INFO: renamed from: lli.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iILLl extends L1l {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final C3678LLlI1 f17377IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final C3678LLlI1 f17378iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final LL1IL f17379lLi1LL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public LL1IL m13522IiL() {
        return this.f17379lLi1LL;
    }

    public iILLl(llI lli2, LL1IL ll1il, LL1IL ll1il2, LL1IL ll1il3, C3678LLlI1 c3678LLlI1, C3678LLlI1 c3678LLlI12) {
        super(lli2, ll1il, ll1il2);
        this.f17379lLi1LL = ll1il3;
        this.f17378iILLL1 = c3678LLlI1;
        this.f17377IiL = c3678LLlI12;
    }

    @Override // lli.L1l
    /* JADX INFO: renamed from: I丨L */
    public void mo13501IL() {
        super.mo13501IL();
        if (!this.f31522I1I.llliI().isEmpty()) {
            if (!this.f17362IL.llliI().isEmpty()) {
                return;
            }
            throw new RuntimeException("Target entity has no primary key, but we need it for " + this);
        }
        throw new RuntimeException("Source entity has no primary key, but we need it for " + this);
    }
}
