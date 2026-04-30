package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ZMn extends View {
    private boolean Czi;
    private RectF ax;
    private int cHk;
    private Context gb;
    private float gq;
    private ValueAnimator jK;
    private Paint pFY;

    public void ax() {
        this.Czi = true;
        invalidate();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void gb() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.jK = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.cHk);
        this.jK.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.ZMn.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ZMn.this.gq = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ZMn.this.requestLayout();
            }
        });
        this.jK.start();
    }

    public void pFY() {
        ValueAnimator valueAnimator = this.jK;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void setDuration(int i) {
        this.cHk = i;
    }

    public ZMn(Context context) {
        super(context);
        this.cHk = 1500;
        this.gb = context;
        Paint paint = new Paint();
        this.pFY = paint;
        paint.setAntiAlias(true);
        this.pFY.setStyle(Paint.Style.STROKE);
        this.pFY.setStrokeWidth(10.0f);
        this.pFY.setColor(Color.parseColor("#80FFFFFF"));
        this.ax = new RectF();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.Czi) {
            return;
        }
        canvas.drawArc(this.ax, 270.0f, this.gq, false, this.pFY);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.ax.set(5.0f, 5.0f, i - 5, i2 - 5);
    }
}
