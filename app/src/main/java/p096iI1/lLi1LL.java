package p096iI1;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import p165lil.InterfaceC1101;
import p165lil.LlIl;

/* JADX INFO: renamed from: iI丨1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lLi1LL extends IiL {

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static Properties f15312LlLLL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static Properties f15314l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static Properties f153151;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f30069I11li1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public Thread f30070iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public String f30071iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public IiL f15316lIlii;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public WeakReference f15317lL;

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public static Set f30067I11L = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static final InterfaceC1101 f30068llliI = new LlIl("$nl$");

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static String f15313lIII = null;

    public lLi1LL() {
        this(null, null);
    }

    @Override // p096iI1.IiL, org.greenrobot.osgi.service.prefs.IL1Iii
    public void flush() {
    }

    public lLi1LL(IiL iiL, String str, Object obj) {
        this(iiL, str);
        this.f15317lL = new WeakReference(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[Catch: IOException -> 0x0074, PHI: r2
  0x0043: PHI (r2v4 java.io.BufferedInputStream) = (r2v2 java.io.BufferedInputStream), (r2v3 java.io.BufferedInputStream), (r2v5 java.io.BufferedInputStream) binds: [B:21:0x0041, B:26:0x005b, B:30:0x0071] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x0074, blocks: (B:5:0x0013, B:22:0x0043), top: B:42:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Properties I1IILIIL(java.lang.String r10) throws java.lang.Throwable {
        /*
            r9 = this;
            java.util.Properties r1 = new java.util.Properties
            r1.<init>()
            r2 = 0
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L26 java.lang.IllegalArgumentException -> L29 java.io.IOException -> L2c java.io.FileNotFoundException -> L5c
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L26 java.lang.IllegalArgumentException -> L29 java.io.IOException -> L2c java.io.FileNotFoundException -> L5c
            r0.<init>(r10)     // Catch: java.lang.Throwable -> L26 java.lang.IllegalArgumentException -> L29 java.io.IOException -> L2c java.io.FileNotFoundException -> L5c
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L26 java.lang.IllegalArgumentException -> L29 java.io.IOException -> L2c java.io.FileNotFoundException -> L5c
            r1.load(r3)     // Catch: java.lang.Throwable -> L17 java.lang.IllegalArgumentException -> L1c java.io.IOException -> L20 java.io.FileNotFoundException -> L24
            r3.close()     // Catch: java.io.IOException -> L74
            return r1
        L17:
            r0 = move-exception
            r10 = r0
            r2 = r3
            goto L75
        L1c:
            r0 = move-exception
            r8 = r0
            r2 = r3
            goto L2f
        L20:
            r0 = move-exception
            r8 = r0
            r2 = r3
            goto L47
        L24:
            r2 = r3
            goto L5c
        L26:
            r0 = move-exception
            r10 = r0
            goto L75
        L29:
            r0 = move-exception
            r8 = r0
            goto L2f
        L2c:
            r0 = move-exception
            r8 = r0
            goto L47
        L2f:
            java.lang.String r0 = p096iI1.AbstractC3361ILl.f15283L11I     // Catch: java.lang.Throwable -> L26
            java.lang.String r7 = p240iIl.IL1Iii.IL1Iii(r0, r10)     // Catch: java.lang.Throwable -> L26
            li丨l.l丨丨i11 r3 = new li丨l.l丨丨i11     // Catch: java.lang.Throwable -> L26
            java.lang.String r5 = "org.greenrobot.eclipse.equinox.preferences"
            r6 = 4
            r4 = 4
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L26
            p041L1.AbstractC1234il.I1I(r3)     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L74
        L43:
            r2.close()     // Catch: java.io.IOException -> L74
            goto L74
        L47:
            java.lang.String r0 = p096iI1.AbstractC3361ILl.f15283L11I     // Catch: java.lang.Throwable -> L26
            java.lang.String r7 = p240iIl.IL1Iii.IL1Iii(r0, r10)     // Catch: java.lang.Throwable -> L26
            li丨l.l丨丨i11 r3 = new li丨l.l丨丨i11     // Catch: java.lang.Throwable -> L26
            java.lang.String r5 = "org.greenrobot.eclipse.equinox.preferences"
            r6 = 4
            r4 = 4
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L26
            p041L1.AbstractC1234il.I1I(r3)     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L74
            goto L43
        L5c:
            boolean r0 = p096iI1.IiL.f30041Lil     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L71
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L26
            java.lang.String r3 = "Preference customization file not found: "
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L26
            r0.append(r10)     // Catch: java.lang.Throwable -> L26
            java.lang.String r10 = r0.toString()     // Catch: java.lang.Throwable -> L26
            p096iI1.AbstractC3361ILl.m10177IiL(r10)     // Catch: java.lang.Throwable -> L26
        L71:
            if (r2 == 0) goto L74
            goto L43
        L74:
            return r1
        L75:
            if (r2 == 0) goto L7a
            r2.close()     // Catch: java.io.IOException -> L7a
        L7a:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p096iI1.lLi1LL.I1IILIIL(java.lang.String):java.util.Properties");
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final void m10227I() {
        Properties properties = f15312LlLLL;
        if (properties != null) {
            m10230iiIIi11(null, properties, null);
        }
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public boolean mo10170LIll(IEclipsePreferences iEclipsePreferences) {
        return f30067I11L.contains(iEclipsePreferences.name());
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m10229iILilI() {
        if (f15314l.isEmpty()) {
            return;
        }
        m10230iiIIi11(null, f15314l, f153151);
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public final String m10231lIIiIlL(String str, Properties properties) {
        if (properties == null || str.startsWith("%%") || !str.startsWith("%")) {
            return str;
        }
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(" ");
        String strSubstring = iIndexOf == -1 ? strTrim.substring(1) : strTrim.substring(1, iIndexOf);
        if (iIndexOf != -1) {
            strTrim = strTrim.substring(iIndexOf + 1);
        }
        return properties.getProperty(strSubstring, strTrim);
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: lI丨II */
    public IEclipsePreferences mo10171lIII() {
        if (this.f15316lIlii == null) {
            if (this.f30071iIlLiL == null) {
                return null;
            }
            IiL iiL = this;
            for (int i = 2; i < this.f30069I11li1; i++) {
                iiL = (IiL) iiL.mo10203lLi1LL();
            }
            this.f15316lIlii = iiL;
        }
        return this.f15316lIlii;
    }

    public final void lL() {
        if (f15314l == null) {
            ILil.IL1Iii();
            AbstractC3361ILl.m10177IiL("Product-specified preferences called before plugin is started");
            if (f15314l == null) {
                f15314l = new Properties();
            }
        }
        if (f15312LlLLL == null) {
            String str = f15313lIII;
            if (str == null) {
                if (IiL.f30041Lil) {
                    AbstractC3361ILl.m10177IiL("Command-line preferences customization file not specified.");
                }
            } else {
                if (IiL.f30041Lil) {
                    AbstractC3361ILl.m10177IiL("Using command-line preference customization file: " + str);
                }
                f15312LlLLL = I1IILIIL(str);
            }
        }
    }

    @Override // p096iI1.IiL
    public IiL llI(IiL iiL, String str, Object obj) {
        return new lLi1LL(iiL, str, obj);
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: l丨liiI1 */
    public void mo10172lliiI1() {
        f30067I11L.add(name());
    }

    public static String L1iI1(String str) {
        int iIndexOf;
        int i;
        if (str.length() < 2 || (iIndexOf = str.indexOf(47, 1)) == -1 || (i = iIndexOf + 1) >= str.length()) {
            return null;
        }
        return str.substring(i);
    }

    public final void I1() {
        WeakReference weakReferenceIlil = lIiI.m10218il().Ilil(name(), this.f15317lL);
        if (weakReferenceIlil != null) {
            this.f15317lL = weakReferenceIlil;
        }
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: I丨Ii */
    public String mo10188IIi(String str, String str2) {
        String strL1iI1;
        String strMo10188IIi = super.mo10188IIi(str, str2);
        if (l1Lll() && (strL1iI1 = L1iI1(mo10190IiL())) != null) {
            lIiI.m10218il().IL1Iii().IL1Iii("bundle_defaults").IL1Iii(strL1iI1).I1I(str, str2);
        }
        return strMo10188IIi;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final void m10228LlLiLL() {
        Ll1.m10212IL().ILil(name());
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final void m10230iiIIi11(String str, Properties properties, Properties properties2) {
        String strSubstring;
        Enumeration enumerationKeys = properties.keys();
        while (enumerationKeys.hasMoreElements()) {
            String strSubstring2 = (String) enumerationKeys.nextElement();
            String property = properties.getProperty(strSubstring2);
            if (property != null) {
                int iIndexOf = strSubstring2.indexOf(IiL.f15289ILl);
                if (str == null && iIndexOf > 0) {
                    strSubstring = strSubstring2.substring(0, iIndexOf);
                    strSubstring2 = strSubstring2.substring(iIndexOf, strSubstring2.length());
                } else {
                    strSubstring = str;
                }
                String[] strArrM10185lL = IiL.m10185lL(strSubstring2);
                String strM10180I1L11L = IiL.m10180I1L11L(strArrM10185lL[0]);
                String str2 = strArrM10185lL[1];
                if (name().equals(strSubstring)) {
                    String strM10231lIIiIlL = m10231lIIiIlL(property, properties2);
                    if (IiL.f30042LlLI1) {
                        AbstractC3361ILl.m10177IiL("Setting default preference: " + new LlIl(mo10190IiL()).mo13224iILLL1(strM10180I1L11L).mo13224iILLL1(str2) + '=' + strM10231lIIiIlL);
                    }
                    ((IiL) m10205iILLl(strM10180I1L11L.toString(), false, null)).mo10188IIi(str2, strM10231lIIiIlL);
                }
            }
        }
    }

    public final void ill1LI1l() {
        IEclipsePreferences iEclipsePreferencesMo10171lIII = mo10171lIII();
        if (iEclipsePreferencesMo10171lIII instanceof lLi1LL) {
            ((lLi1LL) iEclipsePreferencesMo10171lIII).f30070iIi1 = Thread.currentThread();
        }
    }

    public final boolean l1Lll() {
        IEclipsePreferences iEclipsePreferencesMo10171lIII = mo10171lIII();
        if (!(iEclipsePreferencesMo10171lIII instanceof lLi1LL) || ((lLi1LL) iEclipsePreferencesMo10171lIII).f30070iIi1 != Thread.currentThread()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final void m10232i11i() {
        IEclipsePreferences iEclipsePreferencesMo10171lIII = mo10171lIII();
        if (iEclipsePreferencesMo10171lIII instanceof lLi1LL) {
            ((lLi1LL) iEclipsePreferencesMo10171lIII).f30070iIi1 = null;
        }
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public void mo10173() {
        ill1LI1l();
        try {
            I1();
            m10228LlLiLL();
            m10232i11i();
            lL();
            m10229iILilI();
            m10227I();
        } catch (Throwable th) {
            m10232i11i();
            throw th;
        }
    }

    public lLi1LL(IiL iiL, String str) {
        super(iiL, str);
        if (iiL instanceof lLi1LL) {
            this.f15317lL = ((lLi1LL) iiL).f15317lL;
        }
        String strMo10190IiL = mo10190IiL();
        int iM10186LLlI1 = IiL.m10186LLlI1(strMo10190IiL);
        this.f30069I11li1 = iM10186LLlI1;
        if (iM10186LLlI1 < 2) {
            return;
        }
        this.f30071iIlLiL = IiL.m10183L111(strMo10190IiL, 1);
    }
}
