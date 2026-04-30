package com.bytedance.adsdk.pFY.ax.gb;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class jK implements Db<PointF, PointF> {
    private final List<com.bytedance.adsdk.pFY.Czi.gb<PointF>> gb;

    @Override // com.bytedance.adsdk.pFY.ax.gb.Db
    public List<com.bytedance.adsdk.pFY.Czi.gb<PointF>> ax() {
        return this.gb;
    }

    @Override // com.bytedance.adsdk.pFY.ax.gb.Db
    public com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gb() {
        return this.gb.get(0).jK() ? new com.bytedance.adsdk.pFY.gb.pFY.Is(this.gb) : new com.bytedance.adsdk.pFY.gb.pFY.LQ(this.gb);
    }

    @Override // com.bytedance.adsdk.pFY.ax.gb.Db
    public boolean pFY() {
        return this.gb.size() == 1 && this.gb.get(0).jK();
    }

    public jK(List<com.bytedance.adsdk.pFY.Czi.gb<PointF>> list) {
        this.gb = list;
    }
}
