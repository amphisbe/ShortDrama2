package p147lI1Ll;

import androidx.media3.common.C;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import p046LIIi.ILil;
import p135ii1LI1.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL1Iii extends I1I {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static char[][] f31030i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static char[][] f31031iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static char[][] f16899ili11;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static char[] m12864lIlii(char[] cArr, char[] cArr2, int i, int i2) {
        return m12865llL1ii(cArr, -1, null, null, null, 0, cArr2, i, i2);
    }

    static {
        char[] cArr = IiL.f16072ILl;
        f31031iIilII1 = new char[][]{cArr};
        char[] cArr2 = IiL.f30733iIi1;
        f31030i1 = new char[][]{cArr, cArr2};
        f16899ili11 = new char[][]{cArr2};
    }

    public static char[] I11li1(char[] cArr) {
        int iLL1IL = ILil.LL1IL(Typography.less, cArr);
        if (iLL1IL == -1) {
            return cArr;
        }
        int length = cArr.length;
        char[] cArr2 = new char[length - 2];
        System.arraycopy(cArr, 0, cArr2, 0, iLL1IL);
        int i = 1;
        for (int i2 = iLL1IL + 1; i2 < length; i2++) {
            char c = cArr[i2];
            if (c == '<') {
                i++;
            } else if (c == '>') {
                i--;
            } else if (i == 0) {
                cArr2[iLL1IL] = c;
                iLL1IL++;
            }
        }
        char[] cArr3 = new char[iLL1IL];
        System.arraycopy(cArr2, 0, cArr3, 0, iLL1IL);
        return cArr3;
    }

    public static char[] iIi1(char[] cArr, int i) {
        char[] charArray;
        if (i < 10) {
            charArray = IiL.f16081l[i];
        } else {
            charArray = ("/" + String.valueOf(i)).toCharArray();
        }
        return ILil.m1954Ll1(cArr, charArray);
    }

    public static int iIlLiL(int i) {
        int i2 = (i & 16) != 0 ? C.BUFFER_FLAG_FIRST_SAMPLE : 0;
        if ((i & 4) != 0) {
            i2 |= 268435456;
        }
        if ((i & 2) != 0) {
            i2 |= 536870912;
        }
        return (i & 1) != 0 ? 1073741824 | i2 : i2;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static char[] m12865llL1ii(char[] cArr, int i, char[] cArr2, char[][] cArr3, char[][] cArr4, int i2, char[] cArr5, int i3, int i4) {
        char[] charArray;
        int i5;
        char[] cArr6;
        char[] cArrLil;
        int i6;
        char[] cArrLil2 = null;
        if (i < 0) {
            charArray = IiL.f160821;
            cArr6 = null;
            i5 = i4;
        } else {
            charArray = i < 10 ? IiL.f16081l[i] : ("/" + String.valueOf(i)).toCharArray();
            if (i > 0) {
                if (cArr2 != null) {
                    i5 = i4 | 16;
                } else if (cArr3 == null || cArr3.length != i) {
                    i5 = i4;
                } else {
                    char[][] cArr7 = new char[i][];
                    for (int i7 = 0; i7 < cArr3.length; i7++) {
                        cArr7[i7] = I11li1(cArr3[i7]);
                    }
                    cArrLil = ILil.Lil(cArr7, AbstractJsonLexerKt.COMMA);
                    i5 = i4;
                    if (cArr4 != null && cArr4.length == i) {
                        cArrLil2 = ILil.Lil(cArr4, AbstractJsonLexerKt.COMMA);
                    }
                    cArr6 = cArrLil2;
                    cArrLil2 = cArrLil;
                }
                cArrLil = null;
                if (cArr4 != null) {
                    cArrLil2 = ILil.Lil(cArr4, AbstractJsonLexerKt.COMMA);
                }
                cArr6 = cArrLil2;
                cArrLil2 = cArrLil;
            } else {
                i5 = i4;
                cArr6 = null;
            }
        }
        boolean z = (i5 & 2) != 0;
        int length = cArr == null ? 0 : cArr.length;
        int length2 = cArr5 == null ? 0 : cArr5.length;
        int length3 = charArray.length;
        int length4 = cArr2 == null ? cArrLil2 == null ? 0 : cArrLil2.length : cArr2.length;
        int length5 = cArr6 == null ? 0 : cArr6.length;
        int i8 = length + length3 + 3;
        if (!z) {
            i8 += length2 + 1;
            if (i >= 0) {
                i8 += 3;
            }
            if (i > 0) {
                i8 += length4 + length5 + 2;
            }
        }
        char[] cArr8 = new char[i8];
        if (length > 0) {
            System.arraycopy(cArr, 0, cArr8, 0, length);
        } else {
            length = 0;
        }
        if (length3 > 0) {
            System.arraycopy(charArray, 0, cArr8, length, length3);
            length += length3;
        }
        int iIIlLiL = i3 | iIlLiL(i5);
        cArr8[length] = IOUtils.DIR_SEPARATOR_UNIX;
        cArr8[length + 1] = (char) iIIlLiL;
        int i9 = length + 3;
        cArr8[length + 2] = (char) (iIIlLiL >> 16);
        if (!z) {
            int i10 = length + 4;
            cArr8[i9] = IOUtils.DIR_SEPARATOR_UNIX;
            if (length2 > 0) {
                System.arraycopy(cArr5, 0, cArr8, i10, length2);
                i10 += length2;
            }
            if (i == 0) {
                cArr8[i10] = IOUtils.DIR_SEPARATOR_UNIX;
                cArr8[i10 + 1] = (char) i2;
                cArr8[i10 + 2] = (char) (i2 >> 16);
                return cArr8;
            }
            if (i > 0) {
                int i11 = i10 + 1;
                cArr8[i10] = IOUtils.DIR_SEPARATOR_UNIX;
                if (length4 > 0) {
                    if (cArr2 == null) {
                        i6 = 0;
                        System.arraycopy(cArrLil2, 0, cArr8, i11, length4);
                    } else {
                        i6 = 0;
                        System.arraycopy(ILil.iIilII1(cArr2, IOUtils.DIR_SEPARATOR_UNIX, '\\'), 0, cArr8, i11, length4);
                    }
                    i11 += length4;
                } else {
                    i6 = 0;
                }
                int i12 = i11 + 1;
                cArr8[i11] = IOUtils.DIR_SEPARATOR_UNIX;
                if (length5 > 0) {
                    System.arraycopy(cArr6, i6, cArr8, i12, length5);
                    i12 += length5;
                }
                cArr8[i12] = IOUtils.DIR_SEPARATOR_UNIX;
                cArr8[i12 + 1] = (char) i2;
                cArr8[i12 + 2] = (char) (i2 >> 16);
            }
        }
        return cArr8;
    }
}
