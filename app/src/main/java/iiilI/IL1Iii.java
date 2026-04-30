package iiilI;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.IL;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.util.Map;
import ll1i.AbstractC3676il;
import ll1i.ILL;
import ll1i.Ll1;
import ll1i.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL1Iii implements IL {
    public static ILil I1I(lLi1LL lli1ll, Ll1 ll1, int i, int i2) {
        boolean z;
        boolean z2;
        int iM13420IiL = ll1.m13420IiL();
        int iM13422iILLL1 = ll1.m13422iILLL1();
        p140ili.ILil iLil = new p140ili.ILil(ll1.m13423il(), ll1.m13421L11I());
        int i3 = 0;
        for (int i4 = 0; i4 < iM13422iILLL1; i4++) {
            if (i4 % ll1.f31468Ilil == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < ll1.m13423il(); i6++) {
                    if (i6 % 2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iLil.m11122iILLL1(i5, i3, z2);
                    i5++;
                }
                i3++;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < iM13420IiL; i8++) {
                if (i8 % ll1.f17322IL == 0) {
                    iLil.m11122iILLL1(i7, i3, true);
                    i7++;
                }
                iLil.m11122iILLL1(i7, i3, lli1ll.Ilil(i8, i4));
                int i9 = i7 + 1;
                int i10 = ll1.f17322IL;
                if (i8 % i10 == i10 - 1) {
                    if (i4 % 2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iLil.m11122iILLL1(i9, i3, z);
                    i7 += 2;
                } else {
                    i7 = i9;
                }
            }
            int i11 = i3 + 1;
            int i12 = ll1.f31468Ilil;
            if (i4 % i12 == i12 - 1) {
                int i13 = 0;
                for (int i14 = 0; i14 < ll1.m13423il(); i14++) {
                    iLil.m11122iILLL1(i13, i11, true);
                    i13++;
                }
                i3 += 2;
            } else {
                i3 = i11;
            }
        }
        return ILil(iLil, i, i2);
    }

    public static ILil ILil(p140ili.ILil iLil, int i, int i2) {
        ILil iLil2;
        int iIlil = iLil.Ilil();
        int iM11121IL = iLil.m11121IL();
        int iMax = Math.max(i, iIlil);
        int iMax2 = Math.max(i2, iM11121IL);
        int iMin = Math.min(iMax / iIlil, iMax2 / iM11121IL);
        int i3 = (iMax - (iIlil * iMin)) / 2;
        int i4 = (iMax2 - (iM11121IL * iMin)) / 2;
        if (i2 >= iM11121IL && i >= iIlil) {
            iLil2 = new ILil(i, i2);
        } else {
            iLil2 = new ILil(iIlil, iM11121IL);
            i3 = 0;
            i4 = 0;
        }
        iLil2.ILil();
        int i5 = 0;
        while (i5 < iM11121IL) {
            int i6 = i3;
            int i7 = 0;
            while (i7 < iIlil) {
                if (iLil.ILil(i7, i5) == 1) {
                    iLil2.m259il(i6, i4, iMin, iMin);
                }
                i7++;
                i6 += iMin;
            }
            i5++;
            i4 += iMin;
        }
        return iLil2;
    }

    @Override // com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (!str.isEmpty()) {
            if (barcodeFormat == BarcodeFormat.DATA_MATRIX) {
                if (i >= 0 && i2 >= 0) {
                    SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
                    if (map != null) {
                        SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map.get(EncodeHintType.DATA_MATRIX_SHAPE);
                        if (symbolShapeHint2 != null) {
                            symbolShapeHint = symbolShapeHint2;
                        }
                        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(map.get(EncodeHintType.MIN_SIZE));
                        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(map.get(EncodeHintType.MAX_SIZE));
                    }
                    String strILil = ILL.ILil(str, symbolShapeHint, null, null);
                    Ll1 ll1M13418Ll1 = Ll1.m13418Ll1(strILil.length(), symbolShapeHint, null, null, true);
                    lLi1LL lli1ll = new lLi1LL(AbstractC3676il.I1I(strILil, ll1M13418Ll1), ll1M13418Ll1.m13420IiL(), ll1M13418Ll1.m13422iILLL1());
                    lli1ll.m13437IiL();
                    return I1I(lli1ll, ll1M13418Ll1, i, i2);
                }
                throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + 'x' + i2);
            }
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat)));
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
