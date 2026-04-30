package com.bytedance.adsdk.pFY.gb.pFY;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Rct extends Czi<com.bytedance.adsdk.pFY.Czi.ax> {
    private final com.bytedance.adsdk.pFY.Czi.ax gq;

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.pFY.Czi.ax gb(com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.Czi.ax> gbVar, float f) {
        com.bytedance.adsdk.pFY.Czi.ax axVar;
        com.bytedance.adsdk.pFY.Czi.ax axVar2 = gbVar.gb;
        if (axVar2 == null || (axVar = gbVar.pFY) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.bytedance.adsdk.pFY.Czi.ax axVar3 = axVar2;
        com.bytedance.adsdk.pFY.Czi.ax axVar4 = axVar;
        if (this.ax == null) {
            this.gq.gb(com.bytedance.adsdk.pFY.cHk.jK.gb(axVar3.gb(), axVar4.gb(), f), com.bytedance.adsdk.pFY.cHk.jK.gb(axVar3.pFY(), axVar4.pFY(), f));
            return this.gq;
        }
        gbVar.Czi.getClass();
        gq();
        Ofk();
        throw null;
    }

    public Rct(List<com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.Czi.ax>> list) {
        super(list);
        this.gq = new com.bytedance.adsdk.pFY.Czi.ax();
    }
}
