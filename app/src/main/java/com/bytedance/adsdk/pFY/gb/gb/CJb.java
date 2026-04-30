package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class CJb extends gb {
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> Czi;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> Ofk;
    private final boolean cHk;
    private final com.bytedance.adsdk.pFY.ax.ax.gb gq;
    private final String jK;

    @Override // com.bytedance.adsdk.pFY.gb.gb.gb, com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(Canvas canvas, Matrix matrix, int i) {
        if (this.cHk) {
            return;
        }
        this.pFY.setColor(((com.bytedance.adsdk.pFY.gb.pFY.pFY) this.Czi).id());
        com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> gbVar = this.Ofk;
        if (gbVar != null) {
            this.pFY.setColorFilter(gbVar.Czi());
        }
        super.gb(canvas, matrix, i);
    }

    public CJb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.fw fwVar) {
        super(idVar, gbVar, fwVar.Czi().gb(), fwVar.Ofk().gb(), fwVar.id(), fwVar.ax(), fwVar.gq(), fwVar.jK(), fwVar.cHk());
        this.gq = gbVar;
        this.jK = fwVar.gb();
        this.cHk = fwVar.LQ();
        com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVarGb = fwVar.pFY().gb();
        this.Czi = gbVarGb;
        gbVarGb.gb(this);
        gbVar.gb(gbVarGb);
    }
}
