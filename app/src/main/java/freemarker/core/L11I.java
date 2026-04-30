package freemarker.core;

import java.io.IOException;

/* JADX INFO: renamed from: freemarker.core.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class L11I extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public LLil1iI f14695ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public l1 f14696li11;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 1;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws IOException {
        environment.ILiL(this, this.f14695ILLIi, this.f14696li11);
        return null;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14916lIiI;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#attempt";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        if (!z) {
            return mo9439L1l();
        }
        return "<" + mo9439L1l() + ">" + LiL1() + "</" + mo9439L1l() + ">";
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14696li11;
        }
        throw new IndexOutOfBoundsException();
    }

    public L11I(C3330lilli c3330lilli, l1 l1Var) {
        LLil1iI lLil1iIIL1Iii = c3330lilli.IL1Iii();
        this.f14695ILLIi = lLil1iIIL1Iii;
        this.f14696li11 = l1Var;
        m9525iLiLI(2);
        I1IILIIL(lLil1iIIL1Iii);
        I1IILIIL(l1Var);
    }
}
