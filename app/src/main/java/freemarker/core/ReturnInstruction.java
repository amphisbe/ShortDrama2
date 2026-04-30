package freemarker.core;

import kotlin.text.Typography;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ReturnInstruction extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ii111i f14697ILLIi;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 1;
    }

    public static class Return extends iLiliI {
        static final Return INSTANCE = new Return();

        private Return() {
        }
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        ii111i ii111iVar = this.f14697ILLIi;
        if (ii111iVar != null) {
            environment.m9397L(ii111iVar.m9833i11LL(environment));
        }
        if (m9533IillIi() == null && (m9529l() instanceof LLIl11l)) {
            return null;
        }
        throw Return.INSTANCE;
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
        return "#return";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        if (this.f14697ILLIi != null) {
            sb.append(' ');
            sb.append(this.f14697ILLIi.mo9438L111());
        }
        if (z) {
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14697ILLIi;
        }
        throw new IndexOutOfBoundsException();
    }

    public ReturnInstruction(ii111i ii111iVar) {
        this.f14697ILLIi = ii111iVar;
    }
}
