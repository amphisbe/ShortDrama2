package IlLLII1I;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.IL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import lI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1Iii implements IL {
    public static ILil ILil(String str, BarcodeFormat barcodeFormat, int i, int i2, Charset charset, int i3, int i4) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return I1I(iILLL1.m12850IL(str.getBytes(charset), i3, i4), i, i2);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i3 = 0;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.CHARACTER_SET;
            if (map.containsKey(encodeHintType)) {
                charsetForName = Charset.forName(map.get(encodeHintType).toString());
            }
            EncodeHintType encodeHintType2 = EncodeHintType.ERROR_CORRECTION;
            i = map.containsKey(encodeHintType2) ? Integer.parseInt(map.get(encodeHintType2).toString()) : 33;
            EncodeHintType encodeHintType3 = EncodeHintType.AZTEC_LAYERS;
            if (map.containsKey(encodeHintType3)) {
                i3 = Integer.parseInt(map.get(encodeHintType3).toString());
            }
        }
        return ILil(str, barcodeFormat, i, i2, charsetForName, i, i3);
    }

    public static ILil I1I(lI.IL il2, int i, int i2) {
        ILil iLilIL1Iii = il2.IL1Iii();
        if (iLilIL1Iii != null) {
            int iM258lLi1LL = iLilIL1Iii.m258lLi1LL();
            int iIlil = iLilIL1Iii.Ilil();
            int iMax = Math.max(i, iM258lLi1LL);
            int iMax2 = Math.max(i2, iIlil);
            int iMin = Math.min(iMax / iM258lLi1LL, iMax2 / iIlil);
            int i3 = (iMax - (iM258lLi1LL * iMin)) / 2;
            int i4 = (iMax2 - (iIlil * iMin)) / 2;
            ILil iLil = new ILil(iMax, iMax2);
            int i5 = 0;
            while (i5 < iIlil) {
                int i6 = 0;
                int i7 = i3;
                while (i6 < iM258lLi1LL) {
                    if (iLilIL1Iii.m255IL(i6, i5)) {
                        iLil.m259il(i7, i4, iMin, iMin);
                    }
                    i6++;
                    i7 += iMin;
                }
                i5++;
                i4 += iMin;
            }
            return iLil;
        }
        throw new IllegalStateException();
    }
}
