package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.IIi;
import freemarker.template.L111;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;

/* JADX INFO: renamed from: freemarker.core.LL11丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LL111l extends ii111i {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final Integer f14657I1L11L = -1;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29545LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final boolean f14658iI1iI;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws InvalidReferenceException, TemplateModelException, NonNumericalException {
        L111 l111M9833i11LL = this.f29545LLL.m9833i11LL(environment);
        try {
            IIi iIi = (IIi) l111M9833i11LL;
            if (!this.f14658iI1iI) {
                return iIi;
            }
            this.f29545LLL.lL(iIi, environment);
            return new SimpleNumber(IL.f29527Ilil.mo9501iILLL1(f14657I1L11L, iIi.getAsNumber()));
        } catch (ClassCastException unused) {
            throw new NonNumericalException(this.f29545LLL, l111M9833i11LL, environment);
        }
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return this.f29545LLL.ILI1Ll();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14906IL;
        }
        if (i == 1) {
            return C3310ILlLl.f14919llL1ii;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return (this.f14658iI1iI ? "-" : "+") + this.f29545LLL.mo9438L111();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return this.f14658iI1iI ? "-..." : "+...";
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new LL111l(this.f29545LLL.I1IILIIL(str, ii111iVar, iL1Iii), this.f14658iI1iI);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29545LLL;
        }
        if (i == 1) {
            return Integer.valueOf(!this.f14658iI1iI ? 1 : 0);
        }
        throw new IndexOutOfBoundsException();
    }

    public LL111l(ii111i ii111iVar, boolean z) {
        this.f29545LLL = ii111iVar;
        this.f14658iI1iI = z;
    }
}
