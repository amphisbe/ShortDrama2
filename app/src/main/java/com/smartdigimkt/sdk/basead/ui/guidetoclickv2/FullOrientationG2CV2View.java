package com.smartdigimkt.sdk.basead.ui.guidetoclickv2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.w5.c;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class FullOrientationG2CV2View extends BaseG2CV2View {
    public static final int DEFAULT_SIZE = 120;
    ValueAnimator l0;
    private int m0;
    ViewGroup n0;
    ImageView o0;
    private float p0;
    private float q0;
    private float r0;
    private float s0;
    private int t0;
    com.smartdigimkt.u5.a u0;
    RelativeLayout.LayoutParams v0;
    private int w0;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            if (FullOrientationG2CV2View.this.o0 != null) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = FullOrientationG2CV2View.this.m0 % 4;
                if (i == 1) {
                    FullOrientationG2CV2View.this.o0.setTranslationY(fFloatValue);
                    return;
                }
                if (i == 2) {
                    FullOrientationG2CV2View.this.o0.setTranslationX(-fFloatValue);
                } else if (i != 3) {
                    FullOrientationG2CV2View.this.o0.setTranslationY(-fFloatValue);
                } else {
                    FullOrientationG2CV2View.this.o0.setTranslationX(fFloatValue);
                }
            }
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            FullOrientationG2CV2View.b(FullOrientationG2CV2View.this);
        }
    }

    public class c implements com.smartdigimkt.u5.b {
        public c() {
        }

        @Override // com.smartdigimkt.u5.b
        public boolean a(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            return false;
                        }
                    } else {
                        float x = motionEvent.getX() - FullOrientationG2CV2View.this.p0;
                        float y = motionEvent.getY() - FullOrientationG2CV2View.this.q0;
                        FullOrientationG2CV2View.c(FullOrientationG2CV2View.this, Math.abs(x));
                        FullOrientationG2CV2View.d(FullOrientationG2CV2View.this, Math.abs(y));
                        FullOrientationG2CV2View.this.p0 = motionEvent.getX();
                        FullOrientationG2CV2View.this.q0 = motionEvent.getY();
                        return false;
                    }
                }
                if (FullOrientationG2CV2View.this.r0 + FullOrientationG2CV2View.this.s0 > FullOrientationG2CV2View.this.t0) {
                    c.a aVar = FullOrientationG2CV2View.this.i0;
                    if (aVar != null) {
                        aVar.a(11, 21);
                    }
                    return true;
                }
                return false;
            }
            FullOrientationG2CV2View.this.p0 = motionEvent.getX();
            FullOrientationG2CV2View.this.q0 = motionEvent.getY();
            return true;
        }
    }

    public static class d {
        public static final int a = 501;
        public static final int b = 502;
        public static final int c = 504;
        public static final int d = 505;
        public static final int e = 507;
    }

    public static /* synthetic */ int b(FullOrientationG2CV2View fullOrientationG2CV2View) {
        int i = fullOrientationG2CV2View.m0;
        fullOrientationG2CV2View.m0 = i + 1;
        return i;
    }

    public void updateSize(int i) {
        int i2 = (int) (i * 0.72f);
        RelativeLayout.LayoutParams layoutParams = this.v0;
        layoutParams.width = -2;
        layoutParams.height = i2;
        this.n0.setBackgroundColor(0);
        View viewFindViewById = findViewById(h.a(getContext(), "myoffer_g2c_fullori_bg", "id"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams2.width = i2;
        layoutParams2.height = i2;
        layoutParams2.topMargin = 0;
        layoutParams2.addRule(15);
        viewFindViewById.setLayoutParams(layoutParams2);
        this.o0 = (ImageView) findViewById(h.a(getContext(), "myoffer_g2c_fullori_finger", "id"));
        float f = i2;
        float f2 = f * 0.5f;
        int i3 = (int) f2;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i3, i3);
        layoutParams3.topMargin = 0;
        layoutParams3.leftMargin = (int) ((f - f2) * 0.5f);
        layoutParams3.addRule(15);
        this.o0.setLayoutParams(layoutParams3);
        TextView textView = (TextView) findViewById(h.a(getContext(), "myoffer_g2c_fullori_text", "id"));
        textView.setTextSize(2, 10.0f);
        textView.setText(h.a(getContext(), "myoffer_g2c_fuu_ori_hint_small", "string"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.width = -2;
        layoutParams4.topMargin = 0;
        layoutParams4.leftMargin = h.a(getContext(), 10.0f);
        layoutParams4.addRule(15);
        layoutParams4.addRule(1, viewFindViewById.getId());
        textView.setLayoutParams(layoutParams4);
        this.n0.setLayoutParams(this.v0);
    }

    public static /* synthetic */ float c(FullOrientationG2CV2View fullOrientationG2CV2View, float f) {
        float f2 = fullOrientationG2CV2View.r0 + f;
        fullOrientationG2CV2View.r0 = f2;
        return f2;
    }

    public static /* synthetic */ float d(FullOrientationG2CV2View fullOrientationG2CV2View, float f) {
        float f2 = fullOrientationG2CV2View.s0 + f;
        fullOrientationG2CV2View.s0 = f2;
        return f2;
    }

    private void e() {
        if (this.l0 == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, h.a(getContext(), 12.0f), 0.0f);
            this.l0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.l0.setRepeatCount(-1);
            this.l0.addUpdateListener(new a());
            this.l0.addListener(new b());
        }
    }

    public void setViewMode(int i) {
        int i2 = this.w0;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        this.v0 = layoutParams;
        if (i == 502 || i == 504 || i == 505) {
            layoutParams.addRule(13);
            return;
        }
        layoutParams.addRule(12);
        this.v0.addRule(14);
        this.v0.addRule(14);
        this.v0.setMargins(0, 0, 0, h.a(getContext(), 140.0f));
    }

    public FullOrientationG2CV2View(Context context) {
        super(context);
        this.m0 = 0;
        this.w0 = h.a(getContext(), 120.0f);
    }

    private com.smartdigimkt.u5.a d() {
        for (ViewParent parent = getParent(); parent.getParent() != null; parent = parent.getParent()) {
            if (parent instanceof com.smartdigimkt.u5.a) {
                return (com.smartdigimkt.u5.a) parent;
            }
        }
        return null;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.guidetoclickv2.BaseG2CV2View
    public void a(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(h.a(getContext(), "myoffer_g2c_v2_full_orientation", "layout"), this);
        this.t0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ViewGroup viewGroup = (ViewGroup) findViewById(h.a(getContext(), "myoffer_g2c_fullori_container", "id"));
        this.n0 = viewGroup;
        RelativeLayout.LayoutParams layoutParams = this.v0;
        if (layoutParams != null) {
            viewGroup.setLayoutParams(layoutParams);
        }
        this.o0 = (ImageView) findViewById(h.a(getContext(), "myoffer_g2c_fullori_finger", "id"));
        e();
    }

    @Override // com.smartdigimkt.sdk.basead.ui.guidetoclickv2.BaseG2CV2View
    public void b() {
        super.b();
        ValueAnimator valueAnimator = this.l0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.guidetoclickv2.BaseG2CV2View
    public void c() {
        super.c();
        ValueAnimator valueAnimator = this.l0;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.smartdigimkt.u5.a aVarD = d();
        this.u0 = aVarD;
        if (aVarD != null) {
            aVarD.setCallback(new c());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.smartdigimkt.u5.a aVar = this.u0;
        if (aVar != null) {
            aVar.setCallback(null);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        ValueAnimator valueAnimator = this.l0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }
}
