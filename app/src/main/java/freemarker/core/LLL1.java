package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.L111;
import freemarker.template.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LLL1 extends ii111i {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29553LLL;

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return false;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 1;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        L111 l111M9833i11LL;
        ii111i ii111iVar = this.f29553LLL;
        if (ii111iVar instanceof C3312II) {
            boolean zM9367L11Li = environment.m9367L11Li(true);
            try {
                l111M9833i11LL = this.f29553LLL.m9833i11LL(environment);
                environment.m9367L11Li(zM9367L11Li);
            } catch (InvalidReferenceException unused) {
                environment.m9367L11Li(zM9367L11Li);
                l111M9833i11LL = null;
            } catch (Throwable th) {
                environment.m9367L11Li(zM9367L11Li);
                throw th;
            }
        } else {
            l111M9833i11LL = ii111iVar.m9833i11LL(environment);
        }
        return l111M9833i11LL == null ? lIlii.f15112lLi1LL : lIlii.f15111iILLL1;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        return C3310ILlLl.f29695I1I;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29553LLL.mo9438L111() + mo9439L1l();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "??";
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new LLL1(this.f29553LLL.I1IILIIL(str, ii111iVar, iL1Iii));
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        return this.f29553LLL;
    }

    public LLL1(ii111i ii111iVar) {
        this.f29553LLL = ii111iVar;
    }
}
