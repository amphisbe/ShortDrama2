package freemarker.core;

/* JADX INFO: renamed from: freemarker.core.LI丨I1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LII1 extends LLil1iI {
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
        return "#debug_break";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        if (!z) {
            return "debug break";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("<#-- ");
        sb.append("debug break");
        if (LI11() == 0) {
            sb.append(" /-->");
        } else {
            sb.append(" -->");
            sb.append(m9534i11LL(0).mo9438L111());
            sb.append("<#--/ debug break -->");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        throw new IndexOutOfBoundsException();
    }

    public LII1(LLil1iI lLil1iI) {
        I1IILIIL(lLil1iI);
        llliI(lLil1iI);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws StopException {
        if (!iI1ILI.ILil.m10063IL(environment, m9610iI1iI().m9954IiL(), m9534i11LL(0).m9609LlLLL())) {
            return m9534i11LL(0).I1(environment);
        }
        throw new StopException(environment, "Stopped by debugger");
    }
}
