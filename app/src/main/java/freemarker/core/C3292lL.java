package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L111;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.lL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3292lL extends iIi1 {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final int f29655iIilII1;

    /* JADX INFO: renamed from: freemarker.core.lL$IL1Iii */
    public class IL1Iii implements freemarker.template.I11li1, InterfaceC3346lIII, l {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final LLi1 f14844L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public freemarker.template.I11li1 f14845LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f14846ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Environment f14847;

        @Override // freemarker.template.l
        public boolean isEmpty() {
            return false;
        }

        public IL1Iii(String str, Environment environment) {
            this.f14846ill = str;
            this.f14847 = environment;
            this.f14844L11 = environment.ililL1L1(C3292lL.this.f29655iIilII1, Date.class, C3292lL.this.f29568LLL, false);
        }

        @Override // freemarker.template.I11li1
        public int I11li1() {
            return C3292lL.this.f29655iIilII1;
        }

        public final freemarker.template.I11li1 I1I() {
            if (this.f14845LlIl == null) {
                this.f14845LlIl = m9780iILLL1(m9781lLi1LL(this.f14844L11));
            }
            return this.f14845LlIl;
        }

        @Override // freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            C3292lL.this.m9551IillIi(list, 0, 1);
            return list.size() == 0 ? I1I() : get((String) list.get(0));
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // freemarker.template.l
        public L111 get(String str) throws TemplateModelException {
            try {
                Environment environment = this.f14847;
                int i = C3292lL.this.f29655iIilII1;
                C3292lL c3292lL = C3292lL.this;
                return m9780iILLL1(m9781lLi1LL(environment.iIli(str, i, Date.class, c3292lL.f29568LLL, c3292lL, true)));
            } catch (TemplateException e) {
                throw iLLlI.m9568IL("Failed to get format", e);
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final freemarker.template.I11li1 m9780iILLL1(Object obj) throws _TemplateModelException {
            if (obj instanceof Date) {
                return new freemarker.template.LlLI1((Date) obj, C3292lL.this.f29655iIilII1);
            }
            freemarker.template.I11li1 i11li1 = (freemarker.template.I11li1) obj;
            if (i11li1.I11li1() == C3292lL.this.f29655iIilII1) {
                return i11li1;
            }
            throw new _TemplateModelException("The result of the parsing was of the wrong date type.");
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final Object m9781lLi1LL(LLi1 lLi1) throws _TemplateModelException {
            try {
                return lLi1.mo9790lLi1LL(this.f14846ill, C3292lL.this.f29655iIilII1);
            } catch (TemplateValueFormatException e) {
                throw new _TemplateModelException(e, "The string doesn't match the expected date/time/date-time format. The string to parse was: ", new IllIli1(this.f14846ill), ". ", "The expected format was: ", new IllIli1(lLi1.IL1Iii()), mo.ono, e.getMessage() != null ? "\nThe nested reason given follows:\n" : "", e.getMessage() != null ? e.getMessage() : "");
            }
        }

        @Override // freemarker.template.I11li1
        /* JADX INFO: renamed from: 丨il */
        public Date mo1758il() {
            return I1I().mo1758il();
        }
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws _MiscTemplateException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (!(l111M9833i11LL instanceof freemarker.template.I11li1)) {
            return new IL1Iii(this.f29568LLL.mo9769iIl1il(environment), environment);
        }
        freemarker.template.I11li1 i11li1 = (freemarker.template.I11li1) l111M9833i11LL;
        int iI11li1 = i11li1.I11li1();
        if (this.f29655iIilII1 == iI11li1) {
            return l111M9833i11LL;
        }
        if (iI11li1 == 0 || iI11li1 == 3) {
            return new freemarker.template.LlLI1(i11li1.mo1758il(), this.f29655iIilII1);
        }
        List list = freemarker.template.I11li1.f15030IiL;
        throw new _MiscTemplateException(this, "Cannot convert ", list.get(iI11li1), " to ", list.get(this.f29655iIilII1));
    }

    public C3292lL(int i) {
        this.f29655iIilII1 = i;
    }
}
