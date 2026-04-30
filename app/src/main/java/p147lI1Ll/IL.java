package p147lI1Ll;

import androidx.media3.common.C;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import p046LIIi.ILil;
import p135ii1LI1.IiL;

/* JADX INFO: renamed from: lI1丨Ll.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL extends lLi1LL {
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static char[] m12867lIlii(char[] cArr, char[] cArr2, char[] cArr3, int i, char[] cArr4, char[][] cArr5, char[][] cArr6, char[] cArr7, int i2, char[] cArr8, int i3, int i4) {
        int i5;
        char[] cArr9;
        char[] cArrLil;
        char[] charArray = i < 10 ? new char[]{IiL.f16081l[i][1]} : String.valueOf(i).toCharArray();
        char[] cArrIIilII1 = null;
        if (i > 0) {
            if (cArr4 != null) {
                i5 = i4 | 16;
            } else if (cArr5 == null || cArr5.length != i) {
                i5 = i4;
            } else {
                cArrLil = ILil.Lil(cArr5, AbstractJsonLexerKt.COMMA);
                i5 = i4;
                if (cArr6 != null && cArr6.length == i) {
                    cArrIIilII1 = ILil.Lil(cArr6, AbstractJsonLexerKt.COMMA);
                }
                cArr9 = cArrIIilII1;
                cArrIIilII1 = cArrLil;
            }
            cArrLil = null;
            if (cArr6 != null) {
                cArrIIilII1 = ILil.Lil(cArr6, AbstractJsonLexerKt.COMMA);
            }
            cArr9 = cArrIIilII1;
            cArrIIilII1 = cArrLil;
        } else {
            i5 = i4;
            cArr9 = null;
        }
        char[] cArrIIlLiL = cArr7 == null ? ILil.f22451IL1Iii : iIlLiL(cArr7);
        int iIIi1 = i3 | iIi1(i5);
        char[][] cArr10 = new char[10][];
        cArr10[0] = cArr3 != null ? cArr3 : ILil.f22451IL1Iii;
        cArr10[1] = charArray;
        if (cArr2 == null) {
            cArr2 = ILil.f22451IL1Iii;
        }
        cArr10[2] = cArr2;
        if (cArr == null) {
            cArr = ILil.f22451IL1Iii;
        }
        cArr10[3] = cArr;
        cArr10[4] = new char[]{(char) iIIi1, (char) (iIIi1 >> 16)};
        cArr10[5] = cArr8 != null ? cArr8 : ILil.f22451IL1Iii;
        int i6 = 8;
        if (i == 0) {
            char[] cArr11 = ILil.f22451IL1Iii;
            cArr10[6] = cArr11;
            cArr10[7] = cArr11;
        } else if (i > 0) {
            if (cArr4 != null) {
                cArrIIilII1 = ILil.iIilII1(cArr4, IOUtils.DIR_SEPARATOR_UNIX, '\\');
            } else if (cArrIIilII1 == null) {
                cArrIIilII1 = ILil.f22451IL1Iii;
            }
            cArr10[6] = cArrIIilII1;
            if (cArr9 == null) {
                cArr9 = ILil.f22451IL1Iii;
            }
            cArr10[7] = cArr9;
        } else {
            i6 = 6;
        }
        cArr10[i6] = new char[]{(char) i2, (char) (i2 >> 16)};
        cArr10[i6 + 1] = cArrIIlLiL;
        return ILil.m1968llL1ii(cArr10, IOUtils.DIR_SEPARATOR_UNIX);
    }

    private static int iIi1(int i) {
        int i2 = (i & 16) != 0 ? C.BUFFER_FLAG_FIRST_SAMPLE : 0;
        if ((i & 4) != 0) {
            i2 |= 268435456;
        }
        if ((i & 2) != 0) {
            i2 |= 536870912;
        }
        return (i & 1) != 0 ? 1073741824 | i2 : i2;
    }

    private static char[] iIlLiL(char[] cArr) {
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
}
