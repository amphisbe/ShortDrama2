package p215L1;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import java.util.Map;

/* JADX INFO: renamed from: 丨L1.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class iILLL1 extends Lil {
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m15762lLi1LL(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) != 0) {
                i3 = 2;
            }
            iArr[i2] = i3;
        }
    }

    @Override // p215L1.Lil, com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (barcodeFormat == BarcodeFormat.CODE_39) {
            return super.IL1Iii(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(String.valueOf(barcodeFormat)));
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m15761iILLL1(java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p215L1.iILLL1.m15761iILLL1(java.lang.String):java.lang.String");
    }

    @Override // p215L1.Lil
    public boolean[] I1I(String str) {
        int length = str.length();
        if (length <= 80) {
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i)) < 0) {
                    str = m15761iILLL1(str);
                    length = str.length();
                    if (length > 80) {
                        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length + " (extended full ASCII mode)");
                    }
                } else {
                    i++;
                }
            }
            int[] iArr = new int[9];
            int i2 = length + 25;
            for (int i3 = 0; i3 < length; i3++) {
                m15762lLi1LL(lLi1LL.f33368IL1Iii["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i3))], iArr);
                for (int i4 = 0; i4 < 9; i4++) {
                    i2 += iArr[i4];
                }
            }
            boolean[] zArr = new boolean[i2];
            m15762lLi1LL(148, iArr);
            int iILil = Lil.ILil(zArr, 0, iArr, true);
            int[] iArr2 = {1};
            int iILil2 = iILil + Lil.ILil(zArr, iILil, iArr2, false);
            for (int i5 = 0; i5 < length; i5++) {
                m15762lLi1LL(lLi1LL.f33368IL1Iii["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i5))], iArr);
                int iILil3 = iILil2 + Lil.ILil(zArr, iILil2, iArr, true);
                iILil2 = iILil3 + Lil.ILil(zArr, iILil3, iArr2, false);
            }
            m15762lLi1LL(148, iArr);
            Lil.ILil(zArr, iILil2, iArr, true);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
    }
}
