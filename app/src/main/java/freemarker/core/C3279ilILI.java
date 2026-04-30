package freemarker.core;

import com.tapjoy.TJAdUnitConstants;
import freemarker.template.IIi;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.TemplateException;
import freemarker.template.lIlii;
import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.ilI丨L丨I, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class C3279ilILI extends LLil1iI {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final String[] f29610iIilII1 = {"booleanFormat", "boolean_format", "classicCompatible", "classic_compatible", "dateFormat", "date_format", "datetimeFormat", "datetime_format", "locale", "numberFormat", "number_format", "outputEncoding", "output_encoding", "sqlDateAndTimeTimeZone", "sql_date_and_time_time_zone", "timeFormat", "timeZone", "time_format", "time_zone", "urlEscapingCharset", "url_escaping_charset"};

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final String f14775ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final ii111i f14776li11;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws TemplateException {
        L111 l111M9833i11LL = this.f14776li11.m9833i11LL(environment);
        environment.lIlIl(this.f14775ILLIi, l111M9833i11LL instanceof LIll ? ((LIll) l111M9833i11LL).getAsString() : l111M9833i11LL instanceof lIlii ? ((lIlii) l111M9833i11LL).getAsBoolean() ? "true" : TJAdUnitConstants.String.FALSE : l111M9833i11LL instanceof IIi ? ((IIi) l111M9833i11LL).getAsNumber().toString() : this.f14776li11.LI11(environment));
        return null;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14914iILLL1;
        }
        if (i == 1) {
            return C3310ILlLl.f14920lLi1LL;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#setting";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        sb.append(' ');
        sb.append(IILLi.m9474lLi1LL(this.f14775ILLIi));
        sb.append('=');
        sb.append(this.f14776li11.mo9438L111());
        if (z) {
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14775ILLIi;
        }
        if (i == 1) {
            return this.f14776li11;
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3279ilILI(freemarker.core.ll1111i r7, freemarker.core.C3333lL1 r8, freemarker.core.ii111i r9, freemarker.template.I1I r10) throws freemarker.core.ParseException {
        /*
            r6 = this;
            r6.<init>()
            java.lang.String r0 = r7.f14876lliiI1
            java.lang.String[] r1 = freemarker.core.C3279ilILI.f29610iIilII1
            int r1 = java.util.Arrays.binarySearch(r1, r0)
            if (r1 >= 0) goto L7e
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r1 = 1
            java.util.Set r2 = freemarker.template.IIiI.I1I(r10, r1)
            boolean r2 = r2.contains(r0)
            if (r2 != 0) goto L6e
            r2 = 0
            java.util.Set r10 = freemarker.template.IIiI.I1I(r10, r2)
            boolean r10 = r10.contains(r0)
            if (r10 != 0) goto L6e
            java.lang.String r10 = "Unknown setting name: "
            r9.append(r10)
            java.lang.String r10 = li1.IIi.llI(r0)
            r9.append(r10)
            java.lang.String r10 = "."
            r9.append(r10)
            java.lang.String r10 = " The allowed setting names are: "
            r9.append(r10)
            int r8 = r8.f14979LIl
            r10 = 10
            r0 = 11
            if (r8 == r10) goto L47
            goto L48
        L47:
            r8 = r0
        L48:
            r10 = r2
        L49:
            java.lang.String[] r3 = freemarker.core.C3279ilILI.f29610iIilII1
            int r4 = r3.length
            if (r10 >= r4) goto L73
            r4 = r3[r10]
            int r4 = freemarker.core.IILLi.ILil(r4)
            r5 = 12
            if (r8 != r5) goto L5b
            if (r4 == r0) goto L6b
            goto L5d
        L5b:
            if (r4 == r5) goto L6b
        L5d:
            if (r1 == 0) goto L61
            r1 = r2
            goto L66
        L61:
            java.lang.String r4 = ", "
            r9.append(r4)
        L66:
            r3 = r3[r10]
            r9.append(r3)
        L6b:
            int r10 = r10 + 1
            goto L49
        L6e:
            java.lang.String r8 = "The setting name is recognized, but changing this setting from inside a template isn't supported."
            r9.append(r8)
        L73:
            freemarker.core.ParseException r8 = new freemarker.core.ParseException
            java.lang.String r9 = r9.toString()
            r10 = 0
            r8.<init>(r9, r10, r7)
            throw r8
        L7e:
            r6.f14775ILLIi = r0
            r6.f14776li11 = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3279ilILI.<init>(freemarker.core.ll1丨111i, freemarker.core.丨l丨L1, freemarker.core.丨ii丨111i, freemarker.template.I1I):void");
    }
}
