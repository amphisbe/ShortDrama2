package freemarker.core;

import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.I丨iL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C3249IiL extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f14641ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ii111i f14642li11;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    public void IIi1II(ii111i ii111iVar) {
        this.f14642li11 = ii111iVar;
        int iLI11 = LI11();
        for (int i = 0; i < iLI11; i++) {
            ((iILLL1) m9534i11LL(i)).L1li1(ii111iVar);
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f29696ILL;
        }
        if (i != 1) {
            return null;
        }
        return C3310ILlLl.f14910Ll1;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return iILLL1.m9566iliiL(this.f14641ILLIi);
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(iILLL1.m9566iliiL(this.f14641ILLIi));
        if (z) {
            sb.append(' ');
            int iLI11 = LI11();
            for (int i = 0; i < iLI11; i++) {
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(((iILLL1) m9534i11LL(i)).mo9438L111());
            }
        } else {
            sb.append("-container");
        }
        if (this.f14642li11 != null) {
            sb.append(" in ");
            sb.append(this.f14642li11.mo9438L111());
        }
        if (z) {
            sb.append(">");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return Integer.valueOf(this.f14641ILLIi);
        }
        if (i != 1) {
            return null;
        }
        return this.f14642li11;
    }

    public C3249IiL(int i) {
        this.f14641ILLIi = i;
        m9525iLiLI(1);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        return m9523iIl1il();
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void m9507iliiL(iILLL1 iilll1) {
        I1IILIIL(iilll1);
    }
}
