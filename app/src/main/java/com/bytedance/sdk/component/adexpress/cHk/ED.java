package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ED extends RelativeLayout {
    private AnimatorSet Czi;
    private int Is;
    private String LQ;
    private AnimatorSet Ofk;
    private ImageView ax;
    private AnimatorSet cHk;
    private ImageView gb;
    private TextView gq;
    private AnimatorSet id;
    private TextView jK;
    private ImageView pFY;

    public ED(Context context) {
        super(context);
        this.cHk = new AnimatorSet();
        this.Czi = new AnimatorSet();
        this.Ofk = new AnimatorSet();
        this.id = new AnimatorSet();
        this.Is = 100;
        gb(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void ax() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.gb, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.gb, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.gb, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), -this.Is));
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), this.Is));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.ED.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (ED.this.ax != null) {
                    Integer num = (Integer) valueAnimator.getAnimatedValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ED.this.ax.getLayoutParams();
                    layoutParams.height = num.intValue();
                    ED.this.ax.setLayoutParams(layoutParams);
                }
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.ax, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.ax, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.pFY, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.pFY, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.pFY, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.pFY, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.pFY, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), -this.Is));
        objectAnimatorOfFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.Czi.setDuration(50L);
        this.id.setDuration(1500L);
        this.Ofk.setDuration(50L);
        this.Czi.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat7, objectAnimatorOfFloat5);
        this.Ofk.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat4);
        this.id.playTogether(objectAnimatorOfFloat3, valueAnimatorOfInt, objectAnimatorOfFloat10);
        this.cHk.playSequentially(this.Ofk, this.id, this.Czi);
    }

    public void gb(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.gq.gb();
        }
        if ("5".equals(this.LQ)) {
            addView(com.bytedance.sdk.component.adexpress.ax.gb.cHk(context));
            this.Is = (int) (((double) this.Is) * 1.25d);
        } else {
            addView(com.bytedance.sdk.component.adexpress.ax.gb.jK(context));
        }
        this.gb = (ImageView) findViewById(2097610734);
        this.pFY = (ImageView) findViewById(2097610735);
        this.gq = (TextView) findViewById(2097610730);
        this.ax = (ImageView) findViewById(2097610733);
        this.jK = (TextView) findViewById(2097610731);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.cHk;
    }

    public void pFY() {
        try {
            AnimatorSet animatorSet = this.cHk;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.Ofk;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.Czi;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.id;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void setGuideText(String str) {
        TextView textView = this.gq;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.jK != null) {
            if (TextUtils.isEmpty(str)) {
                this.jK.setText("");
            } else {
                this.jK.setText(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pFY();
    }

    public ED(Context context, String str) {
        super(context);
        this.cHk = new AnimatorSet();
        this.Czi = new AnimatorSet();
        this.Ofk = new AnimatorSet();
        this.id = new AnimatorSet();
        this.Is = 100;
        setClipChildren(false);
        this.LQ = str;
        gb(context);
    }

    public void gb() {
        ax();
        this.cHk.start();
        this.cHk.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.cHk.ED.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ED.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.ED.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ED.this.cHk.start();
                    }
                }, 200L);
            }
        });
    }
}
