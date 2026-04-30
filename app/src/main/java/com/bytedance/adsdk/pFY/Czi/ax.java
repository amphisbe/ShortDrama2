package com.bytedance.adsdk.pFY.Czi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax {
    private float gb;
    private float pFY;

    public ax(float f, float f2) {
        this.gb = f;
        this.pFY = f2;
    }

    public float gb() {
        return this.gb;
    }

    public float pFY() {
        return this.pFY;
    }

    public void gb(float f, float f2) {
        this.gb = f;
        this.pFY = f2;
    }

    public boolean pFY(float f, float f2) {
        return this.gb == f && this.pFY == f2;
    }

    public String toString() {
        return gb() + "x" + pFY();
    }

    public ax() {
        this(1.0f, 1.0f);
    }
}
