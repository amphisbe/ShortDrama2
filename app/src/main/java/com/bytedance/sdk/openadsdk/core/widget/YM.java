package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class YM extends View {
    private int ax;
    private float cHk;
    private final Path gb;
    private Drawable gq;
    private Drawable jK;
    private final boolean pFY;

    public YM(Context context) {
        this(context, false);
    }

    private void gb() {
        Context context = getContext();
        this.gq = bwT.ax(context, this.pFY ? "tt_star_thick_dark" : "tt_star_thick");
        this.jK = bwT.ax(context, "tt_star");
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public YM(Context context, boolean z) {
        super(context);
        this.gb = new Path();
        this.pFY = z;
        gb();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.ax * 5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.ax, 1073741824));
    }

    private void pFY() {
        int width = getWidth();
        int height = getHeight();
        if (this.cHk > 0.0f && width > 0 && height > 0) {
            this.gb.reset();
            this.gb.addRect(new RectF(0.0f, 0.0f, width * this.cHk, height), Path.Direction.CCW);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.ax > 0) {
            int iSave = canvas.save();
            for (int i = 0; i < 5; i++) {
                this.gq.draw(canvas);
                canvas.translate(this.ax, 0.0f);
            }
            canvas.restoreToCount(iSave);
            canvas.clipPath(this.gb);
            for (int i2 = 0; i2 < 5; i2++) {
                this.jK.draw(canvas);
                canvas.translate(this.ax, 0.0f);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        pFY();
    }

    public void gb(double d, int i) {
        int iGb = (int) Lb.gb(getContext(), i, false);
        this.ax = iGb;
        this.gq.setBounds(0, 0, iGb, iGb);
        Drawable drawable = this.jK;
        int i2 = this.ax;
        drawable.setBounds(0, 0, i2, i2);
        this.cHk = ((float) d) / 5.0f;
        pFY();
        requestLayout();
    }
}
