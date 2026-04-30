package com.bytedance.adsdk.pFY.ax.ax;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Ofk extends gb {
    private final RectF Czi;
    private final jK Is;
    private final Path LQ;
    private final Paint Ofk;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> Rct;
    private final float[] id;

    public Ofk(com.bytedance.adsdk.pFY.id idVar, jK jKVar) {
        super(idVar, jKVar);
        this.Czi = new RectF();
        com.bytedance.adsdk.pFY.gb.gb gbVar = new com.bytedance.adsdk.pFY.gb.gb();
        this.Ofk = gbVar;
        this.id = new float[8];
        this.LQ = new Path();
        this.Is = jKVar;
        gbVar.setAlpha(0);
        gbVar.setStyle(Paint.Style.FILL);
        gbVar.setColor(jKVar.YM());
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb, com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        super.gb(rectF, matrix, z);
        this.Czi.set(0.0f, 0.0f, this.Is.fw(), this.Is.ZMn());
        this.gb.mapRect(this.Czi);
        rectF.set(this.Czi);
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public void pFY(Canvas canvas, Matrix matrix, int i) {
        int iIntValue;
        super.pFY(canvas, matrix, i);
        int iAlpha = Color.alpha(this.Is.YM());
        if (iAlpha != 0) {
            if (this.gq.gb() == null) {
                iIntValue = 100;
            } else {
                iIntValue = this.gq.gb().Czi().intValue();
            }
            int i2 = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * iIntValue) / 100.0f) * 255.0f);
            this.Ofk.setAlpha(i2);
            com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> gbVar = this.Rct;
            if (gbVar != null) {
                this.Ofk.setColorFilter(gbVar.Czi());
            }
            if (i2 > 0) {
                float[] fArr = this.id;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = this.Is.fw();
                float[] fArr2 = this.id;
                fArr2[3] = 0.0f;
                fArr2[4] = this.Is.fw();
                this.id[5] = this.Is.ZMn();
                float[] fArr3 = this.id;
                fArr3[6] = 0.0f;
                fArr3[7] = this.Is.ZMn();
                matrix.mapPoints(this.id);
                this.LQ.reset();
                Path path = this.LQ;
                float[] fArr4 = this.id;
                path.moveTo(fArr4[0], fArr4[1]);
                Path path2 = this.LQ;
                float[] fArr5 = this.id;
                path2.lineTo(fArr5[2], fArr5[3]);
                Path path3 = this.LQ;
                float[] fArr6 = this.id;
                path3.lineTo(fArr6[4], fArr6[5]);
                Path path4 = this.LQ;
                float[] fArr7 = this.id;
                path4.lineTo(fArr7[6], fArr7[7]);
                Path path5 = this.LQ;
                float[] fArr8 = this.id;
                path5.lineTo(fArr8[0], fArr8[1]);
                this.LQ.close();
                canvas.drawPath(this.LQ, this.Ofk);
            }
        }
    }
}
