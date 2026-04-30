package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi extends ED {
    private AnimatorSet ax;
    private TextView gb;
    private View pFY;

    private void pFY(Context context) {
        View viewGb = com.bytedance.sdk.component.adexpress.ax.gb.gb(context);
        this.pFY = viewGb;
        addView(viewGb);
        setClipChildren(false);
        this.gb = (TextView) findViewById(2097610748);
    }

    @Override // com.bytedance.sdk.component.adexpress.cHk.ED, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.cHk.ED
    public void gb(Context context) {
    }

    @Override // com.bytedance.sdk.component.adexpress.cHk.ED, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void gq() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.pFY, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), -3.0f));
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.pFY, "alpha", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.ax.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.ax.setDuration(1000L);
        this.ax.start();
    }

    @Override // com.bytedance.sdk.component.adexpress.cHk.ED
    public void gb() {
        gq();
    }

    public void setButtonText(String str) {
        if (this.gb == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.gb.setText(str);
    }

    public Czi(Context context) {
        super(context);
        this.ax = new AnimatorSet();
        pFY(context);
    }

    @Override // com.bytedance.sdk.component.adexpress.cHk.ED
    public void pFY() {
        this.ax.cancel();
    }
}
