package p046LIIi;

import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import p259llii.AbstractC3814LLlI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f22451IL1Iii = new char[0];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final char[][] f22452ILil = new char[0][];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final String[] f22450I1I = new String[0];

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final char[] f1326IL = {'*'};

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final char[] f22453Ilil = {AbstractJsonLexerKt.COMMA};

    public static final boolean I11L(char[] cArr, char[] cArr2, int i, int i2, boolean z) {
        if (cArr == cArr2) {
            return true;
        }
        if (cArr == null || cArr2 == null || cArr.length != i2 - i) {
            return false;
        }
        if (z) {
            int length = cArr.length;
            do {
                length--;
                if (length < 0) {
                }
            } while (cArr[length] == cArr2[length + i]);
            return false;
        }
        int length2 = cArr.length;
        do {
            length2--;
            if (length2 < 0) {
            }
        } while (AbstractC3814LLlI1.m16936lIII(cArr[length2]) == AbstractC3814LLlI1.m16936lIII(cArr2[length2 + i]));
        return false;
        return true;
    }

    public static final boolean I11li1(char[] cArr, char[] cArr2) {
        if (cArr == cArr2) {
            return true;
        }
        if (cArr == null || cArr2 == null || cArr.length != cArr2.length) {
            return false;
        }
        int length = cArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (cArr[length] == cArr2[length]);
        return false;
    }

    public static final char[][] I1I(char[][] cArr, char[] cArr2) {
        if (cArr2 == null) {
            return cArr;
        }
        if (cArr == null) {
            return new char[][]{cArr2};
        }
        int length = cArr.length;
        char[][] cArr3 = new char[1 + length][];
        System.arraycopy(cArr, 0, cArr3, 0, length);
        cArr3[length] = cArr2;
        return cArr3;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final char[] m1940I1L11L(char[] cArr, char c) {
        char[] cArr2 = null;
        if (cArr == null) {
            return null;
        }
        int length = cArr.length;
        if (length != 0) {
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                char c2 = cArr[i2];
                if (c2 == c) {
                    if (cArr2 == null) {
                        cArr2 = new char[length];
                        System.arraycopy(cArr, 0, cArr2, 0, i2);
                        i = i2;
                    }
                } else if (cArr2 != null) {
                    cArr2[i] = c2;
                    i++;
                }
            }
            if (cArr2 != null) {
                char[] cArr3 = new char[i];
                System.arraycopy(cArr2, 0, cArr3, 0, i);
                return cArr3;
            }
        }
        return cArr;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final boolean m1941IIiI(char[] cArr, char[] cArr2) {
        int length = cArr.length;
        if (cArr2.length < length) {
            return false;
        }
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (cArr[length] == cArr2[length]);
        return false;
    }

    public static final char[] IL1Iii(char[] cArr, char c) {
        if (cArr == null) {
            return new char[]{c};
        }
        int length = cArr.length;
        char[] cArr2 = new char[1 + length];
        System.arraycopy(cArr, 0, cArr2, 0, length);
        cArr2[length] = c;
        return cArr2;
    }

    public static final boolean Ilil(char[] cArr, int i, int i2, char[] cArr2, int i3, int i4, boolean z) {
        if (cArr2 == null) {
            return false;
        }
        if (cArr == null) {
            return true;
        }
        if (i2 < 0) {
            i2 = cArr.length;
        }
        if (i4 < 0) {
            i4 = cArr2.length;
        }
        if (i2 <= i) {
            return i4 <= i3;
        }
        if (i4 <= i3 || cArr2[i3] != cArr[i]) {
            return false;
        }
        while (true) {
            i++;
            i3++;
            if (i == i2) {
                if (!z || i3 == i4) {
                    return true;
                }
                while (i3 != i4) {
                    char c = cArr2[i3];
                    if (c < 128) {
                        if ((AbstractC3814LLlI1.f20284L11I[c] & 32) != 0) {
                            return false;
                        }
                    } else if (!Character.isJavaIdentifierPart(c) || Character.isUpperCase(c)) {
                        return false;
                    }
                    i3++;
                }
                return true;
            }
            if (i3 == i4) {
                return false;
            }
            char c2 = cArr[i];
            if (c2 != cArr2[i3]) {
                if (c2 < 128) {
                    if ((AbstractC3814LLlI1.f20284L11I[c2] & 36) == 0) {
                        return false;
                    }
                } else if (Character.isJavaIdentifierPart(c2) && !Character.isUpperCase(c2) && !Character.isDigit(c2)) {
                    return false;
                }
                while (i3 != i4) {
                    char c3 = cArr2[i3];
                    if (c3 < 128) {
                        int i5 = AbstractC3814LLlI1.f20284L11I[c3];
                        if ((i5 & 144) != 0) {
                            continue;
                        } else if ((i5 & 4) != 0) {
                            if (c2 == c3) {
                                break;
                            }
                        } else if (c2 != c3) {
                            return false;
                        }
                        i3++;
                    } else {
                        if (!Character.isJavaIdentifierPart(c3) || Character.isUpperCase(c3)) {
                            if (Character.isDigit(c3)) {
                                if (c2 == c3) {
                                    break;
                                }
                            } else if (c2 != c3) {
                                return false;
                            }
                        }
                        i3++;
                    }
                }
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final int m1947IiL(char[] cArr, char[] cArr2) {
        int length = cArr.length;
        int length2 = cArr2.length;
        int iMin = Math.min(length, length2);
        for (int i = 0; i < iMin; i++) {
            char c = cArr[i];
            char c2 = cArr2[i];
            if (c != c2) {
                return c - c2;
            }
        }
        return length - length2;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final int m1948L11(char[] cArr, int i, int i2) {
        if (i2 != 1) {
            return Integer.parseInt(new String(cArr, i, i2));
        }
        int i3 = cArr[i] - '0';
        if (i3 < 0 || i3 > 9) {
            throw new NumberFormatException("invalid digit");
        }
        return i3;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static final int m1949L111(char c, char[] cArr, int i) {
        while (i < cArr.length) {
            if (c == cArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final char[][] m1950LIl(char c, char[] cArr, int i, int i2) {
        if ((cArr == null ? 0 : cArr.length) == 0 || i > i2) {
            return f22452ILil;
        }
        int i3 = 1;
        for (int i4 = i; i4 < i2; i4++) {
            if (cArr[i4] == c) {
                i3++;
            }
        }
        char[][] cArr2 = new char[i3][];
        int i5 = i;
        int i6 = 0;
        while (i < i2) {
            if (cArr[i] == c) {
                int i7 = i - i5;
                char[] cArr3 = new char[i7];
                cArr2[i6] = cArr3;
                i6++;
                System.arraycopy(cArr, i5, cArr3, 0, i7);
                i5 = i + 1;
            }
            i++;
        }
        int i8 = i2 - i5;
        char[] cArr4 = new char[i8];
        cArr2[i6] = cArr4;
        System.arraycopy(cArr, i5, cArr4, 0, i8);
        return cArr2;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static final boolean m1951LIll(char[] cArr, int i, int i2, char[] cArr2, int i3, int i4, boolean z) {
        int i5;
        if (cArr2 == null) {
            return false;
        }
        if (cArr == null) {
            return true;
        }
        if (i2 < 0) {
            i2 = cArr.length;
        }
        if (i4 < 0) {
            i4 = cArr2.length;
        }
        while (i != i2) {
            char c = cArr[i];
            if (c == '*') {
                if (c == '*') {
                    i++;
                    i5 = i;
                } else {
                    i5 = 0;
                }
                int i6 = i3;
                while (i3 < i4) {
                    if (i != i2) {
                        char c2 = cArr[i];
                        if (c2 == '*') {
                            i5 = i + 1;
                            if (i5 == i2) {
                                return true;
                            }
                            i6 = i3;
                            i = i5;
                        } else {
                            if ((z ? cArr2[i3] : AbstractC3814LLlI1.m16936lIII(cArr2[i3])) == c2 || c2 == '?') {
                                i3++;
                                i++;
                            }
                        }
                    }
                    i6++;
                    i = i5;
                    i3 = i6;
                }
                return i5 == i2 || (i3 == i4 && i == i2) || (i == i2 - 1 && cArr[i] == '*');
            }
            if (i3 == i4) {
                return false;
            }
            if (c != (z ? cArr2[i3] : AbstractC3814LLlI1.m16936lIII(cArr2[i3])) && c != '?') {
                return false;
            }
            i3++;
            i++;
        }
        return i3 == i4;
    }

    public static final int LL1IL(char c, char[] cArr) {
        return m1949L111(c, cArr, 0);
    }

    public static final boolean LLL(char[] cArr, char[] cArr2, boolean z, int i) {
        int length = cArr.length;
        if (cArr2.length - i < length) {
            return false;
        }
        if (z) {
            do {
                length--;
                if (length < 0) {
                    return true;
                }
            } while (cArr[length] == cArr2[i + length]);
            return false;
        }
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (AbstractC3814LLlI1.m16936lIII(cArr[length]) == AbstractC3814LLlI1.m16936lIII(cArr2[i + length]));
        return false;
    }

    public static final char[] Lil(char[][] cArr, char c) {
        int length = cArr == null ? 0 : cArr.length;
        if (length == 0) {
            return f22451IL1Iii;
        }
        int length2 = length - 1;
        int i = length;
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            char[] cArr2 = cArr[i];
            length2 = cArr2.length == 0 ? length2 - 1 : length2 + cArr2.length;
        }
        if (length2 <= 0) {
            return f22451IL1Iii;
        }
        char[] cArr3 = new char[length2];
        while (true) {
            length--;
            if (length < 0) {
                return cArr3;
            }
            char[] cArr4 = cArr[length];
            int length3 = cArr4.length;
            if (length3 > 0) {
                int i2 = length2 - length3;
                System.arraycopy(cArr4, 0, cArr3, i2, length3);
                length2 = i2 - 1;
                if (length2 >= 0) {
                    cArr3[length2] = c;
                }
            }
        }
    }

    public static final char[] LlLI1(char[][] cArr, char[] cArr2, char c) {
        int length = cArr2 == null ? 0 : cArr2.length;
        if (length == 0) {
            return Lil(cArr, c);
        }
        int length2 = cArr == null ? 0 : cArr.length;
        if (length2 == 0) {
            return cArr2;
        }
        int length3 = length;
        int i = length2;
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            char[] cArr3 = cArr[i];
            if (cArr3.length > 0) {
                length3 += cArr3.length + 1;
            }
        }
        char[] cArr4 = new char[length3];
        int i2 = 0;
        for (int i3 = 0; i3 < length2; i3++) {
            char[] cArr5 = cArr[i3];
            int length4 = cArr5.length;
            if (length4 > 0) {
                System.arraycopy(cArr5, 0, cArr4, i2, length4);
                int i4 = i2 + length4;
                cArr4[i4] = c;
                i2 = i4 + 1;
            }
        }
        System.arraycopy(cArr2, 0, cArr4, i2, length);
        return cArr4;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final char[][] m1953LlLiLL(char[][] cArr, int i, int i2) {
        if (i2 == -1) {
            i2 = cArr.length;
        }
        if (i > i2 || i < 0 || i2 > cArr.length) {
            return null;
        }
        int i3 = i2 - i;
        char[][] cArr2 = new char[i3][];
        System.arraycopy(cArr, i, cArr2, 0, i3);
        return cArr2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final int m1956L11I(char[] cArr, char[] cArr2, int i, int i2) {
        int length = cArr.length;
        int length2 = cArr2.length;
        int iMin = Math.min(Math.min(length, length2), i2);
        while (i < iMin) {
            char c = cArr[i];
            char c2 = cArr2[i];
            if (c != c2) {
                return c - c2;
            }
            i++;
        }
        return length - length2;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static final boolean m1957LlLLL(char[] cArr, char[] cArr2, int i, boolean z) {
        int length = cArr.length;
        if (cArr2.length < length + i) {
            return false;
        }
        if (z) {
            do {
                length--;
                if (length < 0) {
                    return true;
                }
            } while (cArr[length] == cArr2[length + i]);
            return false;
        }
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (AbstractC3814LLlI1.m16936lIII(cArr[length]) == AbstractC3814LLlI1.m16936lIII(cArr2[length + i]));
        return false;
    }

    public static final char[][] i1(char c, char[] cArr) {
        int length = cArr == null ? 0 : cArr.length;
        if (length == 0) {
            return f22452ILil;
        }
        int i = 1;
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] == c) {
                i++;
            }
        }
        char[][] cArr2 = new char[i][];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            if (cArr[i5] == c) {
                int i6 = i5 - 1;
                while (i3 < i5 && cArr[i3] == ' ') {
                    i3++;
                }
                while (i6 > i3 && cArr[i6] == ' ') {
                    i6--;
                }
                int i7 = (i6 - i3) + 1;
                char[] cArr3 = new char[i7];
                cArr2[i4] = cArr3;
                i4++;
                System.arraycopy(cArr, i3, cArr3, 0, i7);
                i3 = i5 + 1;
            }
        }
        int i8 = length - 1;
        while (i3 < length && cArr[i3] == ' ') {
            i3++;
        }
        while (i8 > i3 && cArr[i8] == ' ') {
            i8--;
        }
        int i9 = (i8 - i3) + 1;
        char[] cArr4 = new char[i9];
        cArr2[i4] = cArr4;
        System.arraycopy(cArr, i3, cArr4, 0, i9);
        return cArr2;
    }

    public static final char[] iI(char[] cArr, int i, int i2) {
        if (i2 == -1) {
            i2 = cArr.length;
        }
        if (i > i2 || i < 0 || i2 > cArr.length) {
            return null;
        }
        int i3 = i2 - i;
        char[] cArr2 = new char[i3];
        System.arraycopy(cArr, i, cArr2, 0, i3);
        return cArr2;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final char[] m1958iI1iI(char c, char[] cArr) {
        if (cArr == null) {
            return new char[]{c};
        }
        int length = cArr.length;
        char[] cArr2 = new char[length + 1];
        System.arraycopy(cArr, 0, cArr2, 1, length);
        cArr2[0] = c;
        return cArr2;
    }

    public static boolean iIi1(char[][] cArr, char[] cArr2) {
        for (char[] cArr3 : cArr) {
            if (I11li1(cArr3, cArr2)) {
                return true;
            }
        }
        return false;
    }

    public static final char[] iIilII1(char[] cArr, char c, char c2) {
        int length = cArr.length;
        char[] cArr2 = null;
        for (int i = 0; i < length; i++) {
            char c3 = cArr[i];
            if (c3 == c) {
                if (cArr2 == null) {
                    cArr2 = new char[length];
                    System.arraycopy(cArr, 0, cArr2, 0, i);
                }
                cArr2[i] = c2;
            } else if (cArr2 != null) {
                cArr2[i] = c3;
            }
        }
        return cArr2 == null ? cArr : cArr2;
    }

    public static final char[][] iIlLiL(char[][] cArr) {
        int length = cArr.length;
        char[][] cArr2 = new char[length][];
        for (int i = 0; i < length; i++) {
            char[] cArr3 = cArr[i];
            int length2 = cArr3.length;
            char[] cArr4 = new char[length2];
            System.arraycopy(cArr3, 0, cArr4, 0, length2);
            cArr2[i] = cArr4;
        }
        return cArr2;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static final char[] m1961iiIIi11(char[] cArr) {
        char[] cArr2 = null;
        if (cArr == null) {
            return null;
        }
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            char c = cArr[i];
            char cM16936lIII = AbstractC3814LLlI1.m16936lIII(c);
            if (c != cM16936lIII || cArr2 != null) {
                if (cArr2 == null) {
                    cArr2 = new char[length];
                    System.arraycopy(cArr, 0, cArr2, 0, i);
                }
                cArr2[i] = cM16936lIII;
            }
        }
        return cArr2 == null ? cArr : cArr2;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final char[][] m1962ili11(char c, char[] cArr) {
        int length = cArr == null ? 0 : cArr.length;
        if (length == 0) {
            return f22452ILil;
        }
        int i = 1;
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] == c) {
                i++;
            }
        }
        char[][] cArr2 = new char[i][];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            if (cArr[i5] == c) {
                int i6 = i5 - i4;
                char[] cArr3 = new char[i6];
                cArr2[i3] = cArr3;
                i3++;
                System.arraycopy(cArr, i4, cArr3, 0, i6);
                i4 = i5 + 1;
            }
        }
        int i7 = length - i4;
        char[] cArr4 = new char[i7];
        cArr2[i3] = cArr4;
        System.arraycopy(cArr, i4, cArr4, 0, i7);
        return cArr2;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static final int m1964l1IIi1(char[] cArr, char[] cArr2, boolean z, int i, int i2) {
        int length = cArr.length;
        if (length > i2 || i < 0) {
            return -1;
        }
        if (length == 0) {
            return 0;
        }
        if (length == i2) {
            if (z) {
                while (i < i2) {
                    if (cArr2[i] != cArr[i]) {
                        return -1;
                    }
                    i++;
                }
                return 0;
            }
            while (i < i2) {
                if (AbstractC3814LLlI1.m16936lIII(cArr2[i]) != AbstractC3814LLlI1.m16936lIII(cArr[i])) {
                    return -1;
                }
                i++;
            }
            return 0;
        }
        if (z) {
            int i3 = (i2 - length) + 1;
            while (i < i3) {
                if (cArr2[i] == cArr[0]) {
                    for (int i4 = 1; i4 < length; i4++) {
                        if (cArr2[i + i4] != cArr[i4]) {
                            break;
                        }
                    }
                    return i;
                }
                i++;
            }
        } else {
            int i5 = (i2 - length) + 1;
            while (i < i5) {
                if (AbstractC3814LLlI1.m16936lIII(cArr2[i]) == AbstractC3814LLlI1.m16936lIII(cArr[0])) {
                    for (int i6 = 1; i6 < length; i6++) {
                        if (AbstractC3814LLlI1.m16936lIII(cArr2[i + i6]) != AbstractC3814LLlI1.m16936lIII(cArr[i6])) {
                            break;
                        }
                    }
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final boolean m1967lIlii(char c, char[] cArr) {
        int length = cArr.length;
        do {
            length--;
            if (length < 0) {
                return false;
            }
        } while (cArr[length] != c);
        return true;
    }

    public static final int llI(char[] cArr, char[] cArr2, boolean z, int i) {
        return m1964l1IIi1(cArr, cArr2, z, i, cArr2.length);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final char[] m1968llL1ii(char[][] cArr, char c) {
        int length = cArr == null ? 0 : cArr.length;
        if (length == 0) {
            return f22451IL1Iii;
        }
        int length2 = length - 1;
        int i = length;
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            length2 += cArr[i].length;
        }
        char[] cArr2 = new char[length2];
        while (true) {
            length--;
            if (length < 0) {
                return cArr2;
            }
            char[] cArr3 = cArr[length];
            int length3 = cArr3.length;
            if (length3 > 0) {
                length2 -= length3;
                System.arraycopy(cArr3, 0, cArr2, length2, length3);
            }
            length2--;
            if (length2 >= 0) {
                cArr2[length2] = c;
            }
        }
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final boolean m1970lliiI1(char[] cArr, char[] cArr2, boolean z) {
        return LLL(cArr, cArr2, z, 0);
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final char[] m1971li11(char[] cArr, char[] cArr2, char[] cArr3) {
        int i;
        int length = cArr.length;
        int length2 = cArr2.length;
        int length3 = cArr3.length;
        int[] iArr = new int[5];
        if (I11li1(cArr2, cArr3)) {
            i = 0;
        } else {
            int i2 = 0;
            i = 0;
            while (i2 < length) {
                int iLlI = llI(cArr2, cArr, true, i2);
                if (iLlI == -1) {
                    i2++;
                } else {
                    if (i == iArr.length) {
                        int[] iArr2 = new int[i * 2];
                        System.arraycopy(iArr, 0, iArr2, 0, i);
                        iArr = iArr2;
                    }
                    iArr[i] = iLlI;
                    i++;
                    i2 = iLlI + length2;
                }
            }
        }
        if (i == 0) {
            return cArr;
        }
        char[] cArr4 = new char[((length3 - length2) * i) + length];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = iArr[i5] - i3;
            System.arraycopy(cArr, i3, cArr4, i4, i6);
            int i7 = i4 + i6;
            System.arraycopy(cArr3, 0, cArr4, i7, length3);
            i3 = i3 + i6 + length2;
            i4 = i7 + length3;
        }
        System.arraycopy(cArr, i3, cArr4, i4, length - i3);
        return cArr4;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static final int m1972iILLl(char c, char[] cArr) {
        int length = cArr.length;
        do {
            length--;
            if (length < 0) {
                return -1;
            }
        } while (c != cArr[length]);
        return length;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final char[] m1973il(char c, char[] cArr, char c2) {
        if (cArr == null) {
            return new char[]{c, c2};
        }
        int length = cArr.length;
        char[] cArr2 = new char[2 + length];
        cArr2[0] = c;
        System.arraycopy(cArr, 0, cArr2, 1, length);
        cArr2[length + 1] = c2;
        return cArr2;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static final boolean m1974lL(char[] cArr, char[] cArr2, int i, int i2) {
        return I11L(cArr, cArr2, i, i2, true);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static final boolean m1975l(char[][] cArr, char[][] cArr2) {
        if (cArr == cArr2) {
            return true;
        }
        if (cArr == null || cArr2 == null || cArr.length != cArr2.length) {
            return false;
        }
        int length = cArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (I11li1(cArr[length], cArr2[length]));
        return false;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static final int m1976(char[] cArr, char[] cArr2, boolean z) {
        return llI(cArr, cArr2, z, 0);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final int m1979(char c, char[] cArr, int i) {
        int i2 = 0;
        while (i < cArr.length) {
            if (c == cArr[i]) {
                i2++;
            }
            i++;
        }
        return i2;
    }

    public static final String[] I1(char[][] cArr) {
        if (cArr == null) {
            return f22450I1I;
        }
        int length = cArr.length;
        if (length == 0) {
            return f22450I1I;
        }
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = new String(cArr[i]);
        }
        return strArr;
    }

    public static final char[] ILL(char[] cArr, char c, char[] cArr2, char c2, char[] cArr3) {
        if (cArr == null) {
            return m1965lIiI(cArr2, cArr3, c2);
        }
        if (cArr2 == null) {
            return m1965lIiI(cArr, cArr3, c);
        }
        if (cArr3 == null) {
            return m1965lIiI(cArr, cArr2, c);
        }
        int length = cArr.length;
        int length2 = cArr2.length;
        int length3 = cArr3.length;
        int i = length + length2;
        char[] cArr4 = new char[i + length3 + 2];
        System.arraycopy(cArr, 0, cArr4, 0, length);
        cArr4[length] = c;
        System.arraycopy(cArr2, 0, cArr4, length + 1, length2);
        cArr4[i + 1] = c2;
        System.arraycopy(cArr3, 0, cArr4, i + 2, length3);
        return cArr4;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final void m1942ILLIi(char[] cArr, char c, char c2) {
        if (c != c2) {
            int length = cArr.length;
            for (int i = 0; i < length; i++) {
                if (cArr[i] == c) {
                    cArr[i] = c2;
                }
            }
        }
    }

    public static final char[] ILil(char[] cArr, char[] cArr2) {
        if (cArr2 != null && cArr2.length != 0) {
            int length = cArr.length;
            int length2 = cArr2.length;
            int i = length + length2;
            if (i > length) {
                char[] cArr3 = new char[i];
                System.arraycopy(cArr, 0, cArr3, 0, length);
                cArr = cArr3;
            }
            System.arraycopy(cArr2, 0, cArr, length, length2);
        }
        return cArr;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final char[] m1943ILl(char[] cArr, char[] cArr2, char[] cArr3) {
        if (cArr == null) {
            return m1954Ll1(cArr2, cArr3);
        }
        if (cArr2 == null) {
            return m1954Ll1(cArr, cArr3);
        }
        if (cArr3 == null) {
            return m1954Ll1(cArr, cArr2);
        }
        int length = cArr.length;
        int length2 = cArr2.length;
        int length3 = cArr3.length;
        int i = length + length2;
        char[] cArr4 = new char[i + length3];
        System.arraycopy(cArr, 0, cArr4, 0, length);
        System.arraycopy(cArr2, 0, cArr4, length, length2);
        System.arraycopy(cArr3, 0, cArr4, i, length3);
        return cArr4;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static char[][] m1944I(List list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        char[][] cArr = new char[size][];
        for (int i = 0; i < size; i++) {
            cArr[i] = ((String) list.get(i)).toCharArray();
        }
        return cArr;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final char[][] m1946IL(char[][] cArr, char[][] cArr2) {
        if (cArr == null) {
            return cArr2;
        }
        if (cArr2 == null) {
            return cArr;
        }
        int length = cArr.length;
        int length2 = cArr2.length;
        char[][] cArr3 = new char[length + length2][];
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr3, length, length2);
        return cArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00d7 A[PHI: r2 r15
  0x00d7: PHI (r2v14 int) = (r2v12 int), (r2v18 int) binds: [B:94:0x00d5, B:121:0x011c] A[DONT_GENERATE, DONT_INLINE]
  0x00d7: PHI (r15v6 int) = (r15v4 int), (r15v11 int) binds: [B:94:0x00d5, B:121:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m1952LlIl(char[] r16, char[] r17, boolean r18, char r19) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p046LIIi.ILil.m1952LlIl(char[], char[], boolean, char):boolean");
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final char[] m1954Ll1(char[] cArr, char[] cArr2) {
        if (cArr == null) {
            return cArr2;
        }
        if (cArr2 == null) {
            return cArr;
        }
        int length = cArr.length;
        int length2 = cArr2.length;
        char[] cArr3 = new char[length + length2];
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr3, length, length2);
        return cArr3;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static boolean m1955L1l(char c) {
        return c < 128 && (AbstractC3814LLlI1.f20284L11I[c] & 256) != 0;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m1959iILLL1(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static final String m1960iILilI(char[][] cArr) {
        return new String(Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR));
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final boolean m1963ill(char[] cArr, char[] cArr2, boolean z) {
        if (cArr2 == null) {
            return false;
        }
        if (cArr == null) {
            return true;
        }
        return m1951LIll(cArr, 0, cArr.length, cArr2, 0, cArr2.length, z);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final char[] m1965lIiI(char[] cArr, char[] cArr2, char c) {
        if (cArr == null) {
            return cArr2;
        }
        if (cArr2 != null) {
            int length = cArr.length;
            if (length == 0) {
                return cArr2;
            }
            int length2 = cArr2.length;
            if (length2 != 0) {
                char[] cArr3 = new char[length + length2 + 1];
                System.arraycopy(cArr, 0, cArr3, 0, length);
                cArr3[length] = c;
                System.arraycopy(cArr2, 0, cArr3, length + 1, length2);
                return cArr3;
            }
        }
        return cArr;
    }

    public static final boolean llliI(char[] cArr, char[] cArr2, boolean z) {
        if (z) {
            return I11li1(cArr, cArr2);
        }
        if (cArr == cArr2) {
            return true;
        }
        if (cArr == null || cArr2 == null || cArr.length != cArr2.length) {
            return false;
        }
        int length = cArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (AbstractC3814LLlI1.m16936lIII(cArr[length]) == AbstractC3814LLlI1.m16936lIII(cArr2[length]));
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final boolean m1969lLi1LL(char[] cArr, char[] cArr2, boolean z) {
        if (cArr == null) {
            return true;
        }
        if (cArr2 == null) {
            return false;
        }
        return Ilil(cArr, 0, cArr.length, cArr2, 0, cArr2.length, z);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static final int m1977LLlI1(char c, char[] cArr, int i, int i2) {
        while (i < i2) {
            if (c == cArr[i]) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static final boolean m19781(char[][] cArr, char[][] cArr2, boolean z) {
        if (z) {
            return m1975l(cArr, cArr2);
        }
        if (cArr == cArr2) {
            return true;
        }
        if (cArr == null || cArr2 == null || cArr.length != cArr2.length) {
            return false;
        }
        int length = cArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (llliI(cArr[length], cArr2[length], false));
        return false;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static final char[] m1945IIi(char[] cArr, char c) {
        int iM1972iILLl = m1972iILLl(c, cArr);
        if (iM1972iILLl < 0) {
            return cArr;
        }
        return iI(cArr, iM1972iILLl + 1, cArr.length);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static final int m1966lIII(char[] cArr) {
        return Arrays.hashCode(cArr) & Integer.MAX_VALUE;
    }
}
