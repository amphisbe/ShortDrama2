package com.bytedance.adsdk.pFY.gb.pFY;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends Czi<Integer> {
    public int ax(com.bytedance.adsdk.pFY.Czi.gb<Integer> gbVar, float f) {
        if (gbVar.gb == null || gbVar.pFY == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.ax == null) {
            return com.bytedance.adsdk.pFY.cHk.pFY.gb(com.bytedance.adsdk.pFY.cHk.jK.pFY(f, 0.0f, 1.0f), gbVar.gb.intValue(), gbVar.pFY.intValue());
        }
        gbVar.Czi.getClass();
        gq();
        Ofk();
        throw null;
    }

    public pFY(List<com.bytedance.adsdk.pFY.Czi.gb<Integer>> list) {
        super(list);
    }

    public int id() {
        return ax(ax(), jK());
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public Integer gb(com.bytedance.adsdk.pFY.Czi.gb<Integer> gbVar, float f) {
        return Integer.valueOf(ax(gbVar, f));
    }
}
