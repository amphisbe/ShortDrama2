package com.bytedance.adsdk.pFY.cHk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY {
    private static float gb(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int gb(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fPFY = pFY(((i >> 16) & 255) / 255.0f);
        float fPFY2 = pFY(((i >> 8) & 255) / 255.0f);
        float fPFY3 = pFY((i & 255) / 255.0f);
        float fPFY4 = pFY(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float fPFY5 = fPFY2 + ((pFY(((i2 >> 8) & 255) / 255.0f) - fPFY2) * f);
        float fPFY6 = fPFY3 + (f * (pFY((i2 & 255) / 255.0f) - fPFY3));
        return (Math.round(gb(fPFY + ((fPFY4 - fPFY) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(gb(fPFY5) * 255.0f) << 8) | Math.round(gb(fPFY6) * 255.0f);
    }

    private static float pFY(float f) {
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }
}
