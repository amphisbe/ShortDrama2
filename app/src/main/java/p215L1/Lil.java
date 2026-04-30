package p215L1;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.IL;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class Lil implements IL {
    public static int ILil(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 : iArr) {
            int i4 = 0;
            while (i4 < i3) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += i3;
            z = !z;
        }
        return i2;
    }

    public static ILil Ilil(boolean[] zArr, int i, int i2, int i3) {
        int length = zArr.length;
        int i4 = i3 + length;
        int iMax = Math.max(i, i4);
        int iMax2 = Math.max(1, i2);
        int i5 = iMax / i4;
        int i6 = (iMax - (length * i5)) / 2;
        ILil iLil = new ILil(iMax, iMax2);
        int i7 = 0;
        while (i7 < length) {
            if (zArr[i7]) {
                iLil.m259il(i6, 0, i5, iMax2);
            }
            i7++;
            i6 += i5;
        }
        return iLil;
    }

    public abstract boolean[] I1I(String str);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int mo15757IL() {
        return 10;
    }

    @Override // com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (!str.isEmpty()) {
            if (i >= 0 && i2 >= 0) {
                int iMo15757IL = mo15757IL();
                if (map != null) {
                    EncodeHintType encodeHintType = EncodeHintType.MARGIN;
                    if (map.containsKey(encodeHintType)) {
                        iMo15757IL = Integer.parseInt(map.get(encodeHintType).toString());
                    }
                }
                return Ilil(I1I(str), i, i2, iMo15757IL);
            }
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i + 'x' + i2);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
