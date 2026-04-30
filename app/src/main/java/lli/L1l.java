package lli;

/* JADX INFO: renamed from: lli.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class L1l {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LL1IL f31522I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llI f31523IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f31524ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final C1106 f31525Ilil = new C1106();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final LL1IL f17362IL;

    public void Ilil(C3678LLlI1... c3678LLlI1Arr) {
        for (C3678LLlI1 c3678LLlI1 : c3678LLlI1Arr) {
            this.f17362IL.m13469I1L11L(c3678LLlI1);
            this.f31525Ilil.IL1Iii(c3678LLlI1);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo13501IL() {
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m13503lLi1LL(C3678LLlI1... c3678LLlI1Arr) {
        for (C3678LLlI1 c3678LLlI1 : c3678LLlI1Arr) {
            this.f17362IL.m13469I1L11L(c3678LLlI1);
            this.f31525Ilil.ILil(c3678LLlI1);
        }
    }

    public void I1I() {
        if (this.f31524ILil == null) {
            char[] charArray = this.f17362IL.m13487lIiI().toCharArray();
            charArray[0] = Character.toLowerCase(charArray[0]);
            this.f31524ILil = new String(charArray) + "List";
        }
    }

    public String IL1Iii() {
        return this.f31524ILil;
    }

    public LL1IL ILil() {
        return this.f17362IL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m13502iILLL1(String str) {
        this.f31524ILil = str;
    }

    public String toString() {
        LL1IL ll1il = this.f31522I1I;
        String strM13487lIiI = ll1il != null ? ll1il.m13487lIiI() : null;
        LL1IL ll1il2 = this.f17362IL;
        return "ToMany '" + this.f31524ILil + "' from " + strM13487lIiI + " to " + (ll1il2 != null ? ll1il2.m13487lIiI() : null);
    }

    public L1l(llI lli2, LL1IL ll1il, LL1IL ll1il2) {
        this.f31523IL1Iii = lli2;
        this.f31522I1I = ll1il;
        this.f17362IL = ll1il2;
    }
}
