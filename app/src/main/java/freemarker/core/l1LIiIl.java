package freemarker.core;

import com.safedk.android.analytics.brandsafety.m;
import freemarker.core.ii111i;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class l1LIiIl extends AbstractC3239ILl {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29648LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ii111i f14815iI1iI;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        if (this.f14952lliiI1 == null) {
            return this.f29648LLL.ILI1Ll() && this.f14815iI1iI.ILI1Ll();
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29648LLL.mo9438L111() + " || " + this.f14815iI1iI.mo9438L111();
    }

    @Override // freemarker.core.ii111i
    public boolean Liil1L1l(Environment environment) {
        return this.f29648LLL.Liil1L1l(environment) || this.f14815iI1iI.Liil1L1l(environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return m.ac;
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new l1LIiIl(this.f29648LLL.I1IILIIL(str, ii111iVar, iL1Iii), this.f14815iI1iI.I1IILIIL(str, ii111iVar, iL1Iii));
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29648LLL;
        }
        if (i == 1) {
            return this.f14815iI1iI;
        }
        throw new IndexOutOfBoundsException();
    }

    public l1LIiIl(ii111i ii111iVar, ii111i ii111iVar2) {
        this.f29648LLL = ii111iVar;
        this.f14815iI1iI = ii111iVar2;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        return C3310ILlLl.IL1Iii(i);
    }
}
