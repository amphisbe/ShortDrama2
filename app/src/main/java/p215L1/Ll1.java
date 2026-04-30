package p215L1;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Map;

/* JADX INFO: renamed from: 丨L1.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class Ll1 extends lIlii {
    @Override // p215L1.Lil, com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (barcodeFormat == BarcodeFormat.EAN_8) {
            return super.IL1Iii(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // p215L1.Lil
    public boolean[] I1I(String str) {
        int length = str.length();
        if (length != 7) {
            if (length == 8) {
                try {
                    if (!llL1ii.IL1Iii(str)) {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            } else {
                throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
            }
        } else {
            try {
                str = str + llL1ii.ILil(str);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        }
        boolean[] zArr = new boolean[67];
        int iILil = Lil.ILil(zArr, 0, llL1ii.f33365IL1Iii, true);
        for (int i = 0; i <= 3; i++) {
            iILil += Lil.ILil(zArr, iILil, llL1ii.f19623IL[Character.digit(str.charAt(i), 10)], false);
        }
        int iILil2 = iILil + Lil.ILil(zArr, iILil, llL1ii.f33366ILil, false);
        for (int i2 = 4; i2 <= 7; i2++) {
            iILil2 += Lil.ILil(zArr, iILil2, llL1ii.f19623IL[Character.digit(str.charAt(i2), 10)], true);
        }
        Lil.ILil(zArr, iILil2, llL1ii.f33365IL1Iii, true);
        return zArr;
    }
}
