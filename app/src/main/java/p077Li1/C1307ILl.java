package p077Li1;

import LlIII.llI;
import LlILli11.ILL;
import LlILli11.IiL;
import LlILli11.Ll1;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.IntFunction;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import p046LIIi.ILil;

/* JADX INFO: renamed from: L丨i1.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C1307ILl extends I11li1 {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f2364I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Set f2365ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ZipFile f23440LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ZipFile f2366iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public File f2367lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public List f2368li11;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public synchronized char[][] mo2791I1L11L(String str, String str2) {
        Set set = this.f2365ILLIi;
        if (set != null) {
            return m2789il(set.contains(str));
        }
        HashSet hashSet = new HashSet(41);
        this.f2365ILLIi = hashSet;
        hashSet.add(llI.f2057);
        Enumeration<? extends ZipEntry> enumerationEntries = this.f23440LLL.entries();
        while (enumerationEntries.hasMoreElements()) {
            m2793lIiI(enumerationEntries.nextElement().getName(), false);
        }
        return m2789il(this.f2365ILLIi.contains(str));
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public LIll LL1IL(char[] cArr, String str, String str2, String str3) {
        return LLL(cArr, str, str2, str3, false);
    }

    @Override // p077Li1.I11li1
    /* JADX INFO: renamed from: iI丨LLL1 */
    public int mo2783iILLL1() {
        return 2;
    }

    public static /* synthetic */ char[][] ILL(int i) {
        return new char[i][];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean mo2792LIll(String str, String str2) {
        String str3 = String.valueOf(str) + IOUtils.DIR_SEPARATOR_UNIX;
        Enumeration<? extends ZipEntry> enumerationEntries = this.f23440LLL.entries();
        while (enumerationEntries.hasMoreElements()) {
            String name = enumerationEntries.nextElement().getName();
            if (name.startsWith(str3) && name.length() > str3.length()) {
                String strSubstring = name.substring(str3.length());
                if (strSubstring.indexOf(47) == -1 && strSubstring.toLowerCase().endsWith(".class")) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public char[] Liil1L1l() {
        if (this.f2363 == null) {
            char[] charArray = getPath().toCharArray();
            if (File.separatorChar == '\\') {
                ILil.m1942ILLIi(charArray, '\\', IOUtils.DIR_SEPARATOR_UNIX);
            }
            this.f2363 = ILil.iI(charArray, 0, ILil.m1972iILLl(FilenameUtils.EXTENSION_SEPARATOR, charArray));
        }
        return this.f2363;
    }

    @Override // p077Li1.I11li1, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    public l getModule() {
        return this.f2361LlIl;
    }

    @Override // p077Li1.I11li1, p077Li1.l1IIi1.IL1Iii
    public String getPath() {
        if (this.f2362ill == null) {
            try {
                this.f2362ill = this.f2367lliiI1.getCanonicalPath();
            } catch (IOException unused) {
                this.f2362ill = this.f2367lliiI1.getAbsolutePath();
            }
        }
        return this.f2362ill;
    }

    @Override // p077Li1.I11li1, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: iil1丨 */
    public char[][] mo2784iil1() {
        HashSet hashSet = new HashSet();
        Enumeration<? extends ZipEntry> enumerationEntries = this.f23440LLL.entries();
        while (enumerationEntries.hasMoreElements()) {
            String name = enumerationEntries.nextElement().getName();
            int iLastIndexOf = name.lastIndexOf(47);
            if (iLastIndexOf != -1 && name.toLowerCase().endsWith(".class")) {
                hashSet.add(name.substring(0, iLastIndexOf).replace(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR));
            }
        }
        return (char[][]) hashSet.stream().map(new IiL()).toArray(new IntFunction() { // from class: L丨i1.lIi丨I
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return C1307ILl.ILL(i);
            }
        });
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public void initialize() {
        if (this.f23440LLL == null) {
            this.f23440LLL = new ZipFile(this.f2367lliiI1);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m2793lIiI(String str, boolean z) {
        int length = z ? str.length() : str.lastIndexOf(47);
        while (length > 0) {
            String strSubstring = str.substring(0, length);
            if (this.f2365ILLIi.contains(strSubstring)) {
                return;
            }
            this.f2365ILLIi.add(strSubstring);
            length = strSubstring.lastIndexOf(47);
        }
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public boolean llI(String str) {
        ZipFile zipFile = this.f23440LLL;
        StringBuilder sb = new StringBuilder(String.valueOf(str));
        sb.append(".eea");
        return zipFile.getEntry(sb.toString()) != null;
    }

    public String toString() {
        return "Classpath for jar file " + this.f2367lliiI1.getPath();
    }

    public C1307ILl(File file, boolean z, I1I i1i, String str) {
        super(i1i, str);
        this.f2367lliiI1 = file;
        this.f2364I1L11L = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [LlILli11.I丨iL] */
    /* JADX WARN: Type inference failed for: r4v4, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.Lil] */
    /* JADX WARN: Type inference failed for: r4v5, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.Lil] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.Lil] */
    @Override // p077Li1.l1IIi1.IL1Iii
    public LIll LLL(char[] cArr, String str, String str2, String str3, boolean z) {
        char[] cArrName;
        if (!mo2790LLlI1(str, str2)) {
            return null;
        }
        try {
            ?? M2581i11LL = IiL.m2581i11LL(this.f23440LLL, str3);
            if (M2581i11LL != 0) {
                l lVar = this.f2361LlIl;
                if (lVar == null) {
                    cArrName = null;
                } else {
                    cArrName = lVar.name();
                }
                char[] cArr2 = M2581i11LL.f23192i1;
                if (cArr2 == null) {
                    M2581i11LL.f23192i1 = cArrName;
                } else {
                    cArrName = cArr2;
                }
                if (this.f2368li11 != null) {
                    String strSubstring = str3.substring(0, str3.length() - 6);
                    Iterator it = this.f2368li11.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            M2581i11LL = new ILL((Lil) M2581i11LL, (Ll1) null);
                            break;
                        }
                        String str4 = (String) it.next();
                        try {
                            if (this.f2366iI1iI == null) {
                                this.f2366iI1iI = ILL.m2565IiL(str4, null);
                            }
                            M2581i11LL = ILL.IL1Iii(M2581i11LL, str4, strSubstring, this.f2366iI1iI);
                        } catch (IOException unused) {
                        }
                        if (M2581i11LL.mo2569iILiiLl() == BinaryTypeBinding.ExternalAnnotationStatus.TYPE_IS_ANNOTATED) {
                            break;
                        }
                    }
                }
                return new LIll((Lil) M2581i11LL, m2788lLi1LL(str3), cArrName);
            }
        } catch (IOException | ClassFormatException unused2) {
        }
        return null;
    }
}
