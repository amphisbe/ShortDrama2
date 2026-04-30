package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class YM extends FrameLayout {
    private bwT ax;
    private TextView cHk;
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
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 50.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 40.0f);
        int iGb = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 20.0f);
        layoutParams.leftMargin = iGb;
        layoutParams.setMarginStart(iGb);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.ax, layoutParams);
        this.pFY = new ImageView(this.gb);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 78.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 78.0f));
        this.pFY.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(this.gb, "tt_splash_hand"));
        addView(this.pFY, layoutParams2);
        TextView textView = new TextView(this.gb);
        this.cHk = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 10.0f);
        addView(this.cHk, layoutParams3);
        this.cHk.setVisibility(8);
    }

    private void gq() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.pFY, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.YM.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (YM.this.jK) {
                    YM.this.ax.gb();
                }
                YM.this.jK = !r2.jK;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(YM.this.pFY, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                YM.this.pFY.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.pFY, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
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

    public void setGuideText(String str) {
        this.cHk.setVisibility(0);
        this.cHk.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.cHk.setTextColor(i);
    }

    public YM(@NonNull Context context) {
        super(context);
        this.jK = true;
        this.gb = context;
        this.gq = new AnimatorSet();
        ax();
        gq();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.YM.1
            @Override // java.lang.Runnable
            public void run() {
                int iGb = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(YM.this.gb, 50.0f);
                int iGb2 = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(YM.this.gb, 50.0f);
                if (YM.this.ax.getMeasuredHeight() > 0) {
                    iGb = YM.this.ax.getMeasuredHeight();
                }
                if (YM.this.ax.getMeasuredWidth() > 0) {
                    iGb2 = YM.this.ax.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) YM.this.pFY.getLayoutParams();
                layoutParams.topMargin = ((int) ((iGb / 2.0f) - com.bytedance.sdk.component.adexpress.gq.Czi.gb(YM.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(YM.this.gb, 40.0f));
                layoutParams.leftMargin = ((int) ((iGb2 / 2.0f) - com.bytedance.sdk.component.adexpress.gq.Czi.gb(YM.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(YM.this.gb, 20.0f));
                layoutParams.bottomMargin = (int) (((-iGb) / 2.0f) + com.bytedance.sdk.component.adexpress.gq.Czi.gb(YM.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-iGb2) / 2.0f) + com.bytedance.sdk.component.adexpress.gq.Czi.gb(YM.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                YM.this.pFY.setLayoutParams(layoutParams);
            }
        });
    }

    public void gb() {
        this.gq.start();
    }
}
