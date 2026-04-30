package com.bytedance.sdk.openadsdk.core.jK;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class cHk extends FrameLayout {
    private ValueAnimator Czi;
    private boolean Ofk;
    private Drawable ax;
    private boolean cHk;
    private int gb;
    private Drawable gq;
    private Drawable jK;
    private int pFY;

    public cHk(Context context) {
        super(context);
        this.gb = 100;
    }

    private void gb() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 10000);
        this.Czi = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(2000L);
        this.Czi.setRepeatCount(-1);
        this.Czi.setInterpolator(new LinearInterpolator());
        this.Czi.setRepeatMode(1);
        this.Czi.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.jK.cHk.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                cHk.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.Czi.start();
        setMax(10000);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.jK = drawable;
        setProgressDrawable(drawable);
        if (this.cHk && this.Czi == null) {
            gb();
        }
    }

    public void setMax(int i) {
        this.gb = i;
    }

    public void setProgress(int i) {
        this.pFY = i;
        Drawable drawable = this.ax;
        if (drawable != null) {
            drawable.setLevel((int) ((i * 10000.0f) / this.gb));
        }
    }

    public void setProgressDrawable(Drawable drawable) {
        this.gq = drawable;
        setBackground(drawable);
        Drawable drawable2 = this.gq;
        if (drawable2 instanceof LayerDrawable) {
            int numberOfLayers = ((LayerDrawable) drawable2).getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                Drawable drawable3 = ((LayerDrawable) this.gq).getDrawable(i);
                if ((drawable3 instanceof ScaleDrawable) || (drawable3 instanceof ClipDrawable)) {
                    this.ax = drawable3;
                }
            }
        }
        Drawable drawable4 = this.gq;
        if (drawable4 instanceof RotateDrawable) {
            this.ax = drawable4;
        }
    }

    public cHk(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.gb = 100;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.cHk = true;
        if (this.jK != null) {
            gb();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.cHk = false;
        ValueAnimator valueAnimator = this.Czi;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Czi.removeAllUpdateListeners();
            this.Czi = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            if (this.Ofk) {
                this.Ofk = false;
                ValueAnimator valueAnimator = this.Czi;
                if (valueAnimator != null) {
                    valueAnimator.resume();
                    return;
                } else {
                    gb();
                    return;
                }
            }
            return;
        }
        ValueAnimator valueAnimator2 = this.Czi;
        if (valueAnimator2 != null && !this.Ofk) {
            this.Ofk = true;
            valueAnimator2.pause();
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(id.gb(this, layoutParams));
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
    }
}
