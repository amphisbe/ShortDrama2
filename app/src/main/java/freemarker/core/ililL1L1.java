package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.template.IIi;
import freemarker.template.IIiI;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.lIlii;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.List;
import p042L1ll.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ililL1L1 {
    public static Object Ilil(L111 l111, ii111i ii111iVar, String str, Environment environment) {
        return m9626lLi1LL(l111, ii111iVar, false, str, environment);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m9627il(L111 l111, ii111i ii111iVar, int i, String str, L111 l1112, ii111i ii111iVar2, ii111i ii111iVar3, boolean z, boolean z2, boolean z3, boolean z4, Environment environment) throws _MiscTemplateException, TemplateModelException, InvalidReferenceException {
        L111 l1113;
        L111 l1114;
        char c;
        char c2;
        Object obj;
        int iCompare;
        String str2;
        ii111i ii111iVar4 = ii111iVar;
        if (l111 != null) {
            l1113 = l111;
        } else {
            if (environment == null || !environment.lI1I1()) {
                if (z3) {
                    return false;
                }
                if (ii111iVar4 != null) {
                    throw InvalidReferenceException.getInstance(ii111iVar4, environment);
                }
                throw new _MiscTemplateException(ii111iVar3, environment, "The left operand of the comparison was undefined or null.");
            }
            l1113 = LIll.f15081il;
        }
        if (l1112 != null) {
            l1114 = l1112;
        } else {
            if (environment == null || !environment.lI1I1()) {
                if (z4) {
                    return false;
                }
                if (ii111iVar2 != null) {
                    throw InvalidReferenceException.getInstance(ii111iVar2, environment);
                }
                throw new _MiscTemplateException(ii111iVar3, environment, "The right operand of the comparison was undefined or null.");
            }
            l1114 = LIll.f15081il;
        }
        if ((l1113 instanceof IIi) && (l1114 instanceof IIi)) {
            try {
                iCompare = (environment != null ? environment.Lil() : ii111iVar4 != null ? ii111iVar4.m9610iI1iI().Lil() : IL.f14639IL).mo9499IL(LlLI1((IIi) l1113, ii111iVar4), LlLI1((IIi) l1114, ii111iVar2));
            } catch (RuntimeException e) {
                throw new _MiscTemplateException(ii111iVar3, e, environment, "Unexpected error while comparing two numbers: ", e);
            }
        } else if ((l1113 instanceof freemarker.template.I11li1) && (l1114 instanceof freemarker.template.I11li1)) {
            freemarker.template.I11li1 i11li1 = (freemarker.template.I11li1) l1113;
            freemarker.template.I11li1 i11li12 = (freemarker.template.I11li1) l1114;
            int iI11li1 = i11li1.I11li1();
            int iI11li12 = i11li12.I11li1();
            if (iI11li1 == 0 || iI11li12 == 0) {
                if (iI11li1 == 0) {
                    str2 = "left";
                } else {
                    str2 = "right";
                    ii111iVar4 = ii111iVar2;
                }
                if (ii111iVar4 == null) {
                    ii111iVar4 = ii111iVar3;
                }
                throw new _MiscTemplateException(ii111iVar4, environment, "The ", str2, " ", "value of the comparison is a date-like value where it's not known if it's a date (no time part), time, or date-time, and thus can't be used in a comparison.");
            }
            if (iI11li1 != iI11li12) {
                List list = freemarker.template.I11li1.f15030IiL;
                throw new _MiscTemplateException(ii111iVar3, environment, "Can't compare dates of different types. Left date type is ", list.get(iI11li1), ", right date type is ", list.get(iI11li12), mo.ono);
            }
            iCompare = Lil(i11li1, ii111iVar4).compareTo(Lil(i11li12, ii111iVar2));
        } else if ((l1113 instanceof LIll) && (l1114 instanceof LIll)) {
            if (i != 1 && i != 2) {
                throw new _MiscTemplateException(ii111iVar3, environment, "Can't use operator \"", I1I(i, str), "\" on string values.");
            }
            iCompare = environment.m9408IiL().compare(m9625llL1ii((LIll) l1113, ii111iVar4, environment), m9625llL1ii((LIll) l1114, ii111iVar2, environment));
        } else if ((l1113 instanceof lIlii) && (l1114 instanceof lIlii)) {
            if (i != 1 && i != 2) {
                throw new _MiscTemplateException(ii111iVar3, environment, "Can't use operator \"", I1I(i, str), "\" on boolean values.");
            }
            iCompare = (((lIlii) l1113).getAsBoolean() ? 1 : 0) - (((lIlii) l1114).getAsBoolean() ? 1 : 0);
        } else {
            if (!environment.lI1I1()) {
                if (z2) {
                    if (i == 1) {
                        return false;
                    }
                    if (i == 2) {
                        return true;
                    }
                }
                String str3 = "";
                if (!z || ii111iVar4 == null) {
                    c = 5;
                    c2 = 4;
                    obj = "";
                } else {
                    c = 5;
                    c2 = 4;
                    obj = new Object[]{"(", new L1ILII(ii111iVar4), ") value "};
                }
                iL1II il1ii = new iL1II(new C3275iilIl(l1113));
                Object obj2 = str3;
                obj2 = str3;
                if (z && ii111iVar2 != null) {
                    obj2 = new Object[]{"(", new L1ILII(ii111iVar2), ") value "};
                }
                iL1II il1ii2 = new iL1II(new C3275iilIl(l1114));
                Object[] objArr = new Object[12];
                objArr[0] = "Can't compare values of these types. ";
                objArr[1] = "Allowed comparisons are between two numbers, two strings, two dates, or two booleans.\n";
                objArr[2] = "Left hand operand ";
                objArr[3] = obj;
                objArr[c2] = "is ";
                objArr[c] = il1ii;
                objArr[6] = ".\n";
                objArr[7] = "Right hand operand ";
                objArr[8] = obj2;
                objArr[9] = "is ";
                objArr[10] = il1ii2;
                objArr[11] = mo.ono;
                throw new _MiscTemplateException(ii111iVar3, environment, objArr);
            }
            iCompare = environment.m9408IiL().compare(ii111iVar4.mo9769iIl1il(environment), ii111iVar2.mo9769iIl1il(environment));
        }
        switch (i) {
            case 1:
                return iCompare == 0;
            case 2:
                return iCompare != 0;
            case 3:
                return iCompare < 0;
            case 4:
                return iCompare > 0;
            case 5:
                return iCompare <= 0;
            case 6:
                return iCompare >= 0;
            default:
                throw new BugException("Unsupported comparator operator code: " + i);
        }
    }

    public static String I1I(int i, String str) {
        if (str != null) {
            return str;
        }
        switch (i) {
            case 1:
                return "equals";
            case 2:
                return "not-equals";
            case 3:
                return "less-than";
            case 4:
                return "greater-than";
            case 5:
                return "less-than-equals";
            case 6:
                return "greater-than-equals";
            default:
                return "???";
        }
    }

    public static Object IL1Iii(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("TemplateValueFormatter result can't be null");
    }

    public static String ILil(String str) {
        if (str != null) {
            return str;
        }
        throw new NullPointerException("TemplateValueFormatter result can't be null");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m9618IL(L111 l111, ii111i ii111iVar, String str, Environment environment) {
        return l111 instanceof IIi ? ILil(environment.I1i1LL1((IIi) l111, ii111iVar, false)) : l111 instanceof freemarker.template.I11li1 ? ILil(environment.LIlIlIL((freemarker.template.I11li1) l111, ii111iVar, false)) : m9619IiL(l111, ii111iVar, str, false, false, environment);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m9619IiL(L111 l111, ii111i ii111iVar, String str, boolean z, boolean z2, Environment environment) throws InvalidReferenceException, TemplateModelException, NonStringOrTemplateOutputException, NonStringException {
        if (l111 instanceof LIll) {
            return m9625llL1ii((LIll) l111, ii111iVar, environment);
        }
        if (l111 == null) {
            if (environment.lI1I1()) {
                return "";
            }
            if (ii111iVar != null) {
                throw InvalidReferenceException.getInstance(ii111iVar, environment);
            }
            throw new InvalidReferenceException("Null/missing value (no more informatoin avilable)", environment);
        }
        if (l111 instanceof lIlii) {
            boolean asBoolean = ((lIlii) l111).getAsBoolean();
            int iM9320l1IIi1 = environment.m9320l1IIi1();
            if (iM9320l1IIi1 == 0) {
                return environment.I11L(asBoolean, false);
            }
            if (iM9320l1IIi1 == 1) {
                return asBoolean ? "true" : "";
            }
            if (iM9320l1IIi1 == 2) {
                return l111 instanceof IL ? p042L1ll.iI.ILil((IL) l111) : asBoolean ? "true" : "";
            }
            throw new BugException("Unsupported classic_compatible variation: " + iM9320l1IIi1);
        }
        if (environment.lI1I1() && (l111 instanceof IL)) {
            return p042L1ll.iI.ILil((IL) l111);
        }
        if (z2) {
            return null;
        }
        if (str == null || !((l111 instanceof InterfaceC3345ill) || (l111 instanceof freemarker.template.iIi1))) {
            if (z) {
                throw new NonStringOrTemplateOutputException(ii111iVar, l111, environment);
            }
            throw new NonStringException(ii111iVar, l111, environment);
        }
        if (z) {
            throw new NonStringOrTemplateOutputException(ii111iVar, l111, str, environment);
        }
        throw new NonStringException(ii111iVar, l111, str, environment);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m9620Ll1(Object obj, ii111i ii111iVar, Environment environment) throws NonStringException {
        if (obj instanceof String) {
            return (String) obj;
        }
        IL1Iii(obj);
        throw new NonStringException((Environment) null, new C3305ll("Value was formatted to convert it to string, but the result was markup of ouput format ", new IllIli1(((LL1L11) obj).mo9468lLi1LL()), mo.ono).m9797IiL("Use value?string to force formatting to plain text.").ILil(ii111iVar));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m9621L11I(ii111i ii111iVar, int i, String str, ii111i ii111iVar2, ii111i ii111iVar3, Environment environment) {
        return m9627il(ii111iVar.m9833i11LL(environment), ii111iVar, i, str, ii111iVar2.m9833i11LL(environment), ii111iVar2, ii111iVar3, false, false, false, false, environment);
    }

    public static boolean iIi1(Throwable th, Environment environment) {
        if (iLiliI.class.isInstance(th)) {
            return false;
        }
        if (environment.m9318iILiiLl()) {
            return true;
        }
        if (environment.m9362IlILil().mo9490IL().intValue() < IIiI.f15071il) {
            return false;
        }
        Class<?> cls = th.getClass();
        return cls == NullPointerException.class || cls == ClassCastException.class || cls == IndexOutOfBoundsException.class || cls == InvocationTargetException.class;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m9622iILLL1(L111 l111, ii111i ii111iVar, String str, Environment environment) throws TemplateException {
        if (l111 instanceof IIi) {
            IIi iIi = (IIi) l111;
            I1ILII1 i1ilii1Ll1l = environment.ll1l(ii111iVar, false);
            try {
                return m9620Ll1(i1ilii1Ll1l.ILil(iIi), ii111iVar, environment);
            } catch (TemplateValueFormatException e) {
                throw AbstractC3317LI.m9820lIiI(i1ilii1Ll1l, ii111iVar, e, false);
            }
        }
        if (!(l111 instanceof freemarker.template.I11li1)) {
            return m9619IiL(l111, ii111iVar, str, false, false, environment);
        }
        freemarker.template.I11li1 i11li1 = (freemarker.template.I11li1) l111;
        LLi1 lLi1M9398ii111i = environment.m9398ii111i(i11li1, ii111iVar, false);
        try {
            return m9620Ll1(lLi1M9398ii111i.ILil(i11li1), ii111iVar, environment);
        } catch (TemplateValueFormatException e2) {
            throw AbstractC3317LI.m9817Ll1(lLi1M9398ii111i, ii111iVar, e2, false);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static IL m9623lIiI(Environment environment, ilI1ILI ili1ili) {
        return environment != null ? environment.Lil() : ili1ili.m9610iI1iI().illl().Lil();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static TemplateModelException m9624lIlii(Class cls, L111 l111, ii111i ii111iVar) {
        return new _TemplateModelException(ii111iVar, _TemplateModelException.modelHasStoredNullDescription(cls, l111));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Object m9626lLi1LL(L111 l111, ii111i ii111iVar, boolean z, String str, Environment environment) throws TemplateException {
        if (l111 instanceof IIi) {
            IIi iIi = (IIi) l111;
            I1ILII1 i1ilii1Ll1l = environment.ll1l(ii111iVar, false);
            try {
                return IL1Iii(i1ilii1Ll1l.ILil(iIi));
            } catch (TemplateValueFormatException e) {
                throw AbstractC3317LI.m9820lIiI(i1ilii1Ll1l, ii111iVar, e, false);
            }
        }
        if (!(l111 instanceof freemarker.template.I11li1)) {
            return l111 instanceof LL1L11 ? l111 : m9619IiL(l111, ii111iVar, str, true, z, environment);
        }
        freemarker.template.I11li1 i11li1 = (freemarker.template.I11li1) l111;
        LLi1 lLi1M9398ii111i = environment.m9398ii111i(i11li1, ii111iVar, false);
        try {
            return IL1Iii(lLi1M9398ii111i.ILil(i11li1));
        } catch (TemplateValueFormatException e2) {
            throw AbstractC3317LI.m9817Ll1(lLi1M9398ii111i, ii111iVar, e2, false);
        }
    }

    public static LL1L11 ILL(ilI1ILI ili1ili, LL1L11 ll1l11, LL1L11 ll1l112) throws _MiscTemplateException {
        i1IlIiLI outputFormat = ll1l11.mo9468lLi1LL();
        i1IlIiLI outputFormat2 = ll1l112.mo9468lLi1LL();
        if (outputFormat2 != outputFormat) {
            String strMo9545il = outputFormat2.mo9545il(ll1l112);
            if (strMo9545il != null) {
                return outputFormat.Ilil(ll1l11, outputFormat.mo9541IiL(strMo9545il));
            }
            String strMo9545il2 = outputFormat.mo9545il(ll1l11);
            if (strMo9545il2 != null) {
                return outputFormat2.Ilil(outputFormat2.mo9541IiL(strMo9545il2), ll1l112);
            }
            Object[] objArr = {"Concatenation left hand operand is in ", new L1ll(outputFormat), " format, while the right hand operand is in ", new L1ll(outputFormat2), ". Conversion to common format wasn't possible."};
            if (ili1ili instanceof ii111i) {
                throw new _MiscTemplateException((ii111i) ili1ili, objArr);
            }
            throw new _MiscTemplateException(objArr);
        }
        return outputFormat.Ilil(ll1l11, ll1l112);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static int m9617ILl(int i) {
        switch (i) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 3;
            case 5:
                return 6;
            case 6:
                return 5;
            default:
                throw new BugException("Unsupported comparator operator code: " + i);
        }
    }

    public static Date Lil(freemarker.template.I11li1 i11li1, ii111i ii111iVar) {
        Date dateMo1758il = i11li1.mo1758il();
        if (dateMo1758il != null) {
            return dateMo1758il;
        }
        throw m9624lIlii(Date.class, i11li1, ii111iVar);
    }

    public static Number LlLI1(IIi iIi, ii111i ii111iVar) throws TemplateModelException {
        Number asNumber = iIi.getAsNumber();
        if (asNumber != null) {
            return asNumber;
        }
        throw m9624lIlii(Number.class, iIi, ii111iVar);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static String m9625llL1ii(LIll lIll, ii111i ii111iVar, Environment environment) throws TemplateModelException {
        String asString = lIll.getAsString();
        if (asString == null) {
            if (environment == null) {
                environment = Environment.LLii1I();
            }
            if (environment != null && environment.lI1I1()) {
                return "";
            }
            throw m9624lIlii(String.class, lIll, ii111iVar);
        }
        return asString;
    }
}
