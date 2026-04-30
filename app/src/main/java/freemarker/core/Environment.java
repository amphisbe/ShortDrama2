package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.core.C3314L1;
import freemarker.core.LLIl11l;
import freemarker.core.LLIl11l.IL1Iii;
import freemarker.core.ReturnInstruction;
import freemarker.core.lIiI;
import freemarker.template.C1;
import freemarker.template.IIiI;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC1031;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.L1l;
import freemarker.template.LIll;
import freemarker.template.LlLLL;
import freemarker.template.SimpleHash;
import freemarker.template.SimpleSequence;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import freemarker.template.utility.DateUtil;
import freemarker.template.utility.UndeclaredThrowableException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.Collator;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import li1.IIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Environment extends Configurable {

    /* JADX INFO: renamed from: Li, reason: collision with root package name */
    public static final Writer f29458Li;

    /* JADX INFO: renamed from: Lli, reason: collision with root package name */
    public static final DecimalFormat f29459Lli;

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public static final L111[] f14498IiIi;

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public Throwable f14501I11IIi;

    /* JADX INFO: renamed from: IIi1II, reason: collision with root package name */
    public LliLiLl f29460IIi1II;

    /* JADX INFO: renamed from: IL1, reason: collision with root package name */
    public String f29461IL1;

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public Namespace f14502IL11L;

    /* JADX INFO: renamed from: L1ii1, reason: collision with root package name */
    public HashMap f29462L1ii1;

    /* JADX INFO: renamed from: L1li1, reason: collision with root package name */
    public Namespace f29463L1li1;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public final l f29464LII;

    /* JADX INFO: renamed from: LIiiILi, reason: collision with root package name */
    public boolean f29465LIiiILi;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public LLil1iI[] f29466LIlLi;

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public L111 f14503LL;

    /* JADX INFO: renamed from: Li1l, reason: collision with root package name */
    public Configurable f29467Li1l;

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public Writer f14504Li1IL1;

    /* JADX INFO: renamed from: Ll1, reason: collision with root package name */
    public String f29468Ll1;

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public String f14505LllI11;

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public NumberFormat f14506iI1L1Ll;

    /* JADX INFO: renamed from: iIlL1, reason: collision with root package name */
    public LLi1[] f29469iIlL1;

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public DateUtil.ILil f14507iLiLI;

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public Map f14508iil1;

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public LLIl11l.IL1Iii f14509iliiL;

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public int f14510iLI;

    /* JADX INFO: renamed from: lI11lLL, reason: collision with root package name */
    public InterfaceC3345ill f29470lI11lLL;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public int f29471lI1I1;

    /* JADX INFO: renamed from: lIlIl, reason: collision with root package name */
    public boolean f29472lIlIl;

    /* JADX INFO: renamed from: lLIL1, reason: collision with root package name */
    public Boolean f29473lLIL1;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public final ArrayList f29474li;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final freemarker.template.I1I f14511l;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final boolean f145121iIl;

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public HashMap f14513IL1iLI;

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public HashMap[] f14514ILI;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public I1ILII1 f14515IillIi;

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public final Namespace f14516i;

    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public IdentityHashMap f14517iIIi1;

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public Collator f14518ili;

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public L1l f14519li1Ii1i;

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public boolean f14520llI11I;

    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public static final ThreadLocal f14500l1L = new ThreadLocal();

    /* JADX INFO: renamed from: LLi丨l, reason: contains not printable characters */
    public static final iL.I1I f14497LLil = iL.I1I.m10239il("freemarker.runtime");

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public static final iL.I1I f14499IlL1ll1 = iL.I1I.m10239il("freemarker.runtime.attempt");

    public class I1I implements l {
        @Override // freemarker.template.l
        public boolean isEmpty() {
            return false;
        }

        public I1I() {
        }

        @Override // freemarker.template.l
        public L111 get(String str) throws TemplateModelException {
            L111 l111 = Environment.this.f29464LII.get(str);
            return l111 != null ? l111 : Environment.this.f14511l.LLlIiil(str);
        }
    }

    public class IL1Iii implements LiiLIiIL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ List f29476IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ L111[] f29477ILil;

        public IL1Iii(List list, L111[] l111Arr) {
            this.f29476IL1Iii = list;
            this.f29477ILil = l111Arr;
        }

        @Override // freemarker.core.LiiLIiIL
        public Collection IL1Iii() {
            return this.f29476IL1Iii;
        }

        @Override // freemarker.core.LiiLIiIL
        public L111 ILil(String str) {
            int iIndexOf = this.f29476IL1Iii.indexOf(str);
            if (iIndexOf != -1) {
                return this.f29477ILil[iIndexOf];
            }
            return null;
        }
    }

    public class ILil implements LlLLL {
        @Override // freemarker.template.l
        public boolean isEmpty() {
            return false;
        }

        public ILil() {
        }

        @Override // freemarker.template.l
        public L111 get(String str) throws TemplateModelException {
            L111 l111 = Environment.this.f29464LII.get(str);
            return l111 != null ? l111 : Environment.this.f14511l.LLlIiil(str);
        }

        @Override // freemarker.template.LlLLL
        public freemarker.template.iIi1 keys() {
            return ((LlLLL) Environment.this.f29464LII).keys();
        }

        @Override // freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
        public int size() {
            return ((LlLLL) Environment.this.f29464LII).size();
        }

        @Override // freemarker.template.LlLLL
        public freemarker.template.iIi1 values() {
            return ((LlLLL) Environment.this.f29464LII).values();
        }
    }

    /* JADX INFO: renamed from: freemarker.core.Environment$I丨L, reason: invalid class name */
    public class IL implements l {
        @Override // freemarker.template.l
        public boolean isEmpty() {
            return false;
        }

        public IL() {
        }

        @Override // freemarker.template.l
        public L111 get(String str) throws TemplateModelException {
            L111 l111 = Environment.this.f14502IL11L.get(str);
            if (l111 == null) {
                l111 = Environment.this.f29464LII.get(str);
            }
            return l111 == null ? Environment.this.f14511l.LLlIiil(str) : l111;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.Environment$I丨iL, reason: invalid class name */
    public class IiL extends Namespace {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public iILLL1 f14524IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final String f14525L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final Object f14526LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f14527ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Locale f14529;

        public /* synthetic */ IiL(Environment environment, String str, IL1Iii iL1Iii) {
            this(str);
        }

        @Override // freemarker.template.SimpleHash
        public void put(String str, Object obj) {
            m9413lLi1LL();
            super.put(str, obj);
        }

        public IiL(String str) {
            super(null);
            this.f14524IIiI = iILLL1.UNINITIALIZED;
            this.f14527ill = str;
            this.f14529 = Environment.this.iI();
            this.f14525L11 = Environment.this.lILi1lLl();
            this.f14526LlIl = Environment.this.L11LlL();
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m9411IiL() {
            setTemplate(Environment.this.f14511l.L11LlL(this.f14527ill, this.f14529, this.f14526LlIl, this.f14525L11, true, false));
            Locale localeII = Environment.this.iI();
            try {
                Environment.this.mo9327IL1iLI(this.f14529);
                Environment.this.iiLIL(this, getTemplate());
            } finally {
                Environment.this.mo9327IL1iLI(localeII);
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m9412iILLL1() throws TemplateModelException {
            iILLL1 iilll1;
            iILLL1 iilll12 = this.f14524IIiI;
            iILLL1 iilll13 = iILLL1.INITIALIZED;
            if (iilll12 == iilll13 || iilll12 == (iilll1 = iILLL1.INITIALIZING)) {
                return;
            }
            if (iilll12 == iILLL1.FAILED) {
                throw new TemplateModelException("Lazy initialization of the imported namespace for " + IIi.llI(this.f14527ill) + " has already failed earlier; won't retry it.");
            }
            try {
                try {
                    this.f14524IIiI = iilll1;
                    m9411IiL();
                    this.f14524IIiI = iilll13;
                } catch (Exception e) {
                    throw new TemplateModelException("Lazy initialization of the imported namespace for " + IIi.llI(this.f14527ill) + " has failed; see cause exception", e);
                }
            } catch (Throwable th) {
                if (this.f14524IIiI != iILLL1.INITIALIZED) {
                    this.f14524IIiI = iILLL1.FAILED;
                }
                throw th;
            }
        }

        @Override // freemarker.template.SimpleHash
        public boolean containsKey(String str) {
            m9413lLi1LL();
            return super.containsKey(str);
        }

        @Override // freemarker.template.SimpleHash
        public Map copyMap(Map map) {
            m9413lLi1LL();
            return super.copyMap(map);
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.l
        public L111 get(String str) throws TemplateModelException {
            m9412iILLL1();
            return super.get(str);
        }

        @Override // freemarker.core.Environment.Namespace
        public Template getTemplate() {
            m9413lLi1LL();
            return super.getTemplate();
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.l
        public boolean isEmpty() {
            m9413lLi1LL();
            return super.isEmpty();
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.C1
        public C1.ILil keyValuePairIterator() {
            m9413lLi1LL();
            return super.keyValuePairIterator();
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.LlLLL
        public freemarker.template.iIi1 keys() {
            m9413lLi1LL();
            return super.keys();
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m9413lLi1LL() {
            try {
                m9412iILLL1();
            } catch (TemplateModelException e) {
                throw new RuntimeException(e.getMessage(), e.getCause());
            }
        }

        @Override // freemarker.template.SimpleHash
        public void put(String str, boolean z) {
            m9413lLi1LL();
            super.put(str, z);
        }

        @Override // freemarker.template.SimpleHash
        public void putAll(Map map) {
            m9413lLi1LL();
            super.putAll(map);
        }

        @Override // freemarker.template.SimpleHash
        public void remove(String str) {
            m9413lLi1LL();
            super.remove(str);
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
        public int size() {
            m9413lLi1LL();
            return super.size();
        }

        @Override // freemarker.template.SimpleHash
        public Map toMap() throws TemplateModelException {
            m9412iILLL1();
            return super.toMap();
        }

        @Override // freemarker.template.SimpleHash
        public String toString() {
            m9413lLi1LL();
            return super.toString();
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.LlLLL
        public freemarker.template.iIi1 values() {
            m9413lLi1LL();
            return super.values();
        }
    }

    /* JADX INFO: renamed from: freemarker.core.Environment$L丨1丨1丨I, reason: invalid class name */
    public static class L11I implements LiiLIiIL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f29478IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final L111 f29479ILil;

        @Override // freemarker.core.LiiLIiIL
        public Collection IL1Iii() {
            return Collections.singleton(this.f29478IL1Iii);
        }

        @Override // freemarker.core.LiiLIiIL
        public L111 ILil(String str) {
            if (str.equals(this.f29478IL1Iii)) {
                return this.f29479ILil;
            }
            return null;
        }

        public L11I(String str, L111 l111) {
            this.f29478IL1Iii = str;
            this.f29479ILil = l111;
        }
    }

    public class Namespace extends SimpleHash {
        private Template template;

        public Namespace() {
            this.template = Environment.this.LiiLI();
        }

        public Template getTemplate() {
            Template template = this.template;
            return template == null ? Environment.this.LiiLI() : template;
        }

        public void setTemplate(Template template) {
            this.template = template;
        }

        public Namespace(Template template) {
            this.template = template;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.Environment$iI丨LLL1, reason: invalid class name */
    public enum iILLL1 {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZED,
        FAILED
    }

    /* JADX INFO: renamed from: freemarker.core.Environment$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends Writer implements AutoCloseable {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            if (i2 > 0) {
                throw new IOException("This transform does not allow nested content.");
            }
        }
    }

    /* JADX INFO: renamed from: freemarker.core.Environment$丨il, reason: invalid class name and case insensitive filesystem */
    public final class C3236il implements freemarker.template.lL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final LLil1iI[] f29480IL1Iii;

        public /* synthetic */ C3236il(Environment environment, LLil1iI[] lLil1iIArr, IL1Iii iL1Iii) {
            this(lLil1iIArr);
        }

        public C3236il(LLil1iI[] lLil1iIArr) {
            this.f29480IL1Iii = lLil1iIArr;
        }
    }

    public Namespace I1Iili1(Template template, String str) {
        return Ii(null, template, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.template.L111 I1i(freemarker.core.Environment.Namespace r5, java.lang.String r6, java.lang.String r7) throws freemarker.template.TemplateModelException {
        /*
            r4 = this;
            r0 = 0
            if (r7 != 0) goto L11
            freemarker.template.L11丨丨丨1 r5 = r5.get(r6)
            boolean r6 = r5 instanceof freemarker.core.LLIl11l
            if (r6 != 0) goto L10
            boolean r6 = r5 instanceof freemarker.template.InterfaceC1031
            if (r6 != 0) goto L10
            return r0
        L10:
            return r5
        L11:
            freemarker.template.Template r1 = r5.getTemplate()
            java.lang.String r2 = r1.m9947iIL(r7)
            if (r2 != 0) goto L1c
            return r0
        L1c:
            int r3 = r2.length()
            if (r3 <= 0) goto L44
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r2)
            java.lang.String r1 = ":"
            r7.append(r1)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            freemarker.template.L11丨丨丨1 r5 = r5.get(r6)
            boolean r6 = r5 instanceof freemarker.core.LLIl11l
            if (r6 != 0) goto L43
            boolean r6 = r5 instanceof freemarker.template.InterfaceC1031
            if (r6 != 0) goto L43
            return r0
        L43:
            return r5
        L44:
            int r2 = r7.length()
            if (r2 != 0) goto L67
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "N:"
            r2.append(r3)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            freemarker.template.L11丨丨丨1 r2 = r5.get(r2)
            boolean r3 = r2 instanceof freemarker.core.LLIl11l
            if (r3 != 0) goto L68
            boolean r3 = r2 instanceof freemarker.template.InterfaceC1031
            if (r3 != 0) goto L68
        L67:
            r2 = r0
        L68:
            java.lang.String r1 = r1.IlILI()
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L90
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r1 = "D:"
            r7.append(r1)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            freemarker.template.L11丨丨丨1 r2 = r5.get(r7)
            boolean r7 = r2 instanceof freemarker.core.LLIl11l
            if (r7 != 0) goto L90
            boolean r7 = r2 instanceof freemarker.template.InterfaceC1031
            if (r7 != 0) goto L90
            r2 = r0
        L90:
            if (r2 != 0) goto La0
            freemarker.template.L11丨丨丨1 r5 = r5.get(r6)
            boolean r6 = r5 instanceof freemarker.core.LLIl11l
            if (r6 != 0) goto L9f
            boolean r6 = r5 instanceof freemarker.template.InterfaceC1031
            if (r6 != 0) goto L9f
            return r0
        L9f:
            return r5
        La0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.Environment.I1i(freemarker.core.Environment$Namespace, java.lang.String, java.lang.String):freemarker.template.L11丨丨丨1");
    }

    public I1ILII1 IL(String str) {
        return liIi(str, true);
    }

    @Override // freemarker.core.Configurable
    public void IL1(String str) {
        this.f29465LIiiILi = false;
        super.IL1(str);
    }

    public Namespace Ii11i(String str, String str2, boolean z) {
        return z ? Ii(str, null, str2) : Ii(null, m9383l1iII(str), str2);
    }

    public L111 IlLLII1I(Environment environment, LLIl11l lLIl11l, List list, ilI1ILI ili1ili) throws Throwable {
        Environment environment2;
        environment.m9397L(null);
        if (!lLIl11l.m9518llI11I()) {
            throw new _MiscTemplateException(environment, "A macro cannot be called in an expression. (Functions can be.)");
        }
        Writer writerM9359II1LL = environment.m9359II1LL();
        try {
            environment.m9364I1L(li1.LL1IL.f17008ill);
            environment2 = environment;
        } catch (IOException e) {
            e = e;
            environment2 = environment;
        } catch (Throwable th) {
            th = th;
            environment2 = environment;
            Throwable th2 = th;
            environment2.m9364I1L(writerM9359II1LL);
            throw th2;
        }
        try {
            try {
                environment2.lI(lLIl11l, null, list, null, ili1ili);
                environment2.m9364I1L(writerM9359II1LL);
                return environment2.m9378il1L();
            } catch (Throwable th3) {
                th = th3;
                Throwable th22 = th;
                environment2.m9364I1L(writerM9359II1LL);
                throw th22;
            }
        } catch (IOException e2) {
            e = e2;
            throw new TemplateException("Unexpected exception during function execution", (Exception) e, environment2);
        }
    }

    public final void IliI() {
        this.f14508iil1 = null;
        this.f14515IillIi = null;
        this.f29469iIlL1 = null;
        this.f14514ILI = null;
        this.f14518ili = null;
        this.f29468Ll1 = null;
        this.f29465LIiiILi = false;
    }

    public Template Ilii(String str, String str2, boolean z) {
        return m9377iLiliI(str, str2, z, false);
    }

    /* JADX INFO: renamed from: LLI丨l11l, reason: contains not printable characters */
    public void m9370LLIl11l(LLil1iI[] lLil1iIArr, freemarker.template.I11L i11l, Map map, List list) {
        C3236il c3236il = lLil1iIArr != null ? new C3236il(this, lLil1iIArr, 0 == true ? 1 : 0) : null;
        L111[] l111Arr = (list == null || list.isEmpty()) ? f14498IiIi : new L111[list.size()];
        if (l111Arr.length > 0) {
            m9399li(new IL1Iii(list, l111Arr));
        }
        try {
            try {
                try {
                    try {
                        try {
                            i11l.mo9785lL(this, map, l111Arr, c3236il);
                        } catch (Exception e) {
                            if (ililL1L1.iIi1(e, this)) {
                                throw new _MiscTemplateException(e, this, "Directive has thrown an unchecked exception; see the cause exception.");
                            }
                            if (!(e instanceof RuntimeException)) {
                                throw new UndeclaredThrowableException(e);
                            }
                            throw ((RuntimeException) e);
                        }
                    } catch (iLiliI e2) {
                        throw e2;
                    }
                } catch (IOException e3) {
                    throw e3;
                }
            } catch (TemplateException e4) {
                throw e4;
            }
        } finally {
            if (l111Arr.length > 0) {
                this.f29460IIi1II.ILil();
            }
        }
    }

    @Override // freemarker.core.Configurable
    public void Li(String str) {
        this.f29465LIiiILi = false;
        super.Li(str);
    }

    public C3314L1.IL1Iii i1iL1() {
        return m9363IlLLl(null);
    }

    public LLi1 iIli(String str, int i, Class cls, ii111i ii111iVar, ii111i ii111iVar2, boolean z) throws _MiscTemplateException, _TemplateModelException {
        try {
            return m9365I1ii(str, i, cls);
        } catch (UnknownDateTypeFormattingUnsupportedException e) {
            throw AbstractC3317LI.m9814ILl(ii111iVar, e);
        } catch (TemplateValueFormatException e2) {
            C3305ll c3305llILil = new C3305ll("Can't create date/time/datetime format based on format string ", new IllIli1(str), ". Reason given: ", e2.getMessage()).ILil(ii111iVar2);
            if (z) {
                throw new _TemplateModelException(e2, c3305llILil);
            }
            throw new _MiscTemplateException(e2, c3305llILil);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public freemarker.core.LLi1 ililL1L1(int r10, java.lang.Class r11, freemarker.core.ii111i r12, boolean r13) throws freemarker.core._MiscTemplateException, freemarker.core._TemplateModelException {
        /*
            r9 = this;
            r0 = 3
            r1 = 2
            r2 = 0
            r3 = 1
            freemarker.core.丨LLi1丨丨 r10 = r9.LlLl111l(r10, r11)     // Catch: freemarker.core.TemplateValueFormatException -> L9 freemarker.core.UnknownDateTypeFormattingUnsupportedException -> L67
            return r10
        L9:
            r11 = move-exception
            if (r10 == r3) goto L25
            if (r10 == r1) goto L1e
            if (r10 == r0) goto L14
            java.lang.String r10 = "???"
            r12 = r10
            goto L2c
        L14:
            java.lang.String r10 = r9.m9324lliiI1()
            java.lang.String r12 = "datetime_format"
        L1a:
            r8 = r12
            r12 = r10
            r10 = r8
            goto L2c
        L1e:
            java.lang.String r10 = r9.m9292IIiI()
            java.lang.String r12 = "date_format"
            goto L1a
        L25:
            java.lang.String r10 = r9.Liil1L1l()
            java.lang.String r12 = "time_format"
            goto L1a
        L2c:
            freemarker.core.l丨l r4 = new freemarker.core.l丨l
            freemarker.core.IllIli1 r5 = new freemarker.core.IllIli1
            r5.<init>(r12)
            java.lang.String r12 = r11.getMessage()
            r6 = 6
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r7 = "The value of the \""
            r6[r2] = r7
            r6[r3] = r10
            java.lang.String r10 = "\" FreeMarker configuration setting is a malformed date/time/datetime format string: "
            r6[r1] = r10
            r6[r0] = r5
            java.lang.String r10 = ". Reason given: "
            r0 = 4
            r6[r0] = r10
            r10 = 5
            r6[r10] = r12
            r4.<init>(r6)
            if (r13 == 0) goto L5d
            freemarker.core._TemplateModelException r10 = new freemarker.core._TemplateModelException
            java.lang.Object[] r12 = new java.lang.Object[r3]
            r12[r2] = r4
            r10.<init>(r11, r12)
            goto L66
        L5d:
            freemarker.core._MiscTemplateException r10 = new freemarker.core._MiscTemplateException
            java.lang.Object[] r12 = new java.lang.Object[r3]
            r12[r2] = r4
            r10.<init>(r11, r12)
        L66:
            throw r10
        L67:
            r10 = move-exception
            freemarker.core._TemplateModelException r10 = freemarker.core.AbstractC3317LI.m9814ILl(r12, r10)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.Environment.ililL1L1(int, java.lang.Class, freemarker.core.丨ii丨111i, boolean):freemarker.core.丨LLi1丨丨");
    }

    /* JADX INFO: renamed from: l1i丨I丨I丨, reason: contains not printable characters */
    public Template m9383l1iII(String str) {
        return Ilii(str, null, true);
    }

    /* JADX INFO: renamed from: 丨LIL1li, reason: contains not printable characters */
    public final int m9394LIL1li(int i, boolean z, boolean z2) {
        return i + (z ? 4 : 0) + (z2 ? 8 : 0);
    }

    static {
        DecimalFormat decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        f29459Lli = decimalFormat;
        decimalFormat.setGroupingUsed(false);
        decimalFormat.setDecimalSeparatorAlwaysShown(false);
        f14498IiIi = new L111[0];
        f29458Li = new lLi1LL();
    }

    public static void ILIIiI(Environment environment) {
        f14500l1L.set(environment);
    }

    /* JADX INFO: renamed from: I丨ILLI, reason: contains not printable characters */
    public static String m9348IILLI(LLil1iI lLil1iI) {
        StringBuilder sb = new StringBuilder();
        m9356iIli1(lLil1iI, sb);
        return sb.toString();
    }

    public static Environment LLii1I() {
        return (Environment) f14500l1L.get();
    }

    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public static LLIl11l m9349Lii1ii(LLil1iI lLil1iI) {
        while (lLil1iI != null) {
            if (lLil1iI instanceof LLIl11l) {
                return (LLIl11l) lLil1iI;
            }
            lLil1iI = lLil1iI.m9529l();
        }
        return null;
    }

    public static void Ll11(LLil1iI[] lLil1iIArr, boolean z, Writer writer) {
        PrintWriter printWriter = (PrintWriter) (writer instanceof PrintWriter ? writer : null);
        try {
            if (lLil1iIArr == null) {
                writer.write("(The stack was empty)");
                if (printWriter != null) {
                    printWriter.println();
                    return;
                } else {
                    writer.write(10);
                    return;
                }
            }
            int length = lLil1iIArr.length;
            int i = (!z || length <= 10) ? length : 9;
            boolean z2 = false;
            boolean z3 = true;
            boolean z4 = z && i < length;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i2 < length) {
                LLil1iI lLil1iI = lLil1iIArr[i2];
                boolean z5 = (i2 > 0 && (lLil1iI instanceof lIiI)) || (i2 > 1 && (lLil1iIArr[i2 + (-1)] instanceof lIiI));
                if (i5 >= i) {
                    i3++;
                } else if (z5 && z4) {
                    i4++;
                } else {
                    writer.write(i2 == 0 ? "\t- Failed at: " : z5 ? "\t~ Reached through: " : "\t- Reached through: ");
                    writer.write(m9348IILLI(lLil1iI));
                    if (printWriter != null) {
                        printWriter.println();
                    } else {
                        writer.write(10);
                    }
                    i5++;
                }
                i2++;
            }
            if (i3 > 0) {
                writer.write("\t... (Had ");
                writer.write(String.valueOf(i3 + i4));
                writer.write(" more, hidden for tersenes)");
                z2 = true;
            }
            if (i4 > 0) {
                if (z2) {
                    writer.write(32);
                } else {
                    writer.write(9);
                }
                writer.write("(Hidden " + i4 + " \"~\" lines for terseness)");
                if (printWriter != null) {
                    printWriter.println();
                } else {
                    writer.write(10);
                }
            } else {
                z3 = z2;
            }
            if (z3) {
                if (printWriter != null) {
                    printWriter.println();
                } else {
                    writer.write(10);
                }
            }
        } catch (IOException e) {
            f14497LLil.mo10243iILLL1("Failed to print FTL stack trace", e);
        }
    }

    /* JADX INFO: renamed from: i丨li丨, reason: contains not printable characters */
    public static boolean m9354ili(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: 丨lI, reason: contains not printable characters */
    public static boolean m9357lI(Class cls) {
        if (cls == Date.class) {
            return false;
        }
        if (cls == java.sql.Date.class || cls == Time.class) {
            return true;
        }
        if (cls != Timestamp.class) {
            return java.sql.Date.class.isAssignableFrom(cls) || Time.class.isAssignableFrom(cls);
        }
        return false;
    }

    public final L111 I1II(String str, String str2, int i) throws _MiscTemplateException, TemplateModelException {
        int size = this.f29470lI11lLL.size();
        L111 l111I1i = null;
        while (i < size) {
            try {
                l111I1i = I1i((Namespace) this.f29470lI11lLL.get(i), str, str2);
                if (l111I1i != null) {
                    break;
                }
                i++;
            } catch (ClassCastException unused) {
                throw new _MiscTemplateException(this, "A \"using\" clause should contain a sequence of namespaces or strings that indicate the location of importable macro libraries.");
            }
        }
        if (l111I1i != null) {
            this.f14510iLI = i + 1;
            this.f14505LllI11 = str;
            this.f29461IL1 = str2;
        }
        return l111I1i;
    }

    public l I1LilL() {
        return new IL();
    }

    public boolean II() {
        if (this.f29473lLIL1 == null) {
            this.f29473lLIL1 = Boolean.valueOf(m9321lIIiIlL() == null || m9321lIIiIlL().equals(LL()));
        }
        return this.f29473lLIL1.booleanValue();
    }

    public void III(String str, L111 l111) {
        this.f29463L1li1.put(str, l111);
    }

    public final void IIllLll1(LLIl11l lLIl11l, Map map, List list, List list2, ilI1ILI ili1ili) throws Throwable {
        boolean z;
        if (lLIl11l == LLIl11l.f14659LIl) {
            return;
        }
        boolean z2 = true;
        if (this.f145121iIl) {
            z = false;
        } else {
            m9381il(lLIl11l);
            z = true;
        }
        try {
            lLIl11l.getClass();
            LLIl11l.IL1Iii iL1Iii = lLIl11l.new IL1Iii(this, ili1ili, list2);
            m9385liIlil(iL1Iii, lLIl11l, map, list);
            if (z) {
                z2 = z;
            } else {
                m9381il(lLIl11l);
            }
            try {
                LLIl11l.IL1Iii iL1Iii2 = this.f14509iliiL;
                this.f14509iliiL = iL1Iii;
                LliLiLl lliLiLl = this.f29460IIi1II;
                this.f29460IIi1II = null;
                Namespace namespace = this.f29463L1li1;
                this.f29463L1li1 = (Namespace) this.f14513IL1iLI.get(lLIl11l);
                try {
                    try {
                        iL1Iii.Ilil(this);
                        m9382iL(lLIl11l.m9523iIl1il());
                        this.f14509iliiL = iL1Iii2;
                        this.f29460IIi1II = lliLiLl;
                    } catch (ReturnInstruction.Return unused) {
                        this.f14509iliiL = iL1Iii2;
                        this.f29460IIi1II = lliLiLl;
                    } catch (TemplateException e) {
                        m9372LiI1(e);
                        this.f14509iliiL = iL1Iii2;
                        this.f29460IIi1II = lliLiLl;
                    }
                    this.f29463L1li1 = namespace;
                    if (z2) {
                        ilii();
                    }
                } catch (Throwable th) {
                    this.f14509iliiL = iL1Iii2;
                    this.f29460IIi1II = lliLiLl;
                    this.f29463L1li1 = namespace;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                z = z2;
                if (z) {
                    ilii();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: II丨丨1LL, reason: contains not printable characters */
    public Writer m9359II1LL() {
        return this.f14504Li1IL1;
    }

    public void ILiL(freemarker.core.L11I l11i, LLil1iI lLil1iI, l1 l1Var) throws IOException {
        Writer writer = this.f14504Li1IL1;
        StringWriter stringWriter = new StringWriter();
        this.f14504Li1IL1 = stringWriter;
        boolean zM9367L11Li = m9367L11Li(false);
        boolean z = this.f14520llI11I;
        try {
            this.f14520llI11I = true;
            LliLiLl(lLil1iI);
            this.f14520llI11I = z;
            m9367L11Li(zM9367L11Li);
            this.f14504Li1IL1 = writer;
            e = null;
        } catch (TemplateException e) {
            e = e;
            this.f14520llI11I = z;
            m9367L11Li(zM9367L11Li);
            this.f14504Li1IL1 = writer;
        } catch (Throwable th) {
            this.f14520llI11I = z;
            m9367L11Li(zM9367L11Li);
            this.f14504Li1IL1 = writer;
            throw th;
        }
        if (e == null) {
            this.f14504Li1IL1.write(stringWriter.toString());
            return;
        }
        iL.I1I i1i = f14499IlL1ll1;
        if (i1i.LlLI1()) {
            i1i.mo10242IL("Error in attempt block " + l11i.LLL(), e);
        }
        try {
            this.f29474li.add(e);
            LliLiLl(l1Var);
        } finally {
            ArrayList arrayList = this.f29474li;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final Namespace Ii(String str, Template template, String str2) throws TemplateModelException {
        String strIL1Iii;
        boolean z;
        if (template != null) {
            strIL1Iii = template.l1L();
            z = false;
        } else {
            strIL1Iii = IllIli1.LL1IL.IL1Iii(m9362IlILil().m9917lIiILl1(), str);
            z = true;
        }
        if (this.f29462L1ii1 == null) {
            this.f29462L1ii1 = new HashMap();
        }
        Namespace namespace = (Namespace) this.f29462L1ii1.get(strIL1Iii);
        if (namespace != null) {
            if (str2 != null) {
                III(str2, namespace);
                if (m9391L1() && this.f29463L1li1 == this.f14516i) {
                    this.f14502IL11L.put(str2, namespace);
                }
            }
            if (!z && (namespace instanceof IiL)) {
                ((IiL) namespace).m9412iILLL1();
            }
        } else {
            Namespace iiL = z ? new IiL(this, strIL1Iii, null) : new Namespace(template);
            this.f29462L1ii1.put(strIL1Iii, iiL);
            if (str2 != null) {
                III(str2, iiL);
                if (this.f29463L1li1 == this.f14516i) {
                    this.f14502IL11L.put(str2, iiL);
                }
            }
            if (!z) {
                iiLIL(iiL, template);
            }
        }
        return (Namespace) this.f29462L1ii1.get(strIL1Iii);
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public Namespace m9360IiL() {
        return this.f29463L1li1;
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public L111 m9361IiLi(String str) throws TemplateModelException {
        L111 l111 = this.f14502IL11L.get(str);
        if (l111 == null) {
            l111 = this.f29464LII.get(str);
        }
        return l111 == null ? this.f14511l.LLlIiil(str) : l111;
    }

    public void IlILI() throws Throwable {
        L111 l111I1II = I1II(this.f14505LllI11, this.f29461IL1, this.f14510iLI);
        if (l111I1II instanceof LLIl11l) {
            lI((LLIl11l) l111I1II, null, null, null, null);
        } else if (l111I1II instanceof InterfaceC1031) {
            ilIlIiI(null, (InterfaceC1031) l111I1II, null);
        }
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public freemarker.template.I1I m9362IlILil() {
        return this.f14511l;
    }

    public LLIl11l.IL1Iii Ili() {
        return this.f14509iliiL;
    }

    /* JADX INFO: renamed from: I丨1L, reason: contains not printable characters */
    public void m9364I1L(Writer writer) {
        this.f14504Li1IL1 = writer;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public NumberFormat m9366IiILI() {
        if (this.f14506iI1L1Ll == null) {
            this.f14506iI1L1Ll = (DecimalFormat) f29459Lli.clone();
        }
        return this.f14506iI1L1Ll;
    }

    /* JADX INFO: renamed from: L11Li丨, reason: contains not printable characters */
    public boolean m9367L11Li(boolean z) {
        boolean z2 = this.f29472lIlIl;
        this.f29472lIlIl = z;
        return z2;
    }

    /* JADX INFO: renamed from: LI1丨l, reason: contains not printable characters */
    public LliLiLl m9368LI1l() {
        return this.f29460IIi1II;
    }

    public String LIIIiI() throws _MiscTemplateException {
        if (this.f29474li.isEmpty()) {
            throw new _MiscTemplateException(this, ".error is not available outside of a #recover block");
        }
        return ((Throwable) this.f29474li.get(r0.size() - 1)).getMessage();
    }

    public void LIii(L1l l1l, InterfaceC3345ill interfaceC3345ill) throws Throwable {
        if (l1l == null && (l1l = m9410LllL()) == null) {
            throw new _TemplateModelException("The target node of recursion is missing or null.");
        }
        InterfaceC3345ill interfaceC3345illI11L = l1l.I11L();
        if (interfaceC3345illI11L == null) {
            return;
        }
        int size = interfaceC3345illI11L.size();
        for (int i = 0; i < size; i++) {
            L1l l1l2 = (L1l) interfaceC3345illI11L.get(i);
            if (l1l2 != null) {
                iiilI(l1l2, interfaceC3345ill);
            }
        }
    }

    /* JADX INFO: renamed from: LI丨I1, reason: contains not printable characters */
    public String m9369LII1(String str) {
        return this.f29463L1li1.getTemplate().LIlIlIL(str);
    }

    public LLil1iI[] LLI() {
        int i = this.f29471lI1I1;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            LLil1iI lLil1iI = this.f29466LIlLi[i3];
            if (i3 == i - 1 || lLil1iI.li()) {
                i2++;
            }
        }
        if (i2 == 0) {
            return null;
        }
        LLil1iI[] lLil1iIArr = new LLil1iI[i2];
        int i4 = i2 - 1;
        for (int i5 = 0; i5 < i; i5++) {
            LLil1iI lLil1iI2 = this.f29466LIlLi[i5];
            if (i5 == i - 1 || lLil1iI2.li()) {
                lLil1iIArr[i4] = lLil1iI2;
                i4--;
            }
        }
        return lLil1iIArr;
    }

    public boolean LLIIllII() {
        return this.f29472lIlIl;
    }

    public final LLi1 LLL1(int i, boolean z, boolean z2) throws UnknownDateTypeFormattingUnsupportedException, UndefinedCustomFormatException {
        String strLiil1L1l;
        if (i == 0) {
            throw new UnknownDateTypeFormattingUnsupportedException();
        }
        int iM9394LIL1li = m9394LIL1li(i, z2, z);
        LLi1[] lLi1Arr = this.f29469iIlL1;
        if (lLi1Arr == null) {
            lLi1Arr = new LLi1[16];
            this.f29469iIlL1 = lLi1Arr;
        }
        LLi1 lLi1 = lLi1Arr[iM9394LIL1li];
        if (lLi1 != null) {
            return lLi1;
        }
        if (i == 1) {
            strLiil1L1l = Liil1L1l();
        } else if (i == 2) {
            strLiil1L1l = m9292IIiI();
        } else {
            if (i != 3) {
                throw new IllegalArgumentException("Invalid date type enum: " + Integer.valueOf(i));
            }
            strLiil1L1l = m9324lliiI1();
        }
        LLi1 lLi1M9379iLiiI = m9379iLiiI(strLiil1L1l, i, z, z2, false);
        lLi1Arr[iM9394LIL1li] = lLi1M9379iLiiI;
        return lLi1M9379iLiiI;
    }

    /* JADX INFO: renamed from: LLi丨, reason: contains not printable characters */
    public Object m9371LLi(Object obj, Object obj2) {
        IdentityHashMap identityHashMap = this.f14517iIIi1;
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap();
            this.f14517iIIi1 = identityHashMap;
        }
        return identityHashMap.put(obj, obj2);
    }

    public Namespace LLlIiil() {
        return this.f14502IL11L;
    }

    public DateUtil.ILil Li1iLi() {
        if (this.f14507iLiLI == null) {
            this.f14507iLiLI = new DateUtil.IL();
        }
        return this.f14507iLiLI;
    }

    /* JADX INFO: renamed from: Li丨I1, reason: contains not printable characters */
    public final void m9372LiI1(TemplateException templateException) throws TemplateException {
        if ((templateException instanceof TemplateModelException) && ((TemplateModelException) templateException).getReplaceWithCause() && (templateException.getCause() instanceof TemplateException)) {
            templateException = (TemplateException) templateException.getCause();
        }
        if (this.f14501I11IIi == templateException) {
            throw templateException;
        }
        this.f14501I11IIi = templateException;
        if (m9303LlLiLL()) {
            iL.I1I i1i = f14497LLil;
            if (i1i.mo10246llL1ii() && !m94051l1()) {
                i1i.mo10243iILLL1("Error executing FreeMarker template", templateException);
            }
        }
        try {
            if (templateException instanceof StopException) {
                throw templateException;
            }
            LiL1().IL1Iii(templateException, this, this.f14504Li1IL1);
        } catch (TemplateException e) {
            if (m94051l1()) {
                llliI().IL1Iii(templateException, this);
            }
            throw e;
        }
    }

    public void i11LI(String str, L111 l111) {
        this.f14502IL11L.put(str, l111);
    }

    public final void i1IlIiLI(LLil1iI[] lLil1iIArr, Writer writer) {
        Writer writer2 = this.f14504Li1IL1;
        this.f14504Li1IL1 = writer;
        try {
            m9382iL(lLil1iIArr);
        } finally {
            this.f14504Li1IL1 = writer2;
        }
    }

    /* JADX INFO: renamed from: iIi丨, reason: contains not printable characters */
    public String m9375iIi(String str) {
        return this.f29463L1li1.getTemplate().m9947iIL(str);
    }

    /* JADX INFO: renamed from: iIl丨I, reason: contains not printable characters */
    public final boolean m9376iIlI(boolean z) {
        return z && !II();
    }

    /* JADX INFO: renamed from: iLiliI丨, reason: contains not printable characters */
    public Template m9377iLiliI(String str, String str2, boolean z, boolean z2) {
        freemarker.template.I1I i1i = this.f14511l;
        Locale localeII = iI();
        Object objL11LlL = L11LlL();
        if (str2 == null) {
            str2 = lILi1lLl();
        }
        return i1i.L11LlL(str, localeII, objL11LlL, str2, z, z2);
    }

    public Template ii() {
        Template template = (Template) this.f29467Li1l;
        return template != null ? template : LiiLI();
    }

    public Namespace ii1() {
        return this.f14516i;
    }

    public final void iiLIL(Namespace namespace, Template template) {
        Namespace namespace2 = this.f29463L1li1;
        this.f29463L1li1 = namespace;
        Writer writer = this.f14504Li1IL1;
        this.f14504Li1IL1 = li1.LL1IL.f17008ill;
        try {
            Ii1I1LlI(template);
        } finally {
            this.f14504Li1IL1 = writer;
            this.f29463L1li1 = namespace2;
        }
    }

    public void iiilI(L1l l1l, InterfaceC3345ill interfaceC3345ill) throws Throwable {
        L111 l111M9389llL1;
        Environment environment;
        if (this.f29470lI11lLL == null) {
            SimpleSequence simpleSequence = new SimpleSequence(1);
            simpleSequence.add(this.f29463L1li1);
            this.f29470lI11lLL = simpleSequence;
        }
        int i = this.f14510iLI;
        String str = this.f14505LllI11;
        String str2 = this.f29461IL1;
        InterfaceC3345ill interfaceC3345ill2 = this.f29470lI11lLL;
        L1l l1l2 = this.f14519li1Ii1i;
        this.f14519li1Ii1i = l1l;
        if (interfaceC3345ill != null) {
            this.f29470lI11lLL = interfaceC3345ill;
        }
        try {
            l111M9389llL1 = m9389llL1(l1l);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (l111M9389llL1 instanceof LLIl11l) {
                environment = this;
                environment.lI((LLIl11l) l111M9389llL1, null, null, null, null);
            } else {
                environment = this;
                if (l111M9389llL1 instanceof InterfaceC1031) {
                    ilIlIiI(null, (InterfaceC1031) l111M9389llL1, null);
                } else {
                    String strMo9940llL1ii = l1l.mo9940llL1ii();
                    if (strMo9940llL1ii == null) {
                        throw new _MiscTemplateException(this, m93901ILLL1(l1l, l1l.mo9939lIiI(), "default"));
                    }
                    if (strMo9940llL1ii.equals("text") && (l1l instanceof LIll)) {
                        environment.f14504Li1IL1.write(((LIll) l1l).getAsString());
                    } else if (strMo9940llL1ii.equals("document")) {
                        LIii(l1l, interfaceC3345ill);
                    } else if (!strMo9940llL1ii.equals("pi") && !strMo9940llL1ii.equals("comment") && !strMo9940llL1ii.equals("document_type")) {
                        throw new _MiscTemplateException(this, m93901ILLL1(l1l, l1l.mo9939lIiI(), strMo9940llL1ii));
                    }
                }
            }
            environment.f14519li1Ii1i = l1l2;
            environment.f14510iLI = i;
            environment.f14505LllI11 = str;
            environment.f29461IL1 = str2;
            environment.f29470lI11lLL = interfaceC3345ill2;
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = th;
            this.f14519li1Ii1i = l1l2;
            this.f14510iLI = i;
            this.f14505LllI11 = str;
            this.f29461IL1 = str2;
            this.f29470lI11lLL = interfaceC3345ill2;
            throw th3;
        }
    }

    public String il() {
        if (!this.f29465LIiiILi) {
            String strM93251 = m93251();
            this.f29468Ll1 = strM93251;
            if (strM93251 == null) {
                this.f29468Ll1 = I1IILIIL();
            }
            this.f29465LIiiILi = true;
        }
        return this.f29468Ll1;
    }

    /* JADX INFO: renamed from: il1L丨, reason: contains not printable characters */
    public L111 m9378il1L() {
        return this.f14503LL;
    }

    public void ilIlIiI(LLil1iI[] lLil1iIArr, InterfaceC1031 interfaceC1031, Map map) throws TemplateException, IOException {
        try {
            Writer writerLil = interfaceC1031.Lil(this.f14504Li1IL1, map);
            if (writerLil == null) {
                writerLil = f29458Li;
            }
            Writer writer = this.f14504Li1IL1;
            this.f14504Li1IL1 = writerLil;
            try {
                m9382iL(lLil1iIArr);
                this.f14504Li1IL1 = writer;
                if (writer != writerLil) {
                    writerLil.close();
                }
            } catch (Throwable th) {
                try {
                    try {
                        try {
                            try {
                                throw th;
                            } catch (TemplateException e) {
                                throw e;
                            } catch (Error e2) {
                                throw e2;
                            }
                        } catch (Throwable th2) {
                            if (ililL1L1.iIi1(th2, this)) {
                                throw new _MiscTemplateException(th2, this, "Transform has thrown an unchecked exception; see the cause exception.");
                            }
                            if (!(th2 instanceof RuntimeException)) {
                                throw new UndeclaredThrowableException(th2);
                            }
                            throw th2;
                        }
                    } catch (IOException e3) {
                        throw e3;
                    }
                } catch (Throwable th3) {
                    this.f14504Li1IL1 = writer;
                    if (writer != writerLil) {
                        writerLil.close();
                    }
                    throw th3;
                }
            }
        } catch (TemplateException e4) {
            m9372LiI1(e4);
        }
    }

    public final void ilii() {
        this.f29471lI1I1--;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX INFO: renamed from: i丨L丨iiI, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.core.LLi1 m9379iLiiI(java.lang.String r9, int r10, boolean r11, boolean r12, boolean r13) throws freemarker.core.UndefinedCustomFormatException {
        /*
            r8 = this;
            java.util.HashMap[] r0 = r8.f14514ILI
            r1 = 0
            if (r0 != 0) goto Ld
            if (r13 == 0) goto L2c
            r0 = 16
            java.util.HashMap[] r0 = new java.util.HashMap[r0]
            r8.f14514ILI = r0
        Ld:
            int r2 = r8.m9394LIL1li(r10, r12, r11)
            r3 = r0[r2]
            if (r3 != 0) goto L22
            if (r13 == 0) goto L20
            java.util.HashMap r3 = new java.util.HashMap
            r4 = 4
            r3.<init>(r4)
            r0[r2] = r3
            goto L29
        L20:
            r1 = r3
            goto L2c
        L22:
            java.lang.Object r0 = r3.get(r9)
            r1 = r0
            freemarker.core.丨LLi1丨丨 r1 = (freemarker.core.LLi1) r1
        L29:
            if (r1 == 0) goto L20
            return r1
        L2c:
            java.util.Locale r5 = r8.iI()
            if (r11 == 0) goto L3c
            java.util.TimeZone r11 = r8.m9321lIIiIlL()
        L36:
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r11
            r7 = r12
            goto L41
        L3c:
            java.util.TimeZone r11 = r8.LL()
            goto L36
        L41:
            freemarker.core.丨LLi1丨丨 r9 = r2.m9402lL1(r3, r4, r5, r6, r7)
            if (r13 == 0) goto L4a
            r1.put(r3, r9)
        L4a:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.Environment.m9379iLiiI(java.lang.String, int, boolean, boolean, boolean):freemarker.core.丨LLi1丨丨");
    }

    /* JADX INFO: renamed from: i丨iIiiL, reason: contains not printable characters */
    public boolean m9380iiIiiL(Class cls) {
        return (cls == Date.class || II() || !m9357lI(cls)) ? false : true;
    }

    /* JADX INFO: renamed from: i丨l, reason: contains not printable characters */
    public final void m9381il(LLil1iI lLil1iI) {
        int i = this.f29471lI1I1;
        int i2 = i + 1;
        this.f29471lI1I1 = i2;
        LLil1iI[] lLil1iIArr = this.f29466LIlLi;
        if (i2 > lLil1iIArr.length) {
            LLil1iI[] lLil1iIArr2 = new LLil1iI[i2 * 2];
            for (int i3 = 0; i3 < lLil1iIArr.length; i3++) {
                lLil1iIArr2[i3] = lLil1iIArr[i3];
            }
            this.f29466LIlLi = lLil1iIArr2;
            lLil1iIArr = lLil1iIArr2;
        }
        lLil1iIArr[i] = lLil1iI;
    }

    /* JADX INFO: renamed from: i丨丨L, reason: contains not printable characters */
    public final void m9382iL(LLil1iI[] lLil1iIArr) {
        if (lLil1iIArr == null) {
            return;
        }
        for (LLil1iI lLil1iI : lLil1iIArr) {
            if (lLil1iI == null) {
                return;
            }
            m9381il(lLil1iI);
            try {
                try {
                    LLil1iI[] lLil1iIArrI1 = lLil1iI.I1(this);
                    if (lLil1iIArrI1 != null) {
                        for (LLil1iI lLil1iI2 : lLil1iIArrI1) {
                            if (lLil1iI2 == null) {
                                break;
                            }
                            LliLiLl(lLil1iI2);
                        }
                    }
                } catch (TemplateException e) {
                    m9372LiI1(e);
                }
            } finally {
                ilii();
            }
        }
    }

    public L111 l11(ii111i ii111iVar, String str, L111 l111) {
        m9399li(new L11I(str, l111));
        try {
            return ii111iVar.m9833i11LL(this);
        } finally {
            this.f29460IIi1II.ILil();
        }
    }

    public Template l1ILIl() {
        int i = this.f29471lI1I1;
        return i == 0 ? m9407I11() : this.f29466LIlLi[i - 1].m9610iI1iI();
    }

    public Object lILIlI(Object obj) {
        IdentityHashMap identityHashMap = this.f14517iIIi1;
        if (identityHashMap == null) {
            return null;
        }
        return identityHashMap.get(obj);
    }

    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    public Set m9384lIiILl1() throws TemplateModelException {
        Set setM9909IiLi = this.f14511l.m9909IiLi();
        l lVar = this.f29464LII;
        if (lVar instanceof LlLLL) {
            InterfaceC1030 it = ((LlLLL) lVar).keys().iterator();
            while (it.hasNext()) {
                setM9909IiLi.add(((LIll) it.next()).getAsString());
            }
        }
        InterfaceC1030 it2 = this.f14502IL11L.keys().iterator();
        while (it2.hasNext()) {
            setM9909IiLi.add(((LIll) it2.next()).getAsString());
        }
        InterfaceC1030 it3 = this.f29463L1li1.keys().iterator();
        while (it3.hasNext()) {
            setM9909IiLi.add(((LIll) it3.next()).getAsString());
        }
        LLIl11l.IL1Iii iL1Iii = this.f14509iliiL;
        if (iL1Iii != null) {
            setM9909IiLi.addAll(iL1Iii.IL1Iii());
        }
        LliLiLl lliLiLl = this.f29460IIi1II;
        if (lliLiLl != null) {
            for (int iM9538IL = lliLiLl.m9538IL() - 1; iM9538IL >= 0; iM9538IL--) {
                setM9909IiLi.addAll(this.f29460IIi1II.IL1Iii(iM9538IL).IL1Iii());
            }
        }
        return setM9909IiLi;
    }

    public String lLi() {
        return this.f29463L1li1.getTemplate().IlILI();
    }

    public final I1ILII1 liIi(String str, boolean z) throws UndefinedCustomFormatException {
        Map map = this.f14508iil1;
        if (map != null) {
            I1ILII1 i1ilii1 = (I1ILII1) map.get(str);
            if (i1ilii1 != null) {
                return i1ilii1;
            }
        } else if (z) {
            this.f14508iil1 = new HashMap();
        }
        I1ILII1 i1ilii1IiLl = iiLl(str, iI());
        if (z) {
            this.f14508iil1.put(str, i1ilii1IiLl);
        }
        return i1ilii1IiLl;
    }

    /* JADX INFO: renamed from: liIl丨il, reason: contains not printable characters */
    public final void m9385liIlil(LLIl11l.IL1Iii iL1Iii, LLIl11l lLIl11l, Map map, List list) throws _MiscTemplateException {
        String strM9517IL11L = lLIl11l.m9517IL11L();
        SimpleSequence simpleSequence = null;
        SimpleHash simpleHash = null;
        if (map != null) {
            if (strM9517IL11L != null) {
                SimpleHash simpleHash2 = new SimpleHash((InterfaceC3344ILl) null);
                iL1Iii.m9520lLi1LL(strM9517IL11L, simpleHash2);
                simpleHash = simpleHash2;
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                boolean zLi1l = lLIl11l.Li1l(str);
                if (!zLi1l && strM9517IL11L == null) {
                    throw new _MiscTemplateException(this, lLIl11l.m9518llI11I() ? "Function " : "Macro ", new IllIli1(lLIl11l.L1ii1()), " has no parameter with name ", new IllIli1(str), mo.ono);
                }
                L111 l111M9833i11LL = ((ii111i) entry.getValue()).m9833i11LL(this);
                if (zLi1l) {
                    iL1Iii.m9520lLi1LL(str, l111M9833i11LL);
                } else {
                    simpleHash.put(str, l111M9833i11LL);
                }
            }
            return;
        }
        if (list != null) {
            if (strM9517IL11L != null) {
                SimpleSequence simpleSequence2 = new SimpleSequence((InterfaceC3344ILl) null);
                iL1Iii.m9520lLi1LL(strM9517IL11L, simpleSequence2);
                simpleSequence = simpleSequence2;
            }
            String[] strArrL1li1 = lLIl11l.L1li1();
            int size = list.size();
            if (strArrL1li1.length < size && strM9517IL11L == null) {
                throw new _MiscTemplateException(this, lLIl11l.m9518llI11I() ? "Function " : "Macro ", new IllIli1(lLIl11l.L1ii1()), " only accepts ", new L1ll(strArrL1li1.length), " parameters, but got ", new L1ll(size), mo.ono);
            }
            for (int i = 0; i < size; i++) {
                L111 l111M9833i11LL2 = ((ii111i) list.get(i)).m9833i11LL(this);
                try {
                    if (i < strArrL1li1.length) {
                        iL1Iii.m9520lLi1LL(strArrL1li1[i], l111M9833i11LL2);
                    } else {
                        simpleSequence.add(l111M9833i11LL2);
                    }
                } catch (RuntimeException e) {
                    throw new _MiscTemplateException(e, this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: li丨1, reason: contains not printable characters */
    public void m9387li1(String str, L111 l111) {
        LLIl11l.IL1Iii iL1Iii = this.f14509iliiL;
        if (iL1Iii == null) {
            throw new IllegalStateException("Not executing macro body");
        }
        iL1Iii.m9520lLi1LL(str, l111);
    }

    /* JADX INFO: renamed from: li丨lI丨1, reason: contains not printable characters */
    public final L111 m9388lilI1(String str) throws TemplateModelException {
        LliLiLl lliLiLl = this.f29460IIi1II;
        if (lliLiLl != null) {
            for (int iM9538IL = lliLiLl.m9538IL() - 1; iM9538IL >= 0; iM9538IL--) {
                L111 l111ILil = this.f29460IIi1II.IL1Iii(iM9538IL).ILil(str);
                if (l111ILil != null) {
                    return l111ILil;
                }
            }
        }
        LLIl11l.IL1Iii iL1Iii = this.f14509iliiL;
        if (iL1Iii == null) {
            return null;
        }
        return iL1Iii.ILil(str);
    }

    public final boolean ll1i() {
        return this.f14511l.mo9490IL().intValue() < IIiI.f29788Ilil;
    }

    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public final Object[] m93901ILLL1(L1l l1l, String str, String str2) {
        String str3;
        if (str != null) {
            str3 = str.length() > 0 ? " and namespace " : " and no namespace";
        } else {
            str = "";
            str3 = "";
        }
        return new Object[]{"No macro or directive is defined for node named ", new IllIli1(l1l.mo9938IL()), str3, str, ", and there is no fallback handler called @", str2, " either."};
    }

    /* JADX INFO: renamed from: 丨L1, reason: contains not printable characters */
    public boolean m9391L1() {
        return this.f14511l.mo9490IL().intValue() >= IIiI.f15068iILLL1;
    }

    /* JADX INFO: renamed from: 丨L1I1Ll, reason: contains not printable characters */
    public String m9392L1I1Ll(String str) {
        return IllIli1.LL1IL.ILil(this.f14511l.m9917lIiILl1(), str);
    }

    /* JADX INFO: renamed from: 丨L1l, reason: contains not printable characters */
    public Namespace m9393L1l(LLIl11l lLIl11l) {
        return (Namespace) this.f14513IL1iLI.get(lLIl11l);
    }

    /* JADX INFO: renamed from: 丨Li, reason: contains not printable characters */
    public void m9395Li(LLIl11l lLIl11l) {
        this.f14513IL1iLI.put(lLIl11l, this.f29463L1li1);
        this.f29463L1li1.put(lLIl11l.L1ii1(), lLIl11l);
    }

    /* JADX INFO: renamed from: 丨L丨, reason: contains not printable characters */
    public void m9397L(L111 l111) {
        this.f14503LL = l111;
    }

    /* JADX INFO: renamed from: 丨li, reason: contains not printable characters */
    public final void m9399li(LiiLIiIL liiLIiIL) {
        if (this.f29460IIi1II == null) {
            this.f29460IIi1II = new LliLiLl();
        }
        this.f29460IIi1II.I1I(liiLIiIL);
    }

    /* JADX INFO: renamed from: 丨lilI, reason: contains not printable characters */
    public I1ILII1 m9400lilI() throws UndefinedCustomFormatException {
        I1ILII1 i1ilii1 = this.f14515IillIi;
        if (i1ilii1 != null) {
            return i1ilii1;
        }
        I1ILII1 i1ilii1LiIi = liIi(I1(), false);
        this.f14515IillIi = i1ilii1LiIi;
        return i1ilii1LiIi;
    }

    /* JADX INFO: renamed from: 丨l丨l, reason: contains not printable characters */
    public void m9403ll() {
        ThreadLocal threadLocal = f14500l1L;
        Object obj = threadLocal.get();
        threadLocal.set(this);
        try {
            try {
                mo9338lL(this);
                LliLiLl(LiiLI().LI1());
                if (m9341l()) {
                    this.f14504Li1IL1.flush();
                }
                threadLocal.set(obj);
            } finally {
                IliI();
            }
        } catch (Throwable th) {
            f14500l1L.set(obj);
            throw th;
        }
    }

    /* JADX INFO: renamed from: 丨丨1l1丨, reason: contains not printable characters */
    public boolean m94051l1() {
        return this.f14520llI11I;
    }

    /* JADX INFO: renamed from: 丨丨1lIii, reason: contains not printable characters */
    public void m94061lIii(LLil1iI lLil1iI) {
        this.f29466LIlLi[this.f29471lI1I1 - 1] = lLil1iI;
    }

    /* JADX INFO: renamed from: 丨丨I11, reason: contains not printable characters */
    public Template m9407I11() {
        return this.f14516i.getTemplate();
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public Collator m9408IiL() {
        if (this.f14518ili == null) {
            this.f14518ili = Collator.getInstance(iI());
        }
        return this.f14518ili;
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public l m9409I() {
        return this.f29464LII instanceof LlLLL ? new ILil() : new I1I();
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public L1l m9410LllL() {
        return this.f14519li1Ii1i;
    }

    public Environment(Template template, l lVar, Writer writer) {
        super(template);
        this.f29466LIlLi = new LLil1iI[16];
        this.f29471lI1I1 = 0;
        this.f29474li = new ArrayList();
        this.f14513IL1iLI = new HashMap();
        freemarker.template.I1I i1iIliI = template.IliI();
        this.f14511l = i1iIliI;
        this.f145121iIl = i1iIliI.mo9490IL().intValue() >= IIiI.f29786ILL;
        this.f14502IL11L = new Namespace(null);
        Namespace namespace = new Namespace(template);
        this.f14516i = namespace;
        this.f29463L1li1 = namespace;
        this.f14504Li1IL1 = writer;
        this.f29464LII = lVar;
        i1iI(template);
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public static void m9356iIli1(LLil1iI lLil1iI, StringBuilder sb) {
        sb.append(AbstractC3317LI.m9826l(lLil1iI.LL(), 40));
        sb.append("  [");
        LLIl11l lLIl11lM9349Lii1ii = m9349Lii1ii(lLil1iI);
        if (lLIl11lM9349Lii1ii != null) {
            sb.append(AbstractC3317LI.Ilil(lLIl11lM9349Lii1ii, lLil1iI.f14771L11, lLil1iI.f14774));
        } else {
            sb.append(AbstractC3317LI.m9823lLi1LL(lLil1iI.m9610iI1iI(), lLil1iI.f14771L11, lLil1iI.f14774));
        }
        sb.append("]");
    }

    public String I1i1LL1(freemarker.template.IIi iIi, ii111i ii111iVar, boolean z) {
        return m9374iIL(iIi, ll1l(ii111iVar, z), ii111iVar, z);
    }

    public void II1(lIiI.IL1Iii iL1Iii) {
        LLil1iI[] lLil1iIArrM9523iIl1il;
        LLIl11l.IL1Iii iL1IiiIli = Ili();
        LliLiLl lliLiLl = this.f29460IIi1II;
        ilI1ILI ili1ili = iL1IiiIli.f29551ILil;
        if (ili1ili instanceof LLil1iI) {
            lLil1iIArrM9523iIl1il = ((LLil1iI) ili1ili).m9523iIl1il();
        } else {
            lLil1iIArrM9523iIl1il = null;
        }
        if (lLil1iIArrM9523iIl1il != null) {
            this.f14509iliiL = iL1IiiIli.f14665lLi1LL;
            this.f29463L1li1 = iL1IiiIli.f29549I1I;
            boolean zLl1i = ll1i();
            Configurable configurableIll1LI1l = ill1LI1l();
            if (zLl1i) {
                Ll1(this.f29463L1li1.getTemplate());
            } else {
                this.f29467Li1l = this.f29463L1li1.getTemplate();
            }
            this.f29460IIi1II = iL1IiiIli.f29552Ilil;
            if (iL1IiiIli.f14663IL != null) {
                m9399li(iL1Iii);
            }
            try {
                m9382iL(lLil1iIArrM9523iIl1il);
            } finally {
                if (iL1IiiIli.f14663IL != null) {
                    this.f29460IIi1II.ILil();
                }
                this.f14509iliiL = iL1IiiIli;
                this.f29463L1li1 = m9393L1l(iL1IiiIli.m9519IL());
                if (zLl1i) {
                    Ll1(configurableIll1LI1l);
                } else {
                    this.f29467Li1l = configurableIll1LI1l;
                }
                this.f29460IIi1II = lliLiLl;
            }
        }
    }

    public void Ii1I1LlI(Template template) {
        boolean zLl1i = ll1i();
        Template templateLiiLI = LiiLI();
        if (zLl1i) {
            Ll1(template);
        } else {
            this.f29467Li1l = template;
        }
        i1iI(template);
        try {
            LliLiLl(template.LI1());
            if (zLl1i) {
                Ll1(templateLiiLI);
            } else {
                this.f29467Li1l = templateLiiLI;
            }
        } catch (Throwable th) {
            if (zLl1i) {
                Ll1(templateLiiLI);
            } else {
                this.f29467Li1l = templateLiiLI;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final C3314L1.IL1Iii m9363IlLLl(String str) {
        LliLiLl lliLiLlM9368LI1l = m9368LI1l();
        if (lliLiLlM9368LI1l != null) {
            for (int iM9538IL = lliLiLlM9368LI1l.m9538IL() - 1; iM9538IL >= 0; iM9538IL--) {
                LiiLIiIL liiLIiILIL1Iii = lliLiLlM9368LI1l.IL1Iii(iM9538IL);
                if ((liiLIiILIL1Iii instanceof C3314L1.IL1Iii) && (str == null || ((C3314L1.IL1Iii) liiLIiILIL1Iii).m9810L11I(str))) {
                    return (C3314L1.IL1Iii) liiLIiILIL1Iii;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨1丨丨丨ii, reason: contains not printable characters */
    public LLi1 m9365I1ii(String str, int i, Class cls) {
        boolean zM9357lI = m9357lI(cls);
        return m9379iLiiI(str, i, m9376iIlI(zM9357lI), zM9357lI, true);
    }

    public final Object L11LlL() {
        return LiiLI().l11();
    }

    public String LI1(Number number, ILL ill, ii111i ii111iVar) throws _MiscTemplateException {
        try {
            return ill.Ilil(number);
        } catch (UnformattableValueException e) {
            throw new _MiscTemplateException(ii111iVar, e, this, "Failed to format number with ", new IllIli1(ill.IL1Iii()), ": ", e.getMessage());
        }
    }

    @Override // freemarker.core.Configurable
    public void LIiiILi(TimeZone timeZone) {
        TimeZone timeZoneM9321lIIiIlL = m9321lIIiIlL();
        super.LIiiILi(timeZone);
        if (!m9354ili(timeZone, timeZoneM9321lIIiIlL)) {
            if (this.f29469iIlL1 != null) {
                for (int i = 8; i < 16; i++) {
                    LLi1 lLi1 = this.f29469iIlL1[i];
                    if (lLi1 != null && lLi1.Ilil()) {
                        this.f29469iIlL1[i] = null;
                    }
                }
            }
            if (this.f14514ILI != null) {
                for (int i2 = 8; i2 < 16; i2++) {
                    this.f14514ILI[i2] = null;
                }
            }
            this.f29473lLIL1 = null;
        }
    }

    public String LIlIlIL(freemarker.template.I11li1 i11li1, ii111i ii111iVar, boolean z) throws TemplateException {
        LLi1 lLi1M9398ii111i = m9398ii111i(i11li1, ii111iVar, z);
        try {
            return ililL1L1.ILil(lLi1M9398ii111i.I1I(i11li1));
        } catch (TemplateValueFormatException e) {
            throw AbstractC3317LI.m9817Ll1(lLi1M9398ii111i, ii111iVar, e, z);
        }
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: LLi丨l */
    public void mo9300LLil(freemarker.template.llliI lllii) {
        super.mo9300LLil(lllii);
        this.f14501I11IIi = null;
    }

    @Override // freemarker.core.Configurable
    public void Li1l(String str) {
        String strM9292IIiI = m9292IIiI();
        super.Li1l(str);
        if (!str.equals(strM9292IIiI) && this.f29469iIlL1 != null) {
            for (int i = 0; i < 16; i += 4) {
                this.f29469iIlL1[i + 2] = null;
            }
        }
    }

    public Template LiiLI() {
        return (Template) ill1LI1l();
    }

    public String LiiLIiIL(String str, String str2) {
        if (!lI1I1() && str != null) {
            return IllIli1.LL1IL.I1I(this.f14511l.m9917lIiILl1(), str, str2);
        }
        return str2;
    }

    public LLi1 LlLl111l(int i, Class cls) {
        boolean zM9357lI = m9357lI(cls);
        return LLL1(i, m9376iIlI(zM9357lI), zM9357lI);
    }

    @Override // freemarker.core.Configurable
    public void Lli(TimeZone timeZone) {
        TimeZone timeZoneLL = LL();
        super.Lli(timeZone);
        if (!timeZone.equals(timeZoneLL)) {
            if (this.f29469iIlL1 != null) {
                for (int i = 0; i < 8; i++) {
                    LLi1 lLi1 = this.f29469iIlL1[i];
                    if (lLi1 != null && lLi1.Ilil()) {
                        this.f29469iIlL1[i] = null;
                    }
                }
            }
            if (this.f14514ILI != null) {
                for (int i2 = 0; i2 < 8; i2++) {
                    this.f14514ILI[i2] = null;
                }
            }
            this.f29473lLIL1 = null;
        }
    }

    public void LliLiLl(LLil1iI lLil1iI) {
        m9381il(lLil1iI);
        try {
            LLil1iI[] lLil1iIArrI1 = lLil1iI.I1(this);
            if (lLil1iIArrI1 != null) {
                for (LLil1iI lLil1iI2 : lLil1iIArrI1) {
                    if (lLil1iI2 == null) {
                        break;
                    }
                    LliLiLl(lLil1iI2);
                }
            }
        } catch (TemplateException e) {
            m9372LiI1(e);
        } finally {
            ilii();
        }
    }

    /* JADX INFO: renamed from: L丨, reason: contains not printable characters */
    public Namespace m9373L(String str, String str2) {
        return Ii11i(str, str2, m9314ili11());
    }

    public void i1iI(Template template) {
        Iterator it = template.m9944IlLLl().values().iterator();
        while (it.hasNext()) {
            m9395Li((LLIl11l) it.next());
        }
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public String m9374iIL(freemarker.template.IIi iIi, I1ILII1 i1ilii1, ii111i ii111iVar, boolean z) throws TemplateException {
        try {
            return ililL1L1.ILil(i1ilii1.I1I(iIi));
        } catch (TemplateValueFormatException e) {
            throw AbstractC3317LI.m9820lIiI(i1ilii1, ii111iVar, e, z);
        }
    }

    public final I1ILII1 iiLl(String str, Locale locale) throws UndefinedCustomFormatException {
        String strSubstring;
        int length = str.length();
        if (length > 1 && str.charAt(0) == '@' && ((m9391L1() || ILI1Ll()) && Character.isLetter(str.charAt(1)))) {
            int i = 1;
            while (i < length) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ' ' || cCharAt == '_') {
                    break;
                }
                i++;
            }
            String strSubstring2 = str.substring(1, i);
            if (i < length) {
                strSubstring = str.substring(i + 1);
            } else {
                strSubstring = "";
            }
            I1IL i1ilM9344 = m9344(strSubstring2);
            if (i1ilM9344 != null) {
                return i1ilM9344.IL1Iii(strSubstring, locale, this);
            }
            throw new UndefinedCustomFormatException("No custom number format was defined with name " + IIi.llI(strSubstring2));
        }
        return C3334ll.f29758IL1Iii.IL1Iii(str, locale, this);
    }

    public String illl(freemarker.template.I11li1 i11li1, String str, ii111i ii111iVar, ii111i ii111iVar2, boolean z) throws TemplateException {
        LLi1 lLi1IIli = iIli(str, i11li1.I11li1(), ililL1L1.Lil(i11li1, ii111iVar).getClass(), ii111iVar, ii111iVar2, z);
        try {
            return ililL1L1.ILil(lLi1IIli.I1I(i11li1));
        } catch (TemplateValueFormatException e) {
            throw AbstractC3317LI.m9817Ll1(lLi1IIli, ii111iVar, e, z);
        }
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: i丨LI */
    public void mo9319iLI(String str) {
        super.mo9319iLI(str);
        this.f14515IillIi = null;
    }

    public C3314L1.IL1Iii l1L(String str) {
        return m9363IlLLl(str);
    }

    public void lI(LLIl11l lLIl11l, Map map, List list, List list2, ilI1ILI ili1ili) throws Throwable {
        IIllLll1(lLIl11l, map, list, list2, ili1ili);
    }

    public final String lILi1lLl() {
        String strI1iL1 = LiiLI().i1iL1();
        if (strI1iL1 == null) {
            return this.f14511l.m9925LllL(iI());
        }
        return strI1iL1;
    }

    /* JADX INFO: renamed from: li丨, reason: contains not printable characters */
    public L111 m9386li(String str) throws TemplateModelException {
        L111 l111M9388lilI1 = m9388lilI1(str);
        if (l111M9388lilI1 != null) {
            if (l111M9388lilI1 != I1IlL.f14900ill) {
                return l111M9388lilI1;
            }
            return null;
        }
        L111 l111 = this.f29463L1li1.get(str);
        if (l111 != null) {
            return l111;
        }
        return m9361IiLi(str);
    }

    public I1ILII1 ll1l(ii111i ii111iVar, boolean z) throws _MiscTemplateException, _TemplateModelException {
        try {
            return m9400lilI();
        } catch (TemplateValueFormatException e) {
            C3305ll c3305llILil = new C3305ll("Failed to get number format object for the current number format string, ", new IllIli1(I1()), ": ", e.getMessage()).ILil(ii111iVar);
            if (z) {
                throw new _TemplateModelException(e, this, c3305llILil);
            }
            throw new _MiscTemplateException(e, this, c3305llILil);
        }
    }

    public InterfaceC1031 llIl(ii111i ii111iVar) {
        L111 l111M9833i11LL = ii111iVar.m9833i11LL(this);
        if (l111M9833i11LL instanceof InterfaceC1031) {
            return (InterfaceC1031) l111M9833i11LL;
        }
        if (ii111iVar instanceof Ii1I1LlI) {
            L111 l111LLlIiil = this.f14511l.LLlIiil(ii111iVar.toString());
            if (l111LLlIiil instanceof InterfaceC1031) {
                return (InterfaceC1031) l111LLlIiil;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: llL丨1, reason: contains not printable characters */
    public L111 m9389llL1(L1l l1l) throws _MiscTemplateException, TemplateModelException {
        String strMo9938IL = l1l.mo9938IL();
        if (strMo9938IL != null) {
            L111 l111I1II = I1II(strMo9938IL, l1l.mo9939lIiI(), 0);
            if (l111I1II == null) {
                String strMo9940llL1ii = l1l.mo9940llL1ii();
                if (strMo9940llL1ii == null) {
                    strMo9940llL1ii = "default";
                }
                return I1II("@" + strMo9940llL1ii, null, 0);
            }
            return l111I1II;
        }
        throw new _MiscTemplateException(this, "Node name is null.");
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: 丨IL1i丨LI */
    public void mo9327IL1iLI(Locale locale) {
        Locale localeII = iI();
        super.mo9327IL1iLI(locale);
        if (!locale.equals(localeII)) {
            this.f14508iil1 = null;
            I1ILII1 i1ilii1 = this.f14515IillIi;
            if (i1ilii1 != null && i1ilii1.mo9452IL()) {
                this.f14515IillIi = null;
            }
            if (this.f29469iIlL1 != null) {
                for (int i = 0; i < 16; i++) {
                    LLi1 lLi1 = this.f29469iIlL1[i];
                    if (lLi1 != null && lLi1.mo9787IL()) {
                        this.f29469iIlL1[i] = null;
                    }
                }
            }
            this.f14514ILI = null;
            this.f14518ili = null;
        }
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public void mo9331IlL1ll1(String str) {
        String strLiil1L1l = Liil1L1l();
        super.mo9331IlL1ll1(str);
        if (!str.equals(strLiil1L1l) && this.f29469iIlL1 != null) {
            for (int i = 0; i < 16; i += 4) {
                this.f29469iIlL1[i + 1] = null;
            }
        }
    }

    /* JADX INFO: renamed from: 丨Lill丨IL, reason: contains not printable characters */
    public I1ILII1 m9396LillIL(String str, ii111i ii111iVar, boolean z) throws _MiscTemplateException, _TemplateModelException {
        try {
            return IL(str);
        } catch (TemplateValueFormatException e) {
            C3305ll c3305llILil = new C3305ll("Failed to get number format object for the ", new IllIli1(str), " number format string: ", e.getMessage()).ILil(ii111iVar);
            if (z) {
                throw new _TemplateModelException(e, this, c3305llILil);
            }
            throw new _MiscTemplateException(e, this, c3305llILil);
        }
    }

    /* JADX INFO: renamed from: 丨ii丨111i, reason: contains not printable characters */
    public LLi1 m9398ii111i(freemarker.template.I11li1 i11li1, ii111i ii111iVar, boolean z) {
        return ililL1L1(i11li1.I11li1(), ililL1L1.Lil(i11li1, ii111iVar).getClass(), ii111iVar, z);
    }

    @Override // freemarker.core.Configurable
    /* JADX INFO: renamed from: 丨ll丨I11I */
    public void mo9340llI11I(String str) {
        String strM9324lliiI1 = m9324lliiI1();
        super.mo9340llI11I(str);
        if (!str.equals(strM9324lliiI1) && this.f29469iIlL1 != null) {
            for (int i = 0; i < 16; i += 4) {
                this.f29469iIlL1[i + 3] = null;
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨ILiL, reason: contains not printable characters */
    public boolean m9401lILiL(C3314L1.IL1Iii iL1Iii) {
        m9399li(iL1Iii);
        try {
            try {
                return iL1Iii.I1I(this);
            } catch (TemplateException e) {
                m9372LiI1(e);
                this.f29460IIi1II.ILil();
                return true;
            }
        } finally {
            this.f29460IIi1II.ILil();
        }
    }

    /* JADX INFO: renamed from: 丨l丨L1, reason: contains not printable characters */
    public final LLi1 m9402lL1(String str, int i, Locale locale, TimeZone timeZone, boolean z) throws UndefinedCustomFormatException {
        LIIL liilM9297IIi;
        int length = str.length();
        char cCharAt = 0;
        if (length != 0) {
            cCharAt = str.charAt(0);
        }
        if (cCharAt == 'x' && length > 1 && str.charAt(1) == 's') {
            liilM9297IIi = C3271iL1.f29586I1I;
        } else if (cCharAt == 'i' && length > 2 && str.charAt(1) == 's' && str.charAt(2) == 'o') {
            liilM9297IIi = Ii11i.f29511I1I;
        } else if (cCharAt == '@' && length > 1 && ((m9391L1() || ILI1Ll()) && Character.isLetter(str.charAt(1)))) {
            int i2 = 1;
            while (i2 < length) {
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 == ' ' || cCharAt2 == '_') {
                    break;
                }
                i2++;
            }
            String strSubstring = str.substring(1, i2);
            if (i2 < length) {
                str = str.substring(i2 + 1);
            } else {
                str = "";
            }
            liilM9297IIi = m9297IIi(strSubstring);
            if (liilM9297IIi == null) {
                throw new UndefinedCustomFormatException("No custom date format was defined with name " + IIi.llI(strSubstring));
            }
        } else {
            liilM9297IIi = C3286ili.f29637IL1Iii;
        }
        return liilM9297IIi.IL1Iii(str, i, locale, timeZone, z, this);
    }

    /* JADX INFO: renamed from: 丨丨1, reason: contains not printable characters */
    public L111 m94041(String str) throws TemplateModelException {
        L111 l111M9388lilI1 = m9388lilI1(str);
        if (l111M9388lilI1 != I1IlL.f14900ill) {
            return l111M9388lilI1;
        }
        return null;
    }
}
