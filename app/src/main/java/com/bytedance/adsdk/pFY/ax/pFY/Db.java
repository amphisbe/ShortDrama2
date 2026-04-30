package com.bytedance.adsdk.pFY.ax.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Db implements ax {
    private final String gb;
    private final com.bytedance.adsdk.pFY.ax.gb.Db<Float, Float> pFY;

    public String gb() {
        return this.gb;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.ZMn(idVar, gbVar, this);
    }

    public com.bytedance.adsdk.pFY.ax.gb.Db<Float, Float> pFY() {
        return this.pFY;
    }

    public Db(String str, com.bytedance.adsdk.pFY.ax.gb.Db<Float, Float> db) {
        this.gb = str;
        this.pFY = db;
    }
}
