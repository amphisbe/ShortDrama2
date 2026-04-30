package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.core.ii111i;
import freemarker.template.L111;
import freemarker.template.l;

/* JADX INFO: renamed from: freemarker.core.II丨丨1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class II1LL extends ii111i {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29509LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final String f14600iI1iI;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws NonHashException {
        L111 l111M9833i11LL = this.f29509LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof l) {
            return ((l) l111M9833i11LL).get(this.f14600iI1iI);
        }
        if (l111M9833i11LL == null && environment.lI1I1()) {
            return null;
        }
        throw new NonHashException(this.f29509LLL, l111M9833i11LL, environment);
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return this.f29509LLL.ILI1Ll();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29509LLL.mo9438L111() + mo9439L1l() + IILLi.m9473IL(this.f14600iI1iI);
    }

    public String LIlLi() {
        return this.f14600iI1iI;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return mo.ono;
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new II1LL(this.f29509LLL.I1IILIIL(str, ii111iVar, iL1Iii), this.f14600iI1iI);
    }

    public boolean lI1I1() {
        ii111i ii111iVar = this.f29509LLL;
        if (ii111iVar instanceof Ii1I1LlI) {
            return true;
        }
        return (ii111iVar instanceof II1LL) && ((II1LL) ii111iVar).lI1I1();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        return i == 0 ? this.f29509LLL : this.f14600iI1iI;
    }

    public II1LL(ii111i ii111iVar, String str) {
        this.f29509LLL = ii111iVar;
        this.f14600iI1iI = str;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        return C3310ILlLl.IL1Iii(i);
    }
}
