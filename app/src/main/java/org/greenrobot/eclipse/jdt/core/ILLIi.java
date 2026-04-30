package org.greenrobot.eclipse.jdt.core;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.safedk.android.analytics.brandsafety.m;
import java.util.ArrayList;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import p259llii.AbstractC3814LLlI1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.core.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class ILLIi {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f32192IL1Iii = TypedValues.Custom.S_BOOLEAN.toCharArray();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final char[] f32194ILil = "byte".toCharArray();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final char[] f32191I1I = "capture-of".toCharArray();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final char[] f18133IL = "char".toCharArray();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final char[] f32195Ilil = "double".toCharArray();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final char[] f18138lLi1LL = "extends".toCharArray();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final char[] f18137iILLL1 = TypedValues.Custom.S_FLOAT.toCharArray();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final char[] f18134IiL = m.w.toCharArray();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final char[] f18136L11I = "long".toCharArray();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final char[] f18139il = "short".toCharArray();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final char[] f32193ILL = "super".toCharArray();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final char[] f18135Ll1 = "void".toCharArray();

    public static int I1I(char[] cArr, int i, boolean z, StringBuffer stringBuffer, boolean z2) {
        int length = cArr.length - 1;
        if (i >= length) {
            throw m14437LIll(cArr, i);
        }
        if (cArr[i] != '[') {
            throw m14437LIll(cArr, i);
        }
        int i2 = i + 1;
        char c = cArr[i2];
        while (c == '[') {
            if (i2 >= length) {
                throw m14437LIll(cArr, i);
            }
            i2++;
            c = cArr[i2];
        }
        int iM14452il = m14452il(cArr, i2, z, stringBuffer);
        int i3 = i2 - i;
        for (int i4 = 1; i4 < i3; i4++) {
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        if (!z2) {
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
            return iM14452il;
        }
        stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
        stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
        stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
        return iM14452il;
    }

    public static int ILL(char[] cArr, int i, boolean z, StringBuffer stringBuffer, boolean z2) {
        if (i >= cArr.length) {
            throw m14437LIll(cArr, i);
        }
        char c = cArr[i];
        if (z2) {
            if (c == '[') {
                return I1I(cArr, i, z, stringBuffer, true);
            }
            throw m14437LIll(cArr, i);
        }
        if (c == '!') {
            return m14433IL(cArr, i, z, stringBuffer);
        }
        if (c != '-') {
            if (c == 'F') {
                stringBuffer.append(f18137iILLL1);
                return i;
            }
            if (c == 'L' || c == 'Q') {
                return Ilil(cArr, i, z, stringBuffer);
            }
            if (c == 'V') {
                stringBuffer.append(f18135Ll1);
                return i;
            }
            if (c == '|') {
                return m14450lLi1LL(cArr, i, z, stringBuffer);
            }
            if (c != '*' && c != '+') {
                if (c == 'I') {
                    stringBuffer.append(f18134IiL);
                    return i;
                }
                if (c == 'J') {
                    stringBuffer.append(f18136L11I);
                    return i;
                }
                if (c == 'S') {
                    stringBuffer.append(f18139il);
                    return i;
                }
                if (c == 'T') {
                    int iM2509L1l = LlIII.llI.m2509L1l(cArr, i);
                    stringBuffer.append(cArr, i + 1, (iM2509L1l - i) - 1);
                    return iM2509L1l;
                }
                if (c == 'Z') {
                    stringBuffer.append(f32192IL1Iii);
                    return i;
                }
                if (c == '[') {
                    return ILil(cArr, i, z, stringBuffer);
                }
                switch (c) {
                    case 'B':
                        stringBuffer.append(f32194ILil);
                        return i;
                    case 'C':
                        stringBuffer.append(f18133IL);
                        return i;
                    case 'D':
                        stringBuffer.append(f32195Ilil);
                        return i;
                    default:
                        throw m14437LIll(cArr, i);
                }
            }
        }
        return m14434IiL(cArr, i, z, stringBuffer);
    }

    public static int ILil(char[] cArr, int i, boolean z, StringBuffer stringBuffer) {
        return I1I(cArr, i, z, stringBuffer, false);
    }

    public static int Ilil(char[] cArr, int i, boolean z, StringBuffer stringBuffer) {
        if (i >= cArr.length - 2) {
            throw m14437LIll(cArr, i);
        }
        char c = cArr[i];
        if (c != 'L' && c != 'Q') {
            throw m14437LIll(cArr, i);
        }
        boolean z2 = c == 'L';
        boolean z3 = !z;
        if (!z2) {
            z3 = false;
        }
        int iM14441L11I = i + 1;
        int length = stringBuffer.length();
        boolean z4 = false;
        int length2 = -1;
        while (iM14441L11I < cArr.length) {
            char c2 = cArr[iM14441L11I];
            if (c2 == '$') {
                length2 = stringBuffer.length();
                if (z2) {
                    stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    z3 = false;
                    z4 = false;
                } else {
                    z4 = false;
                }
            } else if (c2 != '.') {
                if (c2 != '/') {
                    if (c2 == ';') {
                        return iM14441L11I;
                    }
                    if (c2 != '<') {
                        if (length2 != -1 && !z4 && Character.isDigit(c2)) {
                            stringBuffer.setLength(length2);
                            stringBuffer.insert(length, "new ");
                            stringBuffer.append("(){}");
                            z4 = true;
                        }
                        if (!z4) {
                            stringBuffer.append(c2);
                        }
                        length2 = -1;
                    } else {
                        iM14441L11I = m14441L11I(cArr, iM14441L11I, z, stringBuffer);
                        z3 = false;
                    }
                } else if (z3) {
                    stringBuffer.setLength(length);
                } else {
                    stringBuffer.append(IOUtils.DIR_SEPARATOR_UNIX);
                }
            } else if (z3) {
                stringBuffer.setLength(length);
            } else {
                stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            iM14441L11I++;
        }
        throw m14437LIll(cArr, i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m14433IL(char[] cArr, int i, boolean z, StringBuffer stringBuffer) {
        if (i >= cArr.length - 1) {
            throw m14437LIll(cArr, i);
        }
        if (cArr[i] != '!') {
            throw m14437LIll(cArr, i);
        }
        stringBuffer.append(f32191I1I);
        stringBuffer.append(' ');
        return m14434IiL(cArr, i + 1, z, stringBuffer);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m14434IiL(char[] cArr, int i, boolean z, StringBuffer stringBuffer) {
        if (i >= cArr.length) {
            throw m14437LIll(cArr, i);
        }
        char c = cArr[i];
        if (c == '*') {
            stringBuffer.append('?');
            return i;
        }
        if (c == '+') {
            stringBuffer.append("? extends ");
            return m14452il(cArr, i + 1, z, stringBuffer);
        }
        if (c != '-') {
            return m14452il(cArr, i, z, stringBuffer);
        }
        stringBuffer.append("? super ");
        return m14452il(cArr, i + 1, z, stringBuffer);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m14439Ll1(char[] cArr, int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            char c = cArr[i];
            if (c != ',') {
                if (c == '<') {
                    i3++;
                } else if (c != '>') {
                    if (c == '[' && i3 == 0) {
                        return i;
                    }
                } else {
                    if (i3 == 0) {
                        return -1;
                    }
                    i3--;
                }
            } else if (i3 == 0) {
                return -1;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static char[][] m14440L1l(char[] cArr) {
        int iM2515lIII;
        try {
            int length = cArr.length;
            if (length == 0) {
                return p046LIIi.ILil.f22452ILil;
            }
            if (cArr[0] != '<') {
                return p046LIIi.ILil.f22452ILil;
            }
            ArrayList arrayList = new ArrayList(1);
            int iM1949L111 = 1;
            while (true) {
                int i = iM1949L111;
                if (iM1949L111 >= length) {
                    break;
                }
                if (cArr[iM1949L111] == '>') {
                    int size = arrayList.size();
                    if (size == 0) {
                        throw new IllegalArgumentException(String.valueOf(cArr));
                    }
                    char[][] cArr2 = new char[size][];
                    arrayList.toArray(cArr2);
                    return cArr2;
                }
                iM1949L111 = p046LIIi.ILil.m1949L111(AbstractJsonLexerKt.COLON, cArr, iM1949L111);
                if (iM1949L111 < 0 || iM1949L111 >= length) {
                    break;
                }
                while (cArr[iM1949L111] == ':') {
                    iM1949L111++;
                    char c = cArr[iM1949L111];
                    if (c == '!') {
                        iM2515lIII = LlIII.llI.m2515lIII(cArr, iM1949L111);
                    } else if (c == 'L') {
                        iM2515lIII = LlIII.llI.LL1IL(cArr, iM1949L111);
                    } else if (c == 'T') {
                        iM2515lIII = LlIII.llI.m2509L1l(cArr, iM1949L111);
                    } else if (c == '[') {
                        try {
                            iM2515lIII = LlIII.llI.m25251(cArr, iM1949L111);
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    iM1949L111 = iM2515lIII + 1;
                }
                arrayList.add(p046LIIi.ILil.iI(cArr, i, iM1949L111));
            }
            throw new IllegalArgumentException(String.valueOf(cArr));
        } catch (ArrayIndexOutOfBoundsException unused2) {
        }
        throw new IllegalArgumentException(String.valueOf(cArr));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m14441L11I(char[] cArr, int i, boolean z, StringBuffer stringBuffer) {
        if (i >= cArr.length - 1) {
            throw m14437LIll(cArr, i);
        }
        if (cArr[i] != '<') {
            throw m14437LIll(cArr, i);
        }
        stringBuffer.append(Typography.less);
        int iM14434IiL = i + 1;
        int i2 = 0;
        while (iM14434IiL < cArr.length) {
            if (cArr[iM14434IiL] == '>') {
                stringBuffer.append(Typography.greater);
                return iM14434IiL;
            }
            if (i2 != 0) {
                stringBuffer.append(AbstractJsonLexerKt.COMMA);
            }
            i2++;
            iM14434IiL = m14434IiL(cArr, iM14434IiL, z, stringBuffer) + 1;
        }
        throw m14437LIll(cArr, i);
    }

    public static int iIlLiL(char[] cArr, int i, int i2, StringBuffer stringBuffer) {
        int i3 = 0;
        char c = 0;
        while (i < i2) {
            char c2 = cArr[i];
            if (c2 == '&' || c2 == ',') {
                break;
            }
            if (c2 == '.') {
                stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                i3++;
            } else {
                if (c2 == '<' || c2 == '>' || c2 == '[') {
                    break;
                }
                if (c2 != ' ' && !AbstractC3814LLlI1.m169431(c2)) {
                    stringBuffer.append(c2);
                    i3++;
                    c = c2;
                } else if (c != '.') {
                    int iM14431ILl = m14431ILl(cArr, FilenameUtils.EXTENSION_SEPARATOR, i, i2, true);
                    if (iM14431ILl <= 0) {
                        break;
                    }
                    stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    i3++;
                    i = iM14431ILl;
                } else {
                    i = Lil(cArr, i, i2) - 1;
                }
                i++;
            }
            c = '.';
            i++;
        }
        if (i3 != 0) {
            return i;
        }
        throw new IllegalArgumentException(String.valueOf(cArr));
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static char[] m14444ill(char[] cArr) {
        if (cArr.length == 0) {
            throw new IllegalArgumentException();
        }
        char c = cArr[0];
        if (c == '(' || c == '<') {
            return m14458(cArr, p046LIIi.ILil.f22451IL1Iii, null, true, true);
        }
        StringBuffer stringBuffer = new StringBuffer(cArr.length + 10);
        m14452il(cArr, 0, true, stringBuffer);
        char[] cArr2 = new char[stringBuffer.length()];
        stringBuffer.getChars(0, stringBuffer.length(), cArr2, 0);
        return cArr2;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static char[][] m14445l1IIi1(char[] cArr) {
        int iLL1IL = p046LIIi.ILil.LL1IL(AbstractJsonLexerKt.COLON, cArr);
        if (iLL1IL < 0) {
            throw new IllegalArgumentException(String.valueOf(cArr));
        }
        if (iLL1IL == cArr.length - 1) {
            return p046LIIi.ILil.f22452ILil;
        }
        int i = iLL1IL + 1;
        int iM1949L111 = p046LIIi.ILil.m1949L111(AbstractJsonLexerKt.COLON, cArr, i);
        if (iM1949L111 < 0) {
            return new char[][]{p046LIIi.ILil.iI(cArr, i, cArr.length)};
        }
        char[] cArrII = iM1949L111 == i ? null : p046LIIi.ILil.iI(cArr, i, iM1949L111);
        char[][] cArrM1950LIl = p046LIIi.ILil.m1950LIl(AbstractJsonLexerKt.COLON, cArr, iM1949L111 + 1, cArr.length);
        if (cArrII == null) {
            return cArrM1950LIl;
        }
        char[][] cArr2 = new char[cArrM1950LIl.length + 1][];
        cArr2[0] = cArrII;
        System.arraycopy(cArrM1950LIl, 0, cArr2, 1, cArrM1950LIl.length);
        return cArr2;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int m14446lIiI(char[] cArr, char[] cArr2, int i, int i2) {
        char c;
        if (!p046LIIi.ILil.m1957LlLLL(cArr, cArr2, i, true)) {
            return -1;
        }
        int length = i + cArr.length;
        if (length == i2 || (c = cArr2[length]) == ' ' || c == ',' || c == '.' || c == '<' || c == '>' || c == '[' || AbstractC3814LLlI1.m169431(c)) {
            return length;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static char[] m14449llL1ii(char[] cArr, char[][] cArr2) {
        if (cArr2.length == 0) {
            return p046LIIi.ILil.IL1Iii(cArr, AbstractJsonLexerKt.COLON);
        }
        int length = 0;
        for (char[] cArr3 : cArr2) {
            length += cArr3.length + 1;
        }
        int length2 = cArr.length;
        char[] cArr4 = new char[length + length2];
        System.arraycopy(cArr, 0, cArr4, 0, length2);
        for (char[] cArr5 : cArr2) {
            int i = length2 + 1;
            cArr4[length2] = AbstractJsonLexerKt.COLON;
            int length3 = cArr5.length;
            System.arraycopy(cArr5, 0, cArr4, i, length3);
            length2 = i + length3;
        }
        return cArr4;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m14450lLi1LL(char[] cArr, int i, boolean z, StringBuffer stringBuffer) {
        if (i >= cArr.length - 1) {
            throw m14437LIll(cArr, i);
        }
        if (cArr[i] != '|') {
            throw m14437LIll(cArr, i);
        }
        int iIlil = Ilil(cArr, i + 1, z, stringBuffer);
        if (iIlil >= cArr.length - 1) {
            return iIlil;
        }
        int i2 = iIlil + 1;
        if (cArr[i2] != ':') {
            throw new IllegalArgumentException("should be a colon at this location");
        }
        while (cArr[i2] == ':') {
            stringBuffer.append(" | ");
            int iIlil2 = Ilil(cArr, i2 + 1, z, stringBuffer);
            if (iIlil2 == cArr.length - 1) {
                return iIlil2;
            }
            if (iIlil2 > cArr.length - 1) {
                throw new IllegalArgumentException("Should be at the end");
            }
            i2 = iIlil2 + 1;
        }
        return i2;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m14452il(char[] cArr, int i, boolean z, StringBuffer stringBuffer) {
        return ILL(cArr, i, z, stringBuffer, false);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static char[][] m14456LLlI1(char[] cArr) {
        int length = cArr == null ? 0 : cArr.length;
        if (length == 0) {
            return p046LIIi.ILil.f22452ILil;
        }
        int i = 1;
        for (int i2 = 0; i2 < length; i2++) {
            char c = cArr[i2];
            if (c != '.') {
                if (c == '<') {
                    break;
                }
            } else {
                i++;
            }
        }
        char[][] cArr2 = new char[i][];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            char c2 = cArr[i5];
            if (c2 == '<') {
                break;
            }
            if (c2 == '.') {
                int i6 = i5 - i3;
                char[] cArr3 = new char[i6];
                cArr2[i4] = cArr3;
                i4++;
                System.arraycopy(cArr, i3, cArr3, 0, i6);
                i3 = i5 + 1;
            }
        }
        int i7 = length - i3;
        char[] cArr4 = new char[i7];
        cArr2[i4] = cArr4;
        System.arraycopy(cArr, i3, cArr4, 0, i7);
        return cArr2;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static char[] m14458(char[] cArr, char[] cArr2, char[][] cArr3, boolean z, boolean z2) {
        return m14435L11(cArr, cArr2, cArr3, z, z2, false);
    }

    public static void IL1Iii(char[] cArr, int i, int i2, StringBuffer stringBuffer) {
        stringBuffer.append(Typography.less);
        int i3 = 0;
        int i4 = -1;
        int i5 = 0;
        while (i <= i2) {
            char c = cArr[i];
            if (c != ',') {
                if (c == '<') {
                    i3++;
                    if (i3 == 1) {
                        i4 = i + 1;
                    }
                } else if (c == '>') {
                    if (i3 == 1) {
                        if (i5 > 0) {
                            stringBuffer.append(AbstractJsonLexerKt.COMMA);
                        }
                        m14443iILLL1(cArr, i4, i - 1, stringBuffer);
                        i5++;
                    }
                    i3--;
                }
            } else if (i3 == 1) {
                if (i5 > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                m14443iILLL1(cArr, i4, i - 1, stringBuffer);
                i5++;
                i4 = i + 1;
            }
            i++;
        }
        stringBuffer.append(Typography.greater);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static char[] m14432IIi(char[] cArr) {
        int iLL1IL = p046LIIi.ILil.LL1IL(AbstractJsonLexerKt.COLON, cArr);
        if (iLL1IL >= 0) {
            return p046LIIi.ILil.iI(cArr, 0, iLL1IL);
        }
        throw new IllegalArgumentException(String.valueOf(cArr));
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static char[] m14435L11(char[] cArr, char[] cArr2, char[][] cArr3, boolean z, boolean z2, boolean z3) {
        if (p046LIIi.ILil.LL1IL('(', cArr) == -1) {
            throw new IllegalArgumentException(String.valueOf(cArr));
        }
        StringBuffer stringBuffer = new StringBuffer(cArr.length + 10);
        if (z2) {
            m14452il(m144571(cArr), 0, z, stringBuffer);
            stringBuffer.append(' ');
        }
        if (cArr2 != null) {
            stringBuffer.append(cArr2);
        }
        stringBuffer.append('(');
        char[][] cArrLlliI = llliI(cArr);
        int length = cArrLlliI.length;
        int i = length - 1;
        int i2 = i;
        while (i >= 0 && cArrLlliI[i][0] != '[') {
            i2--;
            i--;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (i3 == i2) {
                ILL(cArrLlliI[i3], 0, z, stringBuffer, z3);
            } else {
                m14452il(cArrLlliI[i3], 0, z, stringBuffer);
            }
            if (cArr3 != null) {
                stringBuffer.append(' ');
                stringBuffer.append(cArr3[i3]);
            }
            if (i3 != cArrLlliI.length - 1) {
                stringBuffer.append(AbstractJsonLexerKt.COMMA);
                stringBuffer.append(' ');
            }
        }
        stringBuffer.append(')');
        char[] cArr4 = new char[stringBuffer.length()];
        stringBuffer.getChars(0, stringBuffer.length(), cArr4, 0);
        return cArr4;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static IllegalArgumentException m14437LIll(char[] cArr, int i) {
        return new IllegalArgumentException("\"" + String.valueOf(cArr) + "\" at " + i);
    }

    public static int Lil(char[] cArr, int i, int i2) {
        while (i < i2) {
            char c = cArr[i];
            if (c != ' ' && !AbstractC3814LLlI1.m169431(c)) {
                break;
            }
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static String m14438LlIl(String str) {
        return new String(m14444ill(str.toCharArray()));
    }

    public static char[] LlLI1(char[] cArr, boolean z) {
        if (cArr == null) {
            throw new IllegalArgumentException(AbstractJsonLexerKt.NULL);
        }
        int length = cArr.length;
        if (length == 0) {
            throw new IllegalArgumentException(String.valueOf(cArr));
        }
        StringBuffer stringBuffer = new StringBuffer(5);
        if (Lil(cArr, I11li1(cArr, 0, z, length, stringBuffer), length) < length) {
            throw new IllegalArgumentException(String.valueOf(cArr));
        }
        int length2 = stringBuffer.length();
        char[] cArr2 = new char[length2];
        stringBuffer.getChars(0, length2, cArr2, 0);
        return cArr2;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static String m14442LlLLL(String str) {
        return new String(m14447lIII(str == null ? null : str.toCharArray()));
    }

    public static int iIi1(char[] cArr, int i, int i2, StringBuffer stringBuffer) {
        while (i < i2) {
            int iM14431ILl = m14431ILl(cArr, AbstractJsonLexerKt.BEGIN_LIST, i, i2, true);
            if (iM14431ILl <= 0) {
                break;
            }
            i = m14431ILl(cArr, AbstractJsonLexerKt.END_LIST, iM14431ILl, i2, false);
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
        }
        return i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m14443iILLL1(char[] cArr, int i, int i2, StringBuffer stringBuffer) {
        char[] cArr2;
        int iM14446lIiI;
        if (cArr[i] == '?') {
            stringBuffer.append("?");
            int i3 = i2 + 1;
            i = Lil(cArr, i + 1, i3);
            char c = cArr[i];
            if (c == 'e') {
                char[] cArr3 = f18138lLi1LL;
                int iM14446lIiI2 = m14446lIiI(cArr3, cArr, i, i2);
                if (iM14446lIiI2 > 0) {
                    stringBuffer.append(' ');
                    stringBuffer.append(cArr3);
                    stringBuffer.append(' ');
                    i = Lil(cArr, iM14446lIiI2, i3);
                }
            } else if (c == 's' && (iM14446lIiI = m14446lIiI((cArr2 = f32193ILL), cArr, i, i3)) > 0) {
                stringBuffer.append(' ');
                stringBuffer.append(cArr2);
                stringBuffer.append(' ');
                i = Lil(cArr, iM14446lIiI, i3);
            }
        }
        int i4 = -1;
        int i5 = 0;
        int i6 = i2;
        int i7 = -1;
        int i8 = -1;
        while (true) {
            if (i6 < i) {
                break;
            }
            char c2 = cArr[i6];
            if (c2 != '.') {
                if (c2 == '<') {
                    i5--;
                    if (i5 == 0) {
                        i7 = i6;
                    }
                } else if (c2 == '>') {
                    if (i5 == 0) {
                        i8 = i6;
                    }
                    i5++;
                }
            } else if (i5 == 0) {
                char c3 = cArr[i];
                if (c3 == '+' || c3 == '-') {
                    stringBuffer.append(c3);
                }
                i4 = i6;
            }
            i6--;
        }
        if (i4 >= 0) {
            i = i4 + 1;
        }
        stringBuffer.append(cArr, i, (i7 < 0 ? i2 + 1 : i7) - i);
        if (i7 >= 0) {
            IL1Iii(cArr, i7, i8, stringBuffer);
            stringBuffer.append(cArr, i8 + 1, i2 - i8);
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static char[] m14447lIII(char[] cArr) {
        char c;
        if (cArr == null) {
            return p046LIIi.ILil.f22451IL1Iii;
        }
        char[] cArrM14444ill = m14444ill(cArr);
        int i = 0;
        for (int i2 = 0; i2 < cArr.length && (c = cArr[i2]) != '$'; i2++) {
            if (c != '.') {
                if (c == '<') {
                    break;
                }
            } else {
                i++;
            }
        }
        if (i > 0) {
            int i3 = 0;
            for (int i4 = 0; i4 < cArrM14444ill.length; i4++) {
                char c2 = cArrM14444ill[i4];
                if (c2 == ' ') {
                    i3 = i4 + 1;
                } else if (c2 == '.') {
                    i--;
                }
                if (i <= 0) {
                    char[] cArrII = p046LIIi.ILil.iI(cArrM14444ill, i4 + 1, cArrM14444ill.length);
                    return (i3 <= 0 || i3 >= cArrM14444ill.length) ? cArrII : p046LIIi.ILil.m1954Ll1(p046LIIi.ILil.iI(cArrM14444ill, 0, i3), cArrII);
                }
            }
        }
        return cArrM14444ill;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static String m14448lIlii(char[] cArr, boolean z) {
        return new String(LlLI1(cArr, z));
    }

    public static char[] llI(char[] cArr) {
        int iLL1IL = p046LIIi.ILil.LL1IL(Typography.less, cArr);
        if (iLL1IL == -1) {
            return cArr;
        }
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (iLL1IL < length) {
            char c = cArr[iLL1IL];
            if (c == '<') {
                if (i == 0) {
                    int i4 = iLL1IL - i3;
                    System.arraycopy(cArr, i3, cArr2, i2, i4);
                    i2 += i4;
                }
                i++;
            } else if (c == '>') {
                i--;
                if (i < 0) {
                    throw new IllegalArgumentException(String.valueOf(cArr));
                }
                if (i == 0) {
                    i3 = iLL1IL + 1;
                }
            } else {
                continue;
            }
            iLL1IL++;
        }
        if (i > 0) {
            throw new IllegalArgumentException(String.valueOf(cArr));
        }
        char[] cArr3 = new char[(i2 + length) - i3];
        System.arraycopy(cArr2, 0, cArr3, 0, i2);
        System.arraycopy(cArr, i3, cArr3, i2, length - i3);
        return cArr3;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static String m14451iILLl(String str) {
        return new String(m14432IIi(str.toCharArray()));
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static int m14453lL(char[] cArr) {
        try {
            int iLL1IL = p046LIIi.ILil.LL1IL('(', cArr);
            if (iLL1IL < 0) {
                throw new IllegalArgumentException(String.valueOf(cArr));
            }
            int i = iLL1IL + 1;
            int i2 = 0;
            while (cArr[i] != ')') {
                int iM2513l1IIi1 = LlIII.llI.m2513l1IIi1(cArr, i);
                if (iM2513l1IIi1 < 0) {
                    throw new IllegalArgumentException(String.valueOf(cArr));
                }
                i = iM2513l1IIi1 + 1;
                i2++;
            }
            return i2;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new IllegalArgumentException(String.valueOf(cArr), e);
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static String m14454l(String str) {
        return new String(m144571(str.toCharArray()));
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static char[] m144571(char[] cArr) {
        int iM1972iILLl = p046LIIi.ILil.m1972iILLl(')', cArr);
        if (iM1972iILLl == -1) {
            throw new IllegalArgumentException(String.valueOf(cArr));
        }
        int i = iM1972iILLl + 1;
        return p046LIIi.ILil.iI(cArr, i, LlIII.llI.m2513l1IIi1(cArr, i) + 1);
    }

    public static String[] I11L(String str) {
        return p046LIIi.ILil.I1(llliI(str.toCharArray()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int I11li1(char[] cArr, int i, boolean z, int i2, StringBuffer stringBuffer) {
        int iIIi1;
        char c;
        int iLil = Lil(cArr, i, i2);
        if (iLil < i2) {
            char c2 = cArr[iLil];
            if (c2 != '?') {
                if (c2 != 'f') {
                    if (c2 != 'i') {
                        if (c2 != 'l') {
                            if (c2 != 's') {
                                if (c2 != 'v') {
                                    switch (c2) {
                                        case 'b':
                                            int iM14446lIiI = m14446lIiI(f32192IL1Iii, cArr, iLil, i2);
                                            if (iM14446lIiI > 0) {
                                                int iIIi12 = iIi1(cArr, iM14446lIiI, i2, stringBuffer);
                                                stringBuffer.append('Z');
                                                return iIIi12;
                                            }
                                            int iM14446lIiI2 = m14446lIiI(f32194ILil, cArr, iLil, i2);
                                            if (iM14446lIiI2 > 0) {
                                                int iIIi13 = iIi1(cArr, iM14446lIiI2, i2, stringBuffer);
                                                stringBuffer.append('B');
                                                return iIIi13;
                                            }
                                            break;
                                        case 'c':
                                            int iM14446lIiI3 = m14446lIiI(f18133IL, cArr, iLil, i2);
                                            if (iM14446lIiI3 > 0) {
                                                int iIIi14 = iIi1(cArr, iM14446lIiI3, i2, stringBuffer);
                                                stringBuffer.append('C');
                                                return iIIi14;
                                            }
                                            int iM14446lIiI4 = m14446lIiI(f32191I1I, cArr, iLil, i2);
                                            if (iM14446lIiI4 > 0) {
                                                iLil = Lil(cArr, iM14446lIiI4, i2);
                                                if (cArr[iLil] == '?') {
                                                    stringBuffer.append('!');
                                                }
                                            }
                                            break;
                                            break;
                                        case 'd':
                                            int iM14446lIiI5 = m14446lIiI(f32195Ilil, cArr, iLil, i2);
                                            if (iM14446lIiI5 > 0) {
                                                int iIIi15 = iIi1(cArr, iM14446lIiI5, i2, stringBuffer);
                                                stringBuffer.append('D');
                                                return iIIi15;
                                            }
                                            break;
                                    }
                                } else {
                                    int iM14446lIiI6 = m14446lIiI(f18135Ll1, cArr, iLil, i2);
                                    if (iM14446lIiI6 > 0) {
                                        int iIIi16 = iIi1(cArr, iM14446lIiI6, i2, stringBuffer);
                                        stringBuffer.append('V');
                                        return iIIi16;
                                    }
                                }
                            } else {
                                int iM14446lIiI7 = m14446lIiI(f18139il, cArr, iLil, i2);
                                if (iM14446lIiI7 > 0) {
                                    int iIIi17 = iIi1(cArr, iM14446lIiI7, i2, stringBuffer);
                                    stringBuffer.append('S');
                                    return iIIi17;
                                }
                            }
                        } else {
                            int iM14446lIiI8 = m14446lIiI(f18136L11I, cArr, iLil, i2);
                            if (iM14446lIiI8 > 0) {
                                int iIIi18 = iIi1(cArr, iM14446lIiI8, i2, stringBuffer);
                                stringBuffer.append('J');
                                return iIIi18;
                            }
                        }
                    } else {
                        int iM14446lIiI9 = m14446lIiI(f18134IiL, cArr, iLil, i2);
                        if (iM14446lIiI9 > 0) {
                            int iIIi19 = iIi1(cArr, iM14446lIiI9, i2, stringBuffer);
                            stringBuffer.append('I');
                            return iIIi19;
                        }
                    }
                } else {
                    int iM14446lIiI10 = m14446lIiI(f18137iILLL1, cArr, iLil, i2);
                    if (iM14446lIiI10 > 0) {
                        int iIIi110 = iIi1(cArr, iM14446lIiI10, i2, stringBuffer);
                        stringBuffer.append('F');
                        return iIIi110;
                    }
                }
                int iM14439Ll1 = m14439Ll1(cArr, iLil, i2);
                if (iM14439Ll1 > 0) {
                    iIIi1 = iIi1(cArr, iM14439Ll1, i2, stringBuffer);
                } else {
                    iIIi1 = -1;
                }
                if (z) {
                    c = 'L';
                } else {
                    c = 'Q';
                }
                stringBuffer.append(c);
                while (true) {
                    iLil = iIlLiL(cArr, iLil, i2, stringBuffer);
                    int iM14431ILl = m14431ILl(cArr, Typography.less, iLil, i2, true);
                    if (iM14431ILl > 0) {
                        stringBuffer.append(Typography.less);
                        iLil = m14431ILl(cArr, Typography.greater, iM14431ILl, i2, true);
                        if (iLil > 0) {
                            stringBuffer.append(Typography.greater);
                        } else {
                            int iI11li1 = I11li1(cArr, iM14431ILl, z, i2, stringBuffer);
                            while (true) {
                                int iM14431ILl2 = m14431ILl(cArr, AbstractJsonLexerKt.COMMA, iI11li1, i2, true);
                                if (iM14431ILl2 <= 0) {
                                    iLil = m14431ILl(cArr, Typography.greater, iI11li1, i2, false);
                                    stringBuffer.append(Typography.greater);
                                } else {
                                    iI11li1 = I11li1(cArr, iM14431ILl2, z, i2, stringBuffer);
                                }
                            }
                        }
                    }
                    int iM14431ILl3 = m14431ILl(cArr, FilenameUtils.EXTENSION_SEPARATOR, iLil, i2, true);
                    if (iM14431ILl3 > 0) {
                        stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                        iLil = iM14431ILl3;
                    } else {
                        stringBuffer.append(';');
                        int iM14431ILl4 = m14431ILl(cArr, Typography.amp, iLil, i2, true);
                        if (iM14431ILl4 > 0) {
                            if (stringBuffer.charAt(0) != '&') {
                                stringBuffer.insert(0, Typography.amp);
                            }
                            stringBuffer.append(AbstractJsonLexerKt.COLON);
                            iLil = I11li1(cArr, iM14431ILl4, z, i2, stringBuffer);
                            if (iLil == i2) {
                            }
                        }
                    }
                }
                if (iIIi1 > 0) {
                    return iIIi1;
                }
                return iLil;
            }
            int iLil2 = Lil(cArr, iLil + 1, i2);
            int iM14446lIiI11 = m14446lIiI(f18138lLi1LL, cArr, iLil2, i2);
            if (iM14446lIiI11 > 0) {
                stringBuffer.append('+');
                return I11li1(cArr, iM14446lIiI11, z, i2, stringBuffer);
            }
            int iM14446lIiI12 = m14446lIiI(f32193ILL, cArr, iLil2, i2);
            if (iM14446lIiI12 > 0) {
                stringBuffer.append('-');
                return I11li1(cArr, iM14446lIiI12, z, i2, stringBuffer);
            }
            stringBuffer.append('*');
            return iLil2;
        }
        throw new IllegalArgumentException(String.valueOf(cArr));
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static int m14431ILl(char[] cArr, char c, int i, int i2, boolean z) {
        int iLil = Lil(cArr, i, i2);
        if (iLil < i2 && cArr[iLil] == c) {
            return iLil + 1;
        }
        if (z) {
            return -1;
        }
        throw new IllegalArgumentException(String.valueOf(cArr));
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static String[] m14436L111(String str) {
        return p046LIIi.ILil.I1(m14456LLlI1(str.toCharArray()));
    }

    public static String LL1IL(String str) {
        int length = str.length();
        int i = length - 1;
        int i2 = -1;
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        int i6 = 0;
        while (true) {
            if (i < 0) {
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != '.') {
                if (cCharAt != '<') {
                    if (cCharAt == '>') {
                        if (i6 == 0) {
                            i5 = i;
                        }
                        i6++;
                    }
                } else {
                    i6--;
                    if (i6 == 0) {
                        i4 = i;
                    }
                }
            } else if (i6 == 0) {
                i2 = i;
                break;
            }
            i--;
        }
        if (i4 < 0) {
            if (i2 < 0) {
                return str;
            }
            return str.substring(i2 + 1, length);
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        char[] charArray = str.toCharArray();
        if (i2 >= 0) {
            i3 = i2 + 1;
        }
        stringBuffer.append(charArray, i3, i4 - i3);
        IL1Iii(charArray, i4, i5, stringBuffer);
        stringBuffer.append(charArray, i5 + 1, (length - i5) - 1);
        return stringBuffer.toString();
    }

    public static char[][] llliI(char[] cArr) {
        try {
            int iM14453lL = m14453lL(cArr);
            char[][] cArr2 = new char[iM14453lL][];
            if (iM14453lL != 0) {
                int iLL1IL = p046LIIi.ILil.LL1IL('(', cArr);
                if (iLL1IL >= 0) {
                    int i = iLL1IL + 1;
                    int i2 = 0;
                    while (cArr[i] != ')') {
                        int iM2513l1IIi1 = LlIII.llI.m2513l1IIi1(cArr, i);
                        if (iM2513l1IIi1 >= 0) {
                            int i3 = iM2513l1IIi1 + 1;
                            cArr2[i2] = p046LIIi.ILil.iI(cArr, i, i3);
                            i2++;
                            i = i3;
                        } else {
                            throw new IllegalArgumentException(String.valueOf(cArr));
                        }
                    }
                } else {
                    throw new IllegalArgumentException(String.valueOf(cArr));
                }
            }
            return cArr2;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new IllegalArgumentException(String.valueOf(cArr), e);
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static String m14455(String str) {
        char[] charArray = str.toCharArray();
        char[] cArrLlI = llI(charArray);
        if (charArray == cArrLlI) {
            return str;
        }
        return new String(cArrLlI);
    }
}
