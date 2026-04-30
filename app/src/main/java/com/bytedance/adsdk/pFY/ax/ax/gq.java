package com.bytedance.adsdk.pFY.ax.ax;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq extends gb {
    protected final com.bytedance.adsdk.pFY.LQ Czi;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> Is;
    private final Rect LQ;
    private final Paint Ofk;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Bitmap, Bitmap> Rct;
    private final Rect id;

    private Bitmap Rct() {
        Bitmap bitmapCzi;
        com.bytedance.adsdk.pFY.gb.pFY.gb<Bitmap, Bitmap> gbVar = this.Rct;
        if (gbVar != null && (bitmapCzi = gbVar.Czi()) != null) {
            return bitmapCzi;
        }
        Bitmap bitmapJK = this.pFY.jK(this.ax.Czi());
        if (bitmapJK != null) {
            return bitmapJK;
        }
        com.bytedance.adsdk.pFY.LQ lq = this.Czi;
        if (lq != null) {
            return lq.Is();
        }
        return null;
    }

    public gq(com.bytedance.adsdk.pFY.id idVar, jK jKVar) {
        super(idVar, jKVar);
        this.Ofk = new com.bytedance.adsdk.pFY.gb.gb(3);
        this.id = new Rect();
        this.LQ = new Rect();
        this.Czi = idVar.cHk(jKVar.Czi());
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb, com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        super.gb(rectF, matrix, z);
        if (this.Czi != null) {
            float fGb = com.bytedance.adsdk.pFY.cHk.cHk.gb();
            rectF.set(0.0f, 0.0f, this.Czi.gb() * fGb, this.Czi.pFY() * fGb);
            this.gb.mapRect(rectF);
        }
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public void pFY(Canvas canvas, Matrix matrix, int i) {
        super.pFY(canvas, matrix, i);
        Bitmap bitmapRct = Rct();
        if (bitmapRct != null && !bitmapRct.isRecycled() && this.Czi != null) {
            float fGb = com.bytedance.adsdk.pFY.cHk.cHk.gb();
            this.Ofk.setAlpha(i);
            com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> gbVar = this.Is;
            if (gbVar != null) {
                this.Ofk.setColorFilter(gbVar.Czi());
            }
            canvas.save();
            canvas.concat(matrix);
            this.id.set(0, 0, bitmapRct.getWidth(), bitmapRct.getHeight());
            if (this.pFY.jK()) {
                this.LQ.set(0, 0, (int) (this.Czi.gb() * fGb), (int) (this.Czi.pFY() * fGb));
            } else {
                this.LQ.set(0, 0, (int) (bitmapRct.getWidth() * fGb), (int) (bitmapRct.getHeight() * fGb));
            }
            canvas.drawBitmap(bitmapRct, this.id, this.LQ, this.Ofk);
            canvas.restore();
        }
    }
}
