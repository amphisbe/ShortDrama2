package p135ii1LI1;

import LlIII.InterfaceC0066;
import LlIII.llI;
import LlILli11.IiL;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.safedk.android.analytics.brandsafety.m;
import kotlin.text.Typography;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lLi1LL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p046LIIi.ILil;
import p274Il1.I1I;

/* JADX INFO: renamed from: i丨i1丨LI1.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iILLL1 extends IL1Iii implements InterfaceC0066 {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final char[] f16099 = "byte".toCharArray();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final char[] f16094L11 = "char".toCharArray();

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final char[] f16095LlIl = "double".toCharArray();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final char[] f16092IIiI = TypedValues.Custom.S_FLOAT.toCharArray();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final char[] f16097lliiI1 = m.w.toCharArray();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final char[] f30742LLL = "long".toCharArray();

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final char[] f16096iI1iI = "short".toCharArray();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final char[] f16091I1L11L = TypedValues.Custom.S_BOOLEAN.toCharArray();

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final char[] f16093ILLIi = "void".toCharArray();

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final char[] f16098li11 = "<init>".toCharArray();

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final char[] m11021L1l(char[] cArr) throws ClassFormatException {
        if (cArr == null) {
            return null;
        }
        int iM1972iILLl = ILil.m1972iILLl(')', cArr);
        if (iM1972iILLl == -1) {
            throw new ClassFormatException(28);
        }
        int length = cArr.length;
        int i = 0;
        for (int i2 = iM1972iILLl + 1; i2 < length; i2++) {
            char c = cArr[i2];
            if (c == 'F') {
                return i > 0 ? m11030(f16092IIiI, i) : f16092IIiI;
            }
            if (c == 'L') {
                int i3 = i2 + 1;
                int iM1949L111 = ILil.m1949L111(';', cArr, i3);
                if (iM1949L111 != -1) {
                    return i > 0 ? m11030(m11015ILLIi(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, ILil.iI(cArr, i3, iM1949L111)), i) : m11015ILLIi(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, ILil.iI(cArr, i3, iM1949L111));
                }
                throw new ClassFormatException(28);
            }
            if (c == 'S') {
                return i > 0 ? m11030(f16096iI1iI, i) : f16096iI1iI;
            }
            if (c == 'V') {
                return f16093ILLIi;
            }
            if (c == 'I') {
                return i > 0 ? m11030(f16097lliiI1, i) : f16097lliiI1;
            }
            if (c == 'J') {
                return i > 0 ? m11030(f30742LLL, i) : f30742LLL;
            }
            if (c == 'Z') {
                return i > 0 ? m11030(f16091I1L11L, i) : f16091I1L11L;
            }
            if (c != '[') {
                switch (c) {
                    case 'B':
                        return i > 0 ? m11030(f16099, i) : f16099;
                    case 'C':
                        return i > 0 ? m11030(f16094L11, i) : f16094L11;
                    case 'D':
                        return i > 0 ? m11030(f16095LlIl, i) : f16095LlIl;
                    default:
                        throw new ClassFormatException(28);
                }
            }
            i++;
        }
        return null;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final char[][] m11025l1IIi1(char[] cArr, boolean z) throws ClassFormatException {
        int iM1972iILLl;
        int i;
        if (cArr == null || (iM1972iILLl = ILil.m1972iILLl(')', cArr)) == 1) {
            return null;
        }
        if (iM1972iILLl == -1) {
            throw new ClassFormatException(28);
        }
        char[][] cArr2 = new char[3][];
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i2 < iM1972iILLl) {
            if (i3 == cArr2.length) {
                char[][] cArr3 = new char[i3 * 2][];
                System.arraycopy(cArr2, 0, cArr3, 0, i3);
                cArr2 = cArr3;
            }
            char c = cArr[i2];
            if (c != 'F') {
                if (c == 'L') {
                    int i5 = i2 + 1;
                    int iM1949L111 = ILil.m1949L111(';', cArr, i5);
                    if (iM1949L111 == -1) {
                        throw new ClassFormatException(28);
                    }
                    if (z && i3 == 0) {
                        z = false;
                    } else {
                        int i6 = i3 + 1;
                        cArr2[i3] = m11015ILLIi(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, ILil.iI(cArr, i5, iM1949L111));
                        if (i4 > 0) {
                            m11031LLlI1(cArr2, i3, i4);
                        }
                        i3 = i6;
                    }
                    i4 = 0;
                    i2 = iM1949L111;
                } else if (c == 'S') {
                    i = i3 + 1;
                    cArr2[i3] = f16096iI1iI;
                    if (i4 > 0) {
                        m11031LLlI1(cArr2, i3, i4);
                    }
                } else if (c == 'I') {
                    i = i3 + 1;
                    cArr2[i3] = f16097lliiI1;
                    if (i4 > 0) {
                        m11031LLlI1(cArr2, i3, i4);
                    }
                } else if (c == 'J') {
                    i = i3 + 1;
                    cArr2[i3] = f30742LLL;
                    if (i4 > 0) {
                        m11031LLlI1(cArr2, i3, i4);
                    }
                } else if (c == 'Z') {
                    i = i3 + 1;
                    cArr2[i3] = f16091I1L11L;
                    if (i4 > 0) {
                        m11031LLlI1(cArr2, i3, i4);
                    }
                } else if (c != '[') {
                    switch (c) {
                        case 'B':
                            i = i3 + 1;
                            cArr2[i3] = f16099;
                            if (i4 > 0) {
                                m11031LLlI1(cArr2, i3, i4);
                            }
                            break;
                        case 'C':
                            i = i3 + 1;
                            cArr2[i3] = f16094L11;
                            if (i4 > 0) {
                                m11031LLlI1(cArr2, i3, i4);
                            }
                            break;
                        case 'D':
                            i = i3 + 1;
                            cArr2[i3] = f16095LlIl;
                            if (i4 > 0) {
                                m11031LLlI1(cArr2, i3, i4);
                            }
                            break;
                        default:
                            throw new ClassFormatException(28);
                    }
                } else {
                    i4++;
                }
                i2++;
            } else {
                i = i3 + 1;
                cArr2[i3] = f16092IIiI;
                if (i4 > 0) {
                    m11031LLlI1(cArr2, i3, i4);
                }
            }
            i4 = 0;
            i3 = i;
            i2++;
        }
        if (cArr2.length == i3) {
            return cArr2;
        }
        char[][] cArr4 = new char[i3][];
        System.arraycopy(cArr2, 0, cArr4, 0, i3);
        return cArr4;
    }

    public final char[] llI(char[] cArr) throws ClassFormatException {
        if (cArr == null) {
            return null;
        }
        int length = cArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char c = cArr[i2];
            if (c == 'F') {
                return i > 0 ? m11030(f16092IIiI, i) : f16092IIiI;
            }
            if (c == 'L') {
                int i3 = i2 + 1;
                int iM1949L111 = ILil.m1949L111(';', cArr, i3);
                if (iM1949L111 != -1) {
                    return i > 0 ? m11030(m11015ILLIi(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, ILil.iI(cArr, i3, iM1949L111)), i) : m11015ILLIi(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, ILil.iI(cArr, i3, iM1949L111));
                }
                throw new ClassFormatException(28);
            }
            if (c == 'S') {
                return i > 0 ? m11030(f16096iI1iI, i) : f16096iI1iI;
            }
            if (c == 'V') {
                return f16093ILLIi;
            }
            if (c == 'I') {
                return i > 0 ? m11030(f16097lliiI1, i) : f16097lliiI1;
            }
            if (c == 'J') {
                return i > 0 ? m11030(f30742LLL, i) : f30742LLL;
            }
            if (c == 'Z') {
                return i > 0 ? m11030(f16091I1L11L, i) : f16091I1L11L;
            }
            if (c != '[') {
                switch (c) {
                    case 'B':
                        return i > 0 ? m11030(f16099, i) : f16099;
                    case 'C':
                        return i > 0 ? m11030(f16094L11, i) : f16094L11;
                    case 'D':
                        return i > 0 ? m11030(f16095LlIl, i) : f16095LlIl;
                    default:
                        throw new ClassFormatException(28);
                }
            }
            i++;
        }
        return null;
    }

    @Override // p135ii1LI1.IL1Iii
    public void llliI(char[] cArr) {
        int length = cArr.length;
        if (length > 2 && cArr[length - 2] == '$') {
            switch (cArr[length - 1]) {
            }
            return;
        }
        super.llliI(ILil.iIilII1(cArr, Typography.dollar, FilenameUtils.EXTENSION_SEPARATOR));
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final char[] m11030(char[] cArr, int i) {
        int length = cArr.length;
        char[] cArr2 = new char[(i * 2) + length];
        System.arraycopy(cArr, 0, cArr2, 0, length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (i2 * 2) + length;
            cArr2[i3] = AbstractJsonLexerKt.BEGIN_LIST;
            cArr2[i3 + 1] = AbstractJsonLexerKt.END_LIST;
        }
        return cArr2;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final char[] m11013I1L11L(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        if (cArr.length < 3 || cArr[0] != '(' || cArr[1] == ')') {
            return cArr;
        }
        int iM2513l1IIi1 = llI.m2513l1IIi1(cArr, 1) + 1;
        int length = cArr.length - iM2513l1IIi1;
        char[] cArr2 = new char[length + 1];
        cArr2[0] = cArr[0];
        System.arraycopy(cArr, iM2513l1IIi1, cArr2, 1, length);
        return cArr2;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final char[] m11015ILLIi(char c, char c2, char[] cArr) {
        if (cArr == null) {
            return null;
        }
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            if (cArr[i] == c) {
                cArr[i] = c2;
            }
        }
        return cArr;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final char[] m11016IIi(int[] iArr, IiL iiL, int i) {
        int i2 = iArr[iiL.m2601ill(iArr[iiL.m2601ill(iArr[i] + 1)] + 1)];
        return iiL.m2599LlIl(i2 + 3, iiL.m2601ill(i2 + 1));
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final char[] m11017L11(int[] iArr, IiL iiL, int i) {
        int i2 = iArr[iiL.m2601ill(iArr[iiL.m2601ill(iArr[i] + 3)] + 3)];
        return iiL.m2599LlIl(i2 + 3, iiL.m2601ill(i2 + 1));
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m11018L111(Object obj) {
        if (obj instanceof org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1 iilll1 = (org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1) obj;
            llliI(m11015ILLIi(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, ILLIi.m14444ill(iilll1.ILil())));
            m10993lL(iilll1.IL1Iii());
        } else {
            if (obj instanceof lLi1LL) {
                llliI(m11015ILLIi(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, ILLIi.m14444ill(((lLi1LL) obj).IL1Iii())));
                return;
            }
            if (obj instanceof L11I) {
                m110321((L11I) obj);
                return;
            }
            if (obj instanceof Object[]) {
                for (Object obj2 : (Object[]) obj) {
                    m11018L111(obj2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final char[] m11019LIll(int[] iArr, IiL iiL, int i) {
        int i2 = iArr[iiL.m2601ill(iArr[i] + 1)];
        return iiL.m2599LlIl(i2 + 3, iiL.m2601ill(i2 + 1));
    }

    public final void LLL(char[] cArr) {
        if (cArr == null || cArr == ILil.f22451IL1Iii) {
            return;
        }
        llliI(cArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0211  */
    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11020LlIl() {
        /*
            Method dump skipped, instruction units count: 716
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p135ii1LI1.iILLL1.m11020LlIl():void");
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m11022LlLLL(long j) {
        llliI(TypeConstants.f32506LI1[r0.length - 1]);
        if ((j & 52776558133248L) == 52776558133248L) {
            m10988lIiI(TypeConstants.f18455I);
        } else if ((35184372088832L & j) != 0) {
            m10988lIiI(TypeConstants.f18480LlLiLL);
        } else if ((j & 17592186044416L) != 0) {
            m10988lIiI(TypeConstants.f32541iI);
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m11023iI1iI(char[][] cArr) {
        if (cArr == null || cArr == ILil.f22452ILil) {
            return;
        }
        for (char[] cArr2 : cArr) {
            llliI(cArr2);
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final char[] m11024ill(int[] iArr, IiL iiL, int i) {
        int i2 = iArr[iiL.m2601ill(iArr[iiL.m2601ill(iArr[i] + 3)] + 1)];
        return iiL.m2599LlIl(i2 + 3, iiL.m2601ill(i2 + 1));
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m11027lliiI1(l.ILil[] iLilArr) {
        if (iLilArr != null) {
            for (l.ILil iLil : iLilArr) {
                iIlLiL(iLil.name());
                char[][] cArrMo2637IIi = iLil.mo2637IIi();
                if (cArrMo2637IIi != null && cArrMo2637IIi != ILil.f22452ILil) {
                    for (char[] cArr : cArrMo2637IIi) {
                        if (cArr != null && cArr != ILil.f22451IL1Iii) {
                            I11li1(cArr);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final char[][] m11028li11(char c, char c2, char[][] cArr) {
        if (cArr == null) {
            return null;
        }
        for (char[] cArr2 : cArr) {
            m11015ILLIi(c, c2, cArr2);
        }
        return cArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x007b  */
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m11029iILLl(char[] r13, char[] r14) throws org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException {
        /*
            r12 = this;
            r0 = 41
            int r0 = p046LIIi.ILil.m1972iILLl(r0, r13)
            r1 = 0
            r2 = 1
            if (r0 != r2) goto Lb
            return r1
        Lb:
            r3 = -1
            r4 = 28
            if (r0 == r3) goto L7f
            r6 = r1
            r5 = r2
        L12:
            if (r5 < r0) goto L15
            return r6
        L15:
            char r7 = r13[r5]
            r8 = 70
            if (r7 == r8) goto L7b
            r8 = 76
            if (r7 == r8) goto L3c
            r8 = 83
            if (r7 == r8) goto L7b
            r8 = 73
            if (r7 == r8) goto L7b
            r8 = 74
            if (r7 == r8) goto L7b
            r8 = 90
            if (r7 == r8) goto L7b
            r8 = 91
            if (r7 == r8) goto L7d
            switch(r7) {
                case 66: goto L7b;
                case 67: goto L7b;
                case 68: goto L7b;
                default: goto L36;
            }
        L36:
            org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException r13 = new org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException
            r13.<init>(r4)
            throw r13
        L3c:
            int r7 = r5 + 1
            r8 = 59
            int r7 = p046LIIi.ILil.m1949L111(r8, r13, r7)
            if (r7 == r3) goto L75
            if (r14 == 0) goto L71
            if (r6 != 0) goto L71
            char[] r14 = org.greenrobot.eclipse.jdt.core.ILLIi.LlLI1(r14, r2)
            int r8 = r7 - r5
            int r9 = r14.length
            int r8 = r8 + 2
            if (r9 <= r8) goto L67
            r8 = r1
        L56:
            if (r5 < r7) goto L59
            goto L6f
        L59:
            char r9 = r13[r5]
            char r10 = r14[r8]
            if (r9 == r10) goto L6a
            r11 = 47
            if (r9 != r11) goto L67
            r9 = 46
            if (r10 == r9) goto L6a
        L67:
            int r6 = r6 + 1
            goto L6f
        L6a:
            int r5 = r5 + 1
            int r8 = r8 + 1
            goto L56
        L6f:
            r14 = 0
            goto L73
        L71:
            int r6 = r6 + 1
        L73:
            r5 = r7
            goto L7d
        L75:
            org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException r13 = new org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException
            r13.<init>(r4)
            throw r13
        L7b:
            int r6 = r6 + 1
        L7d:
            int r5 = r5 + r2
            goto L12
        L7f:
            org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException r13 = new org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException
            r13.<init>(r4)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p135ii1LI1.iILLL1.m11029iILLl(char[], char[]):int");
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m11031LLlI1(char[][] cArr, int i, int i2) {
        char[] cArr2 = cArr[i];
        int length = cArr2.length;
        char[] cArr3 = new char[(i2 * 2) + length];
        System.arraycopy(cArr2, 0, cArr3, 0, length);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = (i3 * 2) + length;
            cArr3[i4] = AbstractJsonLexerKt.BEGIN_LIST;
            cArr3[i4 + 1] = AbstractJsonLexerKt.END_LIST;
        }
        cArr[i] = cArr3;
    }

    public iILLL1(I1I i1i) {
        super(i1i);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m11014IIiI(l lVar) {
        iIi1(lVar.name());
        l.IL1Iii[] iL1IiiArrLlliI = lVar.llliI();
        if (iL1IiiArrLlliI != null) {
            for (l.IL1Iii iL1Iii : iL1IiiArrLlliI) {
                I11li1(iL1Iii.name());
            }
        }
        m11027lliiI1(lVar.mo2631L11I());
        m11027lliiI1(lVar.IL1Iii());
        char[][] cArrMo2632iI1iI = lVar.mo2632iI1iI();
        if (cArrMo2632iI1iI != null) {
            for (char[] cArr : cArrMo2632iI1iI) {
                LLL(cArr);
            }
        }
        l.I1I[] i1iArrI11L = lVar.I11L();
        if (i1iArrI11L != null) {
            for (l.I1I i1i : i1iArrI11L) {
                LLL(i1i.name());
                m11023iI1iI(i1i.with());
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m110321(L11I l11i) {
        m10991lLi1LL(m11015ILLIi(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, ILLIi.m14444ill(l11i.getTypeName())));
        InterfaceC3739il[] interfaceC3739ilArrMo2555IiL = l11i.mo2555IiL();
        if (interfaceC3739ilArrMo2555IiL != null) {
            for (InterfaceC3739il interfaceC3739il : interfaceC3739ilArrMo2555IiL) {
                m10989lIlii(interfaceC3739il.getName(), 0);
                m11018L111(interfaceC3739il.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m11033(byte[] bArr, IiL iiL) {
        int[] iArrIIilII1 = iiL.iIilII1();
        int length = iArrIIilII1.length;
        for (int i = 1; i < length; i++) {
            int i2 = 0;
            switch (iiL.m2598LIll(iArrIIilII1[i])) {
                case 7:
                    char[] cArrM11019LIll = m11019LIll(iArrIIilII1, iiL, i);
                    if (cArrM11019LIll.length <= 0 || cArrM11019LIll[0] != '[') {
                        char[] cArrM11015ILLIi = m11015ILLIi(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR, cArrM11019LIll);
                        llliI(cArrM11015ILLIi);
                        char[][] cArrM1962ili11 = ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, cArrM11015ILLIi);
                        int length2 = cArrM1962ili11.length;
                        while (i2 < length2) {
                            m10993lL(cArrM1962ili11[i2]);
                            i2++;
                        }
                    }
                    break;
                case 9:
                    m10988lIiI(m11024ill(iArrIIilII1, iiL, i));
                    break;
                case 10:
                case 11:
                    char[] cArrM11024ill = m11024ill(iArrIIilII1, iiL, i);
                    char[] cArrM11017L11 = m11017L11(iArrIIilII1, iiL, i);
                    char[] cArr = null;
                    if (ILil.I11li1(f16098li11, cArrM11024ill)) {
                        char[] cArrM11016IIi = m11016IIi(iArrIIilII1, iiL, i);
                        if (cArrM11016IIi != null) {
                            int length3 = cArrM11016IIi.length;
                            int i3 = 0;
                            while (i2 < length3) {
                                char c = cArrM11016IIi[i2];
                                if (c != '$') {
                                    if (c == '/') {
                                        cArrM11016IIi[i2] = FilenameUtils.EXTENSION_SEPARATOR;
                                    }
                                } else {
                                    i3 = 1;
                                }
                                i2++;
                            }
                            i2 = i3;
                        }
                        if (i2 != 0) {
                            cArr = cArrM11016IIi;
                        }
                        m10986L11I(cArrM11016IIi, m11029iILLl(cArrM11017L11, cArr));
                    } else {
                        m10989lIlii(cArrM11024ill, m11029iILLl(cArrM11017L11, null));
                    }
                    break;
            }
        }
    }

    public final void LL1IL(long j) {
        char[][] cArr;
        if ((4398046511104L & j) != 0) {
            cArr = TypeConstants.f18462IiILI;
            llliI(cArr[cArr.length - 1]);
            m10988lIiI(TypeConstants.f32555ill1LI1l);
        } else {
            cArr = null;
        }
        if ((FileUtils.ONE_TB & j) != 0) {
            if (cArr == null) {
                cArr = TypeConstants.f18462IiILI;
                llliI(cArr[cArr.length - 1]);
            }
            m10988lIiI(TypeConstants.f32560l1Lll);
        }
        if ((137438953472L & j) != 0) {
            if (cArr == null) {
                cArr = TypeConstants.f18462IiILI;
                llliI(cArr[cArr.length - 1]);
            }
            m10988lIiI(TypeConstants.f18550i11i);
        }
        if ((2199023255552L & j) != 0) {
            if (cArr == null) {
                cArr = TypeConstants.f18462IiILI;
                llliI(cArr[cArr.length - 1]);
            }
            m10988lIiI(TypeConstants.f32476I1IILIIL);
        }
        if ((274877906944L & j) != 0) {
            if (cArr == null) {
                cArr = TypeConstants.f18462IiILI;
                llliI(cArr[cArr.length - 1]);
            }
            m10988lIiI(TypeConstants.f32503L1iI1);
        }
        if ((8796093022208L & j) != 0) {
            if (cArr == null) {
                cArr = TypeConstants.f18462IiILI;
                llliI(cArr[cArr.length - 1]);
            }
            m10988lIiI(TypeConstants.f18519lIIiIlL);
        }
        if ((549755813888L & j) != 0) {
            if (cArr == null) {
                cArr = TypeConstants.f18462IiILI;
                llliI(cArr[cArr.length - 1]);
            }
            m10988lIiI(TypeConstants.f32567lL);
        }
        if ((68719476736L & j) != 0) {
            if (cArr == null) {
                cArr = TypeConstants.f18462IiILI;
                llliI(cArr[cArr.length - 1]);
            }
            m10988lIiI(TypeConstants.f32471I1);
        }
        if ((j & LockFreeTaskQueueCore.CLOSED_MASK) != 0) {
            if (cArr == null) {
                llliI(TypeConstants.f18462IiILI[r7.length - 1]);
            }
            m10988lIiI(TypeConstants.f32525LiL1);
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m11026lIII(long j) {
        if ((8646911250191613952L & j) != 0) {
            if ((2332882164804222976L & j) != 0) {
                m10991lLi1LL(TypeConstants.f18489iIL[r0.length - 1]);
                LL1IL(j);
            }
            if ((52776558133248L & j) != 0) {
                m10991lLi1LL(TypeConstants.f32556illl[r0.length - 1]);
                m11022LlLLL(j);
            }
            if ((70368744177664L & j) != 0) {
                m10991lLi1LL(TypeConstants.f18552iIli1[r0.length - 1]);
            }
            if ((140737488355328L & j) != 0) {
                m10991lLi1LL(TypeConstants.f32496IlILI[r0.length - 1]);
            }
            if ((281474976710656L & j) != 0) {
                m10991lLi1LL(TypeConstants.f32540i1iL1[r0.length - 1]);
            }
            if ((562949953421312L & j) != 0) {
                m10991lLi1LL(TypeConstants.f32559l1L[r0.length - 1]);
            }
            if ((FileUtils.ONE_PB & j) != 0) {
                m10991lLi1LL(TypeConstants.f32480I1i1LL1[r0.length - 1]);
            }
            if ((2251799813685248L & j) != 0) {
                m10991lLi1LL(TypeConstants.f32569lLi[r0.length - 1]);
            }
            if ((j & 4503599627370496L) != 0) {
                m10991lLi1LL(TypeConstants.f32517LLIIllII[r5.length - 1]);
            }
        }
    }
}
