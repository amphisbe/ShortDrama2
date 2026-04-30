package freemarker.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.smartdigimkt.o1.b;
import com.thinkup.core.common.n.mo;
import freemarker.template.C1;
import freemarker.template.L111;
import freemarker.template.LlLLL;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.ArrayList;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.丨LI丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC3317LI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Object[] f29717IL1Iii = {"Use ?date, ?time, or ?datetime to tell FreeMarker the exact type.", "If you need a particular format only once, use ?string(pattern), like ?string('dd.MM.yyyy HH:mm:ss'), to specify which fields to display. "};

    public static String I1I(String str, String str2, int i, int i2) {
        return m9815IL(str, str2, null, false, i, i2);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static String m9826l(String str, int i) {
        boolean z;
        if (i < 5) {
            i = 5;
        }
        int iIndexOf = str.indexOf(10);
        boolean z2 = true;
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
            z = true;
        } else {
            z = false;
        }
        int iIndexOf2 = str.indexOf(13);
        if (iIndexOf2 != -1) {
            str = str.substring(0, iIndexOf2);
            z = true;
        }
        if (str.length() > i) {
            str = str.substring(0, i - 3);
        } else {
            z2 = z;
        }
        if (!z2) {
            return str;
        }
        if (!str.endsWith(mo.ono)) {
            return str + "...";
        }
        if (!str.endsWith("..")) {
            return str + "..";
        }
        if (str.endsWith("...")) {
            return str;
        }
        return str + mo.ono;
    }

    public static TemplateModelException I11L(String str, int i, String str2, L111 l111) {
        return new _TemplateModelException(str, "(...) expects ", new iL1II(str2), " as argument #", Integer.valueOf(i + 1), ", but received ", new iL1II(new C3275iilIl(l111)), mo.ono);
    }

    public static TemplateModelException I11li1(String str, int i, L111 l111) {
        return I11L(str, i, "string", l111);
    }

    public static StringBuilder IL1Iii(StringBuilder sb, ii111i ii111iVar) {
        boolean z = ((ii111iVar instanceof l11IL) || (ii111iVar instanceof LLLlI11) || (ii111iVar instanceof C3255Lil) || (ii111iVar instanceof iiIiiL) || (ii111iVar instanceof C3294liIi) || (ii111iVar instanceof Ii1I1LlI) || (ii111iVar instanceof II1LL) || (ii111iVar instanceof C3262iIi) || (ii111iVar instanceof C3332lILiL) || (ii111iVar instanceof iIi1) || (ii111iVar instanceof LLL1) || (ii111iVar instanceof C3312II)) ? false : true;
        if (z) {
            sb.append('(');
        }
        sb.append(ii111iVar.mo9438L111());
        if (z) {
            sb.append(')');
        }
        return sb;
    }

    public static TemplateModelException ILL(String str, int i, int i2, int i3) {
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(str);
        arrayList.add("(");
        if (i3 != 0) {
            arrayList.add("...");
        }
        arrayList.add(") expects ");
        if (i2 == i3) {
            if (i3 == 0) {
                arrayList.add("no");
            } else {
                arrayList.add(Integer.valueOf(i3));
            }
        } else if (i3 - i2 == 1) {
            arrayList.add(Integer.valueOf(i2));
            arrayList.add(" or ");
            arrayList.add(Integer.valueOf(i3));
        } else {
            arrayList.add(Integer.valueOf(i2));
            if (i3 != Integer.MAX_VALUE) {
                arrayList.add(" to ");
                arrayList.add(Integer.valueOf(i3));
            } else {
                arrayList.add(" or more (unlimited)");
            }
        }
        arrayList.add(" argument");
        if (i3 > 1) {
            arrayList.add(CmcdData.STREAMING_FORMAT_SS);
        }
        arrayList.add(" but has received ");
        if (i == 0) {
            arrayList.add("none");
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        arrayList.add(mo.ono);
        return new _TemplateModelException(arrayList.toArray());
    }

    public static String ILil(String str, Template template, int i, int i2) {
        return I1I(str, template != null ? template.m9954IiL() : null, i, i2);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static _TemplateModelException m9814ILl(ii111i ii111iVar, UnknownDateTypeFormattingUnsupportedException unknownDateTypeFormattingUnsupportedException) {
        return new _TemplateModelException(unknownDateTypeFormattingUnsupportedException, (Environment) null, new C3305ll("Can't convert the date-like value to string because it isn't known if it's a date (no time part), time or date-time value.").ILil(ii111iVar).m9801il(f29717IL1Iii));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m9815IL(String str, String str2, String str3, boolean z, int i, int i2) {
        String str4;
        String string;
        if (i < 0) {
            str4 = "?eval-ed string";
            str3 = null;
        } else if (str2 != null) {
            str4 = "template " + IIi.m13037L1l(str2);
        } else {
            str4 = "nameless template";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("in ");
        sb.append(str4);
        if (str3 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" in ");
            sb2.append(z ? "function " : "macro ");
            sb2.append(IIi.llI(str3));
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(m9816IiL(i, i2));
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m9816IiL(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append("line ");
        if (i < 0) {
            i -= -1000000001;
        }
        sb.append(i);
        sb.append(", column ");
        sb.append(i2);
        return sb.toString();
    }

    public static TemplateException Lil(String str, Environment environment) {
        return new _MiscTemplateException(environment, "Instantiating ", str, " is not allowed in the template for security reasons.");
    }

    public static TemplateModelException LlLI1(L111 l111, LlLLL llLLL) {
        return new _TemplateModelException(new C3305ll("When listing key-value pairs of traditional hash implementations, all keys must be strings, but one of them was ", new iL1II(new C3275iilIl(l111)), mo.ono).m9798L11I("The listed value's TemplateModel class was ", new iI1ILI(llLLL.getClass()), ", which doesn't implement ", new iI1ILI(C1.class), ", which leads to this restriction."));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static TemplateException m9817Ll1(LLi1 lLi1, ii111i ii111iVar, TemplateValueFormatException templateValueFormatException, boolean z) {
        C3305ll c3305llILil = new C3305ll("Failed to format date/time/datetime with format ", new IllIli1(lLi1.IL1Iii()), ": ", templateValueFormatException.getMessage()).ILil(ii111iVar);
        return z ? new _TemplateModelException(templateValueFormatException, (Environment) null, c3305llILil) : new _MiscTemplateException(templateValueFormatException, (Environment) null, c3305llILil);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m9818L11I(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        char lowerCase = Character.toLowerCase(str.charAt(0));
        if (lowerCase == 'a' || lowerCase == 'e' || lowerCase == 'i') {
            return "an";
        }
        if (lowerCase == 'h') {
            String lowerCase2 = str.toLowerCase();
            return (lowerCase2.startsWith("has") || lowerCase2.startsWith("hi")) ? "a" : lowerCase2.startsWith(DownloadCommon.DOWNLOAD_REPORT_HOST) ? "an" : "a(n)";
        }
        if (lowerCase == 'u' || lowerCase == 'o') {
            return "a(n)";
        }
        char cCharAt = str.length() > 1 ? str.charAt(1) : (char) 0;
        return (lowerCase != 'x' || cCharAt == 'a' || cCharAt == 'e' || cCharAt == 'i' || cCharAt == 'a' || cCharAt == 'o' || cCharAt == 'u') ? "a" : "an";
    }

    public static TemplateModelException iIi1(String str, int i, L111 l111) {
        return I11L(str, i, "extended hash", l111);
    }

    public static TemplateModelException iIlLiL(String str, int i, L111 l111) {
        return I11L(str, i, "number", l111);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m9819iILLL1(String str, int i, int i2) {
        return I1I("in", str, i, i2);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static TemplateException m9820lIiI(I1ILII1 i1ilii1, ii111i ii111iVar, TemplateValueFormatException templateValueFormatException, boolean z) {
        C3305ll c3305llILil = new C3305ll("Failed to format number with format ", new IllIli1(i1ilii1.IL1Iii()), ": ", templateValueFormatException.getMessage()).ILil(ii111iVar);
        return z ? new _TemplateModelException(templateValueFormatException, (Environment) null, c3305llILil) : new _MiscTemplateException(templateValueFormatException, (Environment) null, c3305llILil);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static TemplateModelException m9821lIlii(String str, int i, Object... objArr) {
        return new _TemplateModelException(str, "(...) argument #", Integer.valueOf(i + 1), " had invalid value: ", objArr);
    }

    public static TemplateModelException llliI(String str, Object... objArr) {
        return new _TemplateModelException(str, "(...) arguments have invalid value: ", objArr);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static TemplateException m9822llL1ii(ii111i ii111iVar) {
        return new _MiscTemplateException(ii111iVar, "The result is a listable value with lazy transformation(s) applied on it, but it's not an FTL sequence (it's not a List-like value, but an Iterator-like value). The place doesn't support such values due to technical limitations. So either pass it to a construct that supports such values (like ", "<#list transformedListable as x>", "), or, if you know that you don't have too many elements, use transformedListable?sequence to allow it to be treated as an FTL sequence.");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m9823lLi1LL(Template template, int i, int i2) {
        return ILil(b.Z2, template, i, i2);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static TemplateModelException m9825lL(String str, int i, L111 l111) {
        return I11L(str, i, "string or markup output", l111);
    }

    public static String Ilil(LLIl11l lLIl11l, int i, int i2) {
        String strM9954IiL;
        Template templateM9610iI1iI = lLIl11l.m9610iI1iI();
        if (templateM9610iI1iI != null) {
            strM9954IiL = templateM9610iI1iI.m9954IiL();
        } else {
            strM9954IiL = null;
        }
        return m9815IL(b.Z2, strM9954IiL, lLIl11l.L1ii1(), lLIl11l.m9518llI11I(), i, i2);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static TemplateModelException m9824il(String str, int i, int i2) {
        return ILL(str, i, i2, i2);
    }
}
