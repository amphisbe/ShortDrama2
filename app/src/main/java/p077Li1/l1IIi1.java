package p077Li1;

import L1IIlli.IL;
import LlIII.InterfaceC0066;
import LlIII.llI;
import LlILli11.IiL;
import LlILli11.Ll1;
import com.smartdigimkt.f3.b;
import java.io.File;
import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.zip.ZipFile;
import javax.lang.model.SourceVersion;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;
import p046LIIi.ILil;
import p234LI.LlLI1;
import p259llii.iILLL1;

/* JADX INFO: renamed from: L丨i1.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class l1IIi1 implements IModuleAwareNameEnvironment, InterfaceC0066 {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static boolean f2400ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static /* synthetic */ int[] f2402li11;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Map f2403IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Set f2404L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f23464LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f2405LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IL1Iii[] f2406ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Map f2407lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public l f2408;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static ArrayList f2401iI1iI = new ArrayList();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static HashMap f2399I1L11L = null;

    /* JADX INFO: renamed from: L丨i1.l1IIi1丨$IL1Iii */
    public interface IL1Iii extends InterfaceC3740LLlI1 {
        LIll LL1IL(char[] cArr, String str, String str2, String str3);

        LIll LLL(char[] cArr, String str, String str2, String str3, boolean z);

        char[] Liil1L1l();

        /* JADX INFO: renamed from: LlLiL丨L丨 */
        boolean mo2779LlLiLL(String str, Function<LlLLL, String> function);

        String getPath();

        /* JADX INFO: renamed from: iIl1il丨 */
        Collection<String> mo2782iIl1il(Collection<String> collection, Function<String, l> function);

        /* JADX INFO: renamed from: il丨l丨 */
        boolean mo2785ill();

        void initialize() throws IOException;

        /* JADX INFO: renamed from: lI丨II */
        Collection<String> mo2787lIII(Collection<String> collection);

        boolean llI(String str);

        /* JADX INFO: renamed from: 丨丨LLlI1 */
        boolean mo2790LLlI1(String str, String str2);
    }

    public l1IIi1(IL1Iii[] iL1IiiArr, String[] strArr, boolean z, Set set) {
        this.f2403IIiI = new HashMap();
        this.f2407lliiI1 = new HashMap();
        this.f23464LLL = false;
        int length = iL1IiiArr.length;
        this.f2406ill = new IL1Iii[length];
        this.f23464LLL = (set == null || set.isEmpty()) ? false : true;
        int i = 0;
        for (IL1Iii iL1Iii : iL1IiiArr) {
            try {
                iL1Iii.initialize();
                Iterator<String> it = iL1Iii.mo2787lIII(set).iterator();
                while (it.hasNext()) {
                    this.f2403IIiI.put(it.next(), iL1Iii);
                }
                int i2 = i + 1;
                try {
                    this.f2406ill[i] = iL1Iii;
                } catch (IOException | InvalidPathException unused) {
                }
                i = i2;
            } catch (IOException | InvalidPathException unused2) {
            }
        }
        if (i != length) {
            IL1Iii[] iL1IiiArr2 = this.f2406ill;
            IL1Iii[] iL1IiiArr3 = new IL1Iii[i];
            this.f2406ill = iL1IiiArr3;
            System.arraycopy(iL1IiiArr2, 0, iL1IiiArr3, 0, i);
        }
        LL1IL(set);
        m2818lIII(strArr);
        this.f2405LlIl = z;
    }

    public static IL1Iii I11L(String str, String str2, I1I i1i, Map map, String str3) {
        return llliI(str, str2, false, i1i, null, map, str3);
    }

    public static IL1Iii llliI(String str, String str2, boolean z, I1I i1i, String str3, Map map, String str4) {
        IL1Iii lll1ii;
        File file = new File(ILL(str));
        if (!file.isDirectory()) {
            int iILil = llI.ILil(str);
            if (iILil == 0) {
                if (z) {
                    if (str3 != null && str3 != "none") {
                        str3 = ILL(str3);
                    }
                    return new C1(file, true, i1i, str2, str3);
                }
                if (str3 != null) {
                    return null;
                }
                if (!str.endsWith("jrt-fs.jar")) {
                    return str4 == null ? new C1307ILl(file, true, i1i, null) : new l(file, true, i1i, str3, str4);
                }
                HashMap map2 = f2399I1L11L;
                if (map2 == null) {
                    f2399I1L11L = new HashMap();
                    lll1ii = null;
                } else {
                    lll1ii = (IL1Iii) map2.get(file);
                }
                if (lll1ii == null) {
                    lll1ii = new llL1ii(file, true, i1i, null);
                    try {
                        lll1ii.initialize();
                    } catch (IOException unused) {
                    }
                    f2399I1L11L.put(file, lll1ii);
                }
                return lll1ii;
            }
            if (iILil == 1) {
                return new Lil(file, true, i1i, null);
            }
        } else if (file.exists()) {
            int i = z ? 1 : 3;
            if (str3 != null && str3 != "none") {
                str3 = ILL(str3);
            }
            return new Ll1(file, str2, i, i1i, str3, map);
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    public /* synthetic */ LIll I1I(char[][] cArr) {
        return LlLLL.ILil(this, cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    public /* synthetic */ LIll IL1Iii(char[] cArr, char[][] cArr2) {
        return LlLLL.IL1Iii(this, cArr, cArr2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public /* synthetic */ boolean mo2813IL(char[][] cArr, char[] cArr2) {
        return LlLLL.m14704IL(this, cArr, cArr2);
    }

    public final void LL1IL(Set set) {
        if (set == null) {
            for (IL1Iii iL1Iii : this.f2406ill) {
                Iterator<String> it = iL1Iii.mo2787lIII(null).iterator();
                while (it.hasNext()) {
                    this.f2403IIiI.put(it.next(), iL1Iii);
                }
            }
            return;
        }
        HashMap map = new HashMap();
        for (IL1Iii iL1Iii2 : this.f2406ill) {
            Iterator<String> it2 = iL1Iii2.mo2787lIII(null).iterator();
            while (it2.hasNext()) {
                map.put(it2.next(), iL1Iii2);
            }
        }
        for (IL1Iii iL1Iii3 : this.f2406ill) {
            for (String str : iL1Iii3.mo2782iIl1il(set, new Function() { // from class: L丨i1.lI丨II
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return l1IIi1.m2807L11I(this.f23465IL1Iii, (String) obj);
                }
            })) {
                this.f2403IIiI.put(str, (IL1Iii) map.get(str));
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    public /* synthetic */ char[][] iIlLiL(char[][] cArr, char[] cArr2) {
        return LlLLL.I1I(this, cArr, cArr2);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m2818lIII(String[] strArr) {
        if (strArr == null) {
            this.f2404L11 = new HashSet(0);
            return;
        }
        this.f2404L11 = new HashSet(strArr.length * 2);
        int length = strArr.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            try {
                char[] charArray = new File(strArr[length]).getCanonicalPath().toCharArray();
                int iM1972iILLl = ILil.m1972iILLl(FilenameUtils.EXTENSION_SEPARATOR, charArray);
                if (iM1972iILLl != -1) {
                    charArray = ILil.iI(charArray, 0, iM1972iILLl);
                }
                ILil.m1942ILLIi(charArray, '\\', IOUtils.DIR_SEPARATOR_UNIX);
                int length2 = this.f2406ill.length;
                char[] cArr = null;
                for (int i = 0; i < length2; i++) {
                    char[] cArrLiil1L1l = this.f2406ill[i].Liil1L1l();
                    if ((this.f2406ill[i] instanceof Ll1) && ILil.m1941IIiI(cArrLiil1L1l, charArray) && (cArr == null || cArrLiil1L1l.length > cArr.length)) {
                        cArr = cArrLiil1L1l;
                    }
                }
                if (cArr == null) {
                    this.f2404L11.add(new String(charArray));
                } else {
                    this.f2404L11.add(new String(ILil.iI(charArray, cArr.length, charArray.length)));
                }
            } catch (IOException unused) {
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public char[][] mo2819lIlii(char[][] cArr, char[] cArr2) {
        IL1Iii iL1Iii;
        String str = new String(ILil.Lil(cArr, IOUtils.DIR_SEPARATOR_UNIX));
        String strValueOf = String.valueOf(cArr2);
        IModuleAwareNameEnvironment.LookupStrategy lookupStrategy = IModuleAwareNameEnvironment.LookupStrategy.get(cArr2);
        if (lookupStrategy == IModuleAwareNameEnvironment.LookupStrategy.Named) {
            Map map = this.f2403IIiI;
            if (map == null || (iL1Iii = (IL1Iii) map.get(strValueOf)) == null || !iL1Iii.mo2790LLlI1(str, strValueOf)) {
                return null;
            }
            return new char[][]{cArr2};
        }
        boolean z = false;
        char[][] cArrM1946IL = null;
        for (IL1Iii iL1Iii2 : this.f2406ill) {
            if (lookupStrategy.matches(iL1Iii2, new LL1IL())) {
                if (lookupStrategy != IModuleAwareNameEnvironment.LookupStrategy.Unnamed) {
                    char[][] cArrMo2791I1L11L = iL1Iii2.mo2791I1L11L(str, null);
                    if (cArrMo2791I1L11L != null) {
                        if ((iL1Iii2 instanceof llL1ii) && this.f23464LLL) {
                            cArrMo2791I1L11L = I11li1(cArrMo2791I1L11L);
                            z |= cArrMo2791I1L11L == null;
                        }
                        cArrM1946IL = cArrM1946IL == null ? cArrMo2791I1L11L : ILil.m1946IL(cArrM1946IL, cArrMo2791I1L11L);
                    }
                } else if (iL1Iii2.mo2790LLlI1(str, strValueOf)) {
                    return new char[][]{ILL.f32416IiIllLI};
                }
            }
        }
        return (cArrM1946IL == null && z) ? new char[][]{ILL.f32415I1I1LL1} : cArrM1946IL;
    }

    static {
        f2400ILLIi = false;
        try {
            f2400ILLIi = SourceVersion.valueOf("RELEASE_12") != null;
        } catch (IllegalArgumentException unused) {
        }
    }

    public static String ILL(String str) {
        return File.separatorChar == '/' ? str.replace('\\', IOUtils.DIR_SEPARATOR_UNIX) : str.replace(IOUtils.DIR_SEPARATOR_UNIX, '\\');
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ char[][] m2808iILLL1(int i) {
        return new char[i][];
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ int[] m2809lLi1LL() {
        int[] iArr = f2402li11;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[IModuleAwareNameEnvironment.LookupStrategy.values().length];
        try {
            iArr2[IModuleAwareNameEnvironment.LookupStrategy.Any.ordinal()] = 3;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[IModuleAwareNameEnvironment.LookupStrategy.AnyNamed.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[IModuleAwareNameEnvironment.LookupStrategy.Named.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[IModuleAwareNameEnvironment.LookupStrategy.Unnamed.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f2402li11 = iArr2;
        return iArr2;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static /* synthetic */ String m2810il(iILLL1 iilll1, LlLLL llLLL) {
        char[][] cArrM16708LiI11 = iilll1.m16708LiI11(llLLL.Lil(), new IL(llLLL, 0, 0, 1));
        if (cArrM16708LiI11 != null) {
            return ILil.m1960iILilI(cArrM16708LiI11);
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static IL1Iii m2811l(String str, String str2, I1I i1i, Map map) {
        return new llL1ii(new File(ILL(str)), true, i1i, null);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public LIll mo2812ILl(char[][] cArr, char[] cArr2) {
        if (cArr != null) {
            return m2821lL(new String(ILil.Lil(cArr, IOUtils.DIR_SEPARATOR_UNIX)), cArr[cArr.length - 1], false, cArr2);
        }
        return null;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final LIll m2814L111(String str, char[] cArr, boolean z, char[] cArr2) {
        String str2;
        String str3;
        String str4;
        String str5;
        LIll lIllLLL;
        String str6;
        if (this.f2404L11.contains(str)) {
            return null;
        }
        String str7 = String.valueOf(str) + ".class";
        String strSubstring = str.length() == cArr.length ? llI.f2057 : str7.substring(0, (str.length() - cArr.length) - 1);
        IModuleAwareNameEnvironment.LookupStrategy lookupStrategy = IModuleAwareNameEnvironment.LookupStrategy.get(cArr2);
        if (lookupStrategy == IModuleAwareNameEnvironment.LookupStrategy.Named) {
            if (this.f2403IIiI != null) {
                String strValueOf = String.valueOf(cArr2);
                IL1Iii iL1Iii = (IL1Iii) this.f2403IIiI.get(strValueOf);
                if (iL1Iii != null) {
                    return iL1Iii.LL1IL(cArr, strSubstring, strValueOf, str7);
                }
            }
            return null;
        }
        char c = File.separatorChar;
        String strReplace = c == '/' ? strSubstring : strSubstring.replace(IOUtils.DIR_SEPARATOR_UNIX, c);
        if (strSubstring == strReplace) {
            int length = this.f2406ill.length;
            LIll lIll = null;
            int i = 0;
            while (i < length) {
                if (lookupStrategy.matches(this.f2406ill[i], new LL1IL())) {
                    String str8 = strSubstring;
                    LIll lIllLLL2 = this.f2406ill[i].LLL(cArr, str8, null, str7, z);
                    str6 = str8;
                    if (lIllLLL2 != null && (lIllLLL2.m14700lIiI() == null || this.f2403IIiI.containsKey(String.valueOf(lIllLLL2.m14700lIiI())))) {
                        if (lIllLLL2.m14699iILLL1()) {
                            if (lIllLLL2.m14696IiL(lIll)) {
                                lIll = lIllLLL2;
                            }
                        } else if (lIllLLL2.m14696IiL(lIll)) {
                            return lIllLLL2;
                        }
                    }
                } else {
                    str6 = strSubstring;
                }
                i++;
                strSubstring = str6;
            }
            return lIll;
        }
        String str9 = strSubstring;
        String strReplace2 = str7.replace(IOUtils.DIR_SEPARATOR_UNIX, c);
        int length2 = this.f2406ill.length;
        LIll lIll2 = null;
        int i2 = 0;
        while (i2 < length2) {
            IL1Iii iL1Iii2 = this.f2406ill[i2];
            if (lookupStrategy.matches(iL1Iii2, new LL1IL())) {
                if (iL1Iii2 instanceof Ll1) {
                    str2 = str9;
                    str3 = str7;
                    str4 = strReplace2;
                    str5 = strReplace;
                    lIllLLL = iL1Iii2.LLL(cArr, str5, null, str4, z);
                } else {
                    String str10 = str9;
                    lIllLLL = iL1Iii2.LLL(cArr, str10, null, str7, z);
                    str2 = str10;
                    str3 = str7;
                    str4 = strReplace2;
                    str5 = strReplace;
                }
                if (lIllLLL != null && (lIllLLL.m14700lIiI() == null || this.f2403IIiI.containsKey(String.valueOf(lIllLLL.m14700lIiI())))) {
                    if (lIllLLL.m14699iILLL1()) {
                        if (lIllLLL.m14696IiL(lIll2)) {
                            lIll2 = lIllLLL;
                        }
                    } else if (lIllLLL.m14696IiL(lIll2)) {
                        return lIllLLL;
                    }
                }
            } else {
                str2 = str9;
                str3 = str7;
                str5 = strReplace;
                str4 = strReplace2;
            }
            i2++;
            strReplace = str5;
            strReplace2 = str4;
            str7 = str3;
            str9 = str2;
        }
        return lIll2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    public LIll Lil(char[] cArr, char[][] cArr2, char[] cArr3) {
        if (cArr != null) {
            return m2821lL(new String(ILil.LlLI1(cArr2, cArr, IOUtils.DIR_SEPARATOR_UNIX)), cArr, false, cArr3);
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public l mo2815Ll1(char[] cArr) {
        l lVar = this.f2408;
        if (lVar != null && ILil.I11li1(cArr, lVar.name())) {
            return this.f2408;
        }
        if (!this.f2403IIiI.containsKey(new String(cArr))) {
            return null;
        }
        for (IL1Iii iL1Iii : this.f2406ill) {
            l lVarMo2780Ll1 = iL1Iii.mo2780Ll1(cArr);
            if (lVarMo2780Ll1 != null) {
                return lVarMo2780Ll1;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final iILLL1 m2816LlLLL() {
        HashMap map = new HashMap();
        map.put("org.greenrobot.eclipse.jdt.core.compiler.source", b.j);
        return new iILLL1(new LlLI1(L1IIlli.iILLL1.ILil(), new p18811.IL(map), new p234LI.ILil(Locale.getDefault())), false);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean mo2817lIiI(char[][] cArr, char[] cArr2, boolean z) {
        IL1Iii iL1Iii;
        String strValueOf = String.valueOf(ILil.Lil(cArr, IOUtils.DIR_SEPARATOR_UNIX));
        String strValueOf2 = String.valueOf(cArr2);
        IModuleAwareNameEnvironment.LookupStrategy lookupStrategy = IModuleAwareNameEnvironment.LookupStrategy.get(cArr2);
        final iILLL1 iilll1M2816LlLLL = z ? m2816LlLLL() : null;
        Function<LlLLL, String> function = new Function() { // from class: L丨i1.L11丨丨丨1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return l1IIi1.m2810il(iilll1M2816LlLLL, (LlLLL) obj);
            }
        };
        if (m2809lLi1LL()[lookupStrategy.ordinal()] == 1) {
            Map map = this.f2403IIiI;
            if (map == null || (iL1Iii = (IL1Iii) map.get(strValueOf2)) == null) {
                return false;
            }
            return z ? iL1Iii.mo2779LlLiLL(strValueOf, function) : iL1Iii.mo2792LIll(strValueOf, strValueOf2);
        }
        int i = 0;
        while (true) {
            IL1Iii[] iL1IiiArr = this.f2406ill;
            if (i >= iL1IiiArr.length) {
                return false;
            }
            IL1Iii iL1Iii2 = iL1IiiArr[i];
            if (lookupStrategy.matches(iL1Iii2, new LL1IL()) && iL1Iii2.mo2792LIll(strValueOf, strValueOf2)) {
                return true;
            }
            i++;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public char[][] mo2820llL1ii() {
        HashSet hashSet = new HashSet();
        int length = this.f2406ill.length;
        for (int i = 0; i < length; i++) {
            if (this.f2406ill[i].mo2786lIIiIlL()) {
                hashSet.add(this.f2406ill[i].getModule().name());
            }
        }
        return (char[][]) hashSet.toArray(new char[hashSet.size()][]);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public l m28221(char[] cArr) {
        l lVar = this.f2408;
        if (lVar != null && ILil.I11li1(cArr, lVar.name())) {
            return this.f2408;
        }
        for (IL1Iii iL1Iii : this.f2406ill) {
            l lVarMo2780Ll1 = iL1Iii.mo2780Ll1(cArr);
            if (lVarMo2780Ll1 != null) {
                return lVarMo2780Ll1;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ l m2807L11I(l1IIi1 l1iii1, String str) {
        l1iii1.getClass();
        return l1iii1.m28221(str.toCharArray());
    }

    public final char[][] I11li1(char[][] cArr) {
        char[][] cArr2 = (char[][]) Arrays.stream(cArr).filter(new Predicate() { // from class: L丨i1.丨丨LLlI1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f23476IL1Iii.f2403IIiI.containsKey(new String((char[]) obj));
            }
        }).toArray(new IntFunction() { // from class: L丨i1.丨丨
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return l1IIi1.m2808iILLL1(i);
            }
        });
        if (cArr2.length == 0) {
            return null;
        }
        return cArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    public char[][] LlLI1(char[] cArr) {
        if (m2809lLi1LL()[IModuleAwareNameEnvironment.LookupStrategy.get(cArr).ordinal()] == 1) {
            IL1Iii iL1Iii = (IL1Iii) this.f2403IIiI.get(new String(cArr));
            if (iL1Iii != null) {
                return iL1Iii.mo2784iil1();
            }
            return ILil.f22452ILil;
        }
        throw new UnsupportedOperationException("can list packages only of a named module");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    public void iIi1(IUpdatableModule iUpdatableModule, IUpdatableModule.UpdateKind updateKind) {
        IUpdatableModule.I1I i1i;
        char[] cArrName = iUpdatableModule.name();
        if (cArrName != ILL.f32416IiIllLI && (i1i = (IUpdatableModule.I1I) this.f2407lliiI1.get(String.valueOf(cArrName))) != null) {
            Iterator it = i1i.ILil(updateKind, false).iterator();
            while (it.hasNext()) {
                androidx.core.util.IL1Iii.IL1Iii(it.next()).accept(iUpdatableModule);
            }
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final LIll m2821lL(String str, char[] cArr, boolean z, char[] cArr2) throws Throwable {
        ZipFile zipFileM2565IiL;
        boolean z2;
        LIll lIllM2814L111 = m2814L111(str, cArr, z, cArr2);
        if (this.f2405LlIl && lIllM2814L111 != null && (lIllM2814L111.ILil() instanceof IiL)) {
            int length = this.f2406ill.length;
            boolean z3 = false;
            for (int i = 0; i < length; i++) {
                IL1Iii iL1Iii = this.f2406ill[i];
                if (iL1Iii.llI(str)) {
                    if (iL1Iii instanceof C1307ILl) {
                        zipFileM2565IiL = ((C1307ILl) iL1Iii).f23440LLL;
                    } else {
                        zipFileM2565IiL = null;
                    }
                    if (zipFileM2565IiL == null) {
                        try {
                            zipFileM2565IiL = LlILli11.ILL.m2565IiL(iL1Iii.getPath(), null);
                            z2 = true;
                        } catch (IOException unused) {
                            z2 = false;
                            if (!z2 && zipFileM2565IiL != null) {
                                try {
                                    zipFileM2565IiL.close();
                                } catch (IOException unused2) {
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (z3 && zipFileM2565IiL != null) {
                                try {
                                    zipFileM2565IiL.close();
                                } catch (IOException unused3) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        z2 = false;
                    }
                    try {
                        lIllM2814L111.m14694ILl(LlILli11.ILL.IL1Iii(lIllM2814L111.ILil(), iL1Iii.getPath(), str, zipFileM2565IiL));
                        if (z2 && zipFileM2565IiL != null) {
                            try {
                                zipFileM2565IiL.close();
                            } catch (IOException unused4) {
                            }
                        }
                        return lIllM2814L111;
                    } catch (IOException unused5) {
                        if (!z2) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z3 = z2;
                        if (z3) {
                            zipFileM2565IiL.close();
                        }
                        throw th;
                    }
                }
            }
            lIllM2814L111.m14694ILl(new LlILli11.ILL(lIllM2814L111.ILil(), (Ll1) null));
        }
        return lIllM2814L111;
    }

    public l1IIi1(IL1Iii[] iL1IiiArr, String[] strArr, boolean z) {
        this(iL1IiiArr, strArr, z, null);
    }
}
