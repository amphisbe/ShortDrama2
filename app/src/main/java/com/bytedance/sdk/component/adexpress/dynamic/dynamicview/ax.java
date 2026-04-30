package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax extends cHk {
    private int CJb;
    private Runnable ED;
    private boolean eo;
    ObjectAnimator gb;
    ObjectAnimator pFY;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb() {
        final View childAt;
        final View childAt2 = getChildAt(this.CJb);
        if (childAt2 == null) {
            return;
        }
        int i = this.CJb;
        if (i == 0) {
            this.eo = false;
        }
        if (i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.CJb + 1)).getChildCount() <= 0) {
            this.eo = true;
            childAt = getChildAt(this.CJb - 1);
            this.gb = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (this.Czi + getChildAt(this.CJb).getWidth()) / 2);
        } else {
            childAt = getChildAt(this.CJb + 1);
            this.gb = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (-(this.Czi + getChildAt(this.CJb).getWidth())) / 2);
        }
        if (childAt == null) {
            return;
        }
        this.gb.setInterpolator(new LinearInterpolator());
        this.gb.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ax.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
            }
        });
        if (this.eo) {
            this.pFY = ObjectAnimator.ofFloat(childAt, "translationX", (-(this.Czi + childAt.getWidth())) / 2, 0.0f);
        } else {
            this.pFY = ObjectAnimator.ofFloat(childAt, "translationX", (this.Czi + childAt.getWidth()) / 2, 0.0f);
        }
        this.pFY.setInterpolator(new LinearInterpolator());
        this.pFY.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ax.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt.setVisibility(0);
            }
        });
        this.gb.setDuration(500L);
        this.pFY.setDuration(500L);
        this.gb.start();
        this.pFY.start();
        if (this.eo) {
            this.CJb--;
        } else {
            this.CJb++;
        }
        postDelayed(this.ED, 2000L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vA
    public void pFY() {
        removeCallbacks(this.ED);
        ObjectAnimator objectAnimator = this.gb;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.gb.cancel();
        }
        ObjectAnimator objectAnimator2 = this.pFY;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.pFY.cancel();
        }
        super.pFY();
    }

    public ax(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        this.CJb = 0;
        this.eo = false;
        this.ED = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ax.1
            @Override // java.lang.Runnable
            public void run() {
                ax.this.gb();
            }
        };
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.Ofk - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.ED, 2500L);
    }
}
