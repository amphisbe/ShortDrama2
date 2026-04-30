package com.bytedance.sdk.openadsdk.api.nativeAd;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class PAGImageItem {
    private final String ax;
    private final int gb;
    private float gq;
    private final int pFY;

    public PAGImageItem(int i, int i2, String str, float f) {
        this.gb = i;
        this.pFY = i2;
        this.ax = str;
        this.gq = f;
    }

    public float getDuration() {
        return this.gq;
    }

    public int getHeight() {
        return this.gb;
    }

    public String getImageUrl() {
        return this.ax;
    }

    public int getWidth() {
        return this.pFY;
    }

    public PAGImageItem(int i, int i2, String str) {
        this(i, i2, str, 0.0f);
    }
}
