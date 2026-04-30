package freemarker.core;

import freemarker.core.C3314L1;
import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.i1丨l丨il, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class i1lil extends LLil1iI {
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
        return "#sep";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        if (z) {
            sb.append(Typography.greater);
            sb.append(LiL1());
            sb.append("</");
            sb.append(mo9439L1l());
            sb.append(Typography.greater);
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        throw new IndexOutOfBoundsException();
    }

    public i1lil(C3330lilli c3330lilli) {
        m9535ili(c3330lilli);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws _MiscTemplateException {
        C3314L1.IL1Iii iL1IiiI1iL1 = environment.i1iL1();
        if (iL1IiiI1iL1 != null) {
            if (iL1IiiI1iL1.m9809IiL()) {
                return m9523iIl1il();
            }
            return null;
        }
        throw new _MiscTemplateException(environment, mo9439L1l(), " without iteration in context");
    }
}
