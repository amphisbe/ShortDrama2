package p077Li1;

import LlIII.llI;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilationUnit;
import p046LIIi.ILil;

/* JADX INFO: renamed from: L丨i1.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LlLLL implements lIlii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f2392IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public char[] f2393L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f23462LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f2394LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ILL f2395iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public char[] f2396ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public char[] f2397lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public char[] f2398;

    public LlLLL(char[] cArr, String str, String str2) {
        this(cArr, str, str2, null);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[][] getPackageName() {
        return null;
    }

    public LlLLL(char[] cArr, String str, String str2, String str3) {
        this(cArr, str, str2, str3, false, null);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[] I1() {
        return this.f2393L11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[] Lil() {
        char[] cArr = this.f2396ill;
        if (cArr != null) {
            return cArr;
        }
        try {
            return llI.ILL(new File(new String(this.f2398)), this.f2394LlIl);
        } catch (IOException e) {
            this.f2396ill = ILil.f22451IL1Iii;
            throw new AbortCompilationUnit(null, e, this.f2394LlIl);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.iIi1
    public char[] getFileName() {
        return this.f2398;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ILL mo2803ili11(C3742il c3742il) {
        ILL ill = this.f2395iI1iI;
        if (ill != null) {
            return ill;
        }
        ILL illII = c3742il.iI(this.f2397lliiI1);
        this.f2395iI1iI = illII;
        if (illII != null) {
            return illII;
        }
        throw new IllegalStateException("Module should be known");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean mo2804lliiI1() {
        return this.f23462LLL;
    }

    public String toString() {
        return "CompilationUnit[" + new String(this.f2398) + "]";
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public char[] mo2805l() {
        return this.f2397lliiI1;
    }

    public LlLLL(char[] cArr, String str, String str2, String str3, boolean z, String str4) {
        this.f2396ill = cArr;
        if (str4 != null) {
            this.f2397lliiI1 = str4.toCharArray();
        }
        char[] charArray = str.toCharArray();
        char c = File.separatorChar;
        if (c != '/') {
            if (c == '\\' && ILil.LL1IL(IOUtils.DIR_SEPARATOR_UNIX, charArray) != -1) {
                ILil.m1942ILLIi(charArray, IOUtils.DIR_SEPARATOR_UNIX, '\\');
            }
        } else if (ILil.LL1IL('\\', charArray) != -1) {
            ILil.m1942ILLIi(charArray, '\\', IOUtils.DIR_SEPARATOR_UNIX);
        }
        this.f2398 = charArray;
        int iM1972iILLl = ILil.m1972iILLl(c, charArray) + 1;
        int iM1972iILLl2 = ILil.m1972iILLl(FilenameUtils.EXTENSION_SEPARATOR, charArray);
        this.f2393L11 = ILil.iI(charArray, iM1972iILLl, iM1972iILLl2 == -1 ? charArray.length : iM1972iILLl2);
        this.f2394LlIl = str2;
        this.f2392IIiI = str3;
        this.f23462LLL = z;
    }
}
