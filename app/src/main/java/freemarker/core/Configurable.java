package freemarker.core;

import androidx.room.FtsOptions;
import com.smartdigimkt.w7.a;
import com.tapjoy.TJAdUnitConstants;
import com.thinkup.core.common.n.mo;
import freemarker.core.IL;
import freemarker.template.IIiI;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.TemplateException;
import freemarker.template.Version;
import freemarker.template.utility.NullArgumentException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TimeZone;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import li1.IIi;
import ll11IIi.lLi1LL;
import p042L1ll.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class Configurable {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f29439I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public IIL f29440I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public TimeZone f14474I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f14475IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public TimeZone f14476ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public IL f14477I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public HashMap f14478L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f29441L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public Map f29442LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public Integer f14479LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public ArrayList f29443LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f29444LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public Map f29445LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public LinkedHashMap f29446Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Locale f14480LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public freemarker.template.ILil f14481LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f29447i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public freemarker.template.llliI f29448iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f14482iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public String f29449iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public Boolean f14483iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public Boolean f14484iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public String f14485iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public InterfaceC3344ILl f14486iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f14487ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public Boolean f29450ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Configurable f14488ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public Boolean f14489i1I1I1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public Boolean f29451l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public I11IIL1 f14490lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public Boolean f29452lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f14491lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f14492li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public boolean f144931;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public String f14494i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public Boolean f14495i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Properties f14496;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public static final String[] f14473iILiiLl = {"api_builtin_enabled", "arithmetic_engine", "attempt_exception_reporter", "auto_flush", "auto_import", "auto_include", "boolean_format", "classic_compatible", "custom_date_formats", "custom_number_formats", "date_format", "datetime_format", "lazy_auto_imports", "lazy_imports", "locale", "log_template_exceptions", "new_builtin_class_resolver", "number_format", "object_wrapper", "output_encoding", "show_error_tips", "sql_date_and_time_time_zone", "strict_bean_models", "template_exception_handler", "time_format", "time_zone", "truncate_builtin_algorithm", "url_escaping_charset", "wrap_unchecked_exceptions"};

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public static final String[] f29438ILI1Ll = {"apiBuiltinEnabled", "arithmeticEngine", "attemptExceptionReporter", "autoFlush", "autoImport", "autoInclude", "booleanFormat", "classicCompatible", "customDateFormats", "customNumberFormats", "dateFormat", "datetimeFormat", "lazyAutoImports", "lazyImports", "locale", "logTemplateExceptions", "newBuiltinClassResolver", "numberFormat", "objectWrapper", "outputEncoding", "showErrorTips", "sqlDateAndTimeTimeZone", "strictBeanModels", "templateExceptionHandler", "timeFormat", "timeZone", "truncateBuiltinAlgorithm", "urlEscapingCharset", "wrapUncheckedExceptions"};

    public static class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f29453I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f29454IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f29455ILil;

        public I1I(String str) {
            this.f29454IL1Iii = str;
            this.f29455ILil = 0;
            this.f29453I1I = str.length();
        }

        public final String I1I() throws ParseException {
            char cCharAt;
            int i;
            int i2 = this.f29455ILil;
            if (i2 == this.f29453I1I) {
                throw new ParseException("Unexpeced end of text", 0, 0);
            }
            char cCharAt2 = this.f29454IL1Iii.charAt(i2);
            int i3 = this.f29455ILil;
            if (cCharAt2 != '\'' && cCharAt2 != '\"') {
                do {
                    cCharAt = this.f29454IL1Iii.charAt(this.f29455ILil);
                    if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '/' && cCharAt != '\\' && cCharAt != '_' && cCharAt != '.' && cCharAt != '-' && cCharAt != '!' && cCharAt != '*' && cCharAt != '?') {
                        break;
                    }
                    i = this.f29455ILil + 1;
                    this.f29455ILil = i;
                } while (i < this.f29453I1I);
                int i4 = this.f29455ILil;
                if (i3 != i4) {
                    return this.f29454IL1Iii.substring(i3, i4);
                }
                throw new ParseException("Unexpected character: " + cCharAt, 0, 0);
            }
            this.f29455ILil = i3 + 1;
            boolean z = false;
            while (true) {
                int i5 = this.f29455ILil;
                if (i5 >= this.f29453I1I) {
                    break;
                }
                char cCharAt3 = this.f29454IL1Iii.charAt(i5);
                if (z) {
                    z = false;
                } else if (cCharAt3 == '\\') {
                    z = true;
                } else if (cCharAt3 == cCharAt2) {
                    break;
                }
                this.f29455ILil++;
            }
            int i6 = this.f29455ILil;
            if (i6 != this.f29453I1I) {
                int i7 = i6 + 1;
                this.f29455ILil = i7;
                return this.f29454IL1Iii.substring(i3, i7);
            }
            throw new ParseException("Missing " + cCharAt2, 0, 0);
        }

        public ArrayList Ilil() throws ParseException {
            ArrayList arrayList = new ArrayList();
            while (m9346iILLL1() != ' ') {
                arrayList.add(ILil());
                char cM9346iILLL1 = m9346iILLL1();
                if (cM9346iILLL1 == ' ') {
                    break;
                }
                if (cM9346iILLL1 != ',') {
                    throw new ParseException("Expected \",\" or the end of text but found \"" + cM9346iILLL1 + "\"", 0, 0);
                }
                this.f29455ILil++;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public HashMap m9345IL() throws ParseException {
            HashMap map = new HashMap();
            while (m9346iILLL1() != ' ') {
                String strILil = ILil();
                if (m9346iILLL1() == ' ') {
                    throw new ParseException("Unexpected end of text: expected \"as\"", 0, 0);
                }
                String strIL1Iii = IL1Iii();
                if (!strIL1Iii.equalsIgnoreCase("as")) {
                    throw new ParseException("Expected \"as\", but found " + IIi.llI(strIL1Iii), 0, 0);
                }
                if (m9346iILLL1() == ' ') {
                    throw new ParseException("Unexpected end of text: expected gate hash name", 0, 0);
                }
                map.put(ILil(), strILil);
                char cM9346iILLL1 = m9346iILLL1();
                if (cM9346iILLL1 == ' ') {
                    break;
                }
                if (cM9346iILLL1 != ',') {
                    throw new ParseException("Expected \",\" or the end of text but found \"" + cM9346iILLL1 + "\"", 0, 0);
                }
                this.f29455ILil++;
            }
            return map;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public char m9346iILLL1() {
            while (true) {
                int i = this.f29455ILil;
                if (i >= this.f29453I1I) {
                    return ' ';
                }
                char cCharAt = this.f29454IL1Iii.charAt(i);
                if (!Character.isWhitespace(cCharAt)) {
                    return cCharAt;
                }
                this.f29455ILil++;
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public ArrayList m9347lLi1LL() throws ParseException {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = null;
            while (m9346iILLL1() != ' ') {
                String strILil = ILil();
                char cM9346iILLL1 = m9346iILLL1();
                if (cM9346iILLL1 == ':') {
                    arrayList2 = new ArrayList();
                    arrayList.add(new ILil(strILil, arrayList2));
                } else {
                    if (arrayList2 == null) {
                        throw new ParseException("The very first list item must be followed by \":\" so it will be the key for the following sub-list.", 0, 0);
                    }
                    arrayList2.add(strILil);
                }
                if (cM9346iILLL1 == ' ') {
                    break;
                }
                if (cM9346iILLL1 != ',' && cM9346iILLL1 != ':') {
                    throw new ParseException("Expected \",\" or \":\" or the end of text but found \"" + cM9346iILLL1 + "\"", 0, 0);
                }
                this.f29455ILil++;
            }
            return arrayList;
        }

        public String IL1Iii() throws ParseException {
            String strI1I = I1I();
            if (!strI1I.startsWith("'") && !strI1I.startsWith("\"")) {
                return strI1I;
            }
            throw new ParseException("Keyword expected, but a string value found: " + strI1I, 0, 0);
        }

        public String ILil() throws ParseException {
            String strI1I = I1I();
            if (strI1I.startsWith("'") || strI1I.startsWith("\"")) {
                strI1I = strI1I.substring(1, strI1I.length() - 1);
            }
            return IIi.IL1Iii(strI1I);
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f29456IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Object f29457ILil;

        public Object IL1Iii() {
            return this.f29456IL1Iii;
        }

        public Object ILil() {
            return this.f29457ILil;
        }

        public ILil(Object obj, Object obj2) {
            this.f29456IL1Iii = obj;
            this.f29457ILil = obj2;
        }
    }

    public static class SettingValueAssignmentException extends _MiscTemplateException {
        private SettingValueAssignmentException(Environment environment, String str, String str2, Throwable th) {
            super(th, environment, "Failed to set FreeMarker configuration setting ", new IllIli1(str), " to value ", new IllIli1(str2), "; see cause exception.");
        }
    }

    public static class UnknownSettingException extends _MiscTemplateException {
        private UnknownSettingException(Environment environment, String str, String str2) {
            super(environment, "Unknown FreeMarker configuration setting: ", new IllIli1(str), str2 == null ? "" : new Object[]{". You may meant: ", new IllIli1(str2)});
        }
    }

    public Configurable(Version version) {
        IIiI.IL1Iii(version);
        this.f14488ill = null;
        this.f14496 = new Properties();
        Locale localeIlil = IIiI.Ilil();
        this.f14480LlIl = localeIlil;
        this.f14496.setProperty("locale", localeIlil.toString());
        TimeZone timeZoneM9927IiL = IIiI.m9927IiL();
        this.f14474I1L11L = timeZoneM9927IiL;
        this.f14496.setProperty("time_zone", timeZoneM9927IiL.getID());
        this.f14476ILLIi = null;
        this.f14496.setProperty("sql_date_and_time_time_zone", String.valueOf((Object) null));
        this.f14475IIiI = "number";
        this.f14496.setProperty("number_format", "number");
        this.f14491lliiI1 = "";
        this.f14496.setProperty("time_format", "");
        this.f29444LLL = "";
        this.f14496.setProperty("date_format", "");
        this.f14482iI1iI = "";
        this.f14496.setProperty("datetime_format", "");
        Integer num = 0;
        this.f14479LIl = num;
        this.f14496.setProperty("classic_compatible", num.toString());
        freemarker.template.llliI llliiM9930iILLL1 = IIiI.m9930iILLL1(version);
        this.f29448iI = llliiM9930iILLL1;
        this.f14496.setProperty("template_exception_handler", llliiM9930iILLL1.getClass().getName());
        this.f14483iIl1il = Boolean.valueOf(IIiI.m9929L11I(version));
        this.f14481LlLiLL = IIiI.m9926IL(version);
        IL.IL1Iii iL1Iii = IL.f14639IL;
        this.f14477I = iL1Iii;
        this.f14496.setProperty("arithmetic_engine", iL1Iii.getClass().getName());
        this.f14486iiIIi11 = freemarker.template.I1I.m9902iIL(version);
        Boolean bool = Boolean.TRUE;
        this.f29452lL = bool;
        this.f14496.setProperty("auto_flush", bool.toString());
        IIL iil = IIL.f29507IL1Iii;
        this.f29440I1IILIIL = iil;
        this.f14496.setProperty("new_builtin_class_resolver", iil.getClass().getName());
        this.f14490lIIiIlL = I1II.f14582il;
        this.f29451l1Lll = bool;
        this.f14496.setProperty("show_error_tips", bool.toString());
        Boolean bool2 = Boolean.FALSE;
        this.f29450ill1LI1l = bool2;
        this.f14496.setProperty("api_builtin_enabled", bool2.toString());
        Boolean boolValueOf = Boolean.valueOf(IIiI.m9932lLi1LL(version));
        this.f14495i11LL = boolValueOf;
        this.f14496.setProperty("log_template_exceptions", boolValueOf.toString());
        m9315iliiL("true,false");
        this.f14478L11 = new HashMap();
        Map map = Collections.EMPTY_MAP;
        this.f29442LI11 = map;
        this.f29445LiL1 = map;
        this.f14489i1I1I1l = bool2;
        this.f144931 = true;
        m9323l();
        m93261iIl();
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public String mo9305L1l(String str) {
        return null;
    }

    public final void iIi1(String str, boolean z) {
        synchronized (this) {
            try {
                ArrayList arrayList = this.f29443LL;
                if (arrayList == null) {
                    m93261iIl();
                } else if (!z) {
                    arrayList.remove(str);
                }
                this.f29443LL.add(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m9322llL1ii(String str, String str2) {
        synchronized (this) {
            try {
                LinkedHashMap linkedHashMap = this.f29446Liil1L1l;
                if (linkedHashMap == null) {
                    m9323l();
                } else {
                    linkedHashMap.remove(str);
                }
                this.f29446Liil1L1l.put(str, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String I1() {
        String str = this.f14475IIiI;
        return str != null ? str : this.f14488ill.I1();
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public void m9291I11IIi(Boolean bool) {
        this.f14484iI1LI = bool;
        this.f144931 = true;
    }

    public String I11L(boolean z, boolean z2) throws _MiscTemplateException {
        if (z) {
            String strM9316i1I1I1l = m9316i1I1I1l();
            if (strM9316i1I1I1l != null) {
                return strM9316i1I1I1l;
            }
            if (z2) {
                return "true";
            }
            throw new _MiscTemplateException(m9312iiIIi11());
        }
        String strM9308iI1iI = m9308iI1iI();
        if (strM9308iI1iI != null) {
            return strM9308iI1iI;
        }
        if (z2) {
            return TJAdUnitConstants.String.FALSE;
        }
        throw new _MiscTemplateException(m9312iiIIi11());
    }

    public final String I11li1(Integer num) {
        if (num == null) {
            return null;
        }
        return num.intValue() == 0 ? TJAdUnitConstants.String.FALSE : num.intValue() == 1 ? "true" : num.toString();
    }

    public String I1IILIIL() {
        if (this.f29439I1) {
            return this.f14485iILilI;
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.I1IILIIL();
        }
        return null;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String m9292IIiI() {
        String str = this.f29444LLL;
        return str != null ? str : this.f14488ill.m9292IIiI();
    }

    public void IL1(String str) {
        this.f14485iILilI = str;
        if (str != null) {
            this.f14496.setProperty("output_encoding", str);
        } else {
            this.f14496.remove("output_encoding");
        }
        this.f29439I1 = true;
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public void m9293IL11L(Map map) {
        NullArgumentException.check("customDateFormats", map);
        m9317i1lL1l(map.keySet());
        this.f29442LI11 = map;
    }

    public boolean ILI1Ll() {
        Map map = this.f29445LiL1;
        if (map != null && !map.isEmpty()) {
            return true;
        }
        Map map2 = this.f29442LI11;
        if (map2 == null || map2.isEmpty()) {
            return ill1LI1l() != null && ill1LI1l().ILI1Ll();
        }
        return true;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Boolean m9294ILLIi() {
        return this.f144931 ? this.f14484iI1LI : this.f14488ill.m9294ILLIi();
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public TemplateException m9295IliLL1i(String str, String str2, Throwable th) {
        return new SettingValueAssignmentException(LLL(), str, str2, th);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public IIL m9296I() {
        IIL iil = this.f29440I1IILIIL;
        return iil != null ? iil : this.f14488ill.m9296I();
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public LIIL m9297IIi(String str) {
        LIIL liil;
        Map map = this.f29442LI11;
        if (map != null && (liil = (LIIL) map.get(str)) != null) {
            return liil;
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.m9297IIi(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public List m9298L111() {
        return this.f29443LL;
    }

    public void L1ii1(Map map) {
        NullArgumentException.check("customNumberFormats", map);
        m9317i1lL1l(map.keySet());
        this.f29445LiL1 = map;
    }

    public void L1li1(String str, Object obj) {
        synchronized (this.f14478L11) {
            this.f14478L11.put(str, obj);
        }
    }

    public boolean LI11() {
        Boolean bool = this.f29451l1Lll;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.LI11();
        }
        return true;
    }

    public TemplateException LII(String str, String str2) {
        return new _MiscTemplateException(LLL(), "Invalid value for setting ", new IllIli1(str), ": ", new IllIli1(str2));
    }

    public void LIiiILi(TimeZone timeZone) {
        this.f14476ILLIi = timeZone;
        this.f14492li11 = true;
        this.f14496.setProperty("sql_date_and_time_time_zone", timeZone != null ? timeZone.getID() : AbstractJsonLexerKt.NULL);
    }

    public boolean LIlLi() {
        Boolean bool = this.f29450ill1LI1l;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.LIlLi();
        }
        return false;
    }

    public TimeZone LL() {
        TimeZone timeZone = this.f14474I1L11L;
        return timeZone != null ? timeZone : this.f14488ill.LL();
    }

    public Environment LLL() {
        return this instanceof Environment ? (Environment) this : Environment.LLii1I();
    }

    /* JADX INFO: renamed from: LLi丨l, reason: contains not printable characters */
    public void mo9300LLil(freemarker.template.llliI lllii) {
        NullArgumentException.check("templateExceptionHandler", lllii);
        this.f29448iI = lllii;
        this.f14496.setProperty("template_exception_handler", lllii.getClass().getName());
    }

    public void Li(String str) {
        this.f14494i11i = str;
        if (str != null) {
            this.f14496.setProperty("url_escaping_charset", str);
        } else {
            this.f14496.remove("url_escaping_charset");
        }
        this.f29441L1iI1 = true;
    }

    public void Li1l(String str) {
        NullArgumentException.check("dateFormat", str);
        this.f29444LLL = str;
        this.f14496.setProperty("date_format", str);
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public void m9302Li1IL1(List list) {
        NullArgumentException.check("templateNames", list);
        synchronized (this) {
            try {
                ArrayList arrayList = this.f29443LL;
                if (arrayList != null) {
                    arrayList.clear();
                }
                for (Object obj : list) {
                    if (!(obj instanceof String)) {
                        throw new IllegalArgumentException("List items must be String-s.");
                    }
                    iIi1((String) obj, (this instanceof freemarker.template.I1I) && ((freemarker.template.I1I) this).mo9490IL().intValue() < IIiI.f15065IiL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public freemarker.template.llliI LiL1() {
        freemarker.template.llliI lllii = this.f29448iI;
        return lllii != null ? lllii : this.f14488ill.LiL1();
    }

    public String Liil1L1l() {
        String str = this.f14491lliiI1;
        return str != null ? str : this.f14488ill.Liil1L1l();
    }

    public IL Lil() {
        IL il2 = this.f14477I;
        return il2 != null ? il2 : this.f14488ill.Lil();
    }

    public void Ll1(Configurable configurable) {
        this.f14488ill = configurable;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean m9303LlLiLL() {
        Boolean bool = this.f14495i11LL;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.m9303LlLiLL();
        }
        return true;
    }

    public void Lli(TimeZone timeZone) {
        NullArgumentException.check("timeZone", timeZone);
        this.f14474I1L11L = timeZone;
        this.f14496.setProperty("time_zone", timeZone.getID());
    }

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public void mo9304LllI11(InterfaceC3344ILl interfaceC3344ILl) {
        NullArgumentException.check("objectWrapper", interfaceC3344ILl);
        this.f14486iiIIi11 = interfaceC3344ILl;
        this.f14496.setProperty("object_wrapper", interfaceC3344ILl.getClass().getName());
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public Map m9306LlLLL() {
        return this.f29446Liil1L1l;
    }

    public Locale iI() {
        Locale locale = this.f14480LlIl;
        return locale != null ? locale : this.f14488ill.iI();
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public void mo9307iI1L1Ll(freemarker.template.ILil iLil) {
        NullArgumentException.check("attemptExceptionReporter", iLil);
        this.f14481LlLiLL = iLil;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String m9308iI1iI() {
        if (this.f29449iIilII1 != null) {
            return this.f14487ili11;
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.m9308iI1iI();
        }
        return null;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public Set mo9309iIl1il(boolean z) {
        return new C3280ilL(z ? f29438ILI1Ll : f14473iILiiLl);
    }

    public final TimeZone iIlL1(String str) {
        return "JVM default".equalsIgnoreCase(str) ? TimeZone.getDefault() : TimeZone.getTimeZone(str);
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public I11IIL1 m9310iI1LI() {
        I11IIL1 i11iil1 = this.f14490lIIiIlL;
        return i11iil1 != null ? i11iil1 : this.f14488ill.m9310iI1LI();
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final C3305ll m9312iiIIi11() {
        return new C3305ll("Can't convert boolean to string automatically, because the \"", "boolean_format", "\" setting was ", new IllIli1(m9342()), m9342().equals("true,false") ? ", which is the legacy deprecated default, and we treat it as if no format was set. This is the default configuration; you should provide the format explicitly for each place where you print a boolean." : mo.ono).m9801il("Write something like myBool?string('yes', 'no') to specify boolean formatting in place.", new Object[]{"If you want \"true\"/\"false\" result as you are generating computer-language output (not for direct human consumption), then use \"?c\", like ${myBool?c}. (If you always generate computer-language output, then it's might be reasonable to set the \"", "boolean_format", "\" setting to \"c\" instead.)"}, new Object[]{"If you need the same two values on most places, the programmers can set the \"", "boolean_format", "\" setting to something like \"yes,no\". However, then it will be easy to unwillingly format booleans like that."});
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public ArrayList m9313iil1(String str) {
        return new I1I(str).m9347lLi1LL();
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean m9314ili11() {
        Boolean bool = this.f14489i1I1I1l;
        return bool != null ? bool.booleanValue() : this.f14488ill.m9314ili11();
    }

    public final Configurable ill1LI1l() {
        return this.f14488ill;
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void m9315iliiL(String str) {
        NullArgumentException.check("booleanFormat", str);
        if (str.equals("true,false")) {
            this.f29447i1 = null;
            this.f14487ili11 = null;
        } else if (str.equals("c")) {
            this.f29447i1 = "true";
            this.f14487ili11 = TJAdUnitConstants.String.FALSE;
        } else {
            int iIndexOf = str.indexOf(44);
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Setting value must be a string that contains two comma-separated values for true and false, or it must be \"c\", but it was " + IIi.llI(str) + mo.ono);
            }
            this.f29447i1 = str.substring(0, iIndexOf);
            this.f14487ili11 = str.substring(iIndexOf + 1);
        }
        this.f29449iIilII1 = str;
        this.f14496.setProperty("boolean_format", str);
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public String m9316i1I1I1l() {
        if (this.f29449iIilII1 != null) {
            return this.f29447i1;
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.m9316i1I1I1l();
        }
        return null;
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public boolean m9318iILiiLl() {
        Boolean bool = this.f14483iIl1il;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.m9318iILiiLl();
        }
        return false;
    }

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public void mo9319iLI(String str) {
        NullArgumentException.check("numberFormat", str);
        this.f14475IIiI = str;
        this.f14496.setProperty("number_format", str);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public int m9320l1IIi1() {
        Integer num = this.f14479LIl;
        return num != null ? num.intValue() : this.f14488ill.m9320l1IIi1();
    }

    public void lI11lLL(IIL iil) {
        NullArgumentException.check("newBuiltinClassResolver", iil);
        this.f29440I1IILIIL = iil;
        this.f14496.setProperty("new_builtin_class_resolver", iil.getClass().getName());
    }

    public boolean lI1I1() {
        Integer num = this.f14479LIl;
        return num != null ? num.intValue() != 0 : this.f14488ill.lI1I1();
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public TimeZone m9321lIIiIlL() {
        if (this.f14492li11) {
            return this.f14476ILLIi;
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.m9321lIIiIlL();
        }
        return null;
    }

    public void lIlIl(String str, String str2) throws TemplateException {
        try {
            if ("locale".equals(str)) {
                if ("JVM default".equalsIgnoreCase(str2)) {
                    mo9327IL1iLI(Locale.getDefault());
                    return;
                } else {
                    mo9327IL1iLI(IIi.m13056lL(str2));
                    return;
                }
            }
            if (!"number_format".equals(str) && !"numberFormat".equals(str)) {
                if (!"custom_number_formats".equals(str) && !"customNumberFormats".equals(str)) {
                    if (!"time_format".equals(str) && !"timeFormat".equals(str)) {
                        if (!"date_format".equals(str) && !"dateFormat".equals(str)) {
                            if (!"datetime_format".equals(str) && !"datetimeFormat".equals(str)) {
                                if (!"custom_date_formats".equals(str) && !"customDateFormats".equals(str)) {
                                    if (!"time_zone".equals(str) && !"timeZone".equals(str)) {
                                        TimeZone timeZoneIIlL1 = null;
                                        Boolean boolValueOf = null;
                                        HashSet hashSet = null;
                                        if (!"sql_date_and_time_time_zone".equals(str) && !"sqlDateAndTimeTimeZone".equals(str)) {
                                            if (!"classic_compatible".equals(str) && !"classicCompatible".equals(str)) {
                                                if (!"template_exception_handler".equals(str) && !"templateExceptionHandler".equals(str)) {
                                                    if (!"attempt_exception_reporter".equals(str) && !"attemptExceptionReporter".equals(str)) {
                                                        if (!"arithmetic_engine".equals(str) && !"arithmeticEngine".equals(str)) {
                                                            if (!"object_wrapper".equals(str) && !"objectWrapper".equals(str)) {
                                                                if (!"boolean_format".equals(str) && !"booleanFormat".equals(str)) {
                                                                    if (!"output_encoding".equals(str) && !"outputEncoding".equals(str)) {
                                                                        if (!"url_escaping_charset".equals(str) && !"urlEscapingCharset".equals(str)) {
                                                                            if (!"strict_bean_models".equals(str) && !"strictBeanModels".equals(str)) {
                                                                                if (!"auto_flush".equals(str) && !"autoFlush".equals(str)) {
                                                                                    if (!"show_error_tips".equals(str) && !"showErrorTips".equals(str)) {
                                                                                        if (!"api_builtin_enabled".equals(str) && !"apiBuiltinEnabled".equals(str)) {
                                                                                            if (!"truncate_builtin_algorithm".equals(str) && !"truncateBuiltinAlgorithm".equals(str)) {
                                                                                                if (!"new_builtin_class_resolver".equals(str) && !"newBuiltinClassResolver".equals(str)) {
                                                                                                    if (!"log_template_exceptions".equals(str) && !"logTemplateExceptions".equals(str)) {
                                                                                                        if (!"wrap_unchecked_exceptions".equals(str) && !"wrapUncheckedExceptions".equals(str)) {
                                                                                                            if (!"lazy_auto_imports".equals(str) && !"lazyAutoImports".equals(str)) {
                                                                                                                if (!"lazy_imports".equals(str) && !"lazyImports".equals(str)) {
                                                                                                                    if (!"auto_include".equals(str) && !"autoInclude".equals(str)) {
                                                                                                                        if (!"auto_import".equals(str) && !"autoImport".equals(str)) {
                                                                                                                            throw m9332L(str);
                                                                                                                        }
                                                                                                                        m9337ili(li(str2));
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    m9302Li1IL1(m9330IillIi(str2));
                                                                                                                    return;
                                                                                                                }
                                                                                                                m9301LL(IIi.m13057l(str2));
                                                                                                                return;
                                                                                                            }
                                                                                                            if (!str2.equals(AbstractJsonLexerKt.NULL)) {
                                                                                                                boolValueOf = Boolean.valueOf(IIi.m13057l(str2));
                                                                                                            }
                                                                                                            m9291I11IIi(boolValueOf);
                                                                                                            return;
                                                                                                        }
                                                                                                        mo9299LIIlL(IIi.m13057l(str2));
                                                                                                        return;
                                                                                                    }
                                                                                                    mo9339li1Ii1i(IIi.m13057l(str2));
                                                                                                    return;
                                                                                                }
                                                                                                if ("unrestricted".equals(str2)) {
                                                                                                    lI11lLL(IIL.f29507IL1Iii);
                                                                                                    return;
                                                                                                }
                                                                                                if ("safer".equals(str2)) {
                                                                                                    lI11lLL(IIL.f29508ILil);
                                                                                                    return;
                                                                                                }
                                                                                                if (!"allows_nothing".equals(str2) && !"allowsNothing".equals(str2)) {
                                                                                                    if (str2.indexOf(":") == -1) {
                                                                                                        if ("allow_nothing".equals(str2)) {
                                                                                                            throw new IllegalArgumentException("The correct value would be: allows_nothing");
                                                                                                        }
                                                                                                        if ("allowNothing".equals(str2)) {
                                                                                                            throw new IllegalArgumentException("The correct value would be: allowsNothing");
                                                                                                        }
                                                                                                        if (str2.indexOf(46) == -1) {
                                                                                                            throw LII(str, str2);
                                                                                                        }
                                                                                                        lI11lLL((IIL) iLl11I.m9578L11I(str2, IIL.class, false, II1lI.IL1Iii()));
                                                                                                        return;
                                                                                                    }
                                                                                                    ArrayList arrayListM9313iil1 = m9313iil1(str2);
                                                                                                    List list = null;
                                                                                                    for (int i = 0; i < arrayListM9313iil1.size(); i++) {
                                                                                                        ILil iLil = (ILil) arrayListM9313iil1.get(i);
                                                                                                        String str3 = (String) iLil.IL1Iii();
                                                                                                        List list2 = (List) iLil.ILil();
                                                                                                        if (str3.equals("allowed_classes") || str3.equals("allowedClasses")) {
                                                                                                            hashSet = new HashSet(list2);
                                                                                                        } else {
                                                                                                            if (!str3.equals("trusted_templates") && !str3.equals("trustedTemplates")) {
                                                                                                                throw new ParseException("Unrecognized list segment key: " + IIi.llI(str3) + ". Supported keys are: \"allowed_classes\", \"allowedClasses\", \"trusted_templates\", \"trustedTemplates\". ", 0, 0);
                                                                                                            }
                                                                                                            list = list2;
                                                                                                        }
                                                                                                    }
                                                                                                    lI11lLL(new Ll11LL11(hashSet, list));
                                                                                                    return;
                                                                                                }
                                                                                                lI11lLL(IIL.f29506I1I);
                                                                                                return;
                                                                                            }
                                                                                            if ("ascii".equalsIgnoreCase(str2)) {
                                                                                                m9329IiIi(I1II.f14582il);
                                                                                                return;
                                                                                            } else if ("unicode".equalsIgnoreCase(str2)) {
                                                                                                m9329IiIi(I1II.f29491ILL);
                                                                                                return;
                                                                                            } else {
                                                                                                m9329IiIi((I11IIL1) iLl11I.m9578L11I(str2, I11IIL1.class, false, II1lI.IL1Iii()));
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        m9328ILI(IIi.m13057l(str2));
                                                                                        return;
                                                                                    }
                                                                                    m9335iIIi1(IIi.m13057l(str2));
                                                                                    return;
                                                                                }
                                                                                m9311iLiLI(IIi.m13057l(str2));
                                                                                return;
                                                                            }
                                                                            m9343l1L(IIi.m13057l(str2));
                                                                            return;
                                                                        }
                                                                        Li(str2);
                                                                        return;
                                                                    }
                                                                    IL1(str2);
                                                                    return;
                                                                }
                                                                m9315iliiL(str2);
                                                                return;
                                                            }
                                                            if ("default".equalsIgnoreCase(str2)) {
                                                                if (this instanceof freemarker.template.I1I) {
                                                                    ((freemarker.template.I1I) this).m9908II1LL();
                                                                    return;
                                                                } else {
                                                                    mo9304LllI11(freemarker.template.I1I.m9902iIL(freemarker.template.I1I.f29770Ll1));
                                                                    return;
                                                                }
                                                            }
                                                            if ("default_2_3_0".equalsIgnoreCase(str2)) {
                                                                mo9304LllI11(freemarker.template.I1I.m9902iIL(freemarker.template.I1I.f29770Ll1));
                                                                return;
                                                            }
                                                            if (FtsOptions.TOKENIZER_SIMPLE.equalsIgnoreCase(str2)) {
                                                                mo9304LllI11(InterfaceC3344ILl.f29791I1I);
                                                                return;
                                                            }
                                                            if ("beans".equalsIgnoreCase(str2)) {
                                                                mo9304LllI11(InterfaceC3344ILl.f29792IL1Iii);
                                                                return;
                                                            } else if (!"jython".equalsIgnoreCase(str2)) {
                                                                mo9304LllI11((InterfaceC3344ILl) iLl11I.m9578L11I(str2, InterfaceC3344ILl.class, false, II1lI.IL1Iii()));
                                                                return;
                                                            } else {
                                                                Class cls = lLi1LL.f17316iILLL1;
                                                                mo9304LllI11((InterfaceC3344ILl) lLi1LL.class.getField("INSTANCE").get(null));
                                                                return;
                                                            }
                                                        }
                                                        if (str2.indexOf(46) != -1) {
                                                            lLIL1((IL) iLl11I.m9578L11I(str2, IL.class, false, II1lI.IL1Iii()));
                                                            return;
                                                        } else if ("bigdecimal".equalsIgnoreCase(str2)) {
                                                            lLIL1(IL.f14639IL);
                                                            return;
                                                        } else {
                                                            if (!"conservative".equalsIgnoreCase(str2)) {
                                                                throw LII(str, str2);
                                                            }
                                                            lLIL1(IL.f29527Ilil);
                                                            return;
                                                        }
                                                    }
                                                    if (str2.indexOf(46) != -1) {
                                                        mo9307iI1L1Ll((freemarker.template.ILil) iLl11I.m9578L11I(str2, freemarker.template.ILil.class, false, II1lI.IL1Iii()));
                                                        return;
                                                    }
                                                    if (!"log_error".equalsIgnoreCase(str2) && !"logError".equals(str2)) {
                                                        if (!"log_warn".equalsIgnoreCase(str2) && !"logWarn".equals(str2)) {
                                                            if (!"default".equalsIgnoreCase(str2) || !(this instanceof freemarker.template.I1I)) {
                                                                throw LII(str, str2);
                                                            }
                                                            ((freemarker.template.I1I) this).m9918lilI1();
                                                            return;
                                                        }
                                                        mo9307iI1L1Ll(freemarker.template.ILil.f29790ILil);
                                                        return;
                                                    }
                                                    mo9307iI1L1Ll(freemarker.template.ILil.f29789IL1Iii);
                                                    return;
                                                }
                                                if (str2.indexOf(46) != -1) {
                                                    mo9300LLil((freemarker.template.llliI) iLl11I.m9578L11I(str2, freemarker.template.llliI.class, false, II1lI.IL1Iii()));
                                                    return;
                                                }
                                                if (a.y0.equalsIgnoreCase(str2)) {
                                                    mo9300LLil(freemarker.template.llliI.f29811I1I);
                                                    return;
                                                }
                                                if (!"html_debug".equalsIgnoreCase(str2) && !"htmlDebug".equals(str2)) {
                                                    if ("ignore".equalsIgnoreCase(str2)) {
                                                        mo9300LLil(freemarker.template.llliI.f29812IL1Iii);
                                                        return;
                                                    }
                                                    if ("rethrow".equalsIgnoreCase(str2)) {
                                                        mo9300LLil(freemarker.template.llliI.f29813ILil);
                                                        return;
                                                    } else {
                                                        if (!"default".equalsIgnoreCase(str2) || !(this instanceof freemarker.template.I1I)) {
                                                            throw LII(str, str2);
                                                        }
                                                        ((freemarker.template.I1I) this).m9914iIi();
                                                        return;
                                                    }
                                                }
                                                mo9300LLil(freemarker.template.llliI.f15114IL);
                                                return;
                                            }
                                            char cCharAt = (str2 == null || str2.length() <= 0) ? (char) 0 : str2.charAt(0);
                                            if (!Character.isDigit(cCharAt) && cCharAt != '+' && cCharAt != '-') {
                                                IIi1II(str2 != null ? IIi.m13057l(str2) : false);
                                                return;
                                            }
                                            m9333i(Integer.parseInt(str2));
                                            return;
                                        }
                                        if (!str2.equals(AbstractJsonLexerKt.NULL)) {
                                            timeZoneIIlL1 = iIlL1(str2);
                                        }
                                        LIiiILi(timeZoneIIlL1);
                                        return;
                                    }
                                    Lli(iIlL1(str2));
                                    return;
                                }
                                Map map = (Map) iLl11I.m9578L11I(str2, Map.class, false, II1lI.IL1Iii());
                                iLLlI.I1I("Map keys", String.class, map.keySet());
                                iLLlI.I1I("Map values", LIIL.class, map.values());
                                m9293IL11L(map);
                                return;
                            }
                            mo9340llI11I(str2);
                            return;
                        }
                        Li1l(str2);
                        return;
                    }
                    mo9331IlL1ll1(str2);
                    return;
                }
                Map map2 = (Map) iLl11I.m9578L11I(str2, Map.class, false, II1lI.IL1Iii());
                iLLlI.I1I("Map keys", String.class, map2.keySet());
                iLLlI.I1I("Map values", I1IL.class, map2.values());
                L1ii1(map2);
                return;
            }
            mo9319iLI(str2);
        } catch (Exception e) {
            throw m9295IliLL1i(str, str2, e);
        }
    }

    public InterfaceC3344ILl lL() {
        InterfaceC3344ILl interfaceC3344ILl = this.f14486iiIIi11;
        return interfaceC3344ILl != null ? interfaceC3344ILl : this.f14488ill.lL();
    }

    public void lLIL1(IL il2) {
        NullArgumentException.check("arithmeticEngine", il2);
        this.f14477I = il2;
        this.f14496.setProperty("arithmetic_engine", il2.getClass().getName());
    }

    public HashMap li(String str) {
        return new I1I(str).m9345IL();
    }

    public freemarker.template.ILil llliI() {
        freemarker.template.ILil iLil = this.f14481LlLiLL;
        return iLil != null ? iLil : this.f14488ill.llliI();
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final void m9323l() {
        this.f29446Liil1L1l = new LinkedHashMap(4);
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String m9324lliiI1() {
        String str = this.f14482iI1iI;
        return str != null ? str : this.f14488ill.m9324lliiI1();
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public String m93251() {
        if (this.f29441L1iI1) {
            return this.f14494i11i;
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.m93251();
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final void m93261iIl() {
        this.f29443LL = new ArrayList(4);
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public void mo9327IL1iLI(Locale locale) {
        NullArgumentException.check("locale", locale);
        this.f14480LlIl = locale;
        this.f14496.setProperty("locale", locale.toString());
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public void m9329IiIi(I11IIL1 i11iil1) {
        NullArgumentException.check("truncateBuiltinAlgorithm", i11iil1);
        this.f14490lIIiIlL = i11iil1;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public ArrayList m9330IillIi(String str) {
        return new I1I(str).Ilil();
    }

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public void mo9331IlL1ll1(String str) {
        NullArgumentException.check("timeFormat", str);
        this.f14491lliiI1 = str;
        this.f14496.setProperty("time_format", str);
    }

    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public TemplateException m9332L(String str) {
        return new UnknownSettingException(LLL(), str, mo9305L1l(str));
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public void m9333i(int i) {
        if (i >= 0 && i <= 2) {
            this.f14479LIl = Integer.valueOf(i);
            return;
        }
        throw new IllegalArgumentException("Unsupported \"classicCompatibility\": " + i);
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public String m9334i11LL(String str) {
        return this.f14496.getProperty(str);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public Object m9336iILLl(Object obj, I11 i11) {
        Object objIL1Iii;
        synchronized (this.f14478L11) {
            try {
                objIL1Iii = this.f14478L11.get(obj);
                if (objIL1Iii == null && !this.f14478L11.containsKey(obj)) {
                    objIL1Iii = i11.IL1Iii();
                    this.f14478L11.put(obj, objIL1Iii);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objIL1Iii;
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public void m9337ili(Map map) {
        NullArgumentException.check("map", map);
        synchronized (this) {
            try {
                LinkedHashMap linkedHashMap = this.f29446Liil1L1l;
                if (linkedHashMap != null) {
                    linkedHashMap.clear();
                }
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    if (!(key instanceof String)) {
                        throw new IllegalArgumentException("Key in Map wasn't a String, but a(n) " + key.getClass().getName() + mo.ono);
                    }
                    Object value = entry.getValue();
                    if (!(value instanceof String)) {
                        throw new IllegalArgumentException("Value in Map wasn't a String, but a(n) " + value.getClass().getName() + mo.ono);
                    }
                    m9322llL1ii((String) key, (String) value);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void mo9338lL(Environment environment) {
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            configurable.mo9338lL(environment);
        }
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public void mo9340llI11I(String str) {
        NullArgumentException.check("dateTimeFormat", str);
        this.f14482iI1iI = str;
        this.f14496.setProperty("datetime_format", str);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m9341l() {
        Boolean bool = this.f29452lL;
        if (bool != null) {
            return bool.booleanValue();
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.m9341l();
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public String m9342() {
        String str = this.f29449iIilII1;
        return str != null ? str : this.f14488ill.m9342();
    }

    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public void m9343l1L(boolean z) {
        InterfaceC3344ILl interfaceC3344ILl = this.f14486iiIIi11;
        if (interfaceC3344ILl instanceof iILLL1) {
            ((iILLL1) interfaceC3344ILl).m1774L1l(z);
            return;
        }
        throw new IllegalStateException("The value of the object_wrapper setting isn't a " + iILLL1.class.getName() + mo.ono);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public I1IL m9344(String str) {
        I1IL i1il;
        Map map = this.f29445LiL1;
        if (map != null && (i1il = (I1IL) map.get(str)) != null) {
            return i1il;
        }
        Configurable configurable = this.f14488ill;
        if (configurable != null) {
            return configurable.m9344(str);
        }
        return null;
    }

    public void IIi1II(boolean z) {
        Integer numValueOf = Integer.valueOf(z ? 1 : 0);
        this.f14479LIl = numValueOf;
        this.f14496.setProperty("classic_compatible", I11li1(numValueOf));
    }

    /* JADX INFO: renamed from: LIIl丨丨L, reason: contains not printable characters */
    public void mo9299LIIlL(boolean z) {
        this.f14483iIl1il = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public void m9301LL(boolean z) {
        this.f14489i1I1I1l = Boolean.valueOf(z);
    }

    public Object clone() {
        Configurable configurable = (Configurable) super.clone();
        if (this.f14496 != null) {
            configurable.f14496 = new Properties(this.f14496);
        }
        HashMap map = this.f14478L11;
        if (map != null) {
            configurable.f14478L11 = (HashMap) map.clone();
        }
        LinkedHashMap linkedHashMap = this.f29446Liil1L1l;
        if (linkedHashMap != null) {
            configurable.f29446Liil1L1l = (LinkedHashMap) linkedHashMap.clone();
        }
        ArrayList arrayList = this.f29443LL;
        if (arrayList != null) {
            configurable.f29443LL = (ArrayList) arrayList.clone();
        }
        return configurable;
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public void m9311iLiLI(boolean z) {
        this.f29452lL = Boolean.valueOf(z);
        this.f14496.setProperty("auto_flush", String.valueOf(z));
    }

    /* JADX INFO: renamed from: i丨1lL1l, reason: contains not printable characters */
    public final void m9317i1lL1l(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.length() != 0) {
                char cCharAt = str.charAt(0);
                if (cCharAt != '@') {
                    if (Character.isLetter(cCharAt)) {
                        for (int i = 1; i < str.length(); i++) {
                            if (!Character.isLetterOrDigit(str.charAt(i))) {
                                throw new IllegalArgumentException("Format name can only contain letters and digits: " + str);
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("Format name must start with letter: " + str);
                    }
                } else {
                    throw new IllegalArgumentException("Format names can't start with '@'. '@' is only used when referring to them from format strings. In: " + str);
                }
            } else {
                throw new IllegalArgumentException("Format names can't be 0 length");
            }
        }
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public void m9328ILI(boolean z) {
        this.f29450ill1LI1l = Boolean.valueOf(z);
        this.f14496.setProperty("api_builtin_enabled", String.valueOf(z));
    }

    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public void m9335iIIi1(boolean z) {
        this.f29451l1Lll = Boolean.valueOf(z);
        this.f14496.setProperty("show_error_tips", String.valueOf(z));
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public void mo9339li1Ii1i(boolean z) {
        this.f14495i11LL = Boolean.valueOf(z);
        this.f14496.setProperty("log_template_exceptions", String.valueOf(z));
    }

    public Configurable(Configurable configurable) {
        this.f14488ill = configurable;
        this.f14496 = new Properties(configurable.f14496);
        this.f14478L11 = new HashMap(0);
    }
}
