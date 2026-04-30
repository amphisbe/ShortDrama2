package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class pFY extends FrameLayout {
    private ImageView Czi;
    private Context LQ;
    private int Ofk;
    private boolean ax;
    private View cHk;
    private AnimatorSet gb;
    private View gq;
    private int id;
    private View jK;
    private ObjectAnimator pFY;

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
        View view = new View(this.LQ);
        this.gq = view;
        view.setBackground(gb("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (((double) this.Ofk) * 0.45d), (int) (((double) this.id) * 0.45d));
        layoutParams.gravity = 17;
        this.gq.setLayoutParams(layoutParams);
        addView(this.gq);
        View view2 = new View(this.LQ);
        this.jK = view2;
        view2.setBackground(gb("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (((double) this.Ofk) * 0.25d), (int) (((double) this.id) * 0.25d));
        layoutParams2.gravity = 17;
        this.jK.setLayoutParams(layoutParams2);
        addView(this.jK);
        View view3 = new View(this.LQ);
        this.cHk = view3;
        view3.setBackground(gb("#807BBEFF", "#FF7BBEFF"));
        int i = this.Ofk;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (((double) i) * 0.25d), (int) (((double) i) * 0.25d));
        layoutParams3.gravity = 17;
        this.cHk.setLayoutParams(layoutParams3);
        addView(this.cHk);
        ImageView imageView = new ImageView(this.LQ);
        this.Czi = imageView;
        imageView.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(getContext(), "tt_blue_hand"));
        this.Czi.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (((double) this.Ofk) * 0.62d), (int) (((double) this.id) * 0.53d));
        layoutParams4.gravity = 17;
        layoutParams4.topMargin = (layoutParams4.width / 2) - 5;
        layoutParams4.leftMargin = (layoutParams4.height / 2) - 5;
        this.Czi.setLayoutParams(layoutParams4);
        addView(this.Czi);
    }

    private void gq() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.gq, "scaleX", 1.0f, 2.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.gq, "scaleY", 1.0f, 2.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.jK, "scaleX", 1.0f, 2.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.jK, "scaleY", 1.0f, 2.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.cHk, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.cHk, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.Czi, "rotation", 0.0f, -20.0f, 0.0f);
        this.pFY = objectAnimatorOfFloat7;
        objectAnimatorOfFloat7.setDuration(1000L);
        this.gb.setDuration(1500L);
        this.gb.setInterpolator(new AccelerateDecelerateInterpolator());
        this.gb.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
        this.gb.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.pFY.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                pFY.this.ax = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (pFY.this.ax) {
                    return;
                }
                pFY.this.pFY.start();
                pFY.this.gb.start();
            }
        });
    }

    public void pFY() {
        this.ax = true;
        ObjectAnimator objectAnimator = this.pFY;
        if (objectAnimator == null || this.gb == null) {
            return;
        }
        objectAnimator.cancel();
        this.gb.cancel();
    }

    public pFY(Context context, int i, int i2) {
        super(context);
        this.ax = false;
        this.gb = new AnimatorSet();
        this.Ofk = i;
        this.id = i2;
        this.LQ = context;
        ax();
        gq();
    }

    private GradientDrawable gb(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(1, Color.parseColor(str2));
        return gradientDrawable;
    }

    public void gb() {
        this.ax = false;
        ObjectAnimator objectAnimator = this.pFY;
        if (objectAnimator == null || this.gb == null) {
            return;
        }
        objectAnimator.start();
        this.gb.start();
    }
}
