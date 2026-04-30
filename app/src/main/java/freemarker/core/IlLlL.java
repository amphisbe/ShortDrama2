package freemarker.core;

import kotlin.text.Typography;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IlLlL extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ii111i f14622ILLIi;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 1;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws StopException {
        if (this.f14622ILLIi == null) {
            throw new StopException(environment);
        }
        throw new StopException(environment, this.f14622ILLIi.mo9769iIl1il(environment));
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14909LIll;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#stop";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        if (this.f14622ILLIi != null) {
            sb.append(' ');
            sb.append(this.f14622ILLIi.mo9438L111());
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
            return this.f14622ILLIi;
        }
        throw new IndexOutOfBoundsException();
    }

    public IlLlL(ii111i ii111iVar) {
        this.f14622ILLIi = ii111iVar;
    }
}
