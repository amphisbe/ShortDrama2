package p140ili;

import IIllLll1.IL1Iii;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.vungle.ads.internal.protos.Sdk;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: i丨li丨.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final int[][] f30870IL1Iii = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int[][] f30871ILil = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final int[][] f30869I1I = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int[][] f16623IL = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    public static void I1I(ILil iLil) {
        iLil.IL1Iii((byte) -1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m11133IiL(int i, int i2, ILil iLil) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f30871ILil[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                iLil.m11123lLi1LL(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    public static boolean Lil(int i) {
        return i == -1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m11135L11I(int i, int i2, ILil iLil) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f30870IL1Iii[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                iLil.m11123lLi1LL(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m11136iILLL1(int i, int i2, ILil iLil) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!Lil(iLil.ILil(i4, i2))) {
                throw new WriterException();
            }
            iLil.m11123lLi1LL(i4, i2, 0);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m11137lIiI(int i, int i2, ILil iLil) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!Lil(iLil.ILil(i, i4))) {
                throw new WriterException();
            }
            iLil.m11123lLi1LL(i, i4, 0);
        }
    }

    public static void ILL(ILil iLil) {
        int i = 8;
        while (i < iLil.Ilil() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (Lil(iLil.ILil(i, 6))) {
                iLil.m11123lLi1LL(i, 6, i3);
            }
            if (Lil(iLil.ILil(6, i))) {
                iLil.m11123lLi1LL(6, i, i3);
            }
            i = i2;
        }
    }

    public static int ILil(int i, int i2) {
        if (i2 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iM11131ILl = m11131ILl(i2);
        int iM11131ILl2 = i << (iM11131ILl - 1);
        while (m11131ILl(iM11131ILl2) >= iM11131ILl) {
            iM11131ILl2 ^= i2 << (m11131ILl(iM11131ILl2) - iM11131ILl);
        }
        return iM11131ILl2;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m11134Ll1(ErrorCorrectionLevel errorCorrectionLevel, int i, ILil iLil) throws WriterException {
        IL1Iii iL1Iii = new IL1Iii();
        LlLI1(errorCorrectionLevel, i, iL1Iii);
        for (int i2 = 0; i2 < iL1Iii.m251L11I(); i2++) {
            boolean zM253lLi1LL = iL1Iii.m253lLi1LL((iL1Iii.m251L11I() - 1) - i2);
            int[] iArr = f16623IL[i2];
            iLil.m11122iILLL1(iArr[0], iArr[1], zM253lLi1LL);
            if (i2 < 8) {
                iLil.m11122iILLL1((iLil.Ilil() - i2) - 1, 8, zM253lLi1LL);
            } else {
                iLil.m11122iILLL1(8, (iLil.m11121IL() - 7) + (i2 - 8), zM253lLi1LL);
            }
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m11141il(ILil iLil) throws WriterException {
        int length = f30870IL1Iii[0].length;
        m11135L11I(0, 0, iLil);
        m11135L11I(iLil.Ilil() - length, 0, iLil);
        m11135L11I(0, iLil.Ilil() - length, iLil);
        m11136iILLL1(0, 7, iLil);
        m11136iILLL1(iLil.Ilil() - 8, 7, iLil);
        m11136iILLL1(0, iLil.Ilil() - 8, iLil);
        m11137lIiI(7, 0, iLil);
        m11137lIiI(iLil.m11121IL() - 8, 0, iLil);
        m11137lIiI(7, iLil.m11121IL() - 7, iLil);
    }

    public static void IL1Iii(IL1Iii iL1Iii, ErrorCorrectionLevel errorCorrectionLevel, p1911ILLL1.IL1Iii iL1Iii2, int i, ILil iLil) throws WriterException {
        I1I(iLil);
        m11132IL(iL1Iii2, iLil);
        m11134Ll1(errorCorrectionLevel, i, iLil);
        iIi1(iL1Iii2, iLil);
        m11140lLi1LL(iL1Iii, i, iLil);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static int m11131ILl(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    public static void Ilil(ILil iLil) throws WriterException {
        if (iLil.ILil(8, iLil.m11121IL() - 8) != 0) {
            iLil.m11123lLi1LL(8, iLil.m11121IL() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m11132IL(p1911ILLL1.IL1Iii iL1Iii, ILil iLil) throws WriterException {
        m11141il(iLil);
        Ilil(iLil);
        m11138lIlii(iL1Iii, iLil);
        ILL(iLil);
    }

    public static void LlLI1(ErrorCorrectionLevel errorCorrectionLevel, int i, IL1Iii iL1Iii) throws WriterException {
        if (iILLL1.ILil(i)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i;
            iL1Iii.I1I(bits, 5);
            iL1Iii.I1I(ILil(bits, 1335), 10);
            IL1Iii iL1Iii2 = new IL1Iii();
            iL1Iii2.I1I(21522, 15);
            iL1Iii.m252llL1ii(iL1Iii2);
            if (iL1Iii.m251L11I() == 15) {
                return;
            }
            throw new WriterException("should not happen but we got: " + iL1Iii.m251L11I());
        }
        throw new WriterException("Invalid mask pattern");
    }

    public static void iIi1(p1911ILLL1.IL1Iii iL1Iii, ILil iLil) throws WriterException {
        if (iL1Iii.m15605lLi1LL() >= 7) {
            IL1Iii iL1Iii2 = new IL1Iii();
            m11139llL1ii(iL1Iii, iL1Iii2);
            int i = 17;
            for (int i2 = 0; i2 < 6; i2++) {
                for (int i3 = 0; i3 < 3; i3++) {
                    boolean zM253lLi1LL = iL1Iii2.m253lLi1LL(i);
                    i--;
                    iLil.m11122iILLL1(i2, (iLil.m11121IL() - 11) + i3, zM253lLi1LL);
                    iLil.m11122iILLL1((iLil.m11121IL() - 11) + i3, i2, zM253lLi1LL);
                }
            }
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static void m11138lIlii(p1911ILLL1.IL1Iii iL1Iii, ILil iLil) {
        if (iL1Iii.m15605lLi1LL() >= 2) {
            int[] iArr = f30869I1I[iL1Iii.m15605lLi1LL() - 1];
            for (int i : iArr) {
                if (i >= 0) {
                    for (int i2 : iArr) {
                        if (i2 >= 0 && Lil(iLil.ILil(i2, i))) {
                            m11133IiL(i2 - 2, i - 2, iLil);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m11139llL1ii(p1911ILLL1.IL1Iii iL1Iii, IL1Iii iL1Iii2) throws WriterException {
        iL1Iii2.I1I(iL1Iii.m15605lLi1LL(), 6);
        iL1Iii2.I1I(ILil(iL1Iii.m15605lLi1LL(), 7973), 12);
        if (iL1Iii2.m251L11I() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + iL1Iii2.m251L11I());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m11140lLi1LL(IL1Iii iL1Iii, int i, ILil iLil) throws WriterException {
        boolean zM253lLi1LL;
        int iIlil = iLil.Ilil() - 1;
        int iM11121IL = iLil.m11121IL() - 1;
        int i2 = 0;
        int i3 = -1;
        while (iIlil > 0) {
            if (iIlil == 6) {
                iIlil--;
            }
            while (iM11121IL >= 0 && iM11121IL < iLil.m11121IL()) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = iIlil - i4;
                    if (Lil(iLil.ILil(i5, iM11121IL))) {
                        if (i2 < iL1Iii.m251L11I()) {
                            zM253lLi1LL = iL1Iii.m253lLi1LL(i2);
                            i2++;
                        } else {
                            zM253lLi1LL = false;
                        }
                        if (i != -1 && IL.m11127lLi1LL(i, i5, iM11121IL)) {
                            zM253lLi1LL = !zM253lLi1LL;
                        }
                        iLil.m11122iILLL1(i5, iM11121IL, zM253lLi1LL);
                    }
                }
                iM11121IL += i3;
            }
            i3 = -i3;
            iM11121IL += i3;
            iIlil -= 2;
        }
        if (i2 == iL1Iii.m251L11I()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i2 + IOUtils.DIR_SEPARATOR_UNIX + iL1Iii.m251L11I());
    }
}
