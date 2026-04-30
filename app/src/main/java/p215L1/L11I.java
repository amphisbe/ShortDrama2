package p215L1;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import java.util.Map;

/* JADX INFO: renamed from: 丨L1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class L11I extends Lil {
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    private static void m15758IiL(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) == 0) {
                i3 = 0;
            }
            iArr[i2] = i3;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m15760lLi1LL(boolean[] zArr, int i, int[] iArr) {
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i + 1;
            zArr[i] = iArr[i2] != 0;
            i2++;
            i = i3;
        }
        return 9;
    }

    @Override // p215L1.Lil, com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (barcodeFormat == BarcodeFormat.CODE_93) {
            return super.IL1Iii(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(barcodeFormat)));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m15759iILLL1(String str, int i) {
        int iIndexOf = 0;
        int i2 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i2;
            i2++;
            if (i2 > i) {
                i2 = 1;
            }
        }
        return iIndexOf % 47;
    }

    @Override // p215L1.Lil
    public boolean[] I1I(String str) {
        int length = str.length();
        if (length <= 80) {
            int[] iArr = new int[9];
            int length2 = ((str.length() + 4) * 9) + 1;
            m15758IiL(IiL.f33359ILil[47], iArr);
            boolean[] zArr = new boolean[length2];
            int iM15760lLi1LL = m15760lLi1LL(zArr, 0, iArr);
            for (int i = 0; i < length; i++) {
                m15758IiL(IiL.f33359ILil["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i))], iArr);
                iM15760lLi1LL += m15760lLi1LL(zArr, iM15760lLi1LL, iArr);
            }
            int iM15759iILLL1 = m15759iILLL1(str, 20);
            int[] iArr2 = IiL.f33359ILil;
            m15758IiL(iArr2[iM15759iILLL1], iArr);
            int iM15760lLi1LL2 = iM15760lLi1LL + m15760lLi1LL(zArr, iM15760lLi1LL, iArr);
            m15758IiL(iArr2[m15759iILLL1(str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iM15759iILLL1), 15)], iArr);
            int iM15760lLi1LL3 = iM15760lLi1LL2 + m15760lLi1LL(zArr, iM15760lLi1LL2, iArr);
            m15758IiL(iArr2[47], iArr);
            zArr[iM15760lLi1LL3 + m15760lLi1LL(zArr, iM15760lLi1LL3, iArr)] = true;
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
    }
}
