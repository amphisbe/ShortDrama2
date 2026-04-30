package p172ll1lLI;

import LlIII.llI;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.safedk.android.analytics.brandsafety.m;
import iI1Lll.C3355ILl;
import iI1Lll.Lil;
import iiiL.i1;
import ilLlL.IL;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.I11L;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.iI1iI;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.core.I1I;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.l;
import p046LIIi.ILil;
import p074L1lI.IiL;
import p074L1lI.iILLL1;
import p165lil.InterfaceC1101;
import p165lil.L1l;
import p165lil.li11;
import p165lil.lliiI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LlLI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static char[][] f31626IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final char[] f31628ILil = TypedValues.Custom.S_BOOLEAN.toCharArray();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final char[] f31625I1I = "byte".toCharArray();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final char[] f17453IL = "char".toCharArray();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final char[] f31629Ilil = "double".toCharArray();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final char[] f17458lLi1LL = TypedValues.Custom.S_FLOAT.toCharArray();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final char[] f17457iILLL1 = m.w.toCharArray();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final char[] f17454IiL = "long".toCharArray();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final char[] f17456L11I = "short".toCharArray();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final char[] f17459il = "void".toCharArray();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final char[] f31627ILL = "<init>".toCharArray();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static List f17455Ll1 = new ArrayList(5);

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static boolean m13630IIiI(String[] strArr, String[] strArr2, boolean z) {
        int length = strArr2.length;
        int length2 = strArr.length;
        if (length > length2) {
            return false;
        }
        int i = 0;
        while (true) {
            int i2 = length - 1;
            if (i >= i2) {
                return (z || length == length2) && strArr[i2].toLowerCase().startsWith(strArr2[i2].toLowerCase());
            }
            if (!strArr[i].equalsIgnoreCase(strArr2[i])) {
                return false;
            }
            i++;
        }
    }

    public static int ILil(char[] cArr, char[] cArr2) {
        int length = cArr.length;
        int length2 = cArr2.length;
        int iMin = Math.min(length, length2);
        int i = 0;
        while (true) {
            int i2 = iMin - 1;
            if (iMin == 0) {
                return length - length2;
            }
            char c = cArr[i];
            int i3 = i + 1;
            char c2 = cArr2[i];
            if (c != c2) {
                return c - c2;
            }
            iMin = i2;
            i = i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        r0 = LlILli11.IiL.m2581i11LL(r5, r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[Catch: IOException | CoreException | ClassFormatException -> 0x0081, IOException | CoreException | ClassFormatException -> 0x0081, IOException | CoreException | ClassFormatException -> 0x0081, TRY_LEAVE, TryCatch #4 {IOException | CoreException | ClassFormatException -> 0x0081, blocks: (B:14:0x0025, B:29:0x0061, B:29:0x0061, B:29:0x0061, B:35:0x007c, B:35:0x007c, B:35:0x007c, B:30:0x006a, B:30:0x006a, B:30:0x006a, B:31:0x0071, B:31:0x0071, B:31:0x0071, B:33:0x0073, B:33:0x0073, B:33:0x0073), top: B:41:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081 A[ORIG_RETURN, RETURN] */
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m13631ILl(java.lang.Object r5) {
        /*
            r0 = 0
            boolean r1 = r5 instanceof java.io.File     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            if (r1 == 0) goto L1c
            r1 = r5
            java.io.File r1 = (java.io.File) r1     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            boolean r1 = r1.isDirectory()     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            if (r1 != 0) goto L1c
            li丨l.LlIl丨 r1 = new li丨l.LlIl丨     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            java.io.File r5 = (java.io.File) r5     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            java.lang.String r5 = r5.getPath()     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            goto L1d
        L1a:
            r5 = move-exception
            goto L6a
        L1c:
            r1 = r0
        L1d:
            if (r1 == 0) goto L60
            boolean r5 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15018i11LL(r1)     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            if (r5 == 0) goto L30
            org.greenrobot.eclipse.jdt.internal.core.JavaModelManager r5 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15021()     // Catch: java.lang.Throwable -> L81
            r5.ILL(r0)     // Catch: java.lang.Throwable -> L81
            r0 = 3473408(0x350000, double:1.7160916E-317)
            return r0
        L30:
            org.greenrobot.eclipse.jdt.internal.core.JavaModelManager r5 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15021()     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            java.util.zip.ZipFile r5 = r5.m15028I(r1)     // Catch: java.lang.Throwable -> L1a org.greenrobot.eclipse.core.runtime.CoreException -> L72
            java.util.Enumeration r1 = r5.entries()     // Catch: java.lang.Throwable -> L5b org.greenrobot.eclipse.core.runtime.CoreException -> L73
        L3c:
            boolean r2 = r1.hasMoreElements()     // Catch: java.lang.Throwable -> L5b org.greenrobot.eclipse.core.runtime.CoreException -> L73
            if (r2 != 0) goto L46
        L42:
            r4 = r0
            r0 = r5
            r5 = r4
            goto L61
        L46:
            java.lang.Object r2 = r1.nextElement()     // Catch: java.lang.Throwable -> L5b org.greenrobot.eclipse.core.runtime.CoreException -> L73
            java.util.zip.ZipEntry r2 = (java.util.zip.ZipEntry) r2     // Catch: java.lang.Throwable -> L5b org.greenrobot.eclipse.core.runtime.CoreException -> L73
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L5b org.greenrobot.eclipse.core.runtime.CoreException -> L73
            boolean r3 = LlIII.llI.m2516lIlii(r2)     // Catch: java.lang.Throwable -> L5b org.greenrobot.eclipse.core.runtime.CoreException -> L73
            if (r3 == 0) goto L3c
            LlILli11.I丨iL r0 = LlILli11.IiL.m2581i11LL(r5, r2)     // Catch: java.lang.Throwable -> L5b org.greenrobot.eclipse.core.runtime.CoreException -> L73
            goto L42
        L5b:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L6a
        L60:
            r5 = r0
        L61:
            org.greenrobot.eclipse.jdt.internal.core.JavaModelManager r1 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15021()     // Catch: java.lang.Throwable -> L81 java.lang.Throwable -> L81 java.lang.Throwable -> L81
            r1.ILL(r0)     // Catch: java.lang.Throwable -> L81 java.lang.Throwable -> L81 java.lang.Throwable -> L81
            r0 = r5
            goto L7a
        L6a:
            org.greenrobot.eclipse.jdt.internal.core.JavaModelManager r1 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15021()     // Catch: java.lang.Throwable -> L81 java.lang.Throwable -> L81 java.lang.Throwable -> L81
            r1.ILL(r0)     // Catch: java.lang.Throwable -> L81 java.lang.Throwable -> L81 java.lang.Throwable -> L81
            throw r5     // Catch: java.lang.Throwable -> L81 java.lang.Throwable -> L81 java.lang.Throwable -> L81
        L72:
            r5 = r0
        L73:
            org.greenrobot.eclipse.jdt.internal.core.JavaModelManager r1 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15021()     // Catch: java.lang.Throwable -> L81 java.lang.Throwable -> L81 java.lang.Throwable -> L81
            r1.ILL(r5)     // Catch: java.lang.Throwable -> L81 java.lang.Throwable -> L81 java.lang.Throwable -> L81
        L7a:
            if (r0 == 0) goto L81
            long r0 = r0.m2585LlLiLL()     // Catch: java.lang.Throwable -> L81 java.lang.Throwable -> L81 java.lang.Throwable -> L81
            return r0
        L81:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p172ll1lLI.LlLI1.m13631ILl(java.lang.Object):long");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m13634IiL(Object[] objArr, Object[] objArr2) {
        int length;
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || (length = objArr.length) != objArr2.length) {
            return false;
        }
        for (int i = length - 1; i >= 0; i--) {
            Object obj = objArr[i];
            if (obj == null) {
                if (objArr2[i] != null) {
                    return false;
                }
            } else if (!obj.equals(objArr2[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static void m13635L11(char[][] cArr) {
        if (cArr.length > 1) {
            m13632IIi(cArr, 0, cArr.length - 1);
        }
    }

    public static String Lil(String str, LlLLL llLLL) {
        String strM13641L11I;
        if (str != null && str.length() != 0 && (strM13641L11I = m13641L11I(str.toCharArray())) != null) {
            return strM13641L11I;
        }
        if (lliiI1.m13251IL()) {
            if (llLLL != null) {
                llLLL.L1iI1();
                String strMo2754IL = lliiI1.I1I().mo2754IL("org.greenrobot.eclipse.core.runtime", "line.separator", null, new iILLL1[]{new C3355ILl(null)});
                if (strMo2754IL != null) {
                    return strMo2754IL;
                }
            }
            String strMo2754IL2 = lliiI1.I1I().mo2754IL("org.greenrobot.eclipse.core.runtime", "line.separator", null, new iILLL1[]{IiL.f23362IL1Iii});
            if (strMo2754IL2 != null) {
                return strMo2754IL2;
            }
        }
        return llI.f2056ill;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final String[] m13638LlIl(char c, String str, int i, int i2) {
        if ((str == null ? 0 : str.length()) == 0 || i > i2) {
            return ILil.f22450I1I;
        }
        int i3 = 1;
        for (int i4 = i; i4 < i2; i4++) {
            if (str.charAt(i4) == c) {
                i3++;
            }
        }
        String[] strArr = new String[i3];
        int i5 = 0;
        int i6 = i;
        while (i < i2) {
            if (str.charAt(i) == c) {
                strArr[i5] = str.substring(i6, i);
                i6 = i + 1;
                i5++;
            }
            i++;
        }
        strArr[i5] = str.substring(i6, i2);
        return strArr;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Object m13639Ll1(i1 i1Var, p18811.iILLL1 iilll1) {
        if (iilll1 == null) {
            i1Var.f30234I1I = 14;
            return null;
        }
        switch (iilll1.mo15564()) {
            case 2:
                i1Var.f30234I1I = 4;
                break;
            case 3:
                i1Var.f30234I1I = 2;
                break;
            case 4:
                i1Var.f30234I1I = 3;
                break;
            case 5:
                i1Var.f30234I1I = 8;
                break;
            case 6:
            default:
                i1Var.f30234I1I = 14;
                break;
            case 7:
                i1Var.f30234I1I = 7;
                break;
            case 8:
                i1Var.f30234I1I = 6;
                break;
            case 9:
                i1Var.f30234I1I = 5;
                break;
            case 10:
                i1Var.f30234I1I = 1;
                break;
            case 11:
                i1Var.f30234I1I = 9;
                break;
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m13641L11I(char[] cArr) {
        int length = cArr.length;
        if (length <= 0) {
            return null;
        }
        int i = 0;
        char c = cArr[0];
        while (i < length) {
            char c2 = i < length + (-1) ? cArr[i + 1] : ' ';
            if (c == '\n') {
                return IOUtils.LINE_SEPARATOR_UNIX;
            }
            if (c == '\r') {
                return c2 == '\n' ? IOUtils.LINE_SEPARATOR_WINDOWS : "\r";
            }
            i++;
            c = c2;
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static final boolean m13642LlLLL(String str) {
        return (str == null || I11L(str) == -1) ? false : true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m13644iILLL1(Object[] objArr, Object[] objArr2, int i) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr.length < i || objArr2.length < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                if (objArr2[i2] != null) {
                    return false;
                }
            } else if (!obj.equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static void m13645ill(int[] iArr) {
        if (iArr.length > 1) {
            m13640L1l(iArr, 0, iArr.length - 1);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static byte[] m13649lIlii(iI1Lll.ILil iLil) throws JavaModelException {
        try {
            InputStream inputStreamILL = iLil.ILL(true);
            try {
                try {
                    return llI.m2508Ll1(inputStreamILL, -1);
                } finally {
                    try {
                        inputStreamILL.close();
                    } catch (IOException unused) {
                    }
                }
            } catch (IOException e) {
                throw new JavaModelException(e, 985);
            }
        } catch (CoreException e2) {
            throw new JavaModelException(e2);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static Object m13650llL1ii(i1 i1Var, p18811.iILLL1 iilll1) {
        if (iilll1 == null) {
            i1Var.f30234I1I = 14;
            return null;
        }
        switch (iilll1.mo15564()) {
            case 7:
                i1Var.f30234I1I = 7;
                break;
            case 8:
                i1Var.f30234I1I = 6;
                break;
            case 9:
                i1Var.f30234I1I = 5;
                break;
            case 10:
                i1Var.f30234I1I = 1;
                break;
            default:
                i1Var.f30234I1I = 14;
                break;
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static char[][] m13652lliiI1(String[] strArr) {
        int length = strArr.length;
        if (length == 0) {
            return ILil.f22452ILil;
        }
        char[][] cArr = new char[length][];
        for (int i = 0; i < length; i++) {
            cArr[i] = strArr[i].toCharArray();
        }
        return cArr;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static void m13660(String[] strArr) {
        if (strArr.length > 1) {
            m13653iILLl(strArr, 0, strArr.length - 1);
        }
    }

    public static char[] I1I(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        int length = strArr.length;
        if (length == 0) {
            return new char[0];
        }
        int length2 = 0;
        for (String str : strArr) {
            length2 += str.length();
        }
        char[] cArr = new char[(length2 + length) - 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = strArr[i2];
            if (i2 > 0) {
                cArr[i] = FilenameUtils.EXTENSION_SEPARATOR;
                i++;
            }
            int length3 = str2.length();
            str2.getChars(0, length3, cArr, i);
            i += length3;
        }
        return cArr;
    }

    public static int IL1Iii(int i, int i2) {
        return (i * 17) + i2;
    }

    public static final String Ilil(String[] strArr, String str, char c) {
        if (strArr == null || strArr.length == 0) {
            return str;
        }
        if (str == null || str.length() == 0) {
            return m13633IL(strArr, c);
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArr) {
            stringBuffer.append(str2);
            stringBuffer.append(c);
        }
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static void m13632IIi(char[][] cArr, int i, int i2) {
        char[] cArr2 = cArr[((i2 - i) / 2) + i];
        int i3 = i;
        int i4 = i2;
        while (true) {
            if (ILil(cArr[i3], cArr2) >= 0) {
                while (ILil(cArr2, cArr[i4]) < 0) {
                    i4--;
                }
                if (i3 <= i4) {
                    char[] cArr3 = cArr[i3];
                    cArr[i3] = cArr[i4];
                    cArr[i4] = cArr3;
                    i3++;
                    i4--;
                }
                if (i3 > i4) {
                    break;
                }
            } else {
                i3++;
            }
        }
        if (i < i4) {
            m13632IIi(cArr, i, i4);
        }
        if (i3 < i2) {
            m13632IIi(cArr, i3, i2);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final String m13633IL(String[] strArr, char c) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            stringBuffer.append(strArr[i]);
            if (i < length - 1) {
                stringBuffer.append(c);
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static void m13636L111(int i, String str) {
        llI(new li11(i, "org.greenrobot.eclipse.jdt.core", str));
    }

    public static String LL1IL(String str, int i, int i2) {
        if (i > 0 && str.charAt(i - 1) == '$') {
            return str;
        }
        do {
            i++;
            if (i >= i2) {
                break;
            }
        } while (Character.isDigit(str.charAt(i)));
        return str.substring(i, i2);
    }

    public static void LLL(String str) {
        m13643iI1iI(str, System.out);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static void m13640L1l(int[] iArr, int i, int i2) {
        int i3;
        int i4 = iArr[((i2 - i) / 2) + i];
        int i5 = i;
        int i6 = i2;
        while (true) {
            if (iArr[i5] >= i4) {
                while (true) {
                    i3 = iArr[i6];
                    if (i4 >= i3) {
                        break;
                    } else {
                        i6--;
                    }
                }
                if (i5 <= i6) {
                    int i7 = iArr[i5];
                    iArr[i5] = i3;
                    iArr[i6] = i7;
                    i5++;
                    i6--;
                }
                if (i5 > i6) {
                    break;
                }
            } else {
                i5++;
            }
        }
        if (i < i6) {
            m13640L1l(iArr, i, i6);
        }
        if (i5 < i2) {
            m13640L1l(iArr, i5, i2);
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static synchronized void m13643iI1iI(String str, PrintStream printStream) {
        int i = 0;
        do {
            try {
                int iIndexOf = str.indexOf(10, i);
                printStream.print(Thread.currentThread());
                printStream.print(" ");
                printStream.print(str.substring(i, iIndexOf == -1 ? str.length() : iIndexOf + 1));
                i = iIndexOf + 1;
            } catch (Throwable th) {
                throw th;
            }
        } while (i != 0);
        printStream.println();
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static void m13646l1IIi1(String str, int i, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("key cannot be null");
        }
        if (f17455Ll1.contains(str)) {
            return;
        }
        f17455Ll1.add(str);
        m13636L111(i, str2);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static char[][] m13647lIiI() {
        char[][] cArr = f31626IL1Iii;
        if (cArr != null) {
            return cArr;
        }
        lliiI1.IL1Iii();
        throw null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m13651lLi1LL() {
        return ".java";
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static void m13653iILLl(String[] strArr, int i, int i2) {
        String str = strArr[((i2 - i) / 2) + i];
        int i3 = i;
        int i4 = i2;
        while (true) {
            if (strArr[i3].compareTo(str) >= 0) {
                while (str.compareTo(strArr[i4]) < 0) {
                    i4--;
                }
                if (i3 <= i4) {
                    String str2 = strArr[i3];
                    strArr[i3] = strArr[i4];
                    strArr[i4] = str2;
                    i3++;
                    i4--;
                }
                if (i3 > i4) {
                    break;
                }
            } else {
                i3++;
            }
        }
        if (i < i4) {
            m13653iILLl(strArr, i, i4);
        }
        if (i3 < i2) {
            m13653iILLl(strArr, i3, i2);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m13654il(Map map) {
        Object obj = map.get("org.greenrobot.eclipse.jdt.core.compiler.taskTags");
        char[][] cArrI1 = obj instanceof String ? ILil.i1(AbstractJsonLexerKt.COMMA, ((String) obj).toCharArray()) : null;
        Object obj2 = map.get("org.greenrobot.eclipse.jdt.core.compiler.taskPriorities");
        char[][] cArrI12 = obj2 instanceof String ? ILil.i1(AbstractJsonLexerKt.COMMA, ((String) obj2).toCharArray()) : null;
        if (cArrI12 == null) {
            if (cArrI1 != null) {
                m13646l1IIi1("TASK_PRIORITIES_PB", 4, "Inconsistent values for taskTags (not null) and task priorities (null)");
                map.remove("org.greenrobot.eclipse.jdt.core.compiler.taskTags");
                return;
            }
            return;
        }
        if (cArrI1 == null) {
            m13646l1IIi1("TASK_PRIORITIES_PB", 4, "Inconsistent values for taskTags (null) and task priorities (not null)");
            map.remove("org.greenrobot.eclipse.jdt.core.compiler.taskPriorities");
            return;
        }
        int length = cArrI1.length;
        int length2 = cArrI12.length;
        if (length != length2) {
            m13646l1IIi1("TASK_PRIORITIES_PB", 4, "Inconsistent values for taskTags and task priorities : length is different");
            if (length > length2) {
                char[][] cArr = new char[length2][];
                System.arraycopy(cArrI1, 0, cArr, 0, length2);
                map.put("org.greenrobot.eclipse.jdt.core.compiler.taskTags", new String(ILil.Lil(cArr, AbstractJsonLexerKt.COMMA)));
            } else {
                char[][] cArr2 = new char[length][];
                System.arraycopy(cArrI12, 0, cArr2, 0, length);
                map.put("org.greenrobot.eclipse.jdt.core.compiler.taskPriorities", new String(ILil.Lil(cArr2, AbstractJsonLexerKt.COMMA)));
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static final boolean m13656l(InterfaceC1101 interfaceC1101, char[][] cArr, char[][] cArr2, boolean z) {
        if (cArr == null && cArr2 == null) {
            return false;
        }
        return llI.iIlLiL(interfaceC1101.toString().toCharArray(), cArr, cArr2, z);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static void m13657(Throwable th, String str) {
        Throwable exception;
        llI(new li11(4, "org.greenrobot.eclipse.jdt.core", 4, str, (!(th instanceof JavaModelException) || (exception = ((JavaModelException) th).getException()) == null) ? th : exception));
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static void m13658LLlI1(Throwable th) {
        llI(new li11(4, "org.greenrobot.eclipse.jdt.core", L11I.f17483iil1, th));
    }

    public static int I11L(String str) {
        int length = str.length();
        for (char[] cArr : m13647lIiI()) {
            int length2 = cArr.length;
            int i = length - length2;
            int i2 = i - 1;
            if (i2 >= 0 && str.charAt(i2) == '.') {
                for (int i3 = 0; i3 < length2; i3++) {
                    if (str.charAt(i + i3) != cArr[i3]) {
                        break;
                    }
                }
                return i2;
            }
        }
        return -1;
    }

    public static String I11li1(InterfaceC1101 interfaceC1101) throws JavaModelException {
        String str = (String) JavaModelManager.m15021().f32670iIlLiL.get(interfaceC1101);
        if (str != null) {
            if (str.equals("")) {
                return null;
            }
            return str;
        }
        try {
            Lil.I1I();
            throw null;
        } catch (CoreException e) {
            throw new JavaModelException(e);
        }
    }

    public static org.greenrobot.eclipse.jdt.core.iILLL1 ILL(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, L11I l11i, String str) {
        return new I1I(llLI1, new String(ILLIi.m14444ill(ILil.iIilII1(l11i.getTypeName(), IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR))), str);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static String m13637LIll(InterfaceC1101 interfaceC1101, int i) {
        int i2;
        boolean zIIilII1 = interfaceC1101.iIilII1();
        String[] strArrMo13218L11 = interfaceC1101.mo13218L11();
        int length = strArrMo13218L11.length;
        int i3 = 0;
        if (length > i) {
            int length2 = 0;
            for (int i4 = i; i4 < length; i4++) {
                length2 += strArrMo13218L11[i4].length();
            }
            i2 = length2 + ((length - i) - 1);
        } else {
            i2 = 0;
        }
        if (zIIilII1) {
            i2++;
        }
        char[] cArr = new char[i2];
        int length3 = strArrMo13218L11.length - 1;
        if (length3 >= i) {
            int i5 = 0;
            while (i < length3) {
                int length4 = strArrMo13218L11[i].length();
                strArrMo13218L11[i].getChars(0, length4, cArr, i5);
                int i6 = i5 + length4;
                cArr[i6] = IOUtils.DIR_SEPARATOR_UNIX;
                i++;
                i5 = i6 + 1;
            }
            int length5 = strArrMo13218L11[length3].length();
            strArrMo13218L11[length3].getChars(0, length5, cArr, i5);
            i3 = i5 + length5;
        }
        if (zIIilII1) {
            cArr[i3] = IOUtils.DIR_SEPARATOR_UNIX;
        }
        return new String(cArr);
    }

    public static String LlLI1(String str) {
        int iI11L = I11L(str);
        if (iI11L == -1) {
            return str;
        }
        return str.substring(0, iI11L);
    }

    public static char[] iIi1(iI1Lll.ILil iLil) {
        String strM10085Ll1;
        try {
            strM10085Ll1 = iLil.m10085Ll1();
        } catch (CoreException unused) {
            strM10085Ll1 = null;
        }
        return iIlLiL(iLil, strM10085Ll1);
    }

    public static char[] iIlLiL(iI1Lll.ILil iLil, String str) throws JavaModelException {
        InterfaceC1101 location = iLil.getLocation();
        if (location == null) {
            try {
                URI uriI1I = iLil.I1I();
                if (uriI1I == null) {
                    throw new CoreException(new li11(4, "org.greenrobot.eclipse.jdt.core", L11I.IL1Iii(L11I.f17489lIIiIlL, iLil.IL1Iii().toString())));
                }
                IL.IL1Iii(uriI1I);
                throw null;
            } catch (CoreException e) {
                throw new JavaModelException(e, 969);
            }
        }
        long length = location.L1iI1().length();
        try {
            InputStream inputStreamILL = iLil.ILL(true);
            try {
                try {
                    return llI.m2514lIiI(inputStreamILL, (int) length, str);
                } finally {
                    try {
                        inputStreamILL.close();
                    } catch (IOException unused) {
                    }
                }
            } catch (IOException e2) {
                throw new JavaModelException(e2, 985);
            }
        } catch (CoreException e3) {
            throw new JavaModelException(e3, 969);
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static boolean m13648lIII(String str, String str2, String str3) {
        if (iI1iI.m14484IL(str, str2, str3).mo10427IL() != 4) {
            return true;
        }
        return false;
    }

    public static void llI(L1l l1l) {
        I1L11L.m14424Ll1();
        System.err.println(l1l.toString());
    }

    public static final boolean llliI(iI1Lll.L11I l11i, char[][] cArr, char[][] cArr2) {
        boolean z;
        InterfaceC1101 interfaceC1101IL1Iii = l11i.IL1Iii();
        int type = l11i.getType();
        if (type != 2 && type != 4) {
            z = false;
        } else {
            z = true;
        }
        return m13656l(interfaceC1101IL1Iii, cArr, cArr2, z);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static String[] m13655lL(String str) {
        String[] strArrM14436L111 = ILLIi.m14436L111(str);
        int length = strArrM14436L111.length;
        for (int i = 0; i < length; i++) {
            strArrM14436L111[i] = strArrM14436L111[i].trim();
        }
        return strArrM14436L111;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static final boolean m136591(I11L i11l) {
        int iMo103301iIl = i11l.mo103301iIl();
        if (iMo103301iIl != 1 && iMo103301iIl != 2 && iMo103301iIl != 3) {
            if (iMo103301iIl != 4) {
                if (iMo103301iIl != 5) {
                    I11L i11lLlliI = i11l.llliI(5);
                    if (i11lLlliI != null && m136591(i11lLlliI)) {
                        return true;
                    }
                    return false;
                }
                i11l.li();
                return false;
            }
            ((l) i11l).lI11lLL();
        }
        return false;
    }
}
