package freemarker.core;

import freemarker.core.ii111i;
import kotlin.text.Typography;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LlLl111l extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final String f14685ILLIi;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ii111i f29563iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final ii111i f14686li11;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14918lIlii;
        }
        if (i == 1) {
            return C3310ILlLl.f29702iIi1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#escape";
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public ii111i m9537iliiL(ii111i ii111iVar) {
        return this.f29563iIilII1.I1IILIIL(this.f14685ILLIi, ii111iVar, new ii111i.IL1Iii());
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        sb.append(' ');
        sb.append(IILLi.Ilil(this.f14685ILLIi));
        sb.append(" as ");
        sb.append(this.f14686li11.mo9438L111());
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
        if (i == 0) {
            return this.f14685ILLIi;
        }
        if (i == 1) {
            return this.f14686li11;
        }
        throw new IndexOutOfBoundsException();
    }

    public LlLl111l(String str, ii111i ii111iVar, ii111i ii111iVar2) {
        this.f14685ILLIi = str;
        this.f14686li11 = ii111iVar;
        this.f29563iIilII1 = ii111iVar2;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        return m9523iIl1il();
    }

    public void IIi1II(C3330lilli c3330lilli) {
        m9535ili(c3330lilli);
        this.f29563iIilII1 = null;
    }
}
