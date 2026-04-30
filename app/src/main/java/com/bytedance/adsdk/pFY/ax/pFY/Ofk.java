package com.bytedance.adsdk.pFY.ax.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Ofk {
    private final com.bytedance.adsdk.pFY.ax.gb.gq ax;
    private final gb gb;
    private final boolean gq;
    private final com.bytedance.adsdk.pFY.ax.gb.Ofk pFY;

    public enum gb {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public com.bytedance.adsdk.pFY.ax.gb.gq ax() {
        return this.ax;
    }

    public gb gb() {
        return this.gb;
    }

    public boolean gq() {
        return this.gq;
    }

    public com.bytedance.adsdk.pFY.ax.gb.Ofk pFY() {
        return this.pFY;
    }

    public Ofk(gb gbVar, com.bytedance.adsdk.pFY.ax.gb.Ofk ofk, com.bytedance.adsdk.pFY.ax.gb.gq gqVar, boolean z) {
        this.gb = gbVar;
        this.pFY = ofk;
        this.ax = gqVar;
        this.gq = z;
    }
}
