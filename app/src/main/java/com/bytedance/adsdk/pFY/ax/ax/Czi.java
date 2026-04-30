package com.bytedance.adsdk.pFY.ax.ax;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.pFY.ax.pFY.YM;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi extends gb {
    private final com.bytedance.adsdk.pFY.gb.gb.gq Czi;
    private final pFY Ofk;

    public Czi(com.bytedance.adsdk.pFY.id idVar, jK jKVar, pFY pfy, com.bytedance.adsdk.pFY.Czi czi) {
        super(idVar, jKVar);
        this.Ofk = pfy;
        com.bytedance.adsdk.pFY.gb.gb.gq gqVar = new com.bytedance.adsdk.pFY.gb.gb.gq(idVar, this, new YM("__container", jKVar.pn(), false), czi);
        this.Czi = gqVar;
        List<com.bytedance.adsdk.pFY.gb.gb.ax> list = Collections.EMPTY_LIST;
        gqVar.gb(list, list);
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public com.bytedance.adsdk.pFY.jK.LQ Is() {
        com.bytedance.adsdk.pFY.jK.LQ lqIs = super.Is();
        if (lqIs != null) {
            return lqIs;
        }
        return this.Ofk.Is();
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public com.bytedance.adsdk.pFY.ax.pFY.gb LQ() {
        com.bytedance.adsdk.pFY.ax.pFY.gb gbVarLQ = super.LQ();
        if (gbVarLQ != null) {
            return gbVarLQ;
        }
        return this.Ofk.LQ();
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb, com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        super.gb(rectF, matrix, z);
        this.Czi.gb(rectF, this.gb, z);
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public void pFY(Canvas canvas, Matrix matrix, int i) {
        super.pFY(canvas, matrix, i);
        this.Czi.gb(canvas, matrix, i);
    }
}
