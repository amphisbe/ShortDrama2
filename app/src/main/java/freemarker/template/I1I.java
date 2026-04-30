package freemarker.template;

import IllIli1.L11I;
import IllIli1.l;
import IllIli1.lIlii;
import IllIli1.llL1ii;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.smartdigimkt.b0.a;
import com.thinkup.core.common.n.mo;
import freemarker.core.AbstractC3304lIliI;
import freemarker.core.BugException;
import freemarker.core.C1IlI;
import freemarker.core.C1l1;
import freemarker.core.C3250IlL;
import freemarker.core.C3270iL;
import freemarker.core.C3280ilL;
import freemarker.core.C3296lili;
import freemarker.core.C3327lI;
import freemarker.core.Configurable;
import freemarker.core.Environment;
import freemarker.core.I1LilL;
import freemarker.core.L11LlL;
import freemarker.core.LillIL;
import freemarker.core.UnregisteredOutputFormatException;
import freemarker.core.i1IlIiLI;
import freemarker.core.i1iIiI;
import freemarker.core.lIli1lL;
import freemarker.core.lL1lLI;
import freemarker.template.utility.NullArgumentException;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import li1.C1094;
import li1.C3661lIII;
import li1.IIi;
import li1.L1l;
import li1.LlLLL;
import li1.iILLl;
import li1.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I1I extends Configurable implements Cloneable, i1iIiI {

    /* JADX INFO: renamed from: IL1, reason: collision with root package name */
    public static final Map f29767IL1;

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public static final Version f15031IliLL1i;

    /* JADX INFO: renamed from: LIIl丨丨L, reason: contains not printable characters */
    public static final Version f15032LIIlL;

    /* JADX INFO: renamed from: LIiiILi, reason: collision with root package name */
    public static final Version f29768LIiiILi;

    /* JADX INFO: renamed from: LLi丨l, reason: contains not printable characters */
    public static final Version f15033LLil;

    /* JADX INFO: renamed from: Li, reason: collision with root package name */
    public static final Version f29769Li;

    /* JADX INFO: renamed from: Ll1, reason: collision with root package name */
    public static final Version f29770Ll1;

    /* JADX INFO: renamed from: Lli, reason: collision with root package name */
    public static final Version f29771Lli;

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public static volatile I1I f15035iL11ll;

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public static final boolean f15036ii1;

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public static final Object f15037iiLL;

    /* JADX INFO: renamed from: i丨1lL1l, reason: contains not printable characters */
    public static final String f15038i1lL1l;

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public static final Version f15040iLl;

    /* JADX INFO: renamed from: lIlIl, reason: collision with root package name */
    public static final Version f29773lIlIl;

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public static final Version f15041IiIi;

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public static final Version f15042IlL1ll1;

    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public static final Version f15043L;

    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public static final Version f15044iIIi1;

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public static final int f15045Lii;

    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public static final Version f15046l1L;

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public HashMap f15047I11IIi;

    /* JADX INFO: renamed from: IIi1II, reason: collision with root package name */
    public boolean f29774IIi1II;

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public boolean f15048IL11L;

    /* JADX INFO: renamed from: L1ii1, reason: collision with root package name */
    public boolean f29775L1ii1;

    /* JADX INFO: renamed from: L1li1, reason: collision with root package name */
    public boolean f29776L1li1;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public boolean f29777LII;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public int f29778LIlLi;

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public HashMap f15049LL;

    /* JADX INFO: renamed from: Li1l, reason: collision with root package name */
    public boolean f29779Li1l;

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public lIlii f15050Li1IL1;

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public int f15051iI1L1Ll;

    /* JADX INFO: renamed from: iIlL1, reason: collision with root package name */
    public int f29780iIlL1;

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public boolean f15052iLiLI;

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public Version f15053iil1;

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public boolean f15054iliiL;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public AbstractC3304lIliI f29781lI1I1;

    /* JADX INFO: renamed from: lLIL1, reason: collision with root package name */
    public int f29782lLIL1;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public Boolean f29783li;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public boolean f15055l;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public volatile boolean f150561iIl;

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public String f15057IL1iLI;

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public int f15058ILI;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public Map f15059IillIi;

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public boolean f15060i;

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public boolean f15061ili;

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public ConcurrentMap f15062li1Ii1i;

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public boolean f15063llI11I;

    /* JADX INFO: renamed from: lI11lLL, reason: collision with root package name */
    public static final iL.I1I f29772lI11lLL = iL.I1I.m10239il("freemarker.cache");

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public static final String[] f15039iLI = {"auto_escaping_policy", "cache_storage", "default_encoding", "fallback_on_null_loop_variable", "incompatible_improvements", "interpolation_syntax", "localized_lookup", "naming_convention", "output_format", "recognize_standard_file_extensions", "registered_custom_output_formats", "strict_syntax", "tab_size", "tag_syntax", "template_configurations", "template_loader", "template_lookup_strategy", "template_name_format", "template_update_delay", "whitespace_stripping"};

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public static final String[] f15034LllI11 = {"autoEscapingPolicy", "cacheStorage", "defaultEncoding", "fallbackOnNullLoopVariable", "incompatibleImprovements", "interpolationSyntax", "localizedLookup", "namingConvention", "outputFormat", "recognizeStandardFileExtensions", "registeredCustomOutputFormats", "strictSyntax", "tabSize", "tagSyntax", "templateConfigurations", "templateLoader", "templateLookupStrategy", "templateNameFormat", "templateUpdateDelay", "whitespaceStripping"};

    /* JADX INFO: renamed from: freemarker.template.I1I$I1I, reason: collision with other inner class name */
    public static class C1029I1I extends L11I {
    }

    public static class ILil extends llL1ii {
        public ILil() {
        }
    }

    public I1I() {
        this(f15043L);
    }

    public static boolean illl(Version version) {
        return true;
    }

    public static boolean l1ILIl(Version version) {
        return false;
    }

    public void I1II(IllIli1.iIlLiL iillil) throws Throwable {
        I1I i1i;
        synchronized (this) {
            try {
                try {
                    if (this.f15050Li1IL1.m1072lIiI() != iillil) {
                        IllIli1.ILil iLilM1071iILLL1 = this.f15050Li1IL1.m1071iILLL1();
                        IllIli1.llliI llliiM1067ILl = this.f15050Li1IL1.m1067ILl();
                        l lVarLil = this.f15050Li1IL1.Lil();
                        this.f15050Li1IL1.ILL();
                        i1i = this;
                        i1i.ii1(iillil, iLilM1071iILLL1, llliiM1067ILl, lVarLil, null);
                    } else {
                        i1i = this;
                    }
                    i1i.f15054iliiL = true;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public Template I1LilL(String str) {
        return L11LlL(str, null, null, null, true, false);
    }

    public IllIli1.ILil IliI() {
        synchronized (this) {
            try {
                lIlii lilii = this.f15050Li1IL1;
                if (lilii == null) {
                    return null;
                }
                return lilii.m1071iILLL1();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Template Li1iLi(String str, Locale locale) {
        return L11LlL(str, locale, null, null, true, false);
    }

    static {
        Date date;
        HashMap map = new HashMap();
        f29767IL1 = map;
        C1IlI c1IlI = C1IlI.f29691IL1Iii;
        map.put(c1IlI.ILil(), c1IlI);
        LillIL lillIL = LillIL.f29722IL1Iii;
        map.put(lillIL.ILil(), lillIL);
        C3270iL c3270iL = C3270iL.f29585ILil;
        map.put(c3270iL.ILil(), c3270iL);
        lL1lLI ll1lli = lL1lLI.f29659IL1Iii;
        map.put(ll1lli.ILil(), ll1lli);
        C3250IlL c3250IlL = C3250IlL.f29531IL1Iii;
        map.put(c3250IlL.ILil(), c3250IlL);
        C3296lili c3296lili = C3296lili.f29667IL1Iii;
        map.put(c3296lili.ILil(), c3296lili);
        I1LilL i1LilL = I1LilL.f29496IL1Iii;
        map.put(i1LilL.ILil(), i1LilL);
        C3327lI c3327lI = C3327lI.f29727IL1Iii;
        map.put(c3327lI.ILil(), c3327lI);
        C1l1 c1l1 = C1l1.f29762IL1Iii;
        map.put(c1l1.ILil(), c1l1);
        boolean z = false;
        Version version = new Version(2, 3, 0);
        f29770Ll1 = version;
        f29768LIiiILi = new Version(2, 3, 19);
        f29773lIlIl = new Version(2, 3, 20);
        f15044iIIi1 = new Version(2, 3, 21);
        f15046l1L = new Version(2, 3, 22);
        f15033LLil = new Version(2, 3, 23);
        f15042IlL1ll1 = new Version(2, 3, 24);
        f29771Lli = new Version(2, 3, 25);
        f15041IiIi = new Version(2, 3, 26);
        f29769Li = new Version(2, 3, 27);
        f15032LIIlL = new Version(2, 3, 28);
        f15031IliLL1i = new Version(2, 3, 29);
        f15043L = version;
        f15038i1lL1l = version.toString();
        f15045Lii = version.intValue();
        try {
            Properties propertiesM13075lIiI = lL.m13075lIiI(I1I.class, "/freemarker/version.properties");
            String strLLIIllII = LLIIllII(propertiesM13075lIiI, "version");
            String strLLIIllII2 = LLIIllII(propertiesM13075lIiI, "buildTimestamp");
            if (strLLIIllII2.endsWith("Z")) {
                strLLIIllII2 = strLLIIllII2.substring(0, strLLIIllII2.length() - 1) + "+0000";
            }
            try {
                date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(strLLIIllII2);
            } catch (ParseException unused) {
                date = null;
            }
            f15040iLl = new Version(strLLIIllII, Boolean.valueOf(LLIIllII(propertiesM13075lIiI, "isGAECompliant")), date);
            try {
                Class.forName("freemarker.core._2_4_OrLaterMarker");
            } catch (LinkageError unused2) {
            } catch (Throwable unused3) {
            }
            z = true;
            f15036ii1 = z;
            f15037iiLL = new Object();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load and parse /freemarker/version.properties", e);
        }
    }

    public I1I(Version version) {
        super(version);
        this.f15055l = true;
        this.f150561iIl = true;
        this.f29777LII = true;
        this.f29778LIlLi = 21;
        this.f29781lI1I1 = C1IlI.f29691IL1Iii;
        this.f15059IillIi = Collections.EMPTY_MAP;
        this.f29780iIlL1 = 1;
        this.f15058ILI = 20;
        this.f29782lLIL1 = 10;
        this.f15051iI1L1Ll = 8;
        this.f15052iLiLI = true;
        this.f15047I11IIi = new HashMap();
        this.f15049LL = null;
        this.f15057IL1iLI = l1L();
        this.f15062li1Ii1i = new ConcurrentHashMap();
        m9907Lii();
        NullArgumentException.check("incompatibleImprovements", version);
        this.f15053iil1 = version;
        m9916iiLL();
        m9920L1l();
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public static l m9898IiL(Version version) {
        return l.f21848IL1Iii;
    }

    public static freemarker.template.ILil IlILI(Version version) {
        return freemarker.template.ILil.f29789IL1Iii;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public static I1I m9899IlLLl() {
        I1I i1i;
        I1I i1i2 = f15035iL11ll;
        if (i1i2 != null) {
            return i1i2;
        }
        synchronized (f15037iiLL) {
            try {
                i1i = f15035iL11ll;
                if (i1i == null) {
                    i1i = new I1I();
                    f15035iL11ll = i1i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i1i;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public static llliI m9900IiILI(Version version) {
        return llliI.f29811I1I;
    }

    /* JADX INFO: renamed from: LI1丨l, reason: contains not printable characters */
    public static String m9901LI1l() {
        return f15040iLl.toString();
    }

    public static IllIli1.llliI LLii1I(Version version) {
        return IllIli1.llliI.f21840IL1Iii;
    }

    /* JADX INFO: renamed from: il1L丨, reason: contains not printable characters */
    public static Version m9904il1L() {
        return f15040iLl;
    }

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public static IllIli1.ILil m9905iLl(Version version, IllIli1.ILil iLil) {
        return iLil instanceof ILil ? iLil : new ILil();
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public static String m9906I() {
        return L1l.I1I("file.encoding", a.R1);
    }

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public static void m9907Lii() {
        if (f15036ii1) {
            throw new RuntimeException("Clashing FreeMarker versions (" + f15040iLl + " and some post-2.3.x) detected: found post-2.3.x class freemarker.core._2_4_OrLaterMarker. You probably have two different freemarker.jar-s in the classpath.");
        }
    }

    @Override // freemarker.core.i1iIiI
    public int I1I() {
        return this.f15051iI1L1Ll;
    }

    /* JADX INFO: renamed from: II丨丨1LL, reason: contains not printable characters */
    public void m9908II1LL() {
        if (this.f29774IIi1II) {
            mo9304LllI11(I1i1LL1());
            this.f29774IIi1II = false;
        }
    }

    @Override // freemarker.core.i1iIiI
    public boolean IL1Iii() {
        Boolean bool = this.f29783li;
        return bool == null ? this.f15053iil1.intValue() >= IIiI.f15068iILLL1 : bool.booleanValue();
    }

    @Override // freemarker.core.i1iIiI
    public boolean ILil() {
        return this.f29777LII;
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public Set m9909IiLi() {
        return new HashSet(this.f15047I11IIi.keySet());
    }

    @Override // freemarker.core.i1iIiI
    public int Ilil() {
        return this.f29782lLIL1;
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: I丨L */
    public Version mo9490IL() {
        return this.f15053iil1;
    }

    public Template L11LlL(String str, Locale locale, Object obj, String str2, boolean z, boolean z2) throws TemplateNotFoundException {
        String str3;
        String str4;
        String str5;
        String str6;
        String string;
        if (locale == null) {
            locale = iI();
        }
        Locale locale2 = locale;
        if (str2 == null) {
            str2 = m9925LllL(locale2);
        }
        lIlii.I1I i1iM1076il = this.f15050Li1IL1.m1076il(str, locale2, obj, str2, z);
        Template templateI1I = i1iM1076il.I1I();
        if (templateI1I != null) {
            return templateI1I;
        }
        if (z2) {
            return null;
        }
        IllIli1.iIlLiL iillilLILi1lLl = lILi1lLl();
        if (iillilLILi1lLl == null) {
            string = "Don't know where to load template " + IIi.llI(str) + " from because the \"template_loader\" FreeMarker setting wasn't set (Configuration.setTemplateLoader), so it's null.";
        } else {
            String strIL1Iii = i1iM1076il.IL1Iii();
            String strILil = i1iM1076il.ILil();
            IllIli1.llliI llliiLLI = LLI();
            StringBuilder sb = new StringBuilder();
            sb.append("Template not found for name ");
            sb.append(IIi.llI(str));
            String str7 = "";
            if (strIL1Iii == null || str == null || m9923I11(str).equals(strIL1Iii)) {
                str3 = "";
            } else {
                str3 = " (normalized: " + IIi.llI(strIL1Iii) + ")";
            }
            sb.append(str3);
            if (obj != null) {
                str4 = " and custom lookup condition " + IIi.m13058(obj);
            } else {
                str4 = "";
            }
            sb.append(str4);
            sb.append(mo.ono);
            if (strILil != null) {
                str5 = "\nReason given: " + m9921iIli1(strILil);
            } else {
                str5 = "";
            }
            sb.append(str5);
            sb.append("\nThe name was interpreted by this TemplateLoader: ");
            sb.append(IIi.m13043iiIIi11(iillilLILi1lLl));
            sb.append(mo.ono);
            if (m99221(llliiLLI)) {
                str6 = "";
            } else {
                str6 = "\n(Before that, the name was possibly changed by this lookup strategy: " + IIi.m13043iiIIi11(llliiLLI) + ".)";
            }
            sb.append(str6);
            sb.append(!this.f15054iliiL ? "\nWarning: The \"template_loader\" FreeMarker setting wasn't set (Configuration.setTemplateLoader), and using the default value is most certainly not intended and dangerous, and can be the cause of this error." : "");
            if (strILil == null && str.indexOf(92) != -1) {
                str7 = "\nWarning: The name contains backslash (\"\\\") instead of slash (\"/\"); template names should use slash only.";
            }
            sb.append(str7);
            string = sb.toString();
        }
        String strIL1Iii2 = i1iM1076il.IL1Iii();
        if (strIL1Iii2 == null) {
            strIL1Iii2 = str;
        }
        throw new TemplateNotFoundException(strIL1Iii2, obj, string);
    }

    /* JADX INFO: renamed from: LI丨I1, reason: contains not printable characters */
    public void m9911LII1(Class cls, String str) throws Throwable {
        I1II(new IllIli1.I1I(cls, str));
    }

    public IllIli1.llliI LLI() {
        lIlii lilii = this.f15050Li1IL1;
        if (lilii == null) {
            return null;
        }
        return lilii.m1067ILl();
    }

    public L111 LLlIiil(String str) {
        return (L111) this.f15047I11IIi.get(str);
    }

    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public boolean m9912Lii1ii() {
        return this.f15061ili;
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: L丨1l */
    public String mo9305L1l(String str) {
        return (CreativeInfoManager.b.equals(str) || "charset".equals(str) || "default_charset".equals(str)) ? "default_encoding" : "defaultCharset".equals(str) ? "defaultEncoding" : super.mo9305L1l(str);
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public boolean mo9491L11I() {
        return this.f15055l;
    }

    @Override // freemarker.core.i1iIiI
    public AbstractC3304lIliI getOutputFormat() {
        return this.f29781lI1I1;
    }

    /* JADX INFO: renamed from: iIi丨, reason: contains not printable characters */
    public void m9914iIi() {
        if (this.f15060i) {
            mo9300LLil(LI1());
            this.f15060i = false;
        }
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: iIl1il丨 */
    public Set mo9309iIl1il(boolean z) {
        return new lIli1lL(super.mo9309iIl1il(z), new C3280ilL(z ? f15034LllI11 : f15039iLI));
    }

    public final void ii1(IllIli1.iIlLiL iillil, IllIli1.ILil iLil, IllIli1.llliI lllii, l lVar, IllIli1.iIi1 iii1) {
        lIlii lilii = this.f15050Li1IL1;
        lIlii lilii2 = new lIlii(iillil, iLil, lllii, lVar, iii1, this);
        this.f15050Li1IL1 = lilii2;
        lilii2.m1068IL();
        this.f15050Li1IL1.I11li1(lilii.m1069IiL());
        this.f15050Li1IL1.m1077lL(this.f150561iIl);
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public final void m9916iiLL() {
        lIlii lilii = new lIlii(m9924IiL(), i1iL1(), m9910IlILil(), Ili(), null, this);
        this.f15050Li1IL1 = lilii;
        lilii.m1068IL();
        this.f15050Li1IL1.I11li1(5000L);
    }

    public boolean lILIlI() {
        return this.f15052iLiLI;
    }

    public IllIli1.iIlLiL lILi1lLl() {
        lIlii lilii = this.f15050Li1IL1;
        if (lilii == null) {
            return null;
        }
        return lilii.m1072lIiI();
    }

    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    public l m9917lIiILl1() {
        lIlii lilii = this.f15050Li1IL1;
        if (lilii == null) {
            return null;
        }
        return lilii.Lil();
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: lIi丨I */
    public int mo9492lIiI() {
        return this.f15058ILI;
    }

    /* JADX INFO: renamed from: li丨lI丨1, reason: contains not printable characters */
    public void m9918lilI1() {
        if (this.f29776L1li1) {
            mo9307iI1L1Ll(l11());
            this.f29776L1li1 = false;
        }
    }

    /* JADX INFO: renamed from: llL丨1, reason: contains not printable characters */
    public final void m9919llL1() {
        HashMap map = this.f15049LL;
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            this.f15047I11IIi.put(str, value instanceof L111 ? (L111) value : lL().ILil(value));
        }
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: l丨Li1LL */
    public int mo9493lLi1LL() {
        return this.f29780iIlL1;
    }

    /* JADX INFO: renamed from: 丨L1l, reason: contains not printable characters */
    public final void m9920L1l() {
        this.f15047I11IIi.put("capture_output", new li1.I11li1());
        this.f15047I11IIi.put("compress", iILLl.f17025);
        this.f15047I11IIi.put("html_escape", new LlLLL());
        this.f15047I11IIi.put("normalize_newlines", new C3661lIII());
        this.f15047I11IIi.put("xml_escape", new C1094());
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public final String m9921iIli1(String str) {
        char cCharAt;
        if (str == null || str.length() == 0 || (cCharAt = str.charAt(str.length() - 1)) == '.' || cCharAt == '!' || cCharAt == '?') {
            return str;
        }
        return str + mo.ono;
    }

    @Override // freemarker.core.i1iIiI
    /* JADX INFO: renamed from: 丨il */
    public int mo9494il() {
        return this.f29778LIlLi;
    }

    /* JADX INFO: renamed from: 丨丨1, reason: contains not printable characters */
    public final boolean m99221(IllIli1.llliI lllii) {
        return lllii == IllIli1.llliI.f21840IL1Iii;
    }

    /* JADX INFO: renamed from: 丨丨I11, reason: contains not printable characters */
    public final String m9923I11(String str) {
        return str.startsWith("/") ? str.substring(1) : str;
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public String m9925LllL(Locale locale) {
        if (this.f15062li1Ii1i.isEmpty()) {
            return this.f15057IL1iLI;
        }
        NullArgumentException.check("locale", locale);
        String str = (String) this.f15062li1Ii1i.get(locale.toString());
        if (str == null) {
            if (locale.getVariant().length() > 0) {
                String str2 = (String) this.f15062li1Ii1i.get(new Locale(locale.getLanguage(), locale.getCountry()).toString());
                if (str2 != null) {
                    this.f15062li1Ii1i.put(locale.toString(), str2);
                }
            }
            str = (String) this.f15062li1Ii1i.get(locale.getLanguage());
            if (str != null) {
                this.f15062li1Ii1i.put(locale.toString(), str);
            }
        }
        return str != null ? str : this.f15057IL1iLI;
    }

    public static TimeZone LIIIiI() {
        return TimeZone.getDefault();
    }

    public static Locale LIlIlIL() {
        return Locale.getDefault();
    }

    public static String LLIIllII(Properties properties, String str) {
        String property = properties.getProperty(str);
        if (property != null) {
            return property;
        }
        throw new RuntimeException("Version file is corrupt: \"" + str + "\" property is missing.");
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public static InterfaceC3344ILl m9902iIL(Version version) {
        if (version.intValue() < IIiI.f15064IL) {
            return InterfaceC3344ILl.f29793ILil;
        }
        return new lLi1LL(version).I11L();
    }

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public static IllIli1.iIlLiL m9903ii1(Version version, IllIli1.iIlLiL iillil) {
        if (version.intValue() < IIiI.f15064IL) {
            if (iillil instanceof C1029I1I) {
                return iillil;
            }
            try {
                return new C1029I1I();
            } catch (Exception e) {
                f29772lI11lLL.mo102491("Couldn't create legacy default TemplateLoader which accesses the current directory. (Use new Configuration(Configuration.VERSION_2_3_21) or higher to avoid this.)", e);
            }
        }
        return null;
    }

    public static String l1L() {
        return m9906I();
    }

    public void I1i(File file) throws Throwable {
        IllIli1.iIlLiL iillilLILi1lLl = lILi1lLl();
        if ((iillilLILi1lLl instanceof L11I) && ((L11I) iillilLILi1lLl).f21813IL1Iii.getCanonicalPath().equals(file.getCanonicalPath())) {
            return;
        }
        I1II(new L11I(file));
    }

    public final InterfaceC3344ILl I1i1LL1() {
        return m9902iIL(mo9490IL());
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public final IllIli1.llliI m9910IlILil() {
        return LLii1I(mo9490IL());
    }

    public final l Ili() {
        return m9898IiL(mo9490IL());
    }

    public final llliI LI1() {
        return m9900IiILI(mo9490IL());
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: LIIl丨丨L */
    public void mo9299LIIlL(boolean z) {
        super.mo9299LIIlL(z);
        this.f29775L1ii1 = true;
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: LLi丨l */
    public void mo9300LLil(llliI lllii) {
        super.mo9300LLil(lllii);
        this.f15060i = true;
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public final void m9913LilI(Environment environment, Template template) {
        List<String> listM9298L111 = template.m9298L111();
        List listM9298L1112 = environment.m9298L111();
        for (String str : m9298L111()) {
            if (listM9298L111 == null || !listM9298L111.contains(str)) {
                if (listM9298L1112 == null || !listM9298L1112.contains(str)) {
                    environment.Ii1I1LlI(Li1iLi(str, environment.iI()));
                }
            }
        }
        if (listM9298L111 != null) {
            for (String str2 : listM9298L111) {
                if (listM9298L1112 == null || !listM9298L1112.contains(str2)) {
                    environment.Ii1I1LlI(Li1iLi(str2, environment.iI()));
                }
            }
        }
        if (listM9298L1112 != null) {
            Iterator it = listM9298L1112.iterator();
            while (it.hasNext()) {
                environment.Ii1I1LlI(Li1iLi((String) it.next(), environment.iI()));
            }
        }
    }

    @Override // freemarker.core.Configurable
    public void Lli(TimeZone timeZone) {
        super.Lli(timeZone);
        this.f15063llI11I = true;
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: Lll丨I11 */
    public void mo9304LllI11(InterfaceC3344ILl interfaceC3344ILl) {
        InterfaceC3344ILl interfaceC3344ILlLL = lL();
        super.mo9304LllI11(interfaceC3344ILl);
        this.f29774IIi1II = true;
        if (interfaceC3344ILl != interfaceC3344ILlLL) {
            try {
                m9919llL1();
            } catch (TemplateModelException e) {
                throw new RuntimeException("Failed to re-wrap earliearly set shared variables with the newly set object wrapper", e);
            }
        }
    }

    @Override // freemarker.core.Configurable
    public Object clone() {
        try {
            I1I i1i = (I1I) super.clone();
            i1i.f15047I11IIi = new HashMap(this.f15047I11IIi);
            i1i.f15062li1Ii1i = new ConcurrentHashMap(this.f15062li1Ii1i);
            IllIli1.iIlLiL iillilM1072lIiI = this.f15050Li1IL1.m1072lIiI();
            IllIli1.ILil iLilM1071iILLL1 = this.f15050Li1IL1.m1071iILLL1();
            IllIli1.llliI llliiM1067ILl = this.f15050Li1IL1.m1067ILl();
            l lVarLil = this.f15050Li1IL1.Lil();
            this.f15050Li1IL1.ILL();
            i1i.ii1(iillilM1072lIiI, iLilM1071iILLL1, llliiM1067ILl, lVarLil, null);
            return i1i;
        } catch (CloneNotSupportedException e) {
            throw new BugException("Cloning failed", e);
        }
    }

    public final IllIli1.ILil i1iL1() {
        return m9905iLl(mo9490IL(), IliI());
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: iI1L1丨Ll */
    public void mo9307iI1L1Ll(freemarker.template.ILil iLil) {
        super.mo9307iI1L1Ll(iLil);
        this.f29776L1li1 = true;
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public final void m9915iL11ll(Environment environment, Template template) {
        boolean zM9314ili11;
        Map mapM9306LlLLL = environment.m9306LlLLL();
        Map mapM9306LlLLL2 = template.m9306LlLLL();
        if (environment.m9294ILLIi() != null) {
            zM9314ili11 = environment.m9294ILLIi().booleanValue();
        } else {
            zM9314ili11 = environment.m9314ili11();
        }
        for (Map.Entry entry : m9306LlLLL().entrySet()) {
            String str = (String) entry.getKey();
            if (mapM9306LlLLL2 == null || !mapM9306LlLLL2.containsKey(str)) {
                if (mapM9306LlLLL == null || !mapM9306LlLLL.containsKey(str)) {
                    environment.Ii11i((String) entry.getValue(), str, zM9314ili11);
                }
            }
        }
        if (mapM9306LlLLL2 != null) {
            for (Map.Entry entry2 : mapM9306LlLLL2.entrySet()) {
                String str2 = (String) entry2.getKey();
                if (mapM9306LlLLL == null || !mapM9306LlLLL.containsKey(str2)) {
                    environment.Ii11i((String) entry2.getValue(), str2, zM9314ili11);
                }
            }
        }
        if (mapM9306LlLLL != null) {
            for (Map.Entry entry3 : mapM9306LlLLL.entrySet()) {
                environment.Ii11i((String) entry3.getValue(), (String) entry3.getKey(), zM9314ili11);
            }
        }
    }

    public AbstractC3304lIliI il(String str) throws UnregisteredOutputFormatException {
        if (str.length() != 0) {
            boolean z = true;
            if (str.charAt(str.length() - 1) == '}') {
                int iIndexOf = str.indexOf(123);
                if (iIndexOf != -1) {
                    return new L11LlL(str, lLi(str.substring(0, iIndexOf)), lLi(str.substring(iIndexOf + 1, str.length() - 1)));
                }
                throw new IllegalArgumentException("Missing opening '{' in: " + str);
            }
            AbstractC3304lIliI abstractC3304lIliI = (AbstractC3304lIliI) this.f15059IillIi.get(str);
            if (abstractC3304lIliI != null) {
                return abstractC3304lIliI;
            }
            Map map = f29767IL1;
            AbstractC3304lIliI abstractC3304lIliI2 = (AbstractC3304lIliI) map.get(str);
            if (abstractC3304lIliI2 == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unregistered output format name, ");
                sb.append(IIi.llI(str));
                sb.append(". The output formats registered in the Configuration are: ");
                TreeSet<String> treeSet = new TreeSet();
                treeSet.addAll(map.keySet());
                treeSet.addAll(this.f15059IillIi.keySet());
                for (String str2 : treeSet) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(IIi.llI(str2));
                }
                throw new UnregisteredOutputFormatException(sb.toString());
            }
            return abstractC3304lIliI2;
        }
        throw new IllegalArgumentException("0-length format name");
    }

    public final freemarker.template.ILil l11() {
        return IlILI(mo9490IL());
    }

    public final i1IlIiLI lLi(String str) throws UnregisteredOutputFormatException {
        AbstractC3304lIliI abstractC3304lIliIIl = il(str);
        if (abstractC3304lIliIIl instanceof i1IlIiLI) {
            return (i1IlIiLI) abstractC3304lIliIIl;
        }
        throw new IllegalArgumentException("The \"" + str + "\" output format can't be used in ...{...} expression, because it's not a markup format.");
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: 丨IL1i丨LI */
    public void mo9327IL1iLI(Locale locale) {
        super.mo9327IL1iLI(locale);
        this.f29779Li1l = true;
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: 丨lL */
    public void mo9338lL(Environment environment) {
        Template templateM9407I11 = environment.m9407I11();
        m9915iL11ll(environment, templateM9407I11);
        m9913LilI(environment, templateM9407I11);
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: 丨li1Ii1i */
    public void mo9339li1Ii1i(boolean z) {
        super.mo9339li1Ii1i(z);
        this.f15048IL11L = true;
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public final IllIli1.iIlLiL m9924IiL() {
        return m9903ii1(mo9490IL(), lILi1lLl());
    }
}
