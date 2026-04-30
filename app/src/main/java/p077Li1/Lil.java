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
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import p046LIIi.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Lil extends C1307ILl {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static char[] f23443iIilII1 = "classes".toCharArray();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static char[] f23442i1 = "classes/".toCharArray();

    @Override // p077Li1.C1307ILl, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: I1L丨11L */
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
            char[] charArray = enumerationEntries.nextElement().getName().toCharArray();
            int iLL1IL = ILil.LL1IL(IOUtils.DIR_SEPARATOR_UNIX, charArray);
            if (iLL1IL != -1) {
                if (ILil.I11li1(f23443iIilII1, ILil.iI(charArray, 0, iLL1IL))) {
                    m2793lIiI(new String(ILil.iI(charArray, iLL1IL + 1, charArray.length)), false);
                }
            }
        }
        return m2789il(this.f2365ILLIi.contains(str));
    }

    @Override // p077Li1.C1307ILl, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public boolean mo2792LIll(String str, String str2) {
        String str3 = String.valueOf(str) + IOUtils.DIR_SEPARATOR_UNIX;
        Enumeration<? extends ZipEntry> enumerationEntries = this.f23440LLL.entries();
        while (enumerationEntries.hasMoreElements()) {
            char[] charArray = enumerationEntries.nextElement().getName().toCharArray();
            int iLL1IL = ILil.LL1IL(IOUtils.DIR_SEPARATOR_UNIX, charArray);
            if (iLL1IL != -1) {
                if (ILil.I11li1(f23443iIilII1, ILil.iI(charArray, 0, iLL1IL))) {
                    String str4 = new String(ILil.iI(charArray, iLL1IL + 1, charArray.length));
                    if (str4.startsWith(str3) && str4.length() > str3.length()) {
                        String strSubstring = str4.substring(str3.length());
                        if (strSubstring.indexOf(47) == -1 && strSubstring.toLowerCase().endsWith(".class")) {
                            return true;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    @Override // p077Li1.C1307ILl, p077Li1.I11li1, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    public l getModule() {
        return this.f2361LlIl;
    }

    @Override // p077Li1.C1307ILl, p077Li1.l1IIi1.IL1Iii
    public boolean llI(String str) {
        String str2 = new String(ILil.ILil(f23442i1, str.toCharArray()));
        ZipFile zipFile = this.f23440LLL;
        StringBuilder sb = new StringBuilder(str2);
        sb.append(".eea");
        return zipFile.getEntry(sb.toString()) != null;
    }

    @Override // p077Li1.C1307ILl
    public String toString() {
        return "Classpath for JMod file " + this.f2367lliiI1.getPath();
    }

    public Lil(File file, boolean z, I1I i1i, String str) {
        super(file, z, i1i, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [LlILli11.I丨iL] */
    /* JADX WARN: Type inference failed for: r6v5, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.Lil] */
    /* JADX WARN: Type inference failed for: r6v6, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.Lil] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.Lil] */
    @Override // p077Li1.C1307ILl, p077Li1.l1IIi1.IL1Iii
    public LIll LLL(char[] cArr, String str, String str2, String str3, boolean z) {
        char[] cArrName;
        if (!mo2790LLlI1(str, str2)) {
            return null;
        }
        try {
            String str4 = new String(ILil.ILil(f23442i1, str3.toCharArray()));
            ?? M2581i11LL = IiL.m2581i11LL(this.f23440LLL, str4);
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
                    String strSubstring = str4.substring(0, str4.length() - 6);
                    Iterator it = this.f2368li11.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            M2581i11LL = new ILL((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) M2581i11LL, (Ll1) null);
                            break;
                        }
                        String str5 = (String) it.next();
                        try {
                            if (this.f2366iI1iI == null) {
                                this.f2366iI1iI = ILL.m2565IiL(str5, null);
                            }
                            M2581i11LL = ILL.IL1Iii(M2581i11LL, str5, strSubstring, this.f2366iI1iI);
                        } catch (IOException unused) {
                        }
                        if (M2581i11LL.mo2569iILiiLl() == BinaryTypeBinding.ExternalAnnotationStatus.TYPE_IS_ANNOTATED) {
                            break;
                        }
                    }
                }
                return new LIll((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) M2581i11LL, m2788lLi1LL(str4), cArrName);
            }
        } catch (IOException | ClassFormatException unused2) {
        }
        return null;
    }
}
