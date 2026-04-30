package LlIII;

import Il1iLLi.IliLL1i;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p077Li1.L1l;
import p077Li1.l1IIi1;
import p18811.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class llI implements InterfaceC0066 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final String f2056ill = System.getProperty("line.separator");

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final String f2057 = new String(p046LIIi.ILil.f22451IL1Iii);

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final String f2054L11 = new String(p046LIIi.ILil.f22453Ilil);

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final int[] f2055LlIl = new int[0];

    public class IL1Iii implements ILil {
        @Override // LlIII.llI.ILil
        public String IL1Iii(Object obj) {
            return obj == null ? AbstractJsonLexerKt.NULL : obj.toString();
        }
    }

    public interface ILil {
        String IL1Iii(Object obj);
    }

    public static char[] ILL(File file, String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            char[] cArrM2514lIiI = m2514lIiI(fileInputStream, (int) file.length(), str);
            try {
                fileInputStream.close();
            } catch (IOException unused) {
            }
            return cArrM2514lIiI;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static void Ilil(List list) {
        m2518lLi1LL(list, null);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m2505IiL(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        int length = objArr == null ? 0 : objArr.length;
        if (length != (objArr2 == null ? 0 : objArr2.length)) {
            return false;
        }
        if (length == 0) {
            return true;
        }
        for (int i = 0; i < objArr.length; i++) {
            if (objArr[i] != objArr2[i]) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0028, code lost:
    
        return r3 - 1;
     */
    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m2506L111(char[] r2, int r3) {
        /*
            int r0 = r2.length
            if (r3 >= r0) goto L29
        L3:
            char r0 = r2[r3]
            r1 = 60
            if (r0 == r1) goto L26
            r1 = 62
            if (r0 == r1) goto L26
            r1 = 58
            if (r0 == r1) goto L26
            r1 = 59
            if (r0 == r1) goto L26
            r1 = 46
            if (r0 == r1) goto L26
            r1 = 47
            if (r0 != r1) goto L1e
            goto L26
        L1e:
            int r0 = r3 + 1
            int r1 = r2.length
            if (r0 != r1) goto L24
            return r3
        L24:
            r3 = r0
            goto L3
        L26:
            int r3 = r3 + (-1)
            return r3
        L29:
            java.lang.IllegalArgumentException r2 = m2521lL(r2, r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: LlIII.llI.m2506L111(char[], int):int");
    }

    public static int LL1IL(char[] cArr, int i) {
        if (i >= cArr.length - 2) {
            throw m2521lL(cArr, i);
        }
        char c = cArr[i];
        if (c != 'L' && c != 'Q') {
            return -1;
        }
        int iM2506L111 = i + 1;
        while (iM2506L111 < cArr.length) {
            char c2 = cArr[iM2506L111];
            if (c2 == ';') {
                return iM2506L111;
            }
            if (c2 == '<') {
                iM2506L111 = m2523(cArr, iM2506L111);
            } else if (c2 == '.' || c2 == '/') {
                iM2506L111 = m2506L111(cArr, iM2506L111 + 1);
            }
            iM2506L111++;
        }
        throw m2521lL(cArr, i);
    }

    public static int Lil(int i, int[] iArr, int i2, int i3) {
        if (iArr == null || i3 == -1) {
            return 1;
        }
        int i4 = i3;
        int i5 = i2;
        while (i2 <= i4) {
            i5 = ((i4 - i2) / 2) + i2;
            int i6 = iArr[i5];
            if (i < i6) {
                i4 = i5 - 1;
            } else {
                if (i <= i6) {
                    return i5 + 1;
                }
                i2 = i5 + 1;
            }
        }
        return i < iArr[i5] ? i5 + 1 : i5 + 2;
    }

    public static byte[] LlLI1(ZipEntry zipEntry, ZipFile zipFile) {
        BufferedInputStream bufferedInputStream = null;
        try {
            InputStream inputStream = zipFile.getInputStream(zipEntry);
            if (inputStream == null) {
                throw new IOException("Invalid zip entry name : " + zipEntry.getName());
            }
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                byte[] bArrM2508Ll1 = m2508Ll1(bufferedInputStream2, (int) zipEntry.getSize());
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused) {
                }
                return bArrM2508Ll1;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static byte[] m2508Ll1(InputStream inputStream, int i) throws IOException {
        int i2;
        int i3 = 0;
        if (i != -1) {
            byte[] bArr = new byte[i];
            int i4 = 0;
            while (i3 != -1 && i4 != i) {
                i4 += i3;
                i3 = inputStream.read(bArr, i4, i - i4);
            }
            return bArr;
        }
        byte[] bArr2 = new byte[0];
        int i5 = 0;
        do {
            int iMax = Math.max(inputStream.available(), 8192);
            int i6 = i5 + iMax;
            if (i6 > bArr2.length) {
                byte[] bArr3 = new byte[i6];
                System.arraycopy(bArr2, 0, bArr3, 0, i5);
                bArr2 = bArr3;
            }
            i2 = inputStream.read(bArr2, i5, iMax);
            if (i2 > 0) {
                i5 += i2;
            }
        } while (i2 != -1);
        if (i5 >= bArr2.length) {
            return bArr2;
        }
        byte[] bArr4 = new byte[i5];
        System.arraycopy(bArr2, 0, bArr4, 0, i5);
        return bArr4;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static int m2509L1l(char[] cArr, int i) {
        if (i >= cArr.length - 2) {
            throw m2521lL(cArr, i);
        }
        if (cArr[i] != 'T') {
            throw m2521lL(cArr, i);
        }
        int iM2506L111 = m2506L111(cArr, i + 1) + 1;
        if (cArr[iM2506L111] == ';') {
            return iM2506L111;
        }
        throw m2521lL(cArr, i);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static int m2511LlLLL(char[] cArr, int i) {
        if (i >= cArr.length) {
            throw m2521lL(cArr, i);
        }
        if ("BCDFIJSVZ".indexOf(cArr[i]) >= 0) {
            return i;
        }
        throw m2521lL(cArr, i);
    }

    public static final boolean iIi1(char[] cArr) {
        int length = cArr == null ? 0 : cArr.length;
        int length2 = InterfaceC0066.f23175ILil.length;
        if (length < length2) {
            return false;
        }
        int i = length - length2;
        for (int i2 = 0; i2 < length2; i2++) {
            char c = cArr[i + i2];
            if (c != InterfaceC0066.f23174IL1Iii[i2] && c != InterfaceC0066.f23175ILil[i2]) {
                return false;
            }
        }
        return true;
    }

    public static final boolean iIlLiL(char[] cArr, char[][] cArr2, char[][] cArr3, boolean z) {
        int iM1972iILLl;
        int iM1949L111;
        if (cArr2 == null && cArr3 == null) {
            return false;
        }
        if (cArr2 != null) {
            int length = cArr2.length;
            for (int i = 0; i < length; i++) {
                char[] cArrII = cArr2[i];
                if (z && (iM1972iILLl = p046LIIi.ILil.m1972iILLl(IOUtils.DIR_SEPARATOR_UNIX, cArrII)) != -1 && iM1972iILLl != cArrII.length - 1 && ((iM1949L111 = p046LIIi.ILil.m1949L111('*', cArrII, iM1972iILLl)) == -1 || iM1949L111 >= cArrII.length - 1 || cArrII[iM1949L111 + 1] != '*')) {
                    cArrII = p046LIIi.ILil.iI(cArrII, 0, iM1972iILLl);
                }
                if (!p046LIIi.ILil.m1952LlIl(cArrII, cArr, true, IOUtils.DIR_SEPARATOR_UNIX)) {
                }
            }
            return true;
        }
        if (z) {
            cArr = p046LIIi.ILil.m1965lIiI(cArr, new char[]{'*'}, IOUtils.DIR_SEPARATOR_UNIX);
        }
        if (cArr3 != null) {
            for (char[] cArr4 : cArr3) {
                if (p046LIIi.ILil.m1952LlIl(cArr4, cArr, true, IOUtils.DIR_SEPARATOR_UNIX)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static int m2513l1IIi1(char[] cArr, int i) {
        if (i >= cArr.length) {
            throw m2521lL(cArr, i);
        }
        char c = cArr[i];
        if (c == '!') {
            return m2515lIII(cArr, i);
        }
        if (c != '-') {
            if (c != 'F') {
                if (c == 'L' || c == 'Q') {
                    return LL1IL(cArr, i);
                }
                if (c != 'V') {
                    if (c != '*' && c != '+') {
                        if (c != 'I' && c != 'J' && c != 'S') {
                            if (c == 'T') {
                                return m2509L1l(cArr, i);
                            }
                            if (c != 'Z') {
                                if (c == '[') {
                                    return m25251(cArr, i);
                                }
                                switch (c) {
                                    case 'B':
                                    case 'C':
                                    case 'D':
                                        break;
                                    default:
                                        throw m2521lL(cArr, i);
                                }
                            }
                        }
                    }
                }
            }
            return m2511LlLLL(cArr, i);
        }
        return llI(cArr, i);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static int m2515lIII(char[] cArr, int i) {
        if (i >= cArr.length - 1) {
            throw m2521lL(cArr, i);
        }
        if (cArr[i] == '!') {
            return llI(cArr, i + 1);
        }
        throw m2521lL(cArr, i);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final boolean m2516lIlii(String str) {
        int length = str == null ? 0 : str.length();
        int length2 = InterfaceC0066.f23175ILil.length;
        if (length < length2) {
            return false;
        }
        for (int i = 0; i < length2; i++) {
            char cCharAt = str.charAt((length - i) - 1);
            int i2 = (length2 - i) - 1;
            if (cCharAt != InterfaceC0066.f23174IL1Iii[i2] && cCharAt != InterfaceC0066.f23175ILil[i2]) {
                return false;
            }
        }
        return true;
    }

    public static int llI(char[] cArr, int i) {
        if (i >= cArr.length) {
            throw m2521lL(cArr, i);
        }
        char c = cArr[i];
        if (c == '*') {
            return i;
        }
        if (c != '+' && c != '-') {
            throw m2521lL(cArr, i);
        }
        int i2 = i + 1;
        char c2 = cArr[i2];
        if (c2 != '*' && i2 >= cArr.length - 1) {
            throw new IllegalArgumentException();
        }
        if (c2 == '!') {
            return m2515lIII(cArr, i2);
        }
        if (c2 != '-') {
            if (c2 == 'L' || c2 == 'Q') {
                return LL1IL(cArr, i2);
            }
            if (c2 == 'T') {
                return m2509L1l(cArr, i2);
            }
            if (c2 == '[') {
                return m25251(cArr, i2);
            }
            if (c2 == '*') {
                return i2;
            }
            if (c2 != '+') {
                throw m2521lL(cArr, i2);
            }
        }
        return llI(cArr, i2);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static int m2517llL1ii(Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        int iHashCode = 1;
        for (int i = 0; i < objArr.length; i++) {
            int i2 = 31 * iHashCode;
            Object obj = objArr[i];
            iHashCode = (obj == null ? 0 : obj.hashCode()) + i2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static final int m2519iILLl(int[] iArr, int i, int i2) {
        int i3;
        if (i == 1) {
            return i2 + 1;
        }
        if (i != 2) {
            int i4 = i - 2;
            int length = iArr.length;
            i3 = i4 >= length ? iArr[length - 1] : iArr[i4];
        } else {
            i3 = iArr[0];
        }
        return i2 - i3;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static byte[] m2520il(File file) throws Throwable {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArrM2508Ll1 = m2508Ll1(bufferedInputStream, (int) file.length());
            try {
                bufferedInputStream.close();
            } catch (IOException unused) {
            }
            return bArrM2508Ll1;
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static int m2523(char[] cArr, int i) {
        if (i >= cArr.length - 1) {
            throw m2521lL(cArr, i);
        }
        if (cArr[i] != '<') {
            throw m2521lL(cArr, i);
        }
        int iM2524LLlI1 = i + 1;
        while (iM2524LLlI1 < cArr.length) {
            if (cArr[iM2524LLlI1] == '>') {
                return iM2524LLlI1;
            }
            iM2524LLlI1 = m2524LLlI1(cArr, iM2524LLlI1) + 1;
        }
        throw m2521lL(cArr, i);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static int m2524LLlI1(char[] cArr, int i) {
        if (i >= cArr.length) {
            throw m2521lL(cArr, i);
        }
        char c = cArr[i];
        return c != '*' ? (c == '+' || c == '-') ? llI(cArr, i) : m2513l1IIi1(cArr, i) : i;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static int m25251(char[] cArr, int i) {
        int length = cArr.length - 1;
        if (i >= length) {
            throw m2521lL(cArr, i);
        }
        if (cArr[i] != '[') {
            throw m2521lL(cArr, i);
        }
        int i2 = i + 1;
        char c = cArr[i2];
        while (c == '[') {
            if (i2 >= length) {
                throw m2521lL(cArr, i2);
            }
            i2++;
            c = cArr[i2];
        }
        return m2513l1IIi1(cArr, i2);
    }

    public static void I11L(L1IIlli.ILil iLil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        Set set = iLil.f984ILi;
        if (set == null) {
            iLil.f984ILi = new HashSet(3);
        } else if (set.contains(lil)) {
            return;
        }
        iLil.f984ILi.add(lil);
        if (!lil.iIlL1() || (lil.f18424ILlLl & 2048) == 0) {
            if (!lil.mo14863IL1iLI() || (lil.f18424ILlLl & 2048) == 0) {
                if (lil.m14865IillIi()) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo764lliiI1 = lil;
                    while (lilMo764lliiI1.mo627L111(iLil.f991Lii.f419lilli) && (lilMo764lliiI1 = lilMo764lliiI1.mo764lliiI1()) != null) {
                    }
                    iLil.m1529iLI(lil, lilMo764lliiI1 != null);
                    return;
                }
                return;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lil;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14871LLIl11l = llLI1.m14871LLIl11l();
            if (lilM14871LLIl11l != null && (lilM14871LLIl11l.f18424ILlLl & 2048) != 0) {
                I11L(iLil, lilM14871LLIl11l);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrM14874iiIiiL = llLI1.m14874iiIiiL();
            if (lilArrM14874iiIiiL != null) {
                for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 : lilArrM14874iiIiiL) {
                    if ((lil2.f18424ILlLl & 2048) != 0) {
                        I11L(iLil, lil2);
                    }
                }
                return;
            }
            return;
        }
        lIiI liii = (lIiI) lil;
        AbstractC3741ILl abstractC3741ILlIlii = liii.ilii();
        if ((abstractC3741ILlIlii.f18424ILlLl & 2048) != 0) {
            I11L(iLil, abstractC3741ILlIlii);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = liii.f18586LlI1;
        if (lilArr != null) {
            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 : lilArr) {
                if (lil3.mo574LllI11()) {
                    IliLL1i iliLL1i = (IliLL1i) lil3;
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = iliLL1i.f381Lilil;
                    if (lil4 != null && (lil4.f18424ILlLl & 2048) != 0) {
                        I11L(iLil, lil4);
                    }
                    AbstractC3741ILl abstractC3741ILlMo581i1lL1l = iliLL1i.mo581i1lL1l();
                    if (abstractC3741ILlMo581i1lL1l != null && (abstractC3741ILlMo581i1lL1l.f18424ILlLl & 2048) != 0) {
                        I11L(iLil, abstractC3741ILlMo581i1lL1l);
                    }
                    AbstractC3741ILl[] abstractC3741ILlArrMo589L = iliLL1i.mo589L();
                    if (abstractC3741ILlArrMo589L != null) {
                        for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArrMo589L) {
                            if ((abstractC3741ILl.f18424ILlLl & 2048) != 0) {
                                I11L(iLil, abstractC3741ILl);
                            }
                        }
                    }
                } else if ((lil3.f18424ILlLl & 2048) != 0) {
                    I11L(iLil, lil3);
                }
            }
        }
    }

    public static final boolean I11li1(String str) {
        return str.endsWith("jrt-fs.jar");
    }

    public static char[] I1I(byte[] bArr, String str) {
        return m2514lIiI(new ByteArrayInputStream(bArr), bArr.length, str);
    }

    public static void IL1Iii(StringBuffer stringBuffer, char c, boolean z) {
        if (c == '\f') {
            stringBuffer.append("\\f");
            return;
        }
        if (c == '\r') {
            stringBuffer.append("\\r");
            return;
        }
        if (c == '\"') {
            if (z) {
                stringBuffer.append("\\\"");
                return;
            } else {
                stringBuffer.append(c);
                return;
            }
        }
        if (c == '\'') {
            if (z) {
                stringBuffer.append(c);
                return;
            } else {
                stringBuffer.append("\\'");
                return;
            }
        }
        if (c == '\\') {
            stringBuffer.append("\\\\");
            return;
        }
        switch (c) {
            case '\b':
                stringBuffer.append("\\b");
                break;
            case '\t':
                stringBuffer.append("\\t");
                break;
            case '\n':
                stringBuffer.append("\\n");
                break;
            default:
                if (c >= ' ') {
                    stringBuffer.append(c);
                } else if (c >= 16) {
                    stringBuffer.append("\\u00");
                    stringBuffer.append(Integer.toHexString(c));
                } else if (c < 0) {
                    stringBuffer.append(c);
                } else {
                    stringBuffer.append("\\u000");
                    stringBuffer.append(Integer.toHexString(c));
                }
                break;
        }
    }

    public static final int ILil(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1 || str.lastIndexOf(File.separatorChar) > iLastIndexOf) {
            return -1;
        }
        int length = str.length();
        int i = length - iLastIndexOf;
        int i2 = i - 1;
        if (i2 == 4) {
            for (int i3 = i - 2; i3 >= 0 && Character.toLowerCase(str.charAt((length - i2) + i3)) == "java".charAt(i3); i3--) {
                if (i3 == 0) {
                    return -1;
                }
            }
        }
        if (i2 == 5) {
            for (int i4 = i - 2; i4 >= 0; i4--) {
                if (Character.toLowerCase(str.charAt((length - i2) + i4)) != "class".charAt(i4)) {
                    return 0;
                }
            }
            return -1;
        }
        if (i2 != 4) {
            return 0;
        }
        for (int i5 = i - 2; i5 >= 0; i5--) {
            if (Character.toLowerCase(str.charAt((length - i2) + i5)) != "jmod".charAt(i5)) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static File m2502ILl() {
        String property = System.getProperty("java.home");
        if (property == null) {
            return null;
        }
        File file = new File(property);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static String m2503IIi(Object[] objArr) {
        return m2507LIll(objArr, new IL1Iii());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static List m2504IL(File file) {
        String property = System.getProperty("java.version");
        if (property != null && property.equalsIgnoreCase("1.1.8")) {
            throw new IllegalStateException();
        }
        if (IL.m15572llL1ii(property) >= 3473408) {
            ArrayList arrayList = new ArrayList();
            if (file == null) {
                file = m2502ILl();
            }
            if (file != null) {
                arrayList.add(l1IIi1.m2811l(file.getAbsolutePath(), null, null, null));
                return arrayList;
            }
        }
        String property2 = System.getProperty("sun.boot.class.path");
        if ((property2 == null || property2.length() == 0) && ((property2 = System.getProperty("vm.boot.class.path")) == null || property2.length() == 0)) {
            property2 = System.getProperty("org.greenrobot.apache.harmony.boot.class.path");
        }
        HashSet hashSet = new HashSet();
        if (property2 == null || property2.length() == 0) {
            if (file == null) {
                file = m2502ILl();
            }
            if (file != null) {
                File[][] fileArrIlil = L1l.Ilil(System.getProperty("os.name").startsWith("Mac") ? new File[]{new File(file, "../Classes")} : new File[]{new File(file, "lib")});
                if (fileArrIlil != null) {
                    for (File[] fileArr : fileArrIlil) {
                        if (fileArr != null) {
                            for (File file2 : fileArr) {
                                hashSet.add(file2.getAbsolutePath());
                            }
                        }
                    }
                }
            }
        } else {
            StringTokenizer stringTokenizer = new StringTokenizer(property2, File.pathSeparator);
            while (stringTokenizer.hasMoreTokens()) {
                hashSet.add(stringTokenizer.nextToken());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            l1IIi1.IL1Iii iL1IiiI11L = l1IIi1.I11L((String) it.next(), null, null, null, null);
            if (iL1IiiI11L != null) {
                arrayList2.add(iL1IiiI11L);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static String m2507LIll(Object[] objArr, ILil iLil) {
        if (objArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        for (int i = 0; i < objArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(iLil.IL1Iii(objArr[i]));
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m2510L11I(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        StringBuffer buffer = stringWriter.getBuffer();
        StringBuffer stringBuffer = new StringBuffer(50);
        stringBuffer.append(th.toString());
        int length = buffer.length();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char cCharAt = buffer.charAt(i);
            if (cCharAt != '\t') {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    if (i2 > 0) {
                        stringBuffer.append(' ');
                        stringBuffer.append(buffer.substring(i2, i));
                        break;
                    }
                    i3++;
                } else if (cCharAt != ' ' && i3 > 0) {
                    i3 = 0;
                    i2 = i;
                }
            }
            i++;
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0013 A[PHI: r1
  0x0013: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:6:0x000a, B:11:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m2512iILLL1(p185lil.IL11L r2, int r3) {
        /*
        L0:
            if (r2 != 0) goto L3
            return r3
        L3:
            int r0 = r2.f31968I1LI11
            r0 = r0 & 7
            r1 = 2
            if (r0 == 0) goto L15
            if (r0 == r1) goto L13
            r1 = 4
            if (r0 == r1) goto L10
            goto L18
        L10:
            r0 = 1
            if (r3 != r0) goto L18
        L13:
            r3 = r1
            goto L18
        L15:
            if (r3 == r1) goto L18
            r3 = 0
        L18:
            l丨丨il.IL11L丨 r2 = r2.f31969Il1
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: LlIII.llI.m2512iILLL1(l丨丨il.IL11L丨, int):int");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static char[] m2514lIiI(InputStream inputStream, int i, String str) throws IOException {
        BufferedReader bufferedReader;
        int i2;
        int i3;
        try {
            bufferedReader = str == null ? new BufferedReader(new InputStreamReader(inputStream)) : new BufferedReader(new InputStreamReader(inputStream, str));
        } catch (UnsupportedEncodingException unused) {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        }
        char[] cArr = i == -1 ? p046LIIi.ILil.f22451IL1Iii : new char[i];
        int i4 = 0;
        while (true) {
            if (i4 >= i) {
                int i5 = bufferedReader.read();
                if (i5 < 0) {
                    break;
                }
                int iMax = Math.max(inputStream.available(), 8192);
                int i6 = i4 + 1;
                int i7 = i6 + iMax;
                if (i7 > cArr.length) {
                    char[] cArr2 = new char[i7];
                    System.arraycopy(cArr, 0, cArr2, 0, i4);
                    cArr = cArr2;
                }
                cArr[i4] = (char) i5;
                i2 = iMax;
                i4 = i6;
            } else {
                i2 = i - i4;
            }
            int i8 = bufferedReader.read(cArr, i4, i2);
            if (i8 < 0) {
                break;
            }
            i4 += i8;
        }
        if (i4 > 0 && "UTF-8".equals(str) && cArr[0] == 65279) {
            i4--;
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (i4 >= cArr.length) {
            return cArr;
        }
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr, i3, cArr3, 0, i4);
        return cArr3;
    }

    public static void llliI(char[][] cArr, int i, int i2) {
        char[] cArr2 = cArr[((i2 - i) / 2) + i];
        int i3 = i;
        int i4 = i2;
        while (true) {
            if (p046LIIi.ILil.m1947IiL(cArr[i3], cArr2) <= 0) {
                while (p046LIIi.ILil.m1947IiL(cArr2, cArr[i4]) > 0) {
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
            llliI(cArr, i, i4);
        }
        if (i3 < i2) {
            llliI(cArr, i3, i2);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static IllegalArgumentException m2521lL(char[] cArr, int i) {
        return new IllegalArgumentException("\"" + String.valueOf(cArr) + "\" at " + i);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static void m2522l(char[][] cArr, int i, int i2, int[] iArr) {
        char[] cArr2 = cArr[((i2 - i) / 2) + i];
        int i3 = i;
        int i4 = i2;
        while (true) {
            if (p046LIIi.ILil.m1947IiL(cArr[i3], cArr2) <= 0) {
                while (p046LIIi.ILil.m1947IiL(cArr2, cArr[i4]) > 0) {
                    i4--;
                }
                if (i3 <= i4) {
                    char[] cArr3 = cArr[i3];
                    cArr[i3] = cArr[i4];
                    cArr[i4] = cArr3;
                    int i5 = iArr[i3];
                    iArr[i3] = iArr[i4];
                    iArr[i4] = i5;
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
            m2522l(cArr, i, i4, iArr);
        }
        if (i3 < i2) {
            m2522l(cArr, i3, i2, iArr);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m2518lLi1LL(List list, File file) {
        list.addAll(m2504IL(file));
    }
}
