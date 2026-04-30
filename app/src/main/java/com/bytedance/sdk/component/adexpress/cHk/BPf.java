package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class BPf extends LinearLayout {
    private gb Czi;
    private int Is;
    private int LQ;
    private LinearLayout Ofk;
    private JSONObject Rct;
    private ImageView ax;
    private TextView cHk;
    private TextView gb;
    private com.bytedance.sdk.component.utils.Wm gq;
    private int id;
    private TextView jK;
    private TextView pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.cHk.BPf$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BPf.this.ax != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new pFY(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.BPf.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        BPf.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.BPf.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                BPf.this.ax.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }
                });
                BPf.this.ax.startAnimation(rotateAnimation);
            }
        }
    }

    public interface gb {
    }

    public static class pFY implements Interpolator {
        private pFY() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.25f ? (f * (-2.0f)) + 0.5f : f <= 0.5f ? (f * 4.0f) - 1.0f : f <= 0.75f ? (f * (-4.0f)) + 3.0f : (f * 2.0f) - 1.5f;
        }

        public /* synthetic */ pFY(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void gb(Context context, View view) {
        addView(view);
        this.Ofk = (LinearLayout) findViewById(2097610727);
        this.ax = (ImageView) findViewById(2097610725);
        this.gb = (TextView) findViewById(2097610724);
        this.pFY = (TextView) findViewById(2097610726);
        this.jK = (TextView) findViewById(2097610723);
        this.cHk = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.Ofk.setBackground(gradientDrawable);
    }

    public LinearLayout getShakeLayout() {
        return this.Ofk;
    }

    public void setOnShakeViewListener(gb gbVar) {
        this.Czi = gbVar;
    }

    public BPf(@NonNull Context context, View view, int i, int i2, int i3, JSONObject jSONObject) {
        super(context);
        this.id = i;
        this.LQ = i2;
        this.Is = i3;
        this.Rct = jSONObject;
        gb(context, view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.gq == null) {
                this.gq = new com.bytedance.sdk.component.utils.Wm(getContext().getApplicationContext(), 1);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.cHk.BPf.2
            };
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setShakeText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.jK.setVisibility(8);
            this.cHk.setVisibility(8);
        } else {
            this.jK.setText(str);
        }
    }

    public void gb() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        postDelayed(new AnonymousClass1(), 500L);
    }
}
