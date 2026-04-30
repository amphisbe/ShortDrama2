package com.bytedance.adsdk.pFY.ax.ax;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LQ extends gq {
    private int LQ;
    private Path Ofk;
    private int id;

    private static void gb(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gq, com.bytedance.adsdk.pFY.ax.ax.gb
    public void pFY(Canvas canvas, Matrix matrix, int i) {
        View viewGb = this.pFY.gb();
        if (this.id <= 0 || viewGb == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        gb(i);
        float fCHk = cHk();
        gb(viewGb, this.id, this.LQ);
        viewGb.setAlpha(fCHk);
        canvas.clipPath(this.Ofk);
        viewGb.draw(canvas);
        canvas.restore();
    }

    public LQ(com.bytedance.adsdk.pFY.id idVar, jK jKVar, Context context) {
        super(idVar, jKVar);
        this.Ofk = null;
        this.id = -1;
        this.LQ = -1;
        if (((gq) this).Czi != null) {
            float fGb = com.bytedance.adsdk.pFY.cHk.cHk.gb();
            this.id = (int) (((gq) this).Czi.gb() * fGb);
            this.LQ = (int) (((gq) this).Czi.pFY() * fGb);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.id, this.LQ);
            Path path = new Path();
            this.Ofk = path;
            float f = fGb * 40.0f;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        }
    }
}
