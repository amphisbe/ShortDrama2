package freemarker.core;

import freemarker.template.IIi;
import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import freemarker.template.lIlii;
import java.util.List;
import p042L1ll.IL;

/* JADX INFO: renamed from: freemarker.core.iil1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class iil1 extends iIi1 {

    /* JADX INFO: renamed from: freemarker.core.iil1丨$I1I */
    public class I1I implements LIll, l, InterfaceC3346lIII {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public String f14750IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Environment f14751L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final I1ILII1 f14752LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final IIi f14753ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Number f14755;

        @Override // freemarker.template.l
        public boolean isEmpty() {
            return false;
        }

        public I1I(IIi iIi, Environment environment) throws TemplateModelException {
            this.f14751L11 = environment;
            this.f14753ill = iIi;
            this.f14755 = ililL1L1.LlLI1(iIi, iil1.this.f29568LLL);
            try {
                this.f14752LlIl = environment.ll1l(iil1.this, true);
            } catch (TemplateException e) {
                throw iLLlI.m9568IL("Failed to get default number format", e);
            }
        }

        @Override // freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            iil1.this.li(list, 1);
            return get((String) list.get(0));
        }

        @Override // freemarker.template.l
        public L111 get(String str) throws TemplateModelException {
            try {
                I1ILII1 i1ilii1M9396LillIL = this.f14751L11.m9396LillIL(str, iil1.this, true);
                try {
                    return new SimpleScalar(i1ilii1M9396LillIL instanceof ILL ? this.f14751L11.LI1(this.f14755, (ILL) i1ilii1M9396LillIL, iil1.this.f29568LLL) : this.f14751L11.m9374iIL(this.f14753ill, i1ilii1M9396LillIL, iil1.this.f29568LLL, true));
                } catch (TemplateException e) {
                    throw iLLlI.m9568IL("Failed to format number", e);
                }
            } catch (TemplateException e2) {
                throw iLLlI.m9568IL("Failed to get number format", e2);
            }
        }

        @Override // freemarker.template.LIll
        public String getAsString() throws TemplateModelException {
            if (this.f14750IIiI == null) {
                try {
                    I1ILII1 i1ilii1 = this.f14752LlIl;
                    if (i1ilii1 instanceof ILL) {
                        this.f14750IIiI = this.f14751L11.LI1(this.f14755, (ILL) i1ilii1, iil1.this.f29568LLL);
                    } else {
                        this.f14750IIiI = this.f14751L11.m9374iIL(this.f14753ill, i1ilii1, iil1.this.f29568LLL, true);
                    }
                } catch (TemplateException e) {
                    throw iLLlI.m9568IL("Failed to format number", e);
                }
            }
            return this.f14750IIiI;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iil1丨$IL1Iii */
    public class IL1Iii implements LIll, InterfaceC3346lIII {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final lIlii f14757ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Environment f14758;

        public IL1Iii(lIlii lilii, Environment environment) {
            this.f14757ill = lilii;
            this.f14758 = environment;
        }

        @Override // freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            iil1.this.li(list, 2);
            return new SimpleScalar((String) list.get(!this.f14757ill.getAsBoolean() ? 1 : 0));
        }

        @Override // freemarker.template.LIll
        public String getAsString() throws TemplateModelException {
            lIlii lilii = this.f14757ill;
            if (lilii instanceof LIll) {
                return ((LIll) lilii).getAsString();
            }
            try {
                return this.f14758.I11L(lilii.getAsBoolean(), true);
            } catch (TemplateException e) {
                throw new TemplateModelException((Exception) e);
            }
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iil1丨$ILil */
    public class ILil implements LIll, l, InterfaceC3346lIII {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final LLi1 f14760L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public String f14761LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final freemarker.template.I11li1 f14762ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Environment f14763;

        @Override // freemarker.template.l
        public boolean isEmpty() {
            return false;
        }

        public ILil(freemarker.template.I11li1 i11li1, Environment environment) {
            this.f14762ill = i11li1;
            this.f14763 = environment;
            int iI11li1 = i11li1.I11li1();
            this.f14760L11 = iI11li1 == 0 ? null : environment.ililL1L1(iI11li1, ililL1L1.Lil(i11li1, iil1.this.f29568LLL).getClass(), iil1.this.f29568LLL, true);
        }

        public final L111 I1I(String str) throws TemplateModelException {
            try {
                Environment environment = this.f14763;
                freemarker.template.I11li1 i11li1 = this.f14762ill;
                iil1 iil1Var = iil1.this;
                return new SimpleScalar(environment.illl(i11li1, str, iil1Var.f29568LLL, iil1Var, true));
            } catch (TemplateException e) {
                throw iLLlI.m9568IL("Failed to format value", e);
            }
        }

        @Override // freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            iil1.this.li(list, 1);
            return I1I((String) list.get(0));
        }

        @Override // freemarker.template.LIll
        public String getAsString() throws TemplateModelException {
            if (this.f14761LlIl == null) {
                LLi1 lLi1 = this.f14760L11;
                if (lLi1 == null) {
                    if (this.f14762ill.I11li1() == 0) {
                        throw AbstractC3317LI.m9814ILl(iil1.this.f29568LLL, null);
                    }
                    throw new BugException();
                }
                try {
                    this.f14761LlIl = ililL1L1.ILil(lLi1.I1I(this.f14762ill));
                } catch (TemplateValueFormatException e) {
                    try {
                        throw AbstractC3317LI.m9817Ll1(this.f14760L11, iil1.this.f29568LLL, e, true);
                    } catch (TemplateException e2) {
                        throw iLLlI.m9568IL("Failed to format date/time/datetime", e2);
                    }
                }
            }
            return this.f14761LlIl;
        }

        @Override // freemarker.template.l
        public L111 get(String str) {
            return I1I(str);
        }
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws UnexpectedTypeException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof IIi) {
            return new I1I((IIi) l111M9833i11LL, environment);
        }
        if (l111M9833i11LL instanceof freemarker.template.I11li1) {
            return new ILil((freemarker.template.I11li1) l111M9833i11LL, environment);
        }
        if (l111M9833i11LL instanceof SimpleScalar) {
            return l111M9833i11LL;
        }
        if (l111M9833i11LL instanceof lIlii) {
            return new IL1Iii((lIlii) l111M9833i11LL, environment);
        }
        if (l111M9833i11LL instanceof LIll) {
            return new SimpleScalar(((LIll) l111M9833i11LL).getAsString());
        }
        if (environment.lI1I1() && (l111M9833i11LL instanceof IL)) {
            return new SimpleScalar(p042L1ll.iI.ILil((IL) l111M9833i11LL));
        }
        throw new UnexpectedTypeException(this.f29568LLL, l111M9833i11LL, "number, date, boolean or string", new Class[]{IIi.class, freemarker.template.I11li1.class, lIlii.class, LIll.class}, environment);
    }
}
