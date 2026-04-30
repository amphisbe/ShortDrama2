package com.bytedance.adsdk.pFY.gb.pFY;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LQ extends Czi<PointF> {
    private id Czi;
    private final PathMeasure cHk;
    private final PointF gq;
    private final float[] jK;

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public PointF gb(com.bytedance.adsdk.pFY.Czi.gb<PointF> gbVar, float f) {
        id idVar = (id) gbVar;
        Path pathPFY = idVar.pFY();
        if (pathPFY == null) {
            return gbVar.gb;
        }
        if (this.ax != null) {
            idVar.Czi.getClass();
            gq();
            Ofk();
            throw null;
        }
        if (this.Czi != idVar) {
            this.cHk.setPath(pathPFY, false);
            this.Czi = idVar;
        }
        PathMeasure pathMeasure = this.cHk;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.jK, null);
        PointF pointF = this.gq;
        float[] fArr = this.jK;
        pointF.set(fArr[0], fArr[1]);
        return this.gq;
    }

    public LQ(List<? extends com.bytedance.adsdk.pFY.Czi.gb<PointF>> list) {
        super(list);
        this.gq = new PointF();
        this.jK = new float[2];
        this.cHk = new PathMeasure();
    }
}
