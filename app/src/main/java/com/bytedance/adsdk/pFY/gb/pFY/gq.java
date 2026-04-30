package com.bytedance.adsdk.pFY.gb.pFY;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gq extends Czi<Float> {
    public float ax(com.bytedance.adsdk.pFY.Czi.gb<Float> gbVar, float f) {
        if (gbVar.gb == null || gbVar.pFY == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.ax == null) {
            return com.bytedance.adsdk.pFY.cHk.jK.gb(gbVar.cHk(), gbVar.Czi(), f);
        }
        gbVar.Czi.getClass();
        gq();
        Ofk();
        throw null;
    }

    public gq(List<com.bytedance.adsdk.pFY.Czi.gb<Float>> list) {
        super(list);
    }

    public float id() {
        return ax(ax(), jK());
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public Float gb(com.bytedance.adsdk.pFY.Czi.gb<Float> gbVar, float f) {
        return Float.valueOf(ax(gbVar, f));
    }
}
