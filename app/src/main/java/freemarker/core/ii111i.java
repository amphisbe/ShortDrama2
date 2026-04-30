package freemarker.core;

import freemarker.template.IIi;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import freemarker.template.lIlii;
import freemarker.template.utility.UndeclaredThrowableException;
import p042L1ll.IL;

/* JADX INFO: renamed from: freemarker.core.丨ii丨111i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ii111i extends ilI1ILI {

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public L111 f14952lliiI1;

    /* JADX INFO: renamed from: freemarker.core.丨ii丨111i$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f29726IL1Iii;
    }

    public abstract L111 I1(Environment environment);

    public abstract boolean ILI1Ll();

    public boolean Liil1L1l(Environment environment) {
        return LL(environment, null);
    }

    public abstract ii111i ill1LI1l(String str, ii111i ii111iVar, IL1Iii iL1Iii);

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public boolean m9829i1I1I1l(freemarker.template.I1I i1i) {
        return LL(null, i1i);
    }

    /* JADX INFO: renamed from: lIIiIlL丨 */
    public void mo9434lIIiIlL() {
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final boolean m9830l(L111 l111, Environment environment) {
        return m98321iIl(l111, environment, null);
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public static boolean m9827iILiiLl(L111 l111) throws TemplateModelException {
        if (l111 instanceof IL) {
            return ((IL) l111).isEmpty();
        }
        if (l111 instanceof InterfaceC3345ill) {
            return ((InterfaceC3345ill) l111).size() == 0;
        }
        if (l111 instanceof LIll) {
            String asString = ((LIll) l111).getAsString();
            return asString == null || asString.length() == 0;
        }
        if (l111 == null) {
            return true;
        }
        if (!(l111 instanceof LL1L11)) {
            return l111 instanceof freemarker.template.iIi1 ? !((freemarker.template.iIi1) l111).iterator().hasNext() : l111 instanceof l ? ((l) l111).isEmpty() : ((l111 instanceof IIi) || (l111 instanceof freemarker.template.I11li1) || (l111 instanceof lIlii)) ? false : true;
        }
        LL1L11 ll1l11 = (LL1L11) l111;
        return ll1l11.mo9468lLi1LL().mo9542Ll1(ll1l11);
    }

    public final Number LII(L111 l111, Environment environment) throws NonNumericalException {
        if (l111 instanceof IIi) {
            return ililL1L1.LlLI1((IIi) l111, this);
        }
        throw new NonNumericalException(this, l111, environment);
    }

    public final void lL(L111 l111, Environment environment) throws InvalidReferenceException {
        if (l111 == null) {
            throw InvalidReferenceException.getInstance(this, environment);
        }
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final boolean m98321iIl(L111 l111, Environment environment, freemarker.template.I1I i1i) throws NonBooleanException {
        if (l111 instanceof lIlii) {
            return ((lIlii) l111).getAsBoolean();
        }
        if (environment == null ? !i1i.lI1I1() : !environment.lI1I1()) {
            throw new NonBooleanException(this, l111, environment);
        }
        return (l111 == null || m9827iILiiLl(l111)) ? false : true;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final L111 m9833i11LL(Environment environment) {
        try {
            L111 l111 = this.f14952lliiI1;
            return l111 != null ? l111 : I1(environment);
        } catch (iLiliI e) {
            throw e;
        } catch (TemplateException e2) {
            throw e2;
        } catch (Exception e3) {
            if (environment != null && ililL1L1.iIi1(e3, environment)) {
                throw new _MiscTemplateException(this, e3, environment, "Expression has thrown an unchecked exception; see the cause exception.");
            }
            if (e3 instanceof RuntimeException) {
                throw ((RuntimeException) e3);
            }
            throw new UndeclaredThrowableException(e3);
        }
    }

    public final ii111i I1IILIIL(String str, ii111i ii111iVar, IL1Iii iL1Iii) {
        ii111i ii111iVarIll1LI1l = ill1LI1l(str, ii111iVar, iL1Iii);
        if (ii111iVarIll1LI1l.f14771L11 == 0) {
            ii111iVarIll1LI1l.llliI(this);
        }
        return ii111iVarIll1LI1l;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: ILL丨Ii */
    public final void mo9606ILLIi(Template template, int i, int i2, int i3, int i4) {
        super.mo9606ILLIi(template, i, i2, i3, i4);
        if (ILI1Ll()) {
            try {
                this.f14952lliiI1 = I1(null);
            } catch (Exception unused) {
            }
        }
    }

    public String LI11(Environment environment) {
        return ililL1L1.m9622iILLL1(m9833i11LL(environment), this, null, environment);
    }

    public final boolean LL(Environment environment, freemarker.template.I1I i1i) {
        return m98321iIl(m9833i11LL(environment), environment, i1i);
    }

    public String LiL1(Environment environment, String str) {
        return ililL1L1.m9622iILLL1(m9833i11LL(environment), this, str, environment);
    }

    /* JADX INFO: renamed from: iIl1il丨 */
    public String mo9769iIl1il(Environment environment) {
        return ililL1L1.m9618IL(m9833i11LL(environment), this, null, environment);
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final L111 m9828iI1LI(Environment environment) throws InvalidReferenceException {
        L111 l111M9833i11LL = m9833i11LL(environment);
        lL(l111M9833i11LL, environment);
        return l111M9833i11LL;
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public Number m98311(Environment environment) {
        return LII(m9833i11LL(environment), environment);
    }
}
