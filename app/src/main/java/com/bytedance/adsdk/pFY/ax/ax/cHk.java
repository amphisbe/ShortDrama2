package com.bytedance.adsdk.pFY.ax.ax;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class cHk extends gb {
    public cHk(com.bytedance.adsdk.pFY.id idVar, jK jKVar) {
        super(idVar, jKVar);
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb, com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        super.gb(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public void pFY(Canvas canvas, Matrix matrix, int i) {
        super.pFY(canvas, matrix, i);
    }
}
