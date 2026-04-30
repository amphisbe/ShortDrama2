package freemarker.core;

import kotlin.text.Typography;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ii1IlLLL extends LLil1iI {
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
        return "#noescape";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        if (!z) {
            return mo9439L1l();
        }
        return "<" + mo9439L1l() + Typography.greater + LiL1() + "</" + mo9439L1l() + Typography.greater;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        throw new IndexOutOfBoundsException();
    }

    public ii1IlLLL(C3330lilli c3330lilli) {
        m9535ili(c3330lilli);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        return m9523iIl1il();
    }
}
