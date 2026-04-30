package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class jK extends FrameLayout {
    private ImageView gb;
    private AnimatorSet pFY;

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
        ImageView imageView = new ImageView(getContext());
        this.gb = imageView;
        imageView.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(getContext(), "tt_white_hand"));
        int iGb = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iGb, iGb);
        layoutParams.gravity = 17;
        addView(this.gb, layoutParams);
    }

    private void gq() {
        this.pFY = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.gb, "scaleX", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.gb, "scaleY", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(2000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.pFY.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void gb() {
        AnimatorSet animatorSet = this.pFY;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void pFY() {
        AnimatorSet animatorSet = this.pFY;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public jK(Context context) {
        super(context);
        ax();
        gq();
    }
}
