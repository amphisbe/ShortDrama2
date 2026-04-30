package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class TTImage {
    private final String ax;
    private final int gb;
    private double gq;
    private final int pFY;

    public TTImage(int i, int i2, String str, double d) {
        this.gb = i;
        this.pFY = i2;
        this.ax = str;
        this.gq = d;
    }

    public double getDuration() {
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

    public boolean isValid() {
        String str;
        return this.gb > 0 && this.pFY > 0 && (str = this.ax) != null && str.length() > 0;
    }

    public TTImage(int i, int i2, String str) {
        this(i, i2, str, 0.0d);
    }
}
