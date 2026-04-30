package com.bytedance.adsdk.pFY.ax.pFY;

import android.graphics.PointF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class LQ implements ax {
    private final com.bytedance.adsdk.pFY.ax.gb.pFY Czi;
    private final boolean Is;
    private final boolean LQ;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY Ofk;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY ax;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY cHk;
    private final String gb;
    private final com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> gq;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY id;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY jK;
    private final gb pFY;

    public String gb() {
        return this.gb;
    }

    public enum gb {
        STAR(1),
        POLYGON(2);

        private final int ax;

        gb(int i) {
            this.ax = i;
        }

        public static gb gb(int i) {
            for (gb gbVar : values()) {
                if (gbVar.ax == i) {
                    return gbVar;
                }
            }
            return null;
        }
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY Czi() {
        return this.Czi;
    }

    public boolean Is() {
        return this.Is;
    }

    public boolean LQ() {
        return this.LQ;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY Ofk() {
        return this.Ofk;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY ax() {
        return this.ax;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY cHk() {
        return this.cHk;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.pn(idVar, gbVar, this);
    }

    public com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> gq() {
        return this.gq;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY id() {
        return this.id;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY jK() {
        return this.jK;
    }

    public gb pFY() {
        return this.pFY;
    }

    public LQ(String str, gb gbVar, com.bytedance.adsdk.pFY.ax.gb.pFY pfy, com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> db, com.bytedance.adsdk.pFY.ax.gb.pFY pfy2, com.bytedance.adsdk.pFY.ax.gb.pFY pfy3, com.bytedance.adsdk.pFY.ax.gb.pFY pfy4, com.bytedance.adsdk.pFY.ax.gb.pFY pfy5, com.bytedance.adsdk.pFY.ax.gb.pFY pfy6, boolean z, boolean z2) {
        this.gb = str;
        this.pFY = gbVar;
        this.ax = pfy;
        this.gq = db;
        this.jK = pfy2;
        this.cHk = pfy3;
        this.Czi = pfy4;
        this.Ofk = pfy5;
        this.id = pfy6;
        this.LQ = z;
        this.Is = z2;
    }
}
