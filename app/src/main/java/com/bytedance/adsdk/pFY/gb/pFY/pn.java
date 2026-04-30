package com.bytedance.adsdk.pFY.gb.pFY;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pn extends gb<PointF, PointF> {
    private final PointF Czi;
    private final gb<Float, Float> Ofk;
    private final PointF cHk;
    protected com.bytedance.adsdk.pFY.Czi.pFY<Float> gq;
    private final gb<Float, Float> id;
    protected com.bytedance.adsdk.pFY.Czi.pFY<Float> jK;

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public PointF Czi() {
        return gb(null, 0.0f);
    }

    public pn(gb<Float, Float> gbVar, gb<Float, Float> gbVar2) {
        super(Collections.EMPTY_LIST);
        this.cHk = new PointF();
        this.Czi = new PointF();
        this.Ofk = gbVar;
        this.id = gbVar2;
        gb(Ofk());
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    public void gb(float f) {
        this.Ofk.gb(f);
        this.id.gb(f);
        this.cHk.set(this.Ofk.Czi().floatValue(), this.id.Czi().floatValue());
        for (int i = 0; i < this.gb.size(); i++) {
            this.gb.get(i).gb();
        }
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public PointF gb(com.bytedance.adsdk.pFY.Czi.gb<PointF> gbVar, float f) {
        if (this.gq != null && this.Ofk.ax() != null) {
            this.Ofk.jK();
            throw null;
        }
        if (this.jK != null && this.id.ax() != null) {
            this.id.jK();
            throw null;
        }
        this.Czi.set(this.cHk.x, 0.0f);
        PointF pointF = this.Czi;
        pointF.set(pointF.x, this.cHk.y);
        return this.Czi;
    }
}
