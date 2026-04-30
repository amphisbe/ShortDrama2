package freemarker.core;

/* JADX INFO: renamed from: freemarker.core.IL丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILi extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ii111i f14611ILLIi;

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
        return "#outputformat";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        if (!z) {
            return mo9439L1l();
        }
        return "<" + mo9439L1l() + " \"" + this.f14611ILLIi.mo9438L111() + "\">" + LiL1() + "</" + mo9439L1l() + ">";
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14611ILLIi;
        }
        throw new IndexOutOfBoundsException();
    }

    public ILi(C3330lilli c3330lilli, ii111i ii111iVar) {
        this.f14611ILLIi = ii111iVar;
        m9535ili(c3330lilli);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        return m9523iIl1il();
    }

    @Override // freemarker.core.LLil1iI
    public boolean LIlLi(boolean z) {
        if (LI11() == 0) {
            return true;
        }
        return false;
    }
}
