package com.bytedance.adsdk.pFY.gb.pFY;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Is extends Czi<PointF> {
    private final PointF gq;

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public PointF gb(com.bytedance.adsdk.pFY.Czi.gb<PointF> gbVar, float f) {
        return gb(gbVar, f, f, f);
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public PointF gb(com.bytedance.adsdk.pFY.Czi.gb<PointF> gbVar, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2 = gbVar.gb;
        if (pointF2 == null || (pointF = gbVar.pFY) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = pointF2;
        PointF pointF4 = pointF;
        if (this.ax != null) {
            gbVar.Czi.getClass();
            gq();
            Ofk();
            throw null;
        }
        PointF pointF5 = this.gq;
        float f4 = pointF3.x;
        float f5 = f4 + (f2 * (pointF4.x - f4));
        float f6 = pointF3.y;
        pointF5.set(f5, f6 + (f3 * (pointF4.y - f6)));
        return this.gq;
    }

    public Is(List<com.bytedance.adsdk.pFY.Czi.gb<PointF>> list) {
        super(list);
        this.gq = new PointF();
    }
}
