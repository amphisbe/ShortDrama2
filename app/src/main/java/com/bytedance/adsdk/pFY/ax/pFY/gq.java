package com.bytedance.adsdk.pFY.ax.pFY;

import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq {
    private final float[] gb;
    private final int[] pFY;

    public float[] gb() {
        return this.gb;
    }

    public int ax() {
        return this.pFY.length;
    }

    public void gb(gq gqVar, gq gqVar2, float f) {
        if (gqVar.pFY.length == gqVar2.pFY.length) {
            for (int i = 0; i < gqVar.pFY.length; i++) {
                this.gb[i] = com.bytedance.adsdk.pFY.cHk.jK.gb(gqVar.gb[i], gqVar2.gb[i], f);
                this.pFY[i] = com.bytedance.adsdk.pFY.cHk.pFY.gb(f, gqVar.pFY[i], gqVar2.pFY[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + gqVar.pFY.length + " vs " + gqVar2.pFY.length + ")");
    }

    public int[] pFY() {
        return this.pFY;
    }

    public gq(float[] fArr, int[] iArr) {
        this.gb = fArr;
        this.pFY = iArr;
    }

    public gq gb(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = gb(fArr[i]);
        }
        return new gq(fArr, iArr);
    }

    private int gb(float f) {
        int iBinarySearch = Arrays.binarySearch(this.gb, f);
        if (iBinarySearch >= 0) {
            return this.pFY[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        if (i == 0) {
            return this.pFY[0];
        }
        int[] iArr = this.pFY;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.gb;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return com.bytedance.adsdk.pFY.cHk.pFY.gb((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }
}
