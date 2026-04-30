package freemarker.core;

import com.google.android.gms.cast.MediaTrack;
import com.smartdigimkt.k6.b;
import com.thinkup.core.common.n.mo;
import freemarker.core.LLIl11l;
import freemarker.core.ii111i;
import freemarker.template.IIiI;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.l;
import java.util.Date;

/* JADX INFO: renamed from: freemarker.core.Ii丨丨Li, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IiLi extends ii111i {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final String[] f14617I1L11L = {"autoEsc", "auto_esc", "callerTemplateName", "caller_template_name", "currentNode", "currentTemplateName", "current_node", "current_template_name", "dataModel", "data_model", "error", "getOptionalTemplate", "get_optional_template", "globals", "incompatibleImprovements", "incompatible_improvements", b.c.j, "locale", "localeObject", "locale_object", "locals", MediaTrack.ROLE_MAIN, "mainTemplateName", "main_template_name", "namespace", "node", "now", "outputEncoding", "outputFormat", "output_encoding", "output_format", "pass", "templateName", "template_name", "urlEscapingCharset", "url_escaping_charset", "vars", "version"};

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final String f29514LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final L111 f14618iI1iI;

    /* JADX INFO: renamed from: freemarker.core.Ii丨丨Li$IL1Iii */
    public static class IL1Iii implements l {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Environment f14619ill;

        @Override // freemarker.template.l
        public boolean isEmpty() {
            return false;
        }

        @Override // freemarker.template.l
        public L111 get(String str) {
            return this.f14619ill.m9386li(str);
        }

        public IL1Iii(Environment environment) {
            this.f14619ill = environment;
        }
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return false;
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return this;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 0;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws TemplateException {
        L111 l111 = this.f14618iI1iI;
        if (l111 != null) {
            return l111;
        }
        String str = this.f29514LLL;
        if (str == "namespace") {
            return environment.m9360IiL();
        }
        if (str == MediaTrack.ROLE_MAIN) {
            return environment.ii1();
        }
        if (str == "globals") {
            return environment.I1LilL();
        }
        if (str == "locals") {
            LLIl11l.IL1Iii iL1IiiIli = environment.Ili();
            if (iL1IiiIli == null) {
                return null;
            }
            return iL1IiiIli.I1I();
        }
        if (str == "data_model" || str == "dataModel") {
            return environment.m9409I();
        }
        if (str == "vars") {
            return new IL1Iii(environment);
        }
        if (str == "locale") {
            return new SimpleScalar(environment.iI().toString());
        }
        if (str == "locale_object" || str == "localeObject") {
            return environment.lL().ILil(environment.iI());
        }
        if (str == b.c.j) {
            return new SimpleScalar(environment.iI().getLanguage());
        }
        if (str == "current_node" || str == "node" || str == "currentNode") {
            return environment.m9410LllL();
        }
        if (str == "template_name" || str == "templateName") {
            return environment.m9362IlILil().mo9490IL().intValue() >= IIiI.f15070lLi1LL ? new SimpleScalar(environment.ii().l1L()) : new SimpleScalar(environment.LiiLI().l1L());
        }
        if (str == "main_template_name" || str == "mainTemplateName") {
            return SimpleScalar.newInstanceOrNull(environment.m9407I11().l1L());
        }
        if (str == "current_template_name" || str == "currentTemplateName") {
            return SimpleScalar.newInstanceOrNull(environment.l1ILIl().l1L());
        }
        if (str == "pass") {
            return LLIl11l.f14659LIl;
        }
        if (str == "output_encoding" || str == "outputEncoding") {
            return SimpleScalar.newInstanceOrNull(environment.I1IILIIL());
        }
        if (str == "url_escaping_charset" || str == "urlEscapingCharset") {
            return SimpleScalar.newInstanceOrNull(environment.m93251());
        }
        if (str == "error") {
            return new SimpleScalar(environment.LIIIiI());
        }
        if (str == "now") {
            return new freemarker.template.LlLI1(new Date(), 3);
        }
        if (str == "version") {
            return new SimpleScalar(freemarker.template.I1I.m9901LI1l());
        }
        if (str == "incompatible_improvements" || str == "incompatibleImprovements") {
            return new SimpleScalar(environment.m9362IlILil().mo9490IL().toString());
        }
        if (str == "get_optional_template") {
            return ll1l.f14865;
        }
        if (str == "getOptionalTemplate") {
            return ll1l.f14864L11;
        }
        if (str != "caller_template_name" && str != "callerTemplateName") {
            throw new _MiscTemplateException(this, "Invalid special variable: ", this.f29514LLL);
        }
        LLIl11l.IL1Iii iL1IiiIli2 = environment.Ili();
        if (iL1IiiIli2 != null) {
            ilI1ILI ili1ili = iL1IiiIli2.f29551ILil;
            String strL1L = ili1ili != null ? ili1ili.m9610iI1iI().l1L() : null;
            return strL1L != null ? new SimpleScalar(strL1L) : LIll.f15081il;
        }
        throw new TemplateException("Can't get ." + this.f29514LLL + " here, as there's no macro or function (that's implemented in the template) call in context.", environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return mo.ono + this.f29514LLL;
    }

    @Override // freemarker.core.ilI1ILI
    public String toString() {
        return mo.ono + this.f29514LLL;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        throw new IndexOutOfBoundsException();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public IiLi(freemarker.core.ll1111i r9, freemarker.core.C3333lL1 r10, freemarker.template.L111 r11) throws freemarker.core.ParseException {
        /*
            r8 = this;
            r8.<init>()
            java.lang.String r0 = r9.f14876lliiI1
            r8.f14618iI1iI = r11
            java.lang.String[] r11 = freemarker.core.IiLi.f14617I1L11L
            int r11 = java.util.Arrays.binarySearch(r11, r0)
            if (r11 >= 0) goto La7
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r1 = "Unknown special variable name: "
            r11.append(r1)
            java.lang.String r1 = li1.IIi.llI(r0)
            r11.append(r1)
            java.lang.String r1 = "."
            r11.append(r1)
            int r10 = r10.f14979LIl
            r2 = 10
            r3 = 11
            if (r10 == r2) goto L2e
            goto L2f
        L2e:
            r10 = r3
        L2f:
            java.lang.String r2 = "auto_escape"
            boolean r2 = r0.equals(r2)
            r4 = 0
            if (r2 != 0) goto L5f
            java.lang.String r2 = "auto_escaping"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L5f
            java.lang.String r2 = "autoesc"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L49
            goto L5f
        L49:
            java.lang.String r2 = "autoEscape"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L5c
            java.lang.String r2 = "autoEscaping"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L5a
            goto L5c
        L5a:
            r0 = r4
            goto L61
        L5c:
            java.lang.String r0 = "autoEsc"
            goto L61
        L5f:
            java.lang.String r0 = "auto_esc"
        L61:
            if (r0 == 0) goto L72
            java.lang.String r2 = " You may meant: "
            r11.append(r2)
            java.lang.String r0 = li1.IIi.llI(r0)
            r11.append(r0)
            r11.append(r1)
        L72:
            java.lang.String r0 = "\nThe allowed special variable names are: "
            r11.append(r0)
            r0 = 0
            r1 = 1
            r2 = r0
        L7a:
            java.lang.String[] r5 = freemarker.core.IiLi.f14617I1L11L
            int r6 = r5.length
            if (r2 >= r6) goto L9d
            r5 = r5[r2]
            int r6 = freemarker.core.IILLi.ILil(r5)
            r7 = 12
            if (r10 != r7) goto L8c
            if (r6 == r3) goto L9a
            goto L8e
        L8c:
            if (r6 == r7) goto L9a
        L8e:
            if (r1 == 0) goto L92
            r1 = r0
            goto L97
        L92:
            java.lang.String r6 = ", "
            r11.append(r6)
        L97:
            r11.append(r5)
        L9a:
            int r2 = r2 + 1
            goto L7a
        L9d:
            freemarker.core.ParseException r10 = new freemarker.core.ParseException
            java.lang.String r11 = r11.toString()
            r10.<init>(r11, r4, r9)
            throw r10
        La7:
            java.lang.String r9 = r0.intern()
            r8.f29514LLL = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.IiLi.<init>(freemarker.core.ll1丨111i, freemarker.core.丨l丨L1, freemarker.template.L11丨丨丨1):void");
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return mo9438L111();
    }
}
