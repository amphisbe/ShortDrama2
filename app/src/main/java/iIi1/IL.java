package iIi1;

/* JADX INFO: renamed from: iIi1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL {
    public static int I1I(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fIL1Iii = IL1Iii(((i >> 16) & 255) / 255.0f);
        float fIL1Iii2 = IL1Iii(((i >> 8) & 255) / 255.0f);
        float fIL1Iii3 = IL1Iii((i & 255) / 255.0f);
        float fIL1Iii4 = IL1Iii(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float fIL1Iii5 = fIL1Iii2 + ((IL1Iii(((i2 >> 8) & 255) / 255.0f) - fIL1Iii2) * f);
        float fIL1Iii6 = fIL1Iii3 + (f * (IL1Iii((i2 & 255) / 255.0f) - fIL1Iii3));
        return (Math.round(ILil(fIL1Iii + ((fIL1Iii4 - fIL1Iii) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(ILil(fIL1Iii5) * 255.0f) << 8) | Math.round(ILil(fIL1Iii6) * 255.0f);
    }

    public static float IL1Iii(float f) {
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float ILil(float f) {
        if (f <= 0.0031308f) {
            return f * 12.92f;
        }
        return (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }
}
