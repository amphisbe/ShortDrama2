package p096iI1;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.core.internal.preferences.SortedProperties;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import org.greenrobot.osgi.service.prefs.BackingStoreException;
import p041L1.AbstractC1234il;
import p074L1lI.I1I;
import p074L1lI.lLi1LL;
import p165lil.IIi;
import p165lil.ILLIi;
import p165lil.InterfaceC1101;
import p165lil.L1l;
import p165lil.l1IIi1;
import p165lil.li11;

/* JADX INFO: renamed from: iI丨1.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IiL implements IEclipsePreferences, lLi1LL {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static boolean f30041Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static boolean f30042LlLI1;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean f15292llL1ii;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Map f30043I1I;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final IiL f15294IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f15296iILLL1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final IEclipsePreferences[] f15290Ll1 = new IEclipsePreferences[0];

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final String[] f15291lIiI = new String[0];

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final String f15289ILl = String.valueOf(IOUtils.DIR_SEPARATOR_UNIX);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public AbstractC3362il f30046ILil = AbstractC3362il.f15318ill;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Object f15293IL = new Object();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f30047Ilil = false;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f15297lLi1LL = false;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f15295L11I = false;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final IIi f15298il = new IIi();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final IIi f30045ILL = new IIi();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f30044IL1Iii = null;

    /* JADX INFO: renamed from: iI丨1.I丨iL$IL1Iii */
    public class IL1Iii implements l1IIi1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ IEclipsePreferences.IL1Iii f30048I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ boolean f30050ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ IEclipsePreferences.NodeChangeEvent f15299IL;

        @Override // p165lil.l1IIi1
        public void handleException(Throwable th) {
        }

        public IL1Iii(boolean z, IEclipsePreferences.IL1Iii iL1Iii, IEclipsePreferences.NodeChangeEvent nodeChangeEvent) {
            this.f30050ILil = z;
            this.f30048I1I = iL1Iii;
            this.f15299IL = nodeChangeEvent;
        }

        @Override // p165lil.l1IIi1
        public void run() {
            if (this.f30050ILil) {
                this.f30048I1I.ILil(this.f15299IL);
            } else {
                this.f30048I1I.IL1Iii(this.f15299IL);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨1.I丨iL$ILil */
    public class ILil implements l1IIi1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ IEclipsePreferences.PreferenceChangeEvent f30051I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ IEclipsePreferences.ILil f30053ILil;

        @Override // p165lil.l1IIi1
        public void handleException(Throwable th) {
        }

        public ILil(IEclipsePreferences.ILil iLil, IEclipsePreferences.PreferenceChangeEvent preferenceChangeEvent) {
            this.f30053ILil = iLil;
            this.f30051I1I = preferenceChangeEvent;
        }

        @Override // p165lil.l1IIi1
        public void run() {
            this.f30053ILil.IL1Iii(this.f30051I1I);
        }
    }

    static {
        f30041Lil = false;
        f30042LlLI1 = false;
        f15292llL1ii = false;
        f30041Lil = Ll1.m10212IL().IL1Iii("org.eclipse.equinox.preferences/general", false);
        f30042LlLI1 = Ll1.m10212IL().IL1Iii("org.eclipse.equinox.preferences/set", false);
        f15292llL1ii = Ll1.m10212IL().IL1Iii("org.eclipse.equinox.preferences/get", false);
    }

    @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences, org.greenrobot.osgi.service.prefs.IL1Iii
    public org.greenrobot.osgi.service.prefs.IL1Iii IL1Iii(String str) {
        return m10205iILLl(str, true, null);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l */
    public boolean mo10170LIll(IEclipsePreferences iEclipsePreferences) {
        return true;
    }

    public InterfaceC1101 LL1IL() {
        return null;
    }

    public final IEclipsePreferences Lil() {
        IEclipsePreferences iEclipsePreferences = this;
        while (iEclipsePreferences.mo10203lLi1LL() != null) {
            iEclipsePreferences = (IEclipsePreferences) iEclipsePreferences.mo10203lLi1LL();
        }
        return iEclipsePreferences;
    }

    /* JADX INFO: renamed from: LlIl丨 */
    public void mo10176LlIl() {
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m10197iI1iI() {
        for (IiL iiL = this; iiL != null && !iiL.f15295L11I; iiL = (IiL) iiL.mo10203lLi1LL()) {
            iiL.f30047Ilil = true;
        }
    }

    /* JADX INFO: renamed from: lI丨II */
    public IEclipsePreferences mo10171lIII() {
        return null;
    }

    /* JADX INFO: renamed from: l丨liiI1 */
    public void mo10172lliiI1() {
    }

    public static String I11L(String str, String str2) {
        int length = str == null ? 0 : str.length();
        if (str2.indexOf(47) == -1) {
            if (length == 0) {
                return str2;
            }
            return String.valueOf(str) + IOUtils.DIR_SEPARATOR_UNIX + str2;
        }
        if (length == 0) {
            return "//" + str2;
        }
        return String.valueOf(str) + "//" + str2;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static String m10180I1L11L(String str) {
        return str == null ? "" : (str.length() <= 0 || str.charAt(0) != '/') ? str : str.length() == 0 ? "" : str.substring(1);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static Properties m10181IIiI(InterfaceC1101 interfaceC1101) throws Throwable {
        IllegalArgumentException illegalArgumentException;
        IOException iOException;
        Throwable th;
        if (f30041Lil) {
            AbstractC3361ILl.m10177IiL("Loading preferences from file: " + interfaceC1101);
        }
        Properties properties = new Properties();
        LlLI1 llLI1 = null;
        try {
            try {
                try {
                    LlLI1 llLI12 = new LlLI1(interfaceC1101.L1iI1());
                    try {
                        properties.load(llLI12);
                        llLI12.close();
                        return properties;
                    } catch (FileNotFoundException unused) {
                        llLI1 = llLI12;
                        if (f30041Lil) {
                            AbstractC3361ILl.m10177IiL("Preference file does not exist: " + interfaceC1101);
                        }
                        if (llLI1 != null) {
                            llLI1.close();
                        }
                        return properties;
                    } catch (IOException e) {
                        iOException = e;
                        String strIL1Iii = p240iIl.IL1Iii.IL1Iii(AbstractC3361ILl.f15283L11I, interfaceC1101);
                        LLL(new li11(1, "org.greenrobot.eclipse.equinox.preferences", 1, strIL1Iii, iOException));
                        throw new BackingStoreException(strIL1Iii, iOException);
                    } catch (IllegalArgumentException e2) {
                        illegalArgumentException = e2;
                        String strIL1Iii2 = p240iIl.IL1Iii.IL1Iii(AbstractC3361ILl.f15283L11I, interfaceC1101);
                        LLL(new li11(1, "org.greenrobot.eclipse.equinox.preferences", 1, strIL1Iii2, illegalArgumentException));
                        throw new BackingStoreException(strIL1Iii2, illegalArgumentException);
                    } catch (Throwable th2) {
                        th = th2;
                        llLI1 = llLI12;
                        if (llLI1 == null) {
                            throw th;
                        }
                        try {
                            llLI1.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                } catch (FileNotFoundException unused3) {
                } catch (IOException e3) {
                    iOException = e3;
                } catch (IllegalArgumentException e4) {
                    illegalArgumentException = e4;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused4) {
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static String m10182ILLIi(Properties properties) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            properties.store(byteArrayOutputStream, (String) null);
            byteArrayOutputStream.close();
            String string = byteArrayOutputStream.toString("UTF-8");
            String property = System.getProperty("line.separator");
            return string.substring(string.indexOf(property) + property.length());
        } catch (Throwable th) {
            byteArrayOutputStream.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static String m10183L111(String str, int i) {
        int i2 = str.indexOf(47) == 0 ? 1 : 0;
        int iIndexOf = str.indexOf(47, i2);
        if (iIndexOf == str.length() - 1) {
            iIndexOf = -1;
        }
        for (int i3 = 0; i3 < i; i3++) {
            if (iIndexOf == -1) {
                return null;
            }
            i2 = iIndexOf + 1;
            iIndexOf = str.indexOf(47, i2);
        }
        if (iIndexOf == -1) {
            iIndexOf = str.length();
        }
        return str.substring(i2, iIndexOf);
    }

    public static void iIi1(IiL iiL, Properties properties, boolean z) {
        String property = properties.getProperty("eclipse.preferences.version");
        if (property != null) {
            "1".equals(property);
        }
        properties.remove("eclipse.preferences.version");
        for (String str : properties.keySet()) {
            String property2 = properties.getProperty(str);
            if (property2 != null) {
                String[] strArrM10185lL = m10185lL(str);
                String strM10180I1L11L = m10180I1L11L(strArrM10185lL[0]);
                String str2 = strArrM10185lL[1];
                if (f30042LlLI1) {
                    AbstractC3361ILl.m10177IiL("Setting preference: " + strM10180I1L11L + IOUtils.DIR_SEPARATOR_UNIX + str2 + '=' + property2);
                }
                IiL iiL2 = (IiL) iiL.m10205iILLl(strM10180I1L11L, false, null);
                String strMo10188IIi = iiL2.mo10188IIi(str2, property2);
                if (z && !property2.equals(strMo10188IIi)) {
                    iiL2.m10207l(str2, strMo10188IIi, property2);
                }
            }
        }
        lIiI.m10218il().m10224lIlii();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String[] m10185lL(java.lang.String r6) {
        /*
            java.lang.String r0 = "//"
            int r0 = r6.indexOf(r0)
            r1 = 1
            r2 = 47
            r3 = 0
            r4 = 0
            r5 = -1
            if (r0 != r5) goto L20
            int r0 = r6.lastIndexOf(r2)
            if (r0 != r5) goto L16
            r5 = r4
            goto L2a
        L16:
            java.lang.String r5 = r6.substring(r3, r0)
            int r0 = r0 + r1
            java.lang.String r6 = r6.substring(r0)
            goto L2a
        L20:
            java.lang.String r5 = r6.substring(r3, r0)
            int r0 = r0 + 2
            java.lang.String r6 = r6.substring(r0)
        L2a:
            if (r5 == 0) goto L3e
            int r0 = r5.length()
            if (r0 != 0) goto L33
            goto L3f
        L33:
            char r0 = r5.charAt(r3)
            if (r0 != r2) goto L3e
            java.lang.String r4 = r5.substring(r1)
            goto L3f
        L3e:
            r4 = r5
        L3f:
            java.lang.String[] r6 = new java.lang.String[]{r4, r6}
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p096iI1.IiL.m10185lL(java.lang.String):java.lang.String[]");
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static int m10186LLlI1(String str) {
        return new StringTokenizer(str, String.valueOf(IOUtils.DIR_SEPARATOR_UNIX)).countTokens();
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    public void I1I(String str, String str2) {
        if (str == null || str2 == null) {
            throw null;
        }
        String strMo10188IIi = mo10188IIi(str, str2);
        if (str2.equals(strMo10188IIi)) {
            return;
        }
        m10197iI1iI();
        m10207l(str, strMo10188IIi, str2);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public IEclipsePreferences m10187ILl(String str, IEclipsePreferences iEclipsePreferences) {
        synchronized (this.f15293IL) {
            try {
                if (this.f30043I1I == null) {
                    this.f30043I1I = Collections.synchronizedMap(new HashMap());
                }
                this.f30043I1I.put(str, iEclipsePreferences == null ? str : iEclipsePreferences);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iEclipsePreferences;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public String mo10188IIi(String str, String str2) {
        synchronized (this.f15293IL) {
            try {
                LlLI1();
                String strILil = this.f30046ILil.ILil(str);
                if (strILil != null && strILil.equals(str2)) {
                    return strILil;
                }
                if (f30042LlLI1) {
                    AbstractC3361ILl.m10177IiL("Setting preference: " + mo10190IiL() + IOUtils.DIR_SEPARATOR_UNIX + str + '=' + str2);
                }
                this.f30046ILil = this.f30046ILil.Ilil(str, str2);
                return strILil;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String mo10190IiL() {
        if (this.f30044IL1Iii == null) {
            IiL iiL = this.f15294IiL;
            if (iiL == null) {
                this.f30044IL1Iii = f15289ILl;
            } else {
                String strMo10190IiL = iiL.mo10190IiL();
                if (strMo10190IiL.length() == 1) {
                    this.f30044IL1Iii = strMo10190IiL + name();
                } else {
                    this.f30044IL1Iii = strMo10190IiL + f15289ILl + name();
                }
            }
        }
        return this.f30044IL1Iii;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public void m10191L11(InterfaceC1101 interfaceC1101) {
        if (interfaceC1101 != null) {
            iIi1(this, m10181IIiI(interfaceC1101), false);
        } else if (f30041Lil) {
            AbstractC3361ILl.m10177IiL("Unable to determine location of preference file for node: " + mo10190IiL());
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public String m10192LIl() {
        final StringBuffer stringBuffer = new StringBuffer();
        try {
            mo10193Ll1(new I1I() { // from class: iI丨1.iI丨LLL1
                @Override // p074L1lI.I1I
                public final boolean IL1Iii(IEclipsePreferences iEclipsePreferences) {
                    return IiL.m10184lIiI(stringBuffer, iEclipsePreferences);
                }
            });
        } catch (BackingStoreException e) {
            System.out.println("Exception while calling #toDeepDebugString()");
            e.printStackTrace();
        }
        return stringBuffer.toString();
    }

    public void LlLI1() {
        if (this.f15295L11I) {
            throw new IllegalStateException(p240iIl.IL1Iii.IL1Iii(AbstractC3361ILl.f15286il, this.f15296iILLL1));
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public IEclipsePreferences[] m10196LlLLL(boolean z) {
        ArrayList arrayList = new ArrayList();
        for (String str : m10208()) {
            IEclipsePreferences iEclipsePreferencesM102091 = m102091(str, null, z);
            if (iEclipsePreferencesM102091 != null) {
                arrayList.add(iEclipsePreferencesM102091);
            }
        }
        return (IEclipsePreferences[]) arrayList.toArray(f15290Ll1);
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    public void flush() throws BackingStoreException {
        IEclipsePreferences iEclipsePreferencesM10200l1IIi1;
        synchronized (this.f15293IL) {
            iEclipsePreferencesM10200l1IIi1 = m10200l1IIi1();
        }
        if (iEclipsePreferencesM10200l1IIi1 != null) {
            iEclipsePreferencesM10200l1IIi1.flush();
        }
        lIiI.m10218il().m10224lIlii();
    }

    public void i1(boolean z) {
        this.f15297lLi1LL = z;
    }

    public void iIilII1(InterfaceC1101 interfaceC1101) throws Throwable {
        if (interfaceC1101 == null) {
            if (f30041Lil) {
                AbstractC3361ILl.m10177IiL("Unable to determine location of preference file for node: " + mo10190IiL());
                return;
            }
            return;
        }
        if (f30041Lil) {
            AbstractC3361ILl.m10177IiL("Saving preferences to file: " + interfaceC1101);
        }
        Properties propertiesIIlLiL = iIlLiL(new SortedProperties(), "");
        if (!propertiesIIlLiL.isEmpty()) {
            propertiesIIlLiL.put("eclipse.preferences.version", "1");
            iI(propertiesIIlLiL, interfaceC1101);
        } else {
            if (!interfaceC1101.L1iI1().exists() || interfaceC1101.L1iI1().delete()) {
                return;
            }
            LLL(new li11(2, "org.greenrobot.eclipse.equinox.preferences", 2, p240iIl.IL1Iii.IL1Iii(AbstractC3361ILl.f15285lLi1LL, interfaceC1101), null));
        }
    }

    @Override // p074L1lI.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public IEclipsePreferences mo2755iILLL1(IEclipsePreferences iEclipsePreferences, String str) {
        return I11li1((IiL) iEclipsePreferences, str, null);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public void m10198ili11(iIi1 iii1) {
        AbstractC3362il abstractC3362il;
        synchronized (this.f15293IL) {
            abstractC3362il = this.f30046ILil;
        }
        abstractC3362il.mo10234L11I(iii1);
        for (IEclipsePreferences iEclipsePreferences : m10196LlLLL(false)) {
            if (iEclipsePreferences instanceof IiL) {
                ((IiL) iEclipsePreferences).m10198ili11(iii1);
            }
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean m10199ill() {
        return this.f15297lLi1LL;
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    public String[] keys() {
        String[] strArrMo10233IL;
        synchronized (this.f15293IL) {
            LlLI1();
            strArrMo10233IL = this.f30046ILil.mo10233IL();
        }
        return strArrMo10233IL;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public InterfaceC1101 m10201lIlii(InterfaceC1101 interfaceC1101, String str) {
        if (interfaceC1101 == null) {
            return null;
        }
        return interfaceC1101.mo13224iILLL1(".settings").mo13224iILLL1(str).mo13221LlIl("prefs");
    }

    public IiL llI(IiL iiL, String str, Object obj) {
        return new IiL(iiL, str);
    }

    public void llliI(IEclipsePreferences.NodeChangeEvent nodeChangeEvent, boolean z) {
        IIi iIi = this.f15298il;
        if (iIi == null) {
            return;
        }
        Iterator it = iIi.iterator();
        while (it.hasNext()) {
            ILLIi.Ilil(new IL1Iii(z, (IEclipsePreferences.IL1Iii) it.next(), nodeChangeEvent));
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public String[] m10202llL1ii(InterfaceC1101 interfaceC1101) {
        if (interfaceC1101 == null) {
            return f15291lIiI;
        }
        InterfaceC1101 interfaceC1101Mo13224iILLL1 = interfaceC1101.mo13224iILLL1(".settings");
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = interfaceC1101Mo13224iILLL1.L1iI1().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    if (name.endsWith(".prefs")) {
                        arrayList.add(name.substring(0, name.length() - 6));
                    }
                }
            }
        }
        return (String[]) arrayList.toArray(f15291lIiI);
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    public String name() {
        return this.f15296iILLL1;
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    public void remove(String str) {
        synchronized (this.f15293IL) {
            try {
                LlLI1();
                String strILil = this.f30046ILil.ILil(str);
                if (strILil == null) {
                    return;
                }
                this.f30046ILil = this.f30046ILil.mo10235lLi1LL(str);
                m10197iI1iI();
                m10207l(str, strILil, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m10207l(String str, Object obj, Object obj2) {
        if (this.f30045ILL == null) {
            return;
        }
        IEclipsePreferences.PreferenceChangeEvent preferenceChangeEvent = new IEclipsePreferences.PreferenceChangeEvent(this, str, obj, obj2);
        Iterator it = this.f30045ILL.iterator();
        while (it.hasNext()) {
            ILLIi.Ilil(new ILil((IEclipsePreferences.ILil) it.next(), preferenceChangeEvent));
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public String[] m10208() {
        synchronized (this.f15293IL) {
            try {
                Map map = this.f30043I1I;
                if (map != null && map.size() != 0) {
                    return (String[]) this.f30043I1I.keySet().toArray(f15291lIiI);
                }
                return f15291lIiI;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public IEclipsePreferences m102091(String str, Object obj, boolean z) {
        synchronized (this.f15293IL) {
            try {
                Map map = this.f30043I1I;
                if (map == null) {
                    return null;
                }
                Object obj2 = map.get(str);
                if (obj2 == null) {
                    return null;
                }
                if (obj2 instanceof IEclipsePreferences) {
                    return (IEclipsePreferences) obj2;
                }
                if (z) {
                    return m10187ILl(str, I11li1(this, str, obj));
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public IiL(IiL iiL, String str) {
        this.f15294IiL = iiL;
        this.f15296iILLL1 = str;
    }

    public static void LLL(L1l l1l) {
        AbstractC1234il.I1I(l1l);
    }

    public static void iI(Properties properties, InterfaceC1101 interfaceC1101) throws Throwable {
        IOException iOException;
        Throwable th;
        File parentFile = interfaceC1101.L1iI1().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            llL1ii lll1ii = null;
            try {
                try {
                    llL1ii lll1ii2 = new llL1ii(new File(interfaceC1101.mo13234LLlI1()));
                    try {
                        lll1ii2.write(m10182ILLIi(properties).getBytes("UTF-8"));
                        lll1ii2.flush();
                        try {
                            lll1ii2.close();
                        } catch (IOException unused) {
                        }
                    } catch (IOException e) {
                        iOException = e;
                        String strIL1Iii = p240iIl.IL1Iii.IL1Iii(AbstractC3361ILl.f30034ILL, interfaceC1101);
                        LLL(new li11(4, "org.greenrobot.eclipse.equinox.preferences", 4, strIL1Iii, iOException));
                        throw new BackingStoreException(strIL1Iii, iOException);
                    } catch (Throwable th2) {
                        th = th2;
                        lll1ii = lll1ii2;
                        if (lll1ii != null) {
                            try {
                                lll1ii.close();
                                throw th;
                            } catch (IOException unused2) {
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    iOException = e2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static /* synthetic */ boolean m10184lIiI(StringBuffer stringBuffer, IEclipsePreferences iEclipsePreferences) throws BackingStoreException {
        stringBuffer.append(iEclipsePreferences);
        stringBuffer.append('\n');
        for (String str : iEclipsePreferences.keys()) {
            stringBuffer.append(iEclipsePreferences.mo10190IiL());
            stringBuffer.append(f15289ILl);
            stringBuffer.append(str);
            stringBuffer.append('=');
            stringBuffer.append(iEclipsePreferences.get(str, "*default*"));
            stringBuffer.append('\n');
        }
        return true;
    }

    public IEclipsePreferences I11li1(IiL iiL, String str, Object obj) {
        String string;
        IiL iiLLlI = llI(iiL, str, obj);
        iiL.m10187ILl(str, iiLLlI);
        IEclipsePreferences iEclipsePreferencesMo10171lIII = iiLLlI.mo10171lIII();
        if (iEclipsePreferencesMo10171lIII != null && iiLLlI == iEclipsePreferencesMo10171lIII && !mo10170LIll(iiLLlI) && !iiLLlI.m10199ill()) {
            try {
                try {
                    iiLLlI.i1(true);
                    iiLLlI.mo10176LlIl();
                    iiLLlI.mo10173();
                    iiLLlI.mo10172lliiI1();
                    iiLLlI.flush();
                    iiLLlI.i1(false);
                    return iiLLlI;
                } catch (BackingStoreException e) {
                    InterfaceC1101 interfaceC1101LL1IL = iiLLlI.LL1IL();
                    String str2 = AbstractC3361ILl.f15283L11I;
                    if (interfaceC1101LL1IL == null) {
                        string = "";
                    } else {
                        string = interfaceC1101LL1IL.toString();
                    }
                    AbstractC1234il.I1I(new li11(4, "org.greenrobot.eclipse.equinox.preferences", 4, p240iIl.IL1Iii.IL1Iii(str2, string), e));
                    iiLLlI.i1(false);
                    return iiLLlI;
                }
            } catch (Throwable th) {
                iiLLlI.i1(false);
                throw th;
            }
        }
        return iiLLlI;
    }

    @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences
    public void ILL(IEclipsePreferences.IL1Iii iL1Iii) {
        LlLI1();
        this.f15298il.IL1Iii(iL1Iii);
        if (f30041Lil) {
            AbstractC3361ILl.m10177IiL("Added preference node change listener: " + iL1Iii + " to: " + mo10190IiL());
        }
    }

    @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences
    public void ILil(IEclipsePreferences.IL1Iii iL1Iii) {
        LlLI1();
        IIi iIi = this.f15298il;
        if (iIi != null) {
            iIi.ILil(iL1Iii);
            if (f30041Lil) {
                AbstractC3361ILl.m10177IiL("Removed preference node change listener: " + iL1Iii + " from: " + mo10190IiL());
            }
        }
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    public double Ilil(String str, double d) {
        String strM10194L1l = m10194L1l(str);
        if (strM10194L1l != null) {
            try {
                return Double.parseDouble(strM10194L1l);
            } catch (NumberFormatException unused) {
            }
        }
        return d;
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String[] mo10189IL() {
        LlLI1();
        String[] strArrM10208 = m10208();
        int length = strArrM10208.length;
        return strArrM10208;
    }

    @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void mo10193Ll1(I1I i1i) throws BackingStoreException {
        if (i1i.IL1Iii(this)) {
            for (IEclipsePreferences iEclipsePreferences : m10196LlLLL(true)) {
                iEclipsePreferences.mo10193Ll1(i1i);
            }
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public String m10194L1l(String str) {
        String strILil;
        str.getClass();
        LlLI1();
        synchronized (this.f15293IL) {
            strILil = this.f30046ILil.ILil(str);
        }
        if (f15292llL1ii) {
            AbstractC3361ILl.m10177IiL("Getting preference value: " + mo10190IiL() + IOUtils.DIR_SEPARATOR_UNIX + str + "->" + strILil);
        }
        return strILil;
    }

    @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo10195L11I(IEclipsePreferences.ILil iLil) {
        LlLI1();
        this.f30045ILL.IL1Iii(iLil);
        if (f30041Lil) {
            AbstractC3361ILl.m10177IiL("Added preference property change listener: " + iLil + " to: " + mo10190IiL());
        }
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    public String get(String str, String str2) {
        String strM10194L1l = m10194L1l(str);
        if (strM10194L1l == null) {
            return str2;
        }
        return strM10194L1l;
    }

    public Properties iIlLiL(Properties properties, String str) {
        boolean z;
        AbstractC3362il abstractC3362il;
        String strName;
        if (str.length() != 0) {
            z = true;
        } else {
            z = false;
        }
        synchronized (this.f15293IL) {
            abstractC3362il = this.f30046ILil;
        }
        for (String str2 : abstractC3362il.mo10233IL()) {
            String strILil = abstractC3362il.ILil(str2);
            if (strILil != null) {
                properties.put(I11L(str, str2), strILil);
            }
        }
        for (IEclipsePreferences iEclipsePreferences : m10196LlLLL(true)) {
            IiL iiL = (IiL) iEclipsePreferences;
            if (z) {
                strName = str + f15289ILl + iiL.name();
            } else {
                strName = iiL.name();
            }
            iiL.iIlLiL(properties, strName);
        }
        return properties;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public IEclipsePreferences m10200l1IIi1() throws Throwable {
        LlLI1();
        IEclipsePreferences iEclipsePreferencesMo10171lIII = mo10171lIII();
        if (iEclipsePreferencesMo10171lIII == null) {
            for (String str : mo10189IL()) {
                IL1Iii(str).flush();
            }
            return null;
        }
        if (this != iEclipsePreferencesMo10171lIII) {
            return iEclipsePreferencesMo10171lIII;
        }
        if (!this.f30047Ilil) {
            return null;
        }
        this.f30047Ilil = false;
        try {
            m10204li11();
            return null;
        } catch (BackingStoreException e) {
            this.f30047Ilil = true;
            throw e;
        }
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public org.greenrobot.osgi.service.prefs.IL1Iii mo10203lLi1LL() {
        LlLI1();
        return this.f15294IiL;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m10204li11() throws Throwable {
        iIilII1(LL1IL());
    }

    public String toString() {
        return mo10190IiL();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public IEclipsePreferences m10205iILLl(String str, boolean z, Object obj) {
        String strSubstring;
        String strSubstring2;
        LlLI1();
        if (str.length() == 0) {
            return this;
        }
        boolean z2 = false;
        if (str.charAt(0) == '/') {
            return (IEclipsePreferences) Lil().IL1Iii(str.substring(1));
        }
        int iIndexOf = str.indexOf(47);
        if (iIndexOf == -1) {
            strSubstring = str;
        } else {
            strSubstring = str.substring(0, iIndexOf);
        }
        IEclipsePreferences iEclipsePreferencesM102091 = m102091(strSubstring, obj, true);
        if (iEclipsePreferencesM102091 == null) {
            iEclipsePreferencesM102091 = I11li1(this, strSubstring, obj);
            z2 = true;
        }
        if (z2 && z) {
            llliI(new IEclipsePreferences.NodeChangeEvent(this, iEclipsePreferencesM102091), true);
        }
        if (iIndexOf == -1) {
            strSubstring2 = "";
        } else {
            strSubstring2 = str.substring(iIndexOf + 1);
        }
        return (IEclipsePreferences) iEclipsePreferencesM102091.IL1Iii(strSubstring2);
    }

    @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void mo10206il(IEclipsePreferences.ILil iLil) {
        LlLI1();
        IIi iIi = this.f30045ILL;
        if (iIi != null) {
            iIi.ILil(iLil);
            if (f30041Lil) {
                AbstractC3361ILl.m10177IiL("Removed preference property change listener: " + iLil + " from: " + mo10190IiL());
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨 */
    public void mo10173() {
        m10191L11(LL1IL());
    }
}
