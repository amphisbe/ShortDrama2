package com.bytedance.adsdk.pFY.cHk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gq {
    private float gb;
    private int pFY;

    public void gb(float f) {
        float f2 = this.gb + f;
        this.gb = f2;
        int i = this.pFY + 1;
        this.pFY = i;
        if (i == Integer.MAX_VALUE) {
            this.gb = f2 / 2.0f;
            this.pFY = i / 2;
        }
    }
}
