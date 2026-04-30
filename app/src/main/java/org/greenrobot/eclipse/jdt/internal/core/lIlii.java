package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.InterfaceC0066;
import iI1Lll.C3355ILl;
import iI1Lll.IiL;
import iI1Lll.L11I;
import iiiL.IIi;
import iiiL.LI11;
import iiiL.iI1L1Ll;
import iiiL.iI1iI;
import iiiL.iIl1il;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.jar.Manifest;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import org.greenrobot.eclipse.jdt.core.C1;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LIll;
import org.greenrobot.eclipse.jdt.core.Ll1;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.iIi1;
import org.greenrobot.osgi.service.prefs.BackingStoreException;
import p165lil.InterfaceC1101;
import p165lil.L1l;
import p165lil.LlIl;
import p165lil.li11;
import p165lil.lliiI1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class lIlii extends iIl1il implements LlLLL, InterfaceC0066 {

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static ArrayList f18779I;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public IEclipsePreferences.ILil f32739i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public IEclipsePreferences.IL1Iii f32740iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.Lil[] f18782ili11 = new org.greenrobot.eclipse.jdt.core.Lil[0];

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final boolean f18780LIl = !new File("Temp").equals(new File("temp"));

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final String[] f32738iI = p046LIIi.ILil.f22450I1I;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.Lil[] f18781LlLiLL = new org.greenrobot.eclipse.jdt.core.Lil[0];

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨lii$I1I */
    public class I1I extends JavaModelManager.LlLI1 {
        @Override // org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.LlLI1
        public L11I IL1Iii() {
            return null;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨lii$IL1Iii */
    public class IL1Iii implements IEclipsePreferences.IL1Iii {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ IEclipsePreferences f32742ILil;

        @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.IL1Iii
        public void ILil(IEclipsePreferences.NodeChangeEvent nodeChangeEvent) {
        }

        public IL1Iii(IEclipsePreferences iEclipsePreferences) {
            this.f32742ILil = iEclipsePreferences;
        }

        @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.IL1Iii
        public void IL1Iii(IEclipsePreferences.NodeChangeEvent nodeChangeEvent) {
            if (nodeChangeEvent.getChild() == this.f32742ILil) {
                JavaModelManager.m15021().lI1I1(lIlii.this);
            }
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨lii$ILil */
    public class ILil implements IEclipsePreferences.ILil {
        public ILil() {
        }

        @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.ILil
        public void IL1Iii(IEclipsePreferences.PreferenceChangeEvent preferenceChangeEvent) {
            String key = preferenceChangeEvent.getKey();
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            if (key.startsWith("org.greenrobot.eclipse.jdt.core")) {
                if (key.equals("org.greenrobot.eclipse.jdt.core.builder.cleanOutputFolder") || key.equals("org.greenrobot.eclipse.jdt.core.builder.resourceCopyExclusionFilter") || key.equals("org.greenrobot.eclipse.jdt.core.builder.duplicateResourceTask") || key.equals("org.greenrobot.eclipse.jdt.core.builder.recreateModifiedClassFileInOutputFolder") || key.equals("org.greenrobot.eclipse.jdt.core.builder.invalidClasspath") || key.equals("org.greenrobot.eclipse.jdt.core.classpath.exclusionPatterns") || key.equals("org.greenrobot.eclipse.jdt.core.classpath.multipleOutputLocations") || key.equals("org.greenrobot.eclipse.jdt.core.incompleteClasspath") || key.equals("org.greenrobot.eclipse.jdt.core.circularClasspath") || key.equals("org.greenrobot.eclipse.jdt.core.classpath.outputOverlappingAnotherSource") || key.equals("org.greenrobot.eclipse.jdt.core.incompatibleJDKLevel") || key.equals("org.greenrobot.eclipse.jdt.core.classpath.mainOnlyProjectHasTestOnlyDependency") || key.equals("org.greenrobot.eclipse.jdt.core.compiler.codegen.targetPlatform")) {
                    javaModelManagerM15021.f18709LLlI1.ILil(lIlii.this);
                }
                javaModelManagerM15021.LIlLi(lIlii.this);
                lIlii.this.ii1();
            }
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨lii$I丨L, reason: invalid class name */
    public static class IL {
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨lii$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public org.greenrobot.eclipse.jdt.core.Lil[] f32745IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public C1 f32746ILil = iI1iI.f15617ILl;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public HashMap f32744I1I = new HashMap();

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Map f18783IL = new HashMap();

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public org.greenrobot.eclipse.jdt.core.Lil[] f32747Ilil = null;
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨lii$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends Lil {
        @Override // org.greenrobot.eclipse.jdt.internal.core.Lil, org.greenrobot.eclipse.jdt.internal.core.C1
        public l LI1(String[] strArr) {
            return il(strArr, null);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.Lil, org.greenrobot.eclipse.jdt.internal.core.C1
        public boolean l11(LI11 li11, L11I l11i) {
            return true;
        }

        public lLi1LL(InterfaceC1101 interfaceC1101, Ll1[] ll1Arr) {
            super(null, interfaceC1101, lIlii.this, ll1Arr);
        }

        public l il(String[] strArr, String str) {
            InterfaceC1101 interfaceC1101 = this.f32705iIilII1;
            if (str == null) {
                str = "java.base";
            }
            return new IIi(new iIlLiL(interfaceC1101, str, lIlii.this, this.f18728LIl), strArr);
        }
    }

    public lIlii() {
        super(null);
    }

    public static boolean IlILI(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, org.greenrobot.eclipse.jdt.core.Lil[] lilArr2, InterfaceC1101 interfaceC1101, InterfaceC1101 interfaceC11012) {
        int length = lilArr.length;
        if (length != lilArr2.length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (!lilArr[i].equals(lilArr2[i])) {
                return false;
            }
        }
        return interfaceC1101 == null ? interfaceC11012 == null : interfaceC1101.equals(interfaceC11012);
    }

    public String I1II() {
        throw null;
    }

    public void I1i(JavaModelManager.LlLI1 llLI1, boolean z, boolean z2) {
        int i;
        if (f18779I != null) {
            i1iL1(1, this);
        }
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        boolean zI1IILIIL = javaModelManagerM15021.I1IILIIL(this);
        if (!zI1IILIIL) {
            try {
                javaModelManagerM15021.m15047iLiLI(this, true);
            } catch (Throwable th) {
                if (!zI1IILIIL) {
                    javaModelManagerM15021.m15047iLiLI(this, false);
                }
                if (f18779I != null) {
                    i1iL1(3, this);
                }
                throw th;
            }
        }
        org.greenrobot.eclipse.jdt.core.Lil[][] lilArrM15079IL = new org.greenrobot.eclipse.jdt.core.Lil[2][];
        synchronized (llLI1) {
            try {
                org.greenrobot.eclipse.jdt.core.Lil[] lilArr = llLI1.f32682I1I;
                lilArrM15079IL[0] = lilArr;
                lilArrM15079IL[1] = llLI1.f18716IL;
                if (lilArr == null) {
                    lilArrM15079IL = llLI1.m15079IL(this);
                }
                i = llLI1.f18723lLi1LL;
            } finally {
            }
        }
        iILLL1 iilll1M15141LII1 = m15141LII1(lilArrM15079IL[0], lilArrM15079IL[1], z, true);
        if (f18779I != null) {
            i1iL1(2, this);
        }
        llLI1.m15081L11I(iilll1M15141LII1.f32745IL1Iii, iilll1M15141LII1.f32747Ilil, iilll1M15141LII1.f32744I1I, iilll1M15141LII1.f18783IL, z ? JavaModelManager.LlLI1.f18714lIlii : iilll1M15141LII1.f32746ILil, i, z2);
        if (!zI1IILIIL) {
            javaModelManagerM15021.m15047iLiLI(this, false);
        }
        if (f18779I != null) {
            i1iL1(3, this);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        throw null;
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLLL
    public IiL L1iI1() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public iI1L1Ll L1ii1() {
        return null;
    }

    public LIll[] LI1(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, boolean z, boolean z2, Map map) {
        return m15139IiILI(lilArr, z, z2, map, false);
    }

    public LIll[] LIIIiI(org.greenrobot.eclipse.jdt.core.Lil lil) {
        int i;
        try {
        } catch (JavaModelException unused) {
        }
        for (org.greenrobot.eclipse.jdt.core.Lil lil2 : lILi1lLl()) {
            if (lil2.equals(lil)) {
                return LI1(m15147llL1(new org.greenrobot.eclipse.jdt.core.Lil[]{lil}), false, true, null);
            }
            return new LIll[0];
        }
        return new LIll[0];
    }

    public void LIlIlIL(org.greenrobot.eclipse.jdt.core.Lil lil, LlIII.llliI lllii, HashSet hashSet, org.greenrobot.eclipse.jdt.core.Lil lil2, boolean z, boolean z2, Map map) {
        illl(lil, lllii, hashSet, lil2, z, z2, map, false);
    }

    public org.greenrobot.eclipse.jdt.core.Lil[] LLii1I() {
        throw null;
    }

    public final InterfaceC1101 Li1iLi() {
        throw null;
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: Lil丨I丨 */
    public L11I mo10398LilI(C1 c1) {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.l1IIi1
    public void close() {
        JavaModelManager.LlLI1 llLI1M15023I1L11L;
        IEclipsePreferences iEclipsePreferences;
        if (m15134lIiILl1(null) && (llLI1M15023I1L11L = JavaModelManager.m15021().m15023I1L11L(null, false)) != null && (iEclipsePreferences = llLI1M15023I1L11L.f18721lIiI) != null) {
            IEclipsePreferences iEclipsePreferences2 = (IEclipsePreferences) iEclipsePreferences.mo10203lLi1LL();
            IEclipsePreferences.IL1Iii iL1Iii = this.f32740iIilII1;
            if (iL1Iii != null) {
                iEclipsePreferences2.ILil(iL1Iii);
                this.f32740iIilII1 = null;
            }
            IEclipsePreferences.ILil iLil = this.f32739i1;
            if (iLil != null) {
                llLI1M15023I1L11L.f18721lIiI.mo10206il(iLil);
                this.f32739i1 = null;
            }
        }
        super.close();
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public InterfaceC1101 getPath() {
        throw null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        throw null;
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public LIll[] m15143iIL(org.greenrobot.eclipse.jdt.core.Lil lil) {
        try {
            return LI1(new org.greenrobot.eclipse.jdt.core.Lil[]{lil}, false, true, null);
        } catch (JavaModelException unused) {
            return new LIll[0];
        }
    }

    public void l1ILIl(boolean z, boolean z2, boolean z3) {
        throw null;
    }

    public org.greenrobot.eclipse.jdt.core.Lil[] lLi() {
        return il(false);
    }

    /* JADX INFO: renamed from: llL丨1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.Lil[] m15147llL1(org.greenrobot.eclipse.jdt.core.Lil[] lilArr) {
        return m15150I11(lilArr, false, true).f32745IL1Iii;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 2;
    }

    /* JADX INFO: renamed from: 丨L1l, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.Lil[][] m15148L1l(Map map) {
        throw null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return '=';
    }

    /* JADX INFO: renamed from: 丨丨I11, reason: contains not printable characters */
    public iILLL1 m15150I11(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, boolean z, boolean z2) {
        return m15141LII1(lilArr, null, z, z2);
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public IEclipsePreferences m15152I() throws Throwable {
        if (!m15134lIiILl1(null)) {
            return null;
        }
        JavaModelManager.LlLI1 llLI1M15023I1L11L = JavaModelManager.m15021().m15023I1L11L(null, true);
        IEclipsePreferences iEclipsePreferences = llLI1M15023I1L11L.f18721lIiI;
        if (iEclipsePreferences != null) {
            return iEclipsePreferences;
        }
        L1iI1();
        IEclipsePreferences iEclipsePreferencesIL1Iii = new C3355ILl(null).IL1Iii("org.greenrobot.eclipse.jdt.core");
        m15135II1LL(iEclipsePreferencesIL1Iii);
        llLI1M15023I1L11L.f18721lIiI = iEclipsePreferencesIL1Iii;
        IEclipsePreferences iEclipsePreferences2 = (IEclipsePreferences) iEclipsePreferencesIL1Iii.mo10203lLi1LL();
        if (iEclipsePreferences2 != null) {
            IEclipsePreferences.IL1Iii iL1Iii = this.f32740iIilII1;
            if (iL1Iii != null) {
                iEclipsePreferences2.ILil(iL1Iii);
            }
            IL1Iii iL1Iii2 = new IL1Iii(iEclipsePreferencesIL1Iii);
            this.f32740iIilII1 = iL1Iii2;
            iEclipsePreferences2.ILL(iL1Iii2);
        }
        IEclipsePreferences.ILil iLil = this.f32739i1;
        if (iLil != null) {
            iEclipsePreferencesIL1Iii.mo10206il(iLil);
        }
        ILil iLil2 = new ILil();
        this.f32739i1 = iLil2;
        iEclipsePreferencesIL1Iii.mo10195L11I(iLil2);
        return iEclipsePreferencesIL1Iii;
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLLL
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public LIll[] mo14482() {
        return m15153LllL(null, false);
    }

    public lIlii(IiL iiL, LlLI1 llLI1) {
        super(llLI1);
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public static InterfaceC1101 m15133IlLLl(InterfaceC1101 interfaceC1101) {
        if (interfaceC1101 == null) {
            return null;
        }
        if (f18780LIl) {
            return interfaceC1101;
        }
        iI1Lll.Lil.I1I();
        return interfaceC1101;
    }

    public static synchronized IL[] lILIlI() {
        ArrayList arrayList = f18779I;
        if (arrayList == null) {
            return null;
        }
        return (IL[]) arrayList.toArray(new IL[arrayList.size()]);
    }

    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    public static boolean m15134lIiILl1(IiL iiL) {
        try {
            return iiL.m10086L11I("org.greenrobot.eclipse.jdt.core.javanature");
        } catch (CoreException unused) {
            return " ".equals(iiL.getName());
        }
    }

    public void I1i1LL1(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, LlIII.llliI lllii, HashSet hashSet, org.greenrobot.eclipse.jdt.core.Lil lil, boolean z, boolean z2, Map map, boolean z3) {
        if (lil == null) {
            hashSet.add(I1II());
        }
        for (org.greenrobot.eclipse.jdt.core.Lil lil2 : lilArr) {
            illl(lil2, lllii, hashSet, lil, z, z2, map, z3);
        }
    }

    /* JADX INFO: renamed from: II丨丨1LL, reason: contains not printable characters */
    public final void m15135II1LL(IEclipsePreferences iEclipsePreferences) throws Throwable {
        IEclipsePreferences iEclipsePreferencesM15145il1L = m15145il1L();
        if (iEclipsePreferencesM15145il1L != null) {
            try {
                for (String str : iEclipsePreferencesM15145il1L.mo10189IL()) {
                    String str2 = iEclipsePreferencesM15145il1L.get(str, "");
                    if (!"".equals(str2)) {
                        iEclipsePreferences.I1I(str, str2);
                    }
                }
                iEclipsePreferences.flush();
            } catch (BackingStoreException unused) {
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLLL
    /* JADX INFO: renamed from: ILL丨Ii */
    public Map mo14476ILLIi(boolean z) {
        Hashtable hashtable;
        String[] strArr;
        Hashtable hashtableILL = z ? I1L11L.ILL() : new Hashtable(5);
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        HashSet hashSet = javaModelManagerM15021.f18706lL;
        try {
            JavaModelManager.LlLI1 llLI1I1LilL = I1LilL();
            hashtable = llLI1I1LilL.f18715ILl;
            if (hashtable == null) {
                IEclipsePreferences iEclipsePreferencesM15152I = m15152I();
                if (iEclipsePreferencesM15152I == null) {
                    return hashtableILL;
                }
                String[] strArrKeys = iEclipsePreferencesM15152I.keys();
                Hashtable hashtable2 = new Hashtable(strArrKeys.length);
                for (String str : strArrKeys) {
                    String str2 = iEclipsePreferencesM15152I.get(str, null);
                    if (str2 != null) {
                        String strTrim = str2.trim();
                        hashtable2.put(str, strTrim);
                        if (!hashSet.contains(str) && (strArr = (String[]) javaModelManagerM15021.f32658I11L.get(str)) != null) {
                            for (String str3 : strArr) {
                                if (!hashtable2.containsKey(str3)) {
                                    hashtable2.put(str3, strTrim);
                                }
                            }
                        }
                    }
                }
                llLI1I1LilL.f18715ILl = hashtable2;
                hashtable = hashtable2;
            }
        } catch (JavaModelException | BackingStoreException unused) {
            hashtable = new Hashtable();
        }
        if (!z) {
            p172ll1lLI.LlLI1.m13654il(hashtable);
            return hashtable;
        }
        for (Map.Entry entry : hashtable.entrySet()) {
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            if (str5 != null && javaModelManagerM15021.LI11(str4)) {
                hashtableILL.put(str4, str5.trim());
            }
        }
        p172ll1lLI.LlLI1.m13654il(hashtableILL);
        return hashtableILL;
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public List m15137IiLi(org.greenrobot.eclipse.jdt.core.Lil lil) {
        String strM14974l = ClasspathEntry.m14974l(lil, "patch-module");
        if (strM14974l == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        InterfaceC1101 path = getPath();
        for (String str : strM14974l.split("::")) {
            int iIndexOf = str.indexOf(61);
            if (iIndexOf == -1) {
                arrayList.add(str);
            } else if (iIndexOf < str.length() - 1) {
                String[] strArrSplit = str.substring(iIndexOf + 1).split(File.pathSeparator);
                int length = strArrSplit.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (path.LlLI1(new LlIl(strArrSplit[i]))) {
                            arrayList.add(str.substring(0, iIndexOf));
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public void m15138IlILil(C1 c1) {
        char[] cArr = p046LIIi.ILil.f22451IL1Iii;
        int code = c1.getCode();
        if (code != 1000) {
            if (code == 1001) {
                "error".equals(mo14477LlIl("org.greenrobot.eclipse.jdt.core.circularClasspath", true));
            } else if (code == 1004) {
                String strMo14477LlIl = mo14477LlIl("org.greenrobot.eclipse.jdt.core.incompatibleJDKLevel", true);
                if (!"error".equals(strMo14477LlIl) && !"warning".equals(strMo14477LlIl)) {
                    return;
                }
            } else if (code == 1013) {
                String strMo14477LlIl2 = mo14477LlIl("org.greenrobot.eclipse.jdt.core.classpath.outputOverlappingAnotherSource", true);
                if (!"error".equals(strMo14477LlIl2) && !"warning".equals(strMo14477LlIl2)) {
                    return;
                }
            } else if (code != 1017) {
                InterfaceC1101 path = c1.getPath();
                if (path != null) {
                    path.toString();
                }
                if ("error".equals(mo14477LlIl("org.greenrobot.eclipse.jdt.core.incompleteClasspath", true))) {
                    c1.mo10427IL();
                }
            } else if (!"error".equals(mo14477LlIl("org.greenrobot.eclipse.jdt.core.classpath.mainOnlyProjectHasTestOnlyDependency", true))) {
                return;
            }
        }
        throw null;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public LIll[] m15139IiILI(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, boolean z, boolean z2, Map map, boolean z3) {
        LlIII.llliI lllii = new LlIII.llliI();
        I1i1LL1(lilArr, lllii, new HashSet(5), null, z, z2, map, z3);
        LIll[] lIllArr = new LIll[lllii.size()];
        lllii.I1I(lIllArr);
        return lIllArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01af, code lost:
    
        continue;
     */
    /* JADX INFO: renamed from: LI丨I1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.core.lIlii.iILLL1 m15141LII1(org.greenrobot.eclipse.jdt.core.Lil[] r21, org.greenrobot.eclipse.jdt.core.Lil[] r22, boolean r23, boolean r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.lIlii.m15141LII1(org.greenrobot.eclipse.jdt.core.Lil[], org.greenrobot.eclipse.jdt.core.Lil[], boolean, boolean):org.greenrobot.eclipse.jdt.internal.core.lI丨lii$iI丨LLL1");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lIlii)) {
            return false;
        }
        ((lIlii) obj).L1iI1();
        throw null;
    }

    /* JADX INFO: renamed from: iIi丨, reason: contains not printable characters */
    public final void m15144iIi() {
        p172ll1lLI.LlLI1.LLL("CPResolution: reentering raw classpath resolution, will use empty classpath instead\tproject: " + IL1Iii() + "\n\tinvocation stack trace:");
        new Exception("<Fake exception>").printStackTrace(System.out);
    }

    public org.greenrobot.eclipse.jdt.core.Lil[] il(boolean z) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap(5);
        map.put(I1II(), Boolean.valueOf(z));
        l1L(null, map, arrayList, z);
        org.greenrobot.eclipse.jdt.core.Lil[] lilArr = new org.greenrobot.eclipse.jdt.core.Lil[arrayList.size()];
        arrayList.toArray(lilArr);
        return lilArr;
    }

    public void illl(org.greenrobot.eclipse.jdt.core.Lil lil, LlIII.llliI lllii, HashSet hashSet, org.greenrobot.eclipse.jdt.core.Lil lil2, boolean z, boolean z2, Map map, boolean z3) {
        ClasspathEntry classpathEntry = (ClasspathEntry) lil;
        if (hashSet.contains(classpathEntry.m14981ill())) {
            return;
        }
        if (!z3 || !classpathEntry.mo14464IL()) {
            throw null;
        }
    }

    public final void l11(org.greenrobot.eclipse.jdt.core.Lil lil, org.greenrobot.eclipse.jdt.core.Lil lil2, iILLL1 iilll1, LinkedHashSet linkedHashSet, iiiL.I11L i11l, Map map, boolean z, Map map2) {
        ClasspathEntry classpathEntry;
        HashMap map3 = iilll1.f32744I1I;
        InterfaceC1101 path = lil2.getPath();
        if (map3.get(path) == null) {
            iilll1.f32744I1I.put(path, lil);
            iilll1.f18783IL.put(path, lil2);
            linkedHashSet.add(lil2);
            if (z && (classpathEntry = (ClasspathEntry) map.get(path)) != null) {
                m15151IiL((ClasspathEntry) lil2, classpathEntry);
            }
        }
        if (lil2.mo14468lLi1LL() == 1 && iiiL.I11L.m10325iILLL1(path)) {
            i11l.ILil(path, true);
        }
        InterfaceC1101 interfaceC1101Mo14466L11I = lil2.mo14466L11I();
        if (interfaceC1101Mo14466L11I != null && Ili(interfaceC1101Mo14466L11I, map2) && iiiL.I11L.m10325iILLL1(interfaceC1101Mo14466L11I)) {
            i11l.ILil(interfaceC1101Mo14466L11I, true);
        }
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ILI */
    public Object mo10355ILI() {
        return new iIi1();
    }

    /* JADX INFO: renamed from: 丨丨1, reason: contains not printable characters */
    public JavaModelManager.LlLI1 m151491() {
        throw null;
    }

    public static void i1iL1(int i, lIlii lilii) {
        IL[] ilArrLILIlI = lILIlI();
        if (ilArrLILIlI == null || ilArrLILIlI.length <= 0) {
            return;
        }
        IL il2 = ilArrLILIlI[0];
        throw null;
    }

    public JavaModelManager.LlLI1 I1LilL() {
        return JavaModelManager.m15021().m15026ILLIi(null);
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public LIll m15136IiL(InterfaceC1101 interfaceC1101) {
        LIll[] lIllArrMo14482 = mo14482();
        if (interfaceC1101.ILL()) {
            for (LIll lIll : lIllArrMo14482) {
                if (lIll.getPath() != null && lIll.getPath().equals(interfaceC1101)) {
                    return lIll;
                }
            }
            return null;
        }
        throw new IllegalArgumentException(p172ll1lLI.L11I.f17478iIl1il);
    }

    public final boolean Ili(InterfaceC1101 interfaceC1101, Map map) {
        String strMo13222Ll1 = interfaceC1101.mo13222Ll1();
        if (strMo13222Ll1 == null) {
            return true;
        }
        Boolean bool = (Boolean) map.get(strMo13222Ll1);
        if (bool == null) {
            if (new File(strMo13222Ll1).exists()) {
                map.put(strMo13222Ll1, Boolean.TRUE);
                return true;
            }
            map.put(strMo13222Ll1, Boolean.FALSE);
            return false;
        }
        return bool.booleanValue();
    }

    @Override // iiiL.iIl1il
    public L1l IliI(L11I l11i) {
        try {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(l11i);
            throw null;
        } catch (CoreException unused) {
            return m15091I11IIi();
        }
    }

    public iIi1.IL1Iii L11LlL(boolean z) {
        return ((iIi1) m15092IIiI()).ILI1Ll(this, z);
    }

    /* JADX INFO: renamed from: LI1丨l, reason: contains not printable characters */
    public llliI m15140LI1l(org.greenrobot.eclipse.jdt.core.LlLI1[] llLI1Arr, boolean z) {
        return m15142Lii1ii().LII(this, llLI1Arr, z);
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLLL
    public LIll LII(InterfaceC1101 interfaceC1101) {
        return m15136IiL(m15133IlLLl(interfaceC1101));
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.core.I11L
    public L11I LIlLi() throws JavaModelException {
        if (exists()) {
            return null;
        }
        throw m15100IL1iLI();
    }

    public org.greenrobot.eclipse.jdt.core.Lil[] LLI() {
        JavaModelManager.LlLI1 llLI1I1LilL = I1LilL();
        org.greenrobot.eclipse.jdt.core.Lil[] lilArrI1I = llLI1I1LilL.I1I();
        if (lilArrI1I == null) {
            I1i(llLI1I1LilL, false, true);
            org.greenrobot.eclipse.jdt.core.Lil[] lilArrI1I2 = llLI1I1LilL.I1I();
            if (lilArrI1I2 == null) {
                JavaModelManager.LlLI1 llLI1M151491 = m151491();
                I1i(llLI1M151491, false, true);
                return llLI1M151491.I1I();
            }
            return lilArrI1I2;
        }
        return lilArrI1I;
    }

    public Manifest LLIIllII() {
        L1iI1();
        new LlIl("META-INF/MANIFEST.MF");
        throw null;
    }

    public LIll LLlIiil(InterfaceC1101 interfaceC1101, Ll1[] ll1Arr) {
        JavaModelManager.m15016l1IIi1().Ilil(interfaceC1101);
        if (JavaModelManager.m15018i11LL(interfaceC1101)) {
            return new lLi1LL(interfaceC1101, ll1Arr);
        }
        Object objM10397IlLLl = iiiL.LlIl.m10397IlLLl(interfaceC1101, true);
        if ((objM10397IlLLl instanceof File) && iiiL.LlIl.illl(objM10397IlLLl) && iiiL.LlIl.I1i1LL1((File) objM10397IlLLl)) {
            return new iiiL.llI(interfaceC1101, this, ll1Arr);
        }
        return new Lil(null, interfaceC1101, this, ll1Arr);
    }

    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public iIi1 m15142Lii1ii() {
        return (iIi1) m15092IIiI();
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLLL
    /* JADX INFO: renamed from: LlIl丨 */
    public String mo14477LlIl(String str, boolean z) {
        return JavaModelManager.m15021().m15063lliiI1(str, z, m15152I());
    }

    @Override // iiiL.iIl1il
    public boolean Lli(LI11 li11, p165lil.llI lli2, Map map, L11I l11i) throws JavaModelException {
        org.greenrobot.eclipse.jdt.core.llI lliMo14461iILLL1;
        org.greenrobot.eclipse.jdt.core.llI lli3 = null;
        LIll[] lIllArrLI1 = LI1(LLI(), false, true, null);
        li11.LiL1(lIllArrLI1);
        for (LIll lIll : lIllArrLI1) {
            if (lIll.getKind() == 1 && (lliMo14461iILLL1 = lIll.mo14461iILLL1()) != null) {
                if (lli3 == null) {
                    JavaModelManager.m15013LlIl().IL1Iii(lliMo14461iILLL1, this);
                    li11.LL(lliMo14461iILLL1);
                    lli3 = lliMo14461iILLL1;
                } else {
                    throw new JavaModelException(new li11(4, "org.greenrobot.eclipse.jdt.core", p172ll1lLI.L11I.m13661IiL(p172ll1lLI.L11I.f31654iIilII1, "module-info.java", IL1Iii())));
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    @Override // org.greenrobot.eclipse.jdt.core.LlLLL
    /* JADX INFO: renamed from: iI丨LLL1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.core.llI mo14478iILLL1() throws org.greenrobot.eclipse.jdt.core.JavaModelException {
        /*
            r10 = this;
            java.lang.Object r0 = r10.m15092IIiI()
            org.greenrobot.eclipse.jdt.internal.core.iIi1 r0 = (org.greenrobot.eclipse.jdt.internal.core.iIi1) r0
            org.greenrobot.eclipse.jdt.core.llI r0 = r0.m10367lIIiIlL()
            if (r0 == 0) goto Ld
            return r0
        Ld:
            org.greenrobot.eclipse.jdt.core.Lil[] r0 = r10.lILi1lLl()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L14:
            if (r3 < r1) goto L18
            r0 = 0
            return r0
        L18:
            r4 = r0[r3]
            java.util.List r5 = r10.m15137IiLi(r4)
            int r6 = r5.size()
            r7 = 1
            if (r6 != r7) goto L78
            java.lang.Object r5 = r5.get(r2)
            java.lang.String r5 = (java.lang.String) r5
            int r6 = r4.mo14468lLi1LL()
            if (r6 == r7) goto L59
            r7 = 2
            if (r6 == r7) goto L38
            r7 = 5
            if (r6 == r7) goto L59
            goto L78
        L38:
            org.greenrobot.eclipse.jdt.core.丨l丨 r6 = r10.L1li1()
            li丨l.丨丨 r4 = r4.getPath()
            java.lang.String r4 = r4.toString()
            org.greenrobot.eclipse.jdt.core.L丨lLLL r4 = r6.I11L(r4)
            org.greenrobot.eclipse.jdt.core.llI r4 = r4.mo14478iILLL1()
            if (r4 == 0) goto L78
            java.lang.String r6 = r4.IL1Iii()
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L78
            return r4
        L59:
            org.greenrobot.eclipse.jdt.core.LI丨丨l丨l[] r4 = r10.LIIIiI(r4)
            int r6 = r4.length
            r7 = r2
        L5f:
            if (r7 < r6) goto L62
            goto L78
        L62:
            r8 = r4[r7]
            org.greenrobot.eclipse.jdt.core.llI r8 = r8.mo14461iILLL1()
            if (r8 == 0) goto L75
            java.lang.String r9 = r8.IL1Iii()
            boolean r9 = r9.equals(r5)
            if (r9 == 0) goto L75
            return r8
        L75:
            int r7 = r7 + 1
            goto L5f
        L78:
            int r3 = r3 + 1
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.lIlii.mo14478iILLL1():org.greenrobot.eclipse.jdt.core.llI");
    }

    public void ii1() {
        iIi1 iii1 = (iIi1) JavaModelManager.m15021().Liil1L1l(this);
        if (iii1 != null) {
            iii1.LIlLi();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLLL
    /* JADX INFO: renamed from: iiIIi丨11 */
    public org.greenrobot.eclipse.jdt.core.Lil mo14479iiIIi11(InterfaceC1101 interfaceC1101) {
        Map map;
        LLI();
        JavaModelManager.LlLI1 llLI1I1LilL = I1LilL();
        if (llLI1I1LilL == null || (map = llLI1I1LilL.f32684ILL) == null) {
            return null;
        }
        org.greenrobot.eclipse.jdt.core.Lil lil = (org.greenrobot.eclipse.jdt.core.Lil) map.get(interfaceC1101);
        if (lil != null) {
            return lil;
        }
        L1iI1();
        throw null;
    }

    /* JADX INFO: renamed from: il1L丨, reason: contains not printable characters */
    public final IEclipsePreferences m15145il1L() throws Throwable {
        BufferedInputStream bufferedInputStream;
        InterfaceC1101 interfaceC1101Li1iLi = Li1iLi();
        p074L1lI.ILil iLilI1I = null;
        iLilI1I = null;
        iLilI1I = null;
        BufferedInputStream bufferedInputStream2 = null;
        iLilI1I = null;
        if (interfaceC1101Li1iLi != null) {
            File fileL1iI1 = interfaceC1101Li1iLi.mo13224iILLL1(".jprefs").L1iI1();
            if (fileL1iI1.exists()) {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(fileL1iI1));
                    try {
                        iLilI1I = lliiI1.I1I().I1I(bufferedInputStream);
                    } catch (IOException | CoreException unused) {
                        if (bufferedInputStream != null) {
                        }
                        fileL1iI1.delete();
                        return iLilI1I;
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream2 = bufferedInputStream;
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException | CoreException unused3) {
                    bufferedInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bufferedInputStream.close();
                } catch (IOException unused4) {
                }
                fileL1iI1.delete();
            }
        }
        return iLilI1I;
    }

    public final void l1L(ClasspathEntry classpathEntry, HashMap map, ArrayList arrayList, boolean z) {
        LLI();
        iI1Lll.Lil.I1I();
        throw null;
    }

    public org.greenrobot.eclipse.jdt.core.Lil[] lILi1lLl() {
        JavaModelManager.LlLI1 llLI1I1LilL = I1LilL();
        org.greenrobot.eclipse.jdt.core.Lil[] lilArr = llLI1I1LilL.f32682I1I;
        if (lilArr != null) {
            return lilArr;
        }
        org.greenrobot.eclipse.jdt.core.Lil[] lilArr2 = llLI1I1LilL.m15079IL(this)[0];
        if (lilArr2 == f18782ili11) {
            return LLii1I();
        }
        return lilArr2;
    }

    /* JADX INFO: renamed from: li丨lI丨1, reason: contains not printable characters */
    public void m15146lilI1(org.greenrobot.eclipse.jdt.core.llI lli2) throws JavaModelException {
        iIi1 iii1 = (iIi1) m15092IIiI();
        org.greenrobot.eclipse.jdt.core.llI lliM10367lIIiIlL = iii1.m10367lIIiIlL();
        if (lliM10367lIIiIlL != null && !((LIll) lliM10367lIIiIlL.llliI(3)).equals((LIll) lli2.llliI(3))) {
            throw new JavaModelException(new li11(4, "org.greenrobot.eclipse.jdt.core", p172ll1lLI.L11I.m13661IiL(p172ll1lLI.L11I.f31654iIilII1, "module-info.java", IL1Iii())));
        }
        iii1.LL(lli2);
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLLL
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public org.greenrobot.eclipse.jdt.core.Lil[] mo14480iILLl(boolean z) throws JavaModelException {
        org.greenrobot.eclipse.jdt.core.Lil[] lilArrI1I;
        C1 c1;
        org.greenrobot.eclipse.jdt.core.Lil[] lilArrI1I2;
        C1 c12;
        if (JavaModelManager.m15021().I1IILIIL(this)) {
            if (JavaModelManager.f32649I1) {
                m15144iIi();
            }
            return f18781LlLiLL;
        }
        JavaModelManager.LlLI1 llLI1I1LilL = I1LilL();
        synchronized (llLI1I1LilL) {
            lilArrI1I = llLI1I1LilL.I1I();
            c1 = llLI1I1LilL.f18719L11I;
        }
        if (lilArrI1I == null || (c1 != null && !c1.I1I())) {
            I1i(llLI1I1LilL, false, true);
            synchronized (llLI1I1LilL) {
                lilArrI1I2 = llLI1I1LilL.I1I();
                c12 = llLI1I1LilL.f18719L11I;
            }
            if (lilArrI1I2 == null) {
                JavaModelManager.LlLI1 llLI1M151491 = m151491();
                I1i(llLI1M151491, false, true);
                lilArrI1I = llLI1M151491.I1I();
                c1 = llLI1M151491.f18719L11I;
            } else {
                lilArrI1I = lilArrI1I2;
                c1 = c12;
            }
        }
        if (!z && c1 != null && !c1.I1I()) {
            throw new JavaModelException(c1);
        }
        return lilArrI1I;
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public final void m15151IiL(ClasspathEntry classpathEntry, ClasspathEntry classpathEntry2) {
        InterfaceC1101 interfaceC1101Mo14466L11I = classpathEntry2.mo14466L11I();
        if (interfaceC1101Mo14466L11I != null) {
            classpathEntry.f32617ILL = interfaceC1101Mo14466L11I;
        }
        InterfaceC1101 interfaceC1101Mo14467iILLL1 = classpathEntry2.mo14467iILLL1();
        if (interfaceC1101Mo14467iILLL1 != null) {
            classpathEntry.f18619Ll1 = interfaceC1101Mo14467iILLL1;
        }
        Ll1[] ll1ArrMo14465IiL = classpathEntry2.mo14465IiL();
        if (ll1ArrMo14465IiL != null) {
            classpathEntry.f32621LlLI1 = ll1ArrMo14465IiL;
        }
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public LIll[] m15153LllL(Map map, boolean z) {
        return m15139IiILI(LLI(), true, true, map, z);
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLLL
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public LIll[] mo144811() {
        org.greenrobot.eclipse.jdt.core.I11L[] children = getChildren();
        int length = children.length;
        LIll[] lIllArr = new LIll[length];
        System.arraycopy(children, 0, lIllArr, 0, length);
        return lIllArr;
    }
}
