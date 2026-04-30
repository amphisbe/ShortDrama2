package p215L1;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import java.util.Map;

/* JADX INFO: renamed from: 丨L1.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class lIiI extends Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final int[] f33362IL1Iii = {1, 1, 1, 1};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int[] f33363ILil = {3, 1, 1};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final int[][] f33361I1I = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // p215L1.Lil, com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (barcodeFormat == BarcodeFormat.ITF) {
            return super.IL1Iii(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // p215L1.Lil
    public boolean[] I1I(String str) {
        int length = str.length();
        if (length % 2 == 0) {
            if (length <= 80) {
                boolean[] zArr = new boolean[(length * 9) + 9];
                int iILil = Lil.ILil(zArr, 0, f33362IL1Iii, true);
                for (int i = 0; i < length; i += 2) {
                    int iDigit = Character.digit(str.charAt(i), 10);
                    int iDigit2 = Character.digit(str.charAt(i + 1), 10);
                    int[] iArr = new int[10];
                    for (int i2 = 0; i2 < 5; i2++) {
                        int i3 = i2 * 2;
                        int[][] iArr2 = f33361I1I;
                        iArr[i3] = iArr2[iDigit][i2];
                        iArr[i3 + 1] = iArr2[iDigit2][i2];
                    }
                    iILil += Lil.ILil(zArr, iILil, iArr, true);
                }
                Lil.ILil(zArr, iILil, f33363ILil, true);
                return zArr;
            }
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        throw new IllegalArgumentException("The length of the input should be even");
    }
}
