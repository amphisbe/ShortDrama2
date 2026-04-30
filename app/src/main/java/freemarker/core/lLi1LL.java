package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.L111;
import freemarker.template.SimpleNumber;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: freemarker.core.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class lLi1LL extends ii111i {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final char[] f14891ILLIi = {'-', '*', IOUtils.DIR_SEPARATOR_UNIX, '%'};

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final int f14892I1L11L;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29683LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ii111i f14893iI1iI;

    public static L111 LIlLi(Environment environment, ilI1ILI ili1ili, Number number, int i, Number number2) throws _MiscTemplateException {
        IL ilM9623lIiI = ililL1L1.m9623lIiI(environment, ili1ili);
        try {
            if (i == 0) {
                return new SimpleNumber(ilM9623lIiI.mo9500IiL(number, number2));
            }
            if (i == 1) {
                return new SimpleNumber(ilM9623lIiI.mo9501iILLL1(number, number2));
            }
            if (i == 2) {
                return new SimpleNumber(ilM9623lIiI.Ilil(number, number2));
            }
            if (i == 3) {
                return new SimpleNumber(ilM9623lIiI.mo9502lLi1LL(number, number2));
            }
            if (ili1ili instanceof ii111i) {
                throw new _MiscTemplateException((ii111i) ili1ili, "Unknown operation: ", Integer.valueOf(i));
            }
            throw new _MiscTemplateException("Unknown operation: ", Integer.valueOf(i));
        } catch (ArithmeticException e) {
            throw new _MiscTemplateException(e, environment, "Arithmetic operation failed", e.getMessage() != null ? new String[]{": ", e.getMessage()} : " (see cause exception)");
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 3;
    }

    public static char lI1I1(int i) {
        return f14891ILLIi[i];
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        return LIlLi(environment, this, this.f29683LLL.m98311(environment), this.f14892I1L11L, this.f14893iI1iI.m98311(environment));
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        if (this.f14952lliiI1 == null) {
            return this.f29683LLL.ILI1Ll() && this.f14893iI1iI.ILI1Ll();
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f29695I1I;
        }
        if (i == 1) {
            return C3310ILlLl.f14906IL;
        }
        if (i == 2) {
            return C3310ILlLl.f14919llL1ii;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29683LLL.mo9438L111() + ' ' + lI1I1(this.f14892I1L11L) + ' ' + this.f14893iI1iI.mo9438L111();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return String.valueOf(lI1I1(this.f14892I1L11L));
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new lLi1LL(this.f29683LLL.I1IILIIL(str, ii111iVar, iL1Iii), this.f14893iI1iI.I1IILIIL(str, ii111iVar, iL1Iii), this.f14892I1L11L);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29683LLL;
        }
        if (i == 1) {
            return this.f14893iI1iI;
        }
        if (i == 2) {
            return Integer.valueOf(this.f14892I1L11L);
        }
        throw new IndexOutOfBoundsException();
    }

    public lLi1LL(ii111i ii111iVar, ii111i ii111iVar2, int i) {
        this.f29683LLL = ii111iVar;
        this.f14893iI1iI = ii111iVar2;
        this.f14892I1L11L = i;
    }
}
