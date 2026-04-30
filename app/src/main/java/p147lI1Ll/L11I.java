package p147lI1Ll;

import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import p046LIIi.ILil;
import p135ii1LI1.IiL;

/* JADX INFO: renamed from: lI1丨Ll.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class L11I extends I1I {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static char[][] f31035iIilII1 = {IiL.f30731Lil};

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static char[] m12869llL1ii(int i, char[] cArr, char[] cArr2, char[][] cArr3, char[][] cArr4, char c, char[] cArr5, char c2) {
        char[] cArr6;
        int length;
        char[] cArr7 = cArr5 == null ? IiL.f30727I11L : cArr5;
        char[] cArrM1945IIi = ILil.m1945IIi(cArr7, FilenameUtils.EXTENSION_SEPARATOR);
        if (cArrM1945IIi != cArr7) {
            int length2 = (cArr7.length - cArrM1945IIi.length) - 1;
            cArr6 = new char[length2];
            System.arraycopy(cArr7, 0, cArr6, 0, length2);
        } else {
            cArr6 = null;
        }
        char[] cArrM1945IIi2 = ILil.m1945IIi(cArrM1945IIi, Typography.dollar);
        if (cArrM1945IIi2 != cArrM1945IIi) {
            int length3 = cArr6 == null ? 0 : cArr6.length + 1;
            int length4 = cArrM1945IIi.length - cArrM1945IIi2.length;
            char[] cArr8 = new char[length3 + length4];
            if (cArr6 != null) {
                int i2 = length3 - 1;
                System.arraycopy(cArr6, 0, cArr8, 0, i2);
                cArr8[i2] = FilenameUtils.EXTENSION_SEPARATOR;
            }
            System.arraycopy(cArrM1945IIi, 0, cArr8, length3, length4);
            cArrM1945IIi = cArrM1945IIi2;
            cArr6 = cArr8;
        }
        char[] cArrM1945IIi3 = ILil.m1945IIi(cArr2, FilenameUtils.EXTENSION_SEPARATOR);
        char[] cArrLil = ILil.Lil(cArr3, Typography.dollar);
        char[] cArr9 = cArr;
        if (cArr6 != null && ILil.I11li1(cArr6, cArr9)) {
            cArr9 = IiL.f30730LL1IL;
        }
        char[] cArr10 = ILil.f22451IL1Iii;
        if (cArr4 != null) {
            StringBuffer stringBuffer = new StringBuffer();
            int length5 = cArr4.length;
            length = 0;
            for (int i3 = 0; i3 < length5; i3++) {
                char[] cArr11 = cArr4[i3];
                stringBuffer.append(cArr11);
                length += cArr11.length;
                if (i3 != length5 - 1) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                    length++;
                }
            }
            cArr10 = new char[length];
            stringBuffer.getChars(0, length, cArr10, 0);
        } else {
            length = 0;
        }
        int length6 = cArrM1945IIi == null ? 0 : cArrM1945IIi.length;
        int length7 = cArr6 == null ? 0 : cArr6.length;
        int length8 = cArrM1945IIi3 == null ? 0 : cArrM1945IIi3.length;
        int length9 = cArrLil == null ? 0 : cArrLil.length;
        int length10 = cArr9 == null ? 0 : cArr9.length;
        char[] cArr12 = new char[length6 + length7 + length8 + length9 + length + length10 + 9];
        if (length6 > 0) {
            System.arraycopy(cArrM1945IIi, 0, cArr12, 0, length6);
        } else {
            length6 = 0;
        }
        int i4 = length6 + 1;
        cArr12[length6] = IOUtils.DIR_SEPARATOR_UNIX;
        if (length7 > 0) {
            System.arraycopy(cArr6, 0, cArr12, i4, length7);
            i4 += length7;
        }
        int i5 = i4 + 1;
        cArr12[i4] = IOUtils.DIR_SEPARATOR_UNIX;
        if (length8 > 0) {
            System.arraycopy(cArrM1945IIi3, 0, cArr12, i5, length8);
            i5 += length8;
        }
        int i6 = i5 + 1;
        cArr12[i5] = IOUtils.DIR_SEPARATOR_UNIX;
        if (length9 > 0) {
            System.arraycopy(cArrLil, 0, cArr12, i6, length9);
            i6 += length9;
        }
        int i7 = i6 + 1;
        cArr12[i6] = IOUtils.DIR_SEPARATOR_UNIX;
        if (length > 0) {
            System.arraycopy(cArr10, 0, cArr12, i7, length);
            i7 += length;
        }
        int i8 = i7 + 1;
        cArr12[i7] = IOUtils.DIR_SEPARATOR_UNIX;
        if (length10 > 0) {
            System.arraycopy(cArr9, 0, cArr12, i8, length10);
            i8 += length10;
        }
        cArr12[i8] = IOUtils.DIR_SEPARATOR_UNIX;
        cArr12[i8 + 1] = c2;
        cArr12[i8 + 2] = c;
        cArr12[i8 + 3] = (char) i;
        return cArr12;
    }
}
