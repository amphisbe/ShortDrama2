package com.bytedance.adsdk.pFY.gb.pFY;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class jK extends Czi<com.bytedance.adsdk.pFY.ax.pFY.gq> {
    private final com.bytedance.adsdk.pFY.ax.pFY.gq gq;

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.pFY.ax.pFY.gq gb(com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.ax.pFY.gq> gbVar, float f) {
        this.gq.gb(gbVar.gb, gbVar.pFY, f);
        return this.gq;
    }

    public jK(List<com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.ax.pFY.gq>> list) {
        super(list);
        com.bytedance.adsdk.pFY.ax.pFY.gq gqVar = list.get(0).gb;
        int iAx = gqVar != null ? gqVar.ax() : 0;
        this.gq = new com.bytedance.adsdk.pFY.ax.pFY.gq(new float[iAx], new int[iAx]);
    }
}
