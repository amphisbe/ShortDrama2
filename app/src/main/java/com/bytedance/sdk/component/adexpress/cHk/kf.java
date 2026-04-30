package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class kf extends FrameLayout {
    private bwT ax;
    private Context gb;
    private AnimatorSet gq;
    private boolean jK;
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
        this.ax = new bwT(this.gb);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 40.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.ax, layoutParams);
        this.pFY = new ImageView(this.gb);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 62.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 62.0f));
        layoutParams2.gravity = 16;
        this.pFY.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(this.gb, "tt_splash_hand"));
        addView(this.pFY, layoutParams2);
    }

    private void gq() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.pFY, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.kf.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (kf.this.jK) {
                    kf.this.ax.gb();
                }
                kf.this.jK = !r2.jK;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(kf.this.pFY, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.start();
                kf.this.pFY.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.pFY, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(800L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.gq.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void pFY() {
        AnimatorSet animatorSet = this.gq;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        bwT bwt = this.ax;
        if (bwt != null) {
            bwt.pFY();
        }
        ImageView imageView = this.pFY;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public kf(@NonNull Context context) {
        super(context);
        this.jK = true;
        this.gb = context;
        this.gq = new AnimatorSet();
        ax();
        gq();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.kf.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kf.this.pFY.getLayoutParams();
                layoutParams.topMargin = (int) ((kf.this.ax.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.gq.Czi.gb(kf.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((kf.this.ax.getMeasuredWidth() / 2.0f) - com.bytedance.sdk.component.adexpress.gq.Czi.gb(kf.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-kf.this.ax.getMeasuredHeight()) / 2.0f) + com.bytedance.sdk.component.adexpress.gq.Czi.gb(kf.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-kf.this.ax.getMeasuredWidth()) / 2.0f) + com.bytedance.sdk.component.adexpress.gq.Czi.gb(kf.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                kf.this.pFY.setLayoutParams(layoutParams);
            }
        });
    }

    public void gb() {
        this.gq.start();
    }
}
