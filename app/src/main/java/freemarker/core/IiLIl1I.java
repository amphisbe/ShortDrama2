package freemarker.core;

import kotlin.text.Typography;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IiLIl1I extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final boolean f14612ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final boolean f14613li11;

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        return null;
    }

    @Override // freemarker.core.LLil1iI
    public boolean LIlLi(boolean z) {
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 1;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14919llL1ii;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        boolean z = this.f14612ILLIi;
        return (z && this.f14613li11) ? "#t" : z ? "#lt" : this.f14613li11 ? "#rt" : "#nt";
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
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i != 0) {
            throw new IndexOutOfBoundsException();
        }
        boolean z = this.f14612ILLIi;
        return Integer.valueOf((z && this.f14613li11) ? 0 : z ? 1 : this.f14613li11 ? 2 : 3);
    }

    public IiLIl1I(boolean z, boolean z2) {
        this.f14612ILLIi = z;
        this.f14613li11 = z2;
    }
}
