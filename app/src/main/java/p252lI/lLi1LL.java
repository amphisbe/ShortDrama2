package p252lI;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.IL;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Map;
import p140ili.I1I;
import p140ili.iILLL1;

/* JADX INFO: renamed from: 丨lI.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class lLi1LL implements IL {
    public static ILil ILil(iILLL1 iilll1, int i, int i2, int i3) {
        p140ili.ILil iLilIL1Iii = iilll1.IL1Iii();
        if (iLilIL1Iii != null) {
            int iIlil = iLilIL1Iii.Ilil();
            int iM11121IL = iLilIL1Iii.m11121IL();
            int i4 = i3 << 1;
            int i5 = iIlil + i4;
            int i6 = i4 + iM11121IL;
            int iMax = Math.max(i, i5);
            int iMax2 = Math.max(i2, i6);
            int iMin = Math.min(iMax / i5, iMax2 / i6);
            int i7 = (iMax - (iIlil * iMin)) / 2;
            int i8 = (iMax2 - (iM11121IL * iMin)) / 2;
            ILil iLil = new ILil(iMax, iMax2);
            int i9 = 0;
            while (i9 < iM11121IL) {
                int i10 = 0;
                int i11 = i7;
                while (i10 < iIlil) {
                    if (iLilIL1Iii.ILil(i10, i9) == 1) {
                        iLil.m259il(i11, i8, iMin, iMin);
                    }
                    i10++;
                    i11 += iMin;
                }
                i9++;
                i8 += iMin;
            }
            return iLil;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (!str.isEmpty()) {
            if (barcodeFormat == BarcodeFormat.QR_CODE) {
                if (i >= 0 && i2 >= 0) {
                    ErrorCorrectionLevel errorCorrectionLevelValueOf = ErrorCorrectionLevel.L;
                    int i3 = 4;
                    if (map != null) {
                        EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
                        if (map.containsKey(encodeHintType)) {
                            errorCorrectionLevelValueOf = ErrorCorrectionLevel.valueOf(map.get(encodeHintType).toString());
                        }
                        EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
                        if (map.containsKey(encodeHintType2)) {
                            i3 = Integer.parseInt(map.get(encodeHintType2).toString());
                        }
                    }
                    return ILil(I1I.m11109ILl(str, errorCorrectionLevelValueOf, map), i, i2, i3);
                }
                throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
            }
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(barcodeFormat)));
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
