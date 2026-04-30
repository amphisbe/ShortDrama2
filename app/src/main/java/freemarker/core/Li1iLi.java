package freemarker.core;

import kotlin.text.Typography;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Li1iLi extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ii111i f14673ILLIi;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f29700Lil;
        }
        if (i == 1) {
            return C3310ILlLl.f14919llL1ii;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return this.f14673ILLIi != null ? "#case" : "#default";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        if (this.f14673ILLIi != null) {
            sb.append(' ');
            sb.append(this.f14673ILLIi.mo9438L111());
        }
        if (z) {
            sb.append(Typography.greater);
            sb.append(LiL1());
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14673ILLIi;
        }
        if (i == 1) {
            return Integer.valueOf(this.f14673ILLIi != null ? 0 : 1);
        }
        throw new IndexOutOfBoundsException();
    }

    public Li1iLi(ii111i ii111iVar, C3330lilli c3330lilli) {
        this.f14673ILLIi = ii111iVar;
        m9535ili(c3330lilli);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        return m9523iIl1il();
    }
}
