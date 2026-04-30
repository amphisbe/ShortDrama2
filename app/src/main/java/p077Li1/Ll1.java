package p077Li1;

import L1IIlli.IL;
import LlIII.llI;
import com.applovin.shadow.okio.L11I;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p046LIIi.ILil;
import p185lil.IL11L;
import p234LI.LlLI1;
import p259llii.AbstractC3814LLlI1;
import p259llii.iILLL1;

/* JADX INFO: renamed from: L丨i1.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Ll1 extends I11li1 {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String f2369I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Hashtable f2370ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String[] f23445LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f2371iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Hashtable f2372lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Map f2373li11;

    /* JADX INFO: renamed from: L丨i1.Ll丨1$IL1Iii */
    public class IL1Iii extends SimpleFileVisitor {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Path f23446I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Set f23448ILil;

        public IL1Iii(Set set, Path path) {
            this.f23448ILil = set;
            this.f23446I1I = path;
        }

        public FileVisitResult IL1Iii(Path path, BasicFileAttributes basicFileAttributes) {
            if (path.toString().toLowerCase().endsWith(".class")) {
                this.f23448ILil.add(path.getParent().relativize(this.f23446I1I).toString().replace(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR));
            }
            return FileVisitResult.CONTINUE;
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
            return IL1Iii(L11I.IL1Iii(obj), basicFileAttributes);
        }
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public LIll LL1IL(char[] cArr, String str, String str2, String str3) {
        return LLL(cArr, str, str2, str3, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.greenrobot.eclipse.jdt.internal.compiler.env.LIll LlLI1(char[] r8, java.lang.String r9, java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p077Li1.Ll1.LlLI1(char[], java.lang.String, java.lang.String, boolean):org.greenrobot.eclipse.jdt.internal.compiler.env.LI丨丨l丨l");
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public void initialize() {
    }

    public static /* synthetic */ char[][] ILL(int i) {
        return new char[i][];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: I1L丨11L */
    public char[][] mo2791I1L11L(String str, String str2) {
        char c = File.separatorChar;
        if (c != '/') {
            str = str.replace(IOUtils.DIR_SEPARATOR_UNIX, c);
        }
        return m2789il(m2795ILl(str) != null);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String[] m2795ILl(String str) {
        String[] strArr = (String[]) this.f2372lliiI1.get(str);
        if (strArr == this.f23445LLL) {
            return null;
        }
        if (strArr != null) {
            return strArr;
        }
        File file = new File(String.valueOf(this.f2362ill) + str);
        if (file.isDirectory()) {
            int length = str.length();
            int iLastIndexOf = str.lastIndexOf(File.separatorChar);
            do {
                length--;
                if (length <= iLastIndexOf) {
                    break;
                }
            } while (!AbstractC3814LLlI1.m16942l(str.charAt(length)));
            if (length <= iLastIndexOf || (iLastIndexOf != -1 ? Lil(str.substring(iLastIndexOf + 1), str.substring(0, iLastIndexOf)) : Lil(str, llI.f2057))) {
                String[] list = file.list();
                if (list == null) {
                    list = ILil.f22450I1I;
                }
                this.f2372lliiI1.put(str, list);
                return list;
            }
        }
        this.f2372lliiI1.put(str, this.f23445LLL);
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public boolean mo2792LIll(String str, String str2) {
        char c = File.separatorChar;
        if (c != '/') {
            str = str.replace(IOUtils.DIR_SEPARATOR_UNIX, c);
        }
        String[] strArrM2795ILl = m2795ILl(str);
        if (strArrM2795ILl != null) {
            for (String str3 : strArrM2795ILl) {
                String lowerCase = str3.toLowerCase();
                if (lowerCase.endsWith(".java") || lowerCase.endsWith(".class")) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public LIll LLL(char[] cArr, String str, String str2, String str3, boolean z) {
        char c = File.separatorChar;
        return c == '/' ? LlLI1(cArr, str, str3, z) : LlLI1(cArr, str.replace(IOUtils.DIR_SEPARATOR_UNIX, c), str3.replace(IOUtils.DIR_SEPARATOR_UNIX, c), z);
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public char[] Liil1L1l() {
        if (this.f2363 == null) {
            char[] charArray = this.f2362ill.toCharArray();
            this.f2363 = charArray;
            if (File.separatorChar == '\\') {
                ILil.m1942ILLIi(charArray, '\\', IOUtils.DIR_SEPARATOR_UNIX);
            }
        }
        return this.f2363;
    }

    @Override // p077Li1.I11li1, p077Li1.l1IIi1.IL1Iii
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public boolean mo2779LlLiLL(final String str, final Function function) {
        char c = File.separatorChar;
        if (c != '/') {
            str = str.replace(IOUtils.DIR_SEPARATOR_UNIX, c);
        }
        String[] strArrM2795ILl = m2795ILl(str);
        if (strArrM2795ILl == null) {
            return false;
        }
        return Stream.of((Object[]) strArrM2795ILl).anyMatch(new Predicate() { // from class: L丨i1.丨il
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Ll1.m2794lIiI(this.f23471IL1Iii, str, function, (String) obj);
            }
        });
    }

    @Override // p077Li1.I11li1, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    public l getModule() {
        return this.f2361LlIl;
    }

    @Override // p077Li1.I11li1, p077Li1.l1IIi1.IL1Iii
    public String getPath() {
        return this.f2362ill;
    }

    public final Hashtable iIi1(String str) {
        String absolutePath;
        Hashtable hashtable = new Hashtable();
        String[] strArr = (String[]) this.f2372lliiI1.get(str);
        if (strArr != this.f23445LLL && strArr != null) {
            File file = new File(String.valueOf(this.f2362ill) + str);
            File[] fileArrListFiles = file.isDirectory() ? file.listFiles() : null;
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (!file2.isDirectory() && (absolutePath = file2.getAbsolutePath()) != null && (absolutePath.endsWith(".java") || absolutePath.endsWith(".JAVA"))) {
                        LlLLL llLLL = new LlLLL(null, absolutePath, this.f2369I1L11L, this.f2359IIiI);
                        IL il2 = new IL(absolutePath.toCharArray(), 1, 1, 10);
                        iILLL1 iilll1 = new iILLL1(new LlLI1(L1IIlli.iILLL1.m1617IL(), new p18811.IL(this.f2373li11), new p234LI.ILil()), false);
                        iilll1.f33881Liil1L1l = false;
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11iM16788l1Ii = iilll1.m16788l1Ii(llLLL, il2);
                        IL11L[] il11lArr = l11iM16788l1Ii != null ? l11iM16788l1Ii.f32302LIIiL : null;
                        if (il11lArr != null) {
                            for (IL11L il11l : il11lArr) {
                                char[] cArr = il11l.L1ii1() ? il11l.f31977ii1IlLLL : null;
                                if (cArr != null) {
                                    hashtable.put(new String(cArr), absolutePath);
                                }
                            }
                        }
                    }
                }
            }
        }
        return hashtable;
    }

    @Override // p077Li1.I11li1
    /* JADX INFO: renamed from: iI丨LLL1 */
    public int mo2783iILLL1() {
        return this.f2371iI1iI;
    }

    @Override // p077Li1.I11li1, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: iil1丨 */
    public char[][] mo2784iil1() {
        HashSet hashSet = new HashSet();
        try {
            Path path = FileSystems.getDefault().getPath(this.f2362ill, new String[0]);
            Files.walkFileTree(path, new IL1Iii(hashSet, path));
        } catch (IOException unused) {
        }
        return (char[][]) hashSet.stream().map(new IiL()).toArray(new IntFunction() { // from class: L丨i1.L丨1丨1丨I
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return Ll1.ILL(i);
            }
        });
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final LIll m2796lIlii(String str, String str2, String str3) {
        if (this.f2370ILLIi == null) {
            this.f2370ILLIi = new Hashtable();
        }
        Hashtable hashtableIIi1 = (Hashtable) this.f2370ILLIi.get(str2);
        if (hashtableIIi1 == null) {
            hashtableIIi1 = iIi1(str2);
            this.f2370ILLIi.put(str2, hashtableIIi1);
        }
        String str4 = (String) hashtableIIi1.get(str);
        if (str4 != null) {
            return new LIll(new LlLLL(null, str4, this.f2369I1L11L, this.f2359IIiI), m2788lLi1LL(str3));
        }
        return null;
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public boolean llI(String str) {
        int i;
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf == -1 || (i = iLastIndexOf + 1) >= str.length()) {
            return false;
        }
        return Lil(String.valueOf(str.substring(i)) + ".eea", str.substring(0, iLastIndexOf));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public LIll m2797llL1ii(char[] cArr, String str, String str2) {
        if (ILil.I11li1(TypeConstants.f32527LiiLIiIL, cArr)) {
            return null;
        }
        String str3 = new String(cArr);
        l lVar = this.f2361LlIl;
        String strValueOf = lVar != null ? String.valueOf(lVar.name()) : null;
        if (this.f2373li11 != null && mo2790LLlI1(str, strValueOf) && (this.f2371iI1iI & 1) != 0) {
            if (Lil(str3 + ".java", str)) {
                return null;
            }
        }
        return m2796lIlii(str3, str, str2);
    }

    public String toString() {
        return "ClasspathDirectory " + this.f2362ill;
    }

    public Ll1(File file, String str, int i, I1I i1i, String str2, Map map) {
        super(i1i, str2);
        this.f23445LLL = new String[1];
        this.f2370ILLIi = null;
        this.f2371iI1iI = i;
        this.f2373li11 = map;
        try {
            this.f2362ill = file.getCanonicalPath();
        } catch (IOException unused) {
            this.f2362ill = file.getAbsolutePath();
        }
        String str3 = this.f2362ill;
        String str4 = File.separator;
        if (!str3.endsWith(str4)) {
            this.f2362ill = String.valueOf(this.f2362ill) + str4;
        }
        this.f2372lliiI1 = new Hashtable(11);
        this.f2369I1L11L = str;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static /* synthetic */ boolean m2794lIiI(Ll1 ll1, String str, Function function, String str2) {
        ll1.getClass();
        String lowerCase = str2.toLowerCase();
        String str3 = String.valueOf(ll1.f2362ill) + str + "/" + str2;
        if (!lowerCase.endsWith(".class")) {
            String str4 = null;
            if (lowerCase.endsWith(".java")) {
                str4 = (String) function.apply(new LlLLL(null, str3, ll1.f2369I1L11L));
            }
            if (str4 != null && str4.equals(str.replace(File.separatorChar, FilenameUtils.EXTENSION_SEPARATOR))) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean Lil(String str, String str2) {
        String[] strArrM2795ILl = m2795ILl(str2);
        if (strArrM2795ILl == null) {
            return false;
        }
        int length = strArrM2795ILl.length;
        do {
            length--;
            if (length < 0) {
                return false;
            }
        } while (!str.equals(strArrM2795ILl[length]));
        return true;
    }
}
