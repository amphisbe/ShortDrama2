package com.bytedance.adsdk.pFY.gb.pFY;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class id extends com.bytedance.adsdk.pFY.Czi.gb<PointF> {
    private final com.bytedance.adsdk.pFY.Czi.gb<PointF> Is;
    private Path LQ;

    public id(com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.Czi.gb<PointF> gbVar) {
        super(czi, gbVar.gb, gbVar.pFY, gbVar.ax, gbVar.gq, gbVar.jK, gbVar.cHk, gbVar.Czi);
        this.Is = gbVar;
        gb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void gb() {
        T t;
        T t2;
        T t3 = this.pFY;
        boolean z = (t3 == 0 || (t2 = this.gb) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.gb;
        if (t4 == 0 || (t = this.pFY) == 0 || z) {
            return;
        }
        com.bytedance.adsdk.pFY.Czi.gb<PointF> gbVar = this.Is;
        this.LQ = com.bytedance.adsdk.pFY.cHk.cHk.gb((PointF) t4, (PointF) t, gbVar.Ofk, gbVar.id);
    }

    public Path pFY() {
        return this.LQ;
    }
}
