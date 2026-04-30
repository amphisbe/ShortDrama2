package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.IIiI;
import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class iIiII extends ii111i {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final int f14706I1L11L;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29569LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ii111i f14707iI1iI;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        int iIntValue = this.f29569LLL.m98311(environment).intValue();
        if (this.f14706I1L11L == 2) {
            return IIiI.m9933il(this) >= IIiI.f15064IL ? new C3266iIlI(iIntValue) : new I1l(iIntValue);
        }
        int iIntValue2 = this.f14707iI1iI.m98311(environment).intValue();
        int i = this.f14706I1L11L;
        if (i == 3) {
            iIntValue2 += iIntValue;
        }
        return new LlLI1(iIntValue, iIntValue2, i == 0, i == 3);
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        ii111i ii111iVar = this.f14707iI1iI;
        return this.f14952lliiI1 != null || (this.f29569LLL.ILI1Ll() && (ii111iVar == null || ii111iVar.ILI1Ll()));
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        ii111i ii111iVar = this.f14707iI1iI;
        return this.f29569LLL.mo9438L111() + mo9439L1l() + (ii111iVar != null ? ii111iVar.mo9438L111() : "");
    }

    @Override // freemarker.core.ii111i
    public boolean Liil1L1l(Environment environment) throws NonBooleanException {
        throw new NonBooleanException(this, new LlLI1(0, 0, false, false), environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        int i = this.f14706I1L11L;
        if (i == 0) {
            return "..";
        }
        if (i == 1) {
            return "..<";
        }
        if (i == 2) {
            return "..";
        }
        if (i == 3) {
            return "..*";
        }
        throw new BugException(this.f14706I1L11L);
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new iIiII(this.f29569LLL.I1IILIIL(str, ii111iVar, iL1Iii), this.f14707iI1iI.I1IILIIL(str, ii111iVar, iL1Iii), this.f14706I1L11L);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29569LLL;
        }
        if (i == 1) {
            return this.f14707iI1iI;
        }
        throw new IndexOutOfBoundsException();
    }

    public iIiII(ii111i ii111iVar, ii111i ii111iVar2, int i) {
        this.f29569LLL = ii111iVar;
        this.f14707iI1iI = ii111iVar2;
        this.f14706I1L11L = i;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        return C3310ILlLl.IL1Iii(i);
    }
}
