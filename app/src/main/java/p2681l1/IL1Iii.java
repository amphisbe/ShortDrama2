package p2681l1;

import II.I1I;
import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.IL;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.encoder.Compaction;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1Iii implements IL {
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static byte[][] m17023IL(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static ILil ILil(byte[][] bArr, int i) {
        int i2 = i * 2;
        ILil iLil = new ILil(bArr[0].length + i2, bArr.length + i2);
        iLil.ILil();
        int iIlil = (iLil.Ilil() - i) - 1;
        int i3 = 0;
        while (i3 < bArr.length) {
            byte[] bArr2 = bArr[i3];
            for (int i4 = 0; i4 < bArr[0].length; i4++) {
                if (bArr2[i4] == 1) {
                    iLil.m256L11I(i4 + i, iIlil);
                }
            }
            i3++;
            iIlil--;
        }
        return iLil;
    }

    @Override // com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (barcodeFormat != BarcodeFormat.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(barcodeFormat)));
        }
        I1I i1i = new I1I();
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.PDF417_COMPACT;
            if (map.containsKey(encodeHintType)) {
                i1i.m199IiL(Boolean.valueOf(map.get(encodeHintType).toString()).booleanValue());
            }
            EncodeHintType encodeHintType2 = EncodeHintType.PDF417_COMPACTION;
            if (map.containsKey(encodeHintType2)) {
                i1i.m200L11I(Compaction.valueOf(map.get(encodeHintType2).toString()));
            }
            EncodeHintType encodeHintType3 = EncodeHintType.PDF417_DIMENSIONS;
            if (map.containsKey(encodeHintType3)) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(map.get(encodeHintType3));
                throw null;
            }
            EncodeHintType encodeHintType4 = EncodeHintType.MARGIN;
            i = map.containsKey(encodeHintType4) ? Integer.parseInt(map.get(encodeHintType4).toString()) : 30;
            EncodeHintType encodeHintType5 = EncodeHintType.ERROR_CORRECTION;
            i = map.containsKey(encodeHintType5) ? Integer.parseInt(map.get(encodeHintType5).toString()) : 2;
            EncodeHintType encodeHintType6 = EncodeHintType.CHARACTER_SET;
            if (map.containsKey(encodeHintType6)) {
                i1i.m202il(Charset.forName(map.get(encodeHintType6).toString()));
            }
        }
        return I1I(i1i, str, i, i, i2, i);
    }

    public static ILil I1I(I1I i1i, String str, int i, int i2, int i3, int i4) throws WriterException {
        boolean z;
        boolean z2;
        boolean z3;
        i1i.Ilil(str, i);
        byte[][] bArrILil = i1i.m201lLi1LL().ILil(1, 4);
        if (i3 > i2) {
            z = true;
        } else {
            z = false;
        }
        if (bArrILil[0].length < bArrILil.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            bArrILil = m17023IL(bArrILil);
            z3 = true;
        } else {
            z3 = false;
        }
        int length = i2 / bArrILil[0].length;
        int length2 = i3 / bArrILil.length;
        if (length >= length2) {
            length = length2;
        }
        if (length > 1) {
            byte[][] bArrILil2 = i1i.m201lLi1LL().ILil(length, length << 2);
            if (z3) {
                bArrILil2 = m17023IL(bArrILil2);
            }
            return ILil(bArrILil2, i4);
        }
        return ILil(bArrILil, i4);
    }
}
