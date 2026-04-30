package com.bytedance.adsdk.pFY.ax.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Rct implements ax {
    private final com.bytedance.adsdk.pFY.ax.gb.pFY ax;
    private final String gb;
    private final com.bytedance.adsdk.pFY.ax.gb.Rct gq;
    private final boolean jK;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY pFY;

    public String gb() {
        return this.gb;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY ax() {
        return this.ax;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.YM(idVar, gbVar, this);
    }

    public com.bytedance.adsdk.pFY.ax.gb.Rct gq() {
        return this.gq;
    }

    public boolean jK() {
        return this.jK;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY pFY() {
        return this.pFY;
    }

    public Rct(String str, com.bytedance.adsdk.pFY.ax.gb.pFY pfy, com.bytedance.adsdk.pFY.ax.gb.pFY pfy2, com.bytedance.adsdk.pFY.ax.gb.Rct rct, boolean z) {
        this.gb = str;
        this.pFY = pfy;
        this.ax = pfy2;
        this.gq = rct;
        this.jK = z;
    }
}
