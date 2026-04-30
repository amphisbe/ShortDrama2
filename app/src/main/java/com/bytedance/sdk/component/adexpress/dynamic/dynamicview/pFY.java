package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY extends GradientDrawable {
    protected Path gb;
    private final Paint pFY;

    public pFY() {
        this.gb = new Path();
        Paint paint = new Paint(1);
        this.pFY = paint;
        paint.setColor(-1);
    }

    public void gb(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Path path = this.gb;
        if (path == null || path.isEmpty()) {
            gb(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.pFY, 31);
        gb(canvas);
        this.pFY.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.gb, this.pFY);
        this.pFY.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    public void gb(int i, int i2, int i3, int i4) {
        this.gb.addRect(i, i2, i3, i4, Path.Direction.CW);
        invalidateSelf();
    }

    public pFY(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        super(orientation, iArr);
        this.gb = new Path();
        Paint paint = new Paint(1);
        this.pFY = paint;
        paint.setColor(-1);
    }
}
