package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;
import li1.iILLl;

/* JADX INFO: renamed from: freemarker.core.丨丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C33351 extends LLil1iI {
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
        return "#compress";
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
        throw new IndexOutOfBoundsException();
    }

    public C33351(C3330lilli c3330lilli) {
        m9535ili(c3330lilli);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws TemplateException, IOException {
        LLil1iI[] lLil1iIArrM9523iIl1il = m9523iIl1il();
        if (lLil1iIArrM9523iIl1il != null) {
            environment.ilIlIiI(lLil1iIArrM9523iIl1il, iILLl.f17025, null);
        }
        return null;
    }

    @Override // freemarker.core.LLil1iI
    public boolean LIlLi(boolean z) {
        if (LI11() == 0 && mo9440iILLl() == 0) {
            return true;
        }
        return false;
    }
}
