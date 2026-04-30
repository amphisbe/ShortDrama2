package com.smartdigimkt.sdk.basead.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.WaveAnimImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class GuideToClickV2View extends RelativeLayout {
    WaveAnimImageView e0;
    WaveAnimImageView f0;
    ImageView g0;
    TextView h0;
    float i0;
    float j0;
    float k0;
    float l0;
    float m0;
    float n0;
    final int o0;
    final int p0;
    final float q0;
    ValueAnimator r0;
    ValueAnimator s0;
    ScaleAnimation t0;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ WaveAnimImageView a;

        public a(WaveAnimImageView waveAnimImageView) {
            this.a = waveAnimImageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f;
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (fFloatValue > 0.71428573f) {
                this.a.setVisibility(4);
                return;
            }
            float f2 = fFloatValue / 0.71428573f;
            GuideToClickV2View guideToClickV2View = GuideToClickV2View.this;
            float f3 = guideToClickV2View.m0;
            float f4 = ((guideToClickV2View.n0 - f3) * f2) + f3;
            float f5 = guideToClickV2View.k0 + ((guideToClickV2View.l0 - f3) * f2);
            double d = f2;
            if (d < 0.2d) {
                float f6 = guideToClickV2View.i0;
                f = (float) (((double) f6) + ((1.0d - (((double) (f2 * 1.0f)) / 0.2d)) * ((double) (guideToClickV2View.j0 - f6))));
            } else {
                float f7 = guideToClickV2View.i0;
                f = (float) (((double) f7) + ((((d - 0.2d) * 1.0d) / 0.8d) * ((double) (guideToClickV2View.j0 - f7))));
            }
            try {
                if (guideToClickV2View.getVisibility() == 0) {
                    this.a.setWaveAnimParams(new WaveAnimImageView.a(f4, f5, f));
                    if (this.a.getVisibility() != 0) {
                        this.a.setVisibility(0);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public GuideToClickV2View(Context context) {
        super(context);
        this.o0 = 1000;
        this.p0 = 200;
        this.q0 = 0.71428573f;
        a(context);
    }

    private void a(Context context) {
        LayoutInflater.from(context).inflate(h.a(context, "myoffer_guide_to_click_v2", "layout"), this);
        setBackgroundColor(Color.parseColor("#66000000"));
        this.i0 = 0.8f;
        this.j0 = 0.05f;
        this.k0 = h.a(context, 4.0f);
        this.l0 = h.a(context, 8.0f);
        this.m0 = h.a(context, 2.0f);
        this.n0 = h.a(context, 30.0f);
        this.e0 = (WaveAnimImageView) findViewById(h.a(context, "myoffer_wave_anim_image", "id"));
        this.f0 = (WaveAnimImageView) findViewById(h.a(context, "myoffer_wave_anim_image2", "id"));
        this.r0 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.s0 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g0 = (ImageView) findViewById(h.a(context, "myoffer_guide_to_click_finger", "id"));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f);
        this.t0 = scaleAnimation;
        scaleAnimation.setRepeatMode(2);
        this.t0.setRepeatCount(-1);
        this.t0.setDuration(333L);
        this.h0 = (TextView) findViewById(h.a(context, "myoffer_guide_to_click_hint", "id"));
    }

    public void hideBackground() {
        setBackgroundColor(0);
    }

    private void b() {
        ValueAnimator valueAnimator = this.r0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.r0.removeAllUpdateListeners();
            this.r0.cancel();
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.s0.removeAllUpdateListeners();
            this.s0.cancel();
        }
        ScaleAnimation scaleAnimation = this.t0;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    public void setFingerImageResource(Bitmap bitmap) {
        ImageView imageView = this.g0;
        if (imageView == null || bitmap == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    public void startAnim(ValueAnimator valueAnimator, WaveAnimImageView waveAnimImageView, long j) {
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.setDuration(1400L);
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.addUpdateListener(new a(waveAnimImageView));
            valueAnimator.setStartDelay(j);
            valueAnimator.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    public void setFingerViewType(int i) {
        int iA = h.a(getContext(), 84.0f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.e0.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f0.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.g0.getLayoutParams();
        if (i != 2) {
            if (i != 4 && i != 5 && i != 6) {
                return;
            }
            int i2 = (int) (((double) iA) * 0.5d);
            this.k0 = h.a(getContext(), 2.0f);
            this.l0 = h.a(getContext(), 4.0f);
            this.n0 = h.a(getContext(), 8.0f);
            layoutParams.width = i2;
            layoutParams.height = i2;
            this.e0.setLayoutParams(layoutParams);
            layoutParams2.width = i2;
            layoutParams2.height = i2;
            this.f0.setLayoutParams(layoutParams2);
            layoutParams3.width = i2 / 3;
            layoutParams3.height = (int) ((((double) i2) / 3.0d) * 1.1d);
            int i3 = i2 / 2;
            layoutParams3.setMargins(i3, i3, 0, 0);
            this.g0.setLayoutParams(layoutParams3);
            this.h0.setVisibility(8);
            return;
        }
        int i4 = (int) (((double) iA) * 0.7d);
        this.k0 = h.a(getContext(), 4.0f);
        this.l0 = h.a(getContext(), 4.0f);
        this.n0 = h.a(getContext(), 14.0f);
        layoutParams.width = i4;
        layoutParams.height = i4;
        this.e0.setLayoutParams(layoutParams);
        layoutParams2.width = i4;
        layoutParams2.height = i4;
        this.f0.setLayoutParams(layoutParams2);
        int i5 = i4 / 2;
        layoutParams3.width = i5;
        layoutParams3.height = (int) ((((double) i4) / 2.0d) * 1.1d);
        layoutParams3.setMargins((int) (((double) i5) * 0.9d), i5, 0, 0);
        this.g0.setLayoutParams(layoutParams3);
        this.h0.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.h0.getLayoutParams();
        layoutParams4.topMargin = h.a(getContext(), 6.0f);
        this.h0.setLayoutParams(layoutParams4);
        this.h0.setTextSize(1, 14.0f);
    }

    public GuideToClickV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0 = 1000;
        this.p0 = 200;
        this.q0 = 0.71428573f;
        a(context);
    }

    public GuideToClickV2View(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = 1000;
        this.p0 = 200;
        this.q0 = 0.71428573f;
        a(context);
    }

    private void a() {
        startAnim(this.r0, this.e0, 0L);
        startAnim(this.s0, this.f0, 800L);
        this.g0.startAnimation(this.t0);
    }
}
