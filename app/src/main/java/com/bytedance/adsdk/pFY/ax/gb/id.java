package com.bytedance.adsdk.pFY.ax.gb;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class id implements Db<PointF, PointF> {
    private final pFY gb;
    private final pFY pFY;

    @Override // com.bytedance.adsdk.pFY.ax.gb.Db
    public List<com.bytedance.adsdk.pFY.Czi.gb<PointF>> ax() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.bytedance.adsdk.pFY.ax.gb.Db
    public com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gb() {
        return new com.bytedance.adsdk.pFY.gb.pFY.pn(this.gb.gb(), this.pFY.gb());
    }

    @Override // com.bytedance.adsdk.pFY.ax.gb.Db
    public boolean pFY() {
        return this.gb.pFY() && this.pFY.pFY();
    }

    public id(pFY pfy, pFY pfy2) {
        this.gb = pfy;
        this.pFY = pfy2;
    }
}
