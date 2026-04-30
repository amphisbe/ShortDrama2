package com.bytedance.adsdk.pFY.ax.pFY;

import android.graphics.PointF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY implements ax {
    private final com.bytedance.adsdk.pFY.ax.gb.cHk ax;
    private final String gb;
    private final boolean gq;
    private final boolean jK;
    private final com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> pFY;

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.cHk(idVar, gbVar, this);
    }

    public com.bytedance.adsdk.pFY.ax.gb.cHk ax() {
        return this.ax;
    }

    public String gb() {
        return this.gb;
    }

    public boolean gq() {
        return this.gq;
    }

    public boolean jK() {
        return this.jK;
    }

    public com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> pFY() {
        return this.pFY;
    }

    public pFY(String str, com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> db, com.bytedance.adsdk.pFY.ax.gb.cHk chk, boolean z, boolean z2) {
        this.gb = str;
        this.pFY = db;
        this.ax = chk;
        this.gq = z;
        this.jK = z2;
    }
}
