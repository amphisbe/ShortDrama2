package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ixo;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax extends FrameLayout {
    private ImageView ax;
    private AnimatorSet cHk;
    private Context gb;
    private TextView gq;
    private ZMn jK;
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

    private void cHk() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ax, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setRepeatMode(2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ax, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.cHk.setDuration(800L);
        this.cHk.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    private void jK() {
        FrameLayout frameLayout = new FrameLayout(this.gb);
        this.jK = new ZMn(this.gb);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 95.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.jK, layoutParams);
        this.pFY = new ImageView(this.gb);
        int iGb = ixo.gb(this.gb, 60.0f);
        this.pFY.setImageDrawable(com.bytedance.sdk.component.adexpress.gq.Ofk.gb(1, null, null, new int[]{iGb, iGb}, Integer.valueOf(ixo.gb(this.gb, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF"))));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 75.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.pFY, layoutParams2);
        this.ax = new ImageView(this.gb);
        int iGb2 = ixo.gb(this.gb, 50.0f);
        this.ax.setImageDrawable(com.bytedance.sdk.component.adexpress.gq.Ofk.gb(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), null, new int[]{iGb2, iGb2}, null, null));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 63.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.gb, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.ax, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.gb);
        this.gq = textView;
        textView.setTextColor(-1);
        this.gq.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.gq, layoutParams4);
    }

    public void ax() {
        this.jK.gb();
    }

    public void gb() {
        this.cHk.start();
    }

    public void gq() {
        this.jK.pFY();
        this.jK.ax();
    }

    public void pFY() {
        this.cHk.cancel();
    }

    public void setGuideText(String str) {
        this.gq.setText(str);
    }

    public ax(@NonNull Context context) {
        super(context);
        this.cHk = new AnimatorSet();
        this.gb = context;
        jK();
        cHk();
    }
}
