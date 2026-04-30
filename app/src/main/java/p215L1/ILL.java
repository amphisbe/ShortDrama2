package p215L1;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILL extends lIlii {
    @Override // p215L1.Lil, com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.IL1Iii(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // p215L1.Lil
    public boolean[] I1I(String str) {
        int length = str.length();
        if (length != 12) {
            if (length == 13) {
                try {
                    if (!llL1ii.IL1Iii(str)) {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            } else {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
            }
        } else {
            try {
                str = str + llL1ii.ILil(str);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        }
        int i = AbstractC3791il.f19624lLi1LL[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iILil = Lil.ILil(zArr, 0, llL1ii.f33365IL1Iii, true);
        for (int i2 = 1; i2 <= 6; i2++) {
            int iDigit = Character.digit(str.charAt(i2), 10);
            if (((i >> (6 - i2)) & 1) == 1) {
                iDigit += 10;
            }
            iILil += Lil.ILil(zArr, iILil, llL1ii.f33367Ilil[iDigit], false);
        }
        int iILil2 = iILil + Lil.ILil(zArr, iILil, llL1ii.f33366ILil, false);
        for (int i3 = 7; i3 <= 12; i3++) {
            iILil2 += Lil.ILil(zArr, iILil2, llL1ii.f19623IL[Character.digit(str.charAt(i3), 10)], true);
        }
        Lil.ILil(zArr, iILil2, llL1ii.f33365IL1Iii, true);
        return zArr;
    }
}
