package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class fw extends View {
    private float Czi;
    private int LQ;
    private float Ofk;
    private ValueAnimator ax;
    private long cHk;
    private float gb;
    private ValueAnimator gq;
    private Animator.AnimatorListener id;
    private Paint jK;
    private float pFY;

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void ax() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.Ofk, 0.0f);
        this.gq = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.cHk);
        this.gq.setInterpolator(new LinearInterpolator());
        this.gq.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.fw.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                fw.this.Czi = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fw.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.id;
        if (animatorListener != null) {
            this.gq.addListener(animatorListener);
        }
        this.gq.start();
    }

    public void gb() {
        Paint paint = new Paint(1);
        this.jK = paint;
        paint.setStyle(Paint.Style.FILL);
        this.jK.setColor(this.LQ);
    }

    public void pFY() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.Ofk);
        this.ax = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.cHk);
        this.ax.setInterpolator(new LinearInterpolator());
        this.ax.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.fw.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                fw.this.Czi = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fw.this.invalidate();
            }
        });
        this.ax.start();
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.id = animatorListener;
    }

    public fw(Context context, int i) {
        super(context);
        this.cHk = 300L;
        this.Czi = 0.0f;
        this.LQ = i;
        gb();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.gb, this.pFY, this.Czi, this.jK);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.gb = i / 2.0f;
        this.pFY = i2 / 2.0f;
        this.Ofk = (float) (Math.hypot(i, i2) / 2.0d);
    }
}
