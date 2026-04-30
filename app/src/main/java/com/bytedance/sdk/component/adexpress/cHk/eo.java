package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class eo extends FrameLayout {
    private AnimatorSet Czi;
    private AnimatorSet Ofk;
    private ImageView ax;
    private AnimatorSet cHk;
    private Context gb;
    private ImageView gq;
    private AnimatorSet id;
    private TextView jK;
    private ImageView pFY;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void ax() {
        ImageView imageView = new ImageView(this.gb);
        this.gq = imageView;
        imageView.setBackgroundResource(com.bytedance.sdk.component.utils.bwT.gq(this.gb, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 30.0f);
        addView(this.gq, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView2 = new ImageView(this.gb);
        this.ax = imageView2;
        imageView2.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(this.gb, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 50.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 50.0f));
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 30.0f);
        addView(this.ax, layoutParams2);
        ImageView imageView3 = new ImageView(this.gb);
        this.pFY = imageView3;
        imageView3.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(this.gb, "tt_splash_hand2"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 80.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 80.0f));
        layoutParams3.gravity = 48;
        layoutParams3.leftMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 30.0f);
        addView(this.pFY, layoutParams3);
        TextView textView = new TextView(this.gb);
        this.jK = textView;
        textView.setTextColor(-1);
        this.jK.setSingleLine();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        addView(this.jK, layoutParams4);
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.eo.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) eo.this.pFY.getLayoutParams();
                layoutParams5.topMargin = (int) ((eo.this.ax.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.gq.Czi.gb(eo.this.getContext(), 7.0f));
                int iGb = (-eo.this.ax.getMeasuredWidth()) + ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(eo.this.gb, 30.0f));
                layoutParams5.leftMargin = iGb;
                layoutParams5.setMarginStart(iGb);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                eo.this.pFY.setLayoutParams(layoutParams5);
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) eo.this.gq.getLayoutParams();
                layoutParams6.topMargin = (int) ((eo.this.ax.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.gq.Czi.gb(eo.this.getContext(), 5.0f));
                layoutParams6.leftMargin = (int) ((eo.this.ax.getMeasuredWidth() / 2.0f) + ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(eo.this.gb, 30.0f)));
                layoutParams5.setMarginStart(layoutParams5.leftMargin);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                eo.this.gq.setLayoutParams(layoutParams6);
            }
        });
    }

    private void gq() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.pFY, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ax, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.ax, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.gq, "alpha", 0.0f, 1.0f);
        this.Ofk.setDuration(300L);
        this.Ofk.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.pFY, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), 90.0f));
        objectAnimatorOfFloat5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), 90.0f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.eo.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eo.this.gq.getLayoutParams();
                layoutParams.width = num.intValue();
                eo.this.gq.setLayoutParams(layoutParams);
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.ax, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), 90.0f));
        objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.id.setDuration(1500L);
        this.id.playTogether(objectAnimatorOfFloat5, valueAnimatorOfInt, objectAnimatorOfFloat6);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.pFY, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.gq, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.ax, "alpha", 1.0f, 0.0f);
        this.Czi.setDuration(50L);
        this.Czi.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
        this.cHk.playSequentially(this.Ofk, this.id, this.Czi);
    }

    public void gb() {
        gq();
        this.cHk.start();
        this.cHk.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.cHk.eo.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                eo.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.eo.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        eo.this.cHk.start();
                    }
                }, 200L);
            }
        });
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
            AnimatorSet animatorSet3 = this.id;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.Czi;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable unused) {
        }
    }

    public void setGuideText(String str) {
        this.jK.setText(str);
    }

    public eo(@NonNull Context context) {
        super(context);
        this.cHk = new AnimatorSet();
        this.Czi = new AnimatorSet();
        this.Ofk = new AnimatorSet();
        this.id = new AnimatorSet();
        this.gb = context;
        ax();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
