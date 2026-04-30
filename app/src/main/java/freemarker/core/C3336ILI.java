package freemarker.core;

import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.丨丨ILI, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class C3336ILI extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Li1iLi f14995ILLIi;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f29765iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final ii111i f14996li11;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 1;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f29701LlLI1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#switch";
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void m9897iliiL(Li1iLi li1iLi) {
        if (li1iLi.f14673ILLIi == null) {
            this.f14995ILLIi = li1iLi;
        }
        I1IILIIL(li1iLi);
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        sb.append(' ');
        sb.append(this.f14996li11.mo9438L111());
        if (z) {
            sb.append(Typography.greater);
            int iLI11 = LI11();
            for (int i = 0; i < iLI11; i++) {
                sb.append(m9534i11LL(i).mo9438L111());
            }
            sb.append("</");
            sb.append(mo9439L1l());
            sb.append(Typography.greater);
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14996li11;
        }
        throw new IndexOutOfBoundsException();
    }

    public C3336ILI(ii111i ii111iVar, liliiL1 liliil1) {
        int iLI11;
        this.f14996li11 = ii111iVar;
        if (liliil1 != null) {
            iLI11 = liliil1.LI11();
        } else {
            iLI11 = 0;
        }
        m9525iLiLI(iLI11 + 4);
        for (int i = 0; i < iLI11; i++) {
            I1IILIIL(liliil1.m9534i11LL(i));
        }
        this.f29765iIilII1 = iLI11;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        Li1iLi li1iLi;
        Environment environment2;
        boolean zM9621L11I;
        int iLI11 = LI11();
        try {
            int i = this.f29765iIilII1;
            boolean z = false;
            while (i < iLI11) {
                Li1iLi li1iLi2 = (Li1iLi) m9534i11LL(i);
                if (z) {
                    environment2 = environment;
                    zM9621L11I = true;
                } else {
                    ii111i ii111iVar = li1iLi2.f14673ILLIi;
                    if (ii111iVar != null) {
                        environment2 = environment;
                        zM9621L11I = ililL1L1.m9621L11I(this.f14996li11, 1, "case==", ii111iVar, ii111iVar, environment2);
                    } else {
                        environment2 = environment;
                        zM9621L11I = false;
                    }
                }
                if (zM9621L11I) {
                    environment2.LliLiLl(li1iLi2);
                    z = true;
                }
                i++;
                environment = environment2;
            }
            Environment environment3 = environment;
            if (!z && (li1iLi = this.f14995ILLIi) != null) {
                environment3.LliLiLl(li1iLi);
                return null;
            }
            return null;
        } catch (lIlii unused) {
            return null;
        }
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI iIlL1(boolean z) {
        LLil1iI lLil1iIIIlL1 = super.iIlL1(z);
        int iLI11 = LI11();
        int i = 0;
        while (i < iLI11 && !(m9534i11LL(i) instanceof Li1iLi)) {
            i++;
        }
        this.f29765iIilII1 = i;
        return lLil1iIIIlL1;
    }
}
