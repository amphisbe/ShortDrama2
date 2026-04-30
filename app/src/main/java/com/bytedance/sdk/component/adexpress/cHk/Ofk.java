package com.bytedance.sdk.component.adexpress.cHk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Ofk extends ED {
    private ImageView ax;
    private AnimatorSet cHk;
    private TextView gb;
    private ImageView gq;
    private int jK;
    private ImageView pFY;

    private void gq() {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.setDuration(2000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.start();
    }

    private void pFY(Context context) {
        addView(com.bytedance.sdk.component.adexpress.ax.gb.pFY(context));
        this.pFY = (ImageView) findViewById(2097610751);
        this.ax = (ImageView) findViewById(2097610750);
        this.gq = (ImageView) findViewById(2097610749);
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

    @Override // com.bytedance.sdk.component.adexpress.cHk.ED
    public void gb() {
        gq();
    }

    public float getAlphaColor() {
        return this.jK;
    }

    public void setAlphaColor(int i) {
        if (i < 0 || i > 60) {
            return;
        }
        int i2 = i + 195;
        ImageView imageView = this.gq;
        int iRgb = Color.rgb(i2, i2, i2);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(iRgb, mode);
        int i3 = ((i + 20) % 60) + 195;
        this.ax.setColorFilter(Color.rgb(i3, i3, i3), mode);
        int i4 = ((i + 40) % 60) + 195;
        this.pFY.setColorFilter(Color.rgb(i4, i4, i4), mode);
    }

    public void setButtonText(String str) {
        if (this.gb == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.gb.setText(str);
    }

    public Ofk(Context context) {
        super(context);
        this.cHk = new AnimatorSet();
        pFY(context);
    }

    @Override // com.bytedance.sdk.component.adexpress.cHk.ED
    public void pFY() {
        this.cHk.cancel();
    }
}
