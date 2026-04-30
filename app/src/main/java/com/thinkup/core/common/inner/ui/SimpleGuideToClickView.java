package com.thinkup.core.common.inner.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.thinkup.core.common.inner.ui.WaveAnimImageView;
import com.thinkup.core.common.ooo.o00;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class SimpleGuideToClickView extends RelativeLayout {
    WaveAnimImageView m;
    float m0;
    final int mm;
    final int mn;
    float mo;
    ImageView n;
    final float n0;
    ValueAnimator nm;
    ScaleAnimation nn;
    ValueAnimator no;
    WaveAnimImageView o;
    float o0;
    float om;
    float on;
    float oo;

    public SimpleGuideToClickView(Context context) {
        super(context);
        this.mm = 1000;
        this.mn = 200;
        this.n0 = 0.71428573f;
    }

    private void m() {
        ValueAnimator valueAnimator = this.no;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.no.removeAllUpdateListeners();
            this.no.cancel();
        }
        ValueAnimator valueAnimator2 = this.nm;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.nm.removeAllUpdateListeners();
            this.nm.cancel();
        }
        ScaleAnimation scaleAnimation = this.nn;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    private void o() {
        if (this.n != null) {
            startAnim(this.no, this.o, 0L);
            startAnim(this.nm, this.m, 800L);
            this.n.startAnimation(this.nn);
        }
    }

    public void startAnim(ValueAnimator valueAnimator, final WaveAnimImageView waveAnimImageView, long j) {
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.setDuration(1400L);
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.core.common.inner.ui.SimpleGuideToClickView.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float f;
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    if (fFloatValue > 0.71428573f) {
                        waveAnimImageView.setVisibility(4);
                        return;
                    }
                    float f2 = fFloatValue / 0.71428573f;
                    SimpleGuideToClickView simpleGuideToClickView = SimpleGuideToClickView.this;
                    float f3 = simpleGuideToClickView.m0;
                    float f4 = ((simpleGuideToClickView.mo - f3) * f2) + f3;
                    float f5 = simpleGuideToClickView.om + ((simpleGuideToClickView.on - f3) * f2);
                    double d = f2;
                    if (d < 0.2d) {
                        float f6 = simpleGuideToClickView.o0;
                        f = (float) (((double) f6) + ((1.0d - (((double) (f2 * 1.0f)) / 0.2d)) * ((double) (simpleGuideToClickView.oo - f6))));
                    } else {
                        float f7 = simpleGuideToClickView.o0;
                        f = (float) (((double) f7) + ((((d - 0.2d) * 1.0d) / 0.8d) * ((double) (simpleGuideToClickView.oo - f7))));
                    }
                    try {
                        if (simpleGuideToClickView.getVisibility() == 0) {
                            waveAnimImageView.setWaveAnimParams(new WaveAnimImageView.o(f4, f5, f));
                            if (waveAnimImageView.getVisibility() != 0) {
                                waveAnimImageView.setVisibility(0);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            valueAnimator.setStartDelay(j);
            valueAnimator.start();
        }
    }

    public void init(int i, int i2, int i3, int i4, int i5) {
        Context context = getContext();
        LayoutInflater.from(context).inflate(i, this);
        this.o0 = 0.8f;
        this.oo = 0.05f;
        this.om = i2;
        this.on = i4;
        this.m0 = i3;
        this.mo = i5;
        this.o = (WaveAnimImageView) findViewById(o00.o(context, "myoffer_wave_anim_image", "id"));
        this.m = (WaveAnimImageView) findViewById(o00.o(context, "myoffer_wave_anim_image2", "id"));
        this.no = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.nm = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = (ImageView) findViewById(o00.o(context, "myoffer_guide_to_click_finger", "id"));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f);
        this.nn = scaleAnimation;
        scaleAnimation.setRepeatMode(2);
        this.nn.setRepeatCount(-1);
        this.nn.setDuration(333L);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.n != null) {
            startAnim(this.no, this.o, 0L);
            startAnim(this.nm, this.m, 800L);
            this.n.startAnimation(this.nn);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.no;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.no.removeAllUpdateListeners();
            this.no.cancel();
        }
        ValueAnimator valueAnimator2 = this.nm;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.nm.removeAllUpdateListeners();
            this.nm.cancel();
        }
        ScaleAnimation scaleAnimation = this.nn;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    public SimpleGuideToClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mm = 1000;
        this.mn = 200;
        this.n0 = 0.71428573f;
    }

    public SimpleGuideToClickView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mm = 1000;
        this.mn = 200;
        this.n0 = 0.71428573f;
    }
}
