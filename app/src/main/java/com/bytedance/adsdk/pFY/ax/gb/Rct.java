package com.bytedance.adsdk.pFY.ax.gb;

import android.graphics.PointF;
import com.bytedance.adsdk.pFY.gb.pFY.YM;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Rct implements com.bytedance.adsdk.pFY.ax.pFY.ax {
    private final pFY Czi;
    private final pFY Ofk;
    private final Czi ax;
    private final pFY cHk;
    private final jK gb;
    private final pFY gq;
    private final pFY id;
    private final gq jK;
    private final Db<PointF, PointF> pFY;

    public Rct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return null;
    }

    public Rct(jK jKVar, Db<PointF, PointF> db, Czi czi, pFY pfy, gq gqVar, pFY pfy2, pFY pfy3, pFY pfy4, pFY pfy5) {
        this.gb = jKVar;
        this.pFY = db;
        this.ax = czi;
        this.gq = pfy;
        this.jK = gqVar;
        this.Ofk = pfy2;
        this.id = pfy3;
        this.cHk = pfy4;
        this.Czi = pfy5;
    }

    public pFY Czi() {
        return this.id;
    }

    public YM LQ() {
        return new YM(this);
    }

    public pFY Ofk() {
        return this.cHk;
    }

    public Czi ax() {
        return this.ax;
    }

    public pFY cHk() {
        return this.Ofk;
    }

    public jK gb() {
        return this.gb;
    }

    public pFY gq() {
        return this.gq;
    }

    public pFY id() {
        return this.Czi;
    }

    public gq jK() {
        return this.jK;
    }

    public Db<PointF, PointF> pFY() {
        return this.pFY;
    }
}
