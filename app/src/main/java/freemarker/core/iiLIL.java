package freemarker.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class iiLIL extends LLil1iI {
    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 0;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#if-#elseif-#else-container";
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
            sb.append(((C3316L1l) m9534i11LL(i)).mo9467lIIiIlL(z));
        }
        sb.append("</#if>");
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        throw new IndexOutOfBoundsException();
    }

    public iiLIL(C3316L1l c3316L1l) {
        m9525iLiLI(1);
        m9600iliiL(c3316L1l);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        int iLI11 = LI11();
        for (int i = 0; i < iLI11; i++) {
            C3316L1l c3316L1l = (C3316L1l) m9534i11LL(i);
            ii111i ii111iVar = c3316L1l.f14942ILLIi;
            environment.m94061lIii(c3316L1l);
            if (ii111iVar == null || ii111iVar.Liil1L1l(environment)) {
                return c3316L1l.m9523iIl1il();
            }
        }
        return null;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI iIlL1(boolean z) {
        if (LI11() == 1) {
            C3316L1l c3316L1l = (C3316L1l) m9534i11LL(0);
            c3316L1l.m9612ili11(m9610iI1iI(), c3316L1l, this);
            return c3316L1l.iIlL1(z);
        }
        return super.iIlL1(z);
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void m9600iliiL(C3316L1l c3316L1l) {
        I1IILIIL(c3316L1l);
    }
}
