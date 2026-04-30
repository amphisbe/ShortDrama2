package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class BPf extends Drawable {
    private int ax;
    private Paint gb;
    private RectF gq;
    private int pFY;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        RectF rectF = this.gq;
        int i = this.ax;
        canvas.drawRoundRect(rectF, i, i, this.gb);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.gb.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.gb.setColorFilter(colorFilter);
    }

    public BPf(int i, int i2) {
        this.ax = i;
        this.pFY = i2;
        Paint paint = new Paint();
        this.gb = paint;
        paint.setColor(0);
        this.gb.setAntiAlias(true);
        this.gb.setShadowLayer(i2, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
        this.gb.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        int i5 = this.pFY;
        this.gq = new RectF(i + i5, i2 + i5, i3 - i5, i4 - i5);
    }
}
