package freemarker.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class III extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final C3314L1 f14598ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final LiiLI f14599li11;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 0;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        if (this.f14598ILLIi.m9807iliiL(environment)) {
            return null;
        }
        return this.f14599li11.I1(environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#list-#else-container";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        if (!z) {
            return mo9439L1l();
        }
        StringBuilder sb = new StringBuilder();
        int iLI11 = LI11();
        for (int i = 0; i < iLI11; i++) {
            sb.append(m9534i11LL(i).mo9467lIIiIlL(z));
        }
        sb.append("</#list>");
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        throw new IndexOutOfBoundsException();
    }

    public III(C3314L1 c3314l1, LiiLI liiLI) {
        m9525iLiLI(2);
        I1IILIIL(c3314l1);
        I1IILIIL(liiLI);
        this.f14598ILLIi = c3314l1;
        this.f14599li11 = liiLI;
    }
}
