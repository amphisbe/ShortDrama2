package p173llL1ii;

import android.graphics.Color;
import iIi1.AbstractC3359il;
import java.util.Arrays;
import java.util.List;
import p014ILl.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLI1 implements L11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31698IL1Iii;

    public static float[] Ilil(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            float f = i2 < fArr.length ? fArr[i2] : Float.NaN;
            float f2 = i3 < fArr2.length ? fArr2[i3] : Float.NaN;
            if (Float.isNaN(f2) || f < f2) {
                fArr3[i4] = f;
                i2++;
            } else if (Float.isNaN(f) || f2 < f) {
                fArr3[i4] = f2;
                i3++;
            } else {
                fArr3[i4] = f;
                i2++;
                i3++;
                i++;
            }
        }
        return i == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i);
    }

    public final int I1I(float f, float f2, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f == fArr[0]) {
            return iArr[0];
        }
        for (int i = 1; i < fArr.length; i++) {
            float f3 = fArr[i];
            if (f3 >= f || i == fArr.length - 1) {
                int i2 = i - 1;
                float f4 = fArr[i2];
                float f5 = (f - f4) / (f3 - f4);
                int i3 = iArr[i];
                int i4 = iArr[i2];
                return Color.argb((int) (f2 * 255.0f), AbstractC3359il.m10144il(Color.red(i4), Color.red(i3), f5), AbstractC3359il.m10144il(Color.green(i4), Color.green(i3), f5), AbstractC3359il.m10144il(Color.blue(i4), Color.blue(i3), f5));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int m13684IL(float f, int i, float[] fArr, float[] fArr2) {
        float fM10141L11I;
        if (fArr2.length < 2 || f <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
        }
        for (int i2 = 1; i2 < fArr.length; i2++) {
            float f2 = fArr[i2];
            if (f2 >= f || i2 == fArr.length - 1) {
                if (f2 <= f) {
                    fM10141L11I = fArr2[i2];
                } else {
                    int i3 = i2 - 1;
                    float f3 = fArr[i3];
                    fM10141L11I = AbstractC3359il.m10141L11I(fArr2[i3], fArr2[i2], (f - f3) / (f2 - f3));
                }
                return Color.argb((int) (fM10141L11I * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    public final IL ILil(IL il2, List list) {
        int i = this.f31698IL1Iii * 4;
        if (list.size() <= i) {
            return il2;
        }
        float[] fArrILil = il2.ILil();
        int[] iArrIL1Iii = il2.IL1Iii();
        int size = (list.size() - i) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i2 = 0;
        while (i < list.size()) {
            if (i % 2 == 0) {
                fArr[i2] = ((Float) list.get(i)).floatValue();
            } else {
                fArr2[i2] = ((Float) list.get(i)).floatValue();
                i2++;
            }
            i++;
        }
        float[] fArrIlil = Ilil(il2.ILil(), fArr);
        int length = fArrIlil.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            float f = fArrIlil[i3];
            int iBinarySearch = Arrays.binarySearch(fArrILil, f);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i3] = I1I(f, fArr2[iBinarySearch2], fArrILil, iArrIL1Iii);
            } else {
                iArr[i3] = m13684IL(f, iArrIL1Iii[iBinarySearch], fArr, fArr2);
            }
        }
        return new IL(fArrIlil, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    @Override // p173llL1ii.L11
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p014ILl.IL IL1Iii(com.airbnb.lottie.parser.moshi.JsonReader r18, float r19) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p173llL1ii.LlLI1.IL1Iii(com.airbnb.lottie.parser.moshi.JsonReader, float):IL丨丨l.I丨L");
    }

    public LlLI1(int i) {
        this.f31698IL1Iii = i;
    }
}
