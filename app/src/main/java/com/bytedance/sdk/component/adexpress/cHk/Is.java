package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Is extends FrameLayout {
    private final Rct ax;
    private final TextView gb;
    private final RotateAnimation gq;
    private final ImageView pFY;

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

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable getHaloAnimation() {
        return new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.Is.1
            @Override // java.lang.Runnable
            public void run() {
                Is.this.pFY.startAnimation(Is.this.gq);
                Is.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.Is.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Is.this.ax.gb(4);
                    }
                }, 100L);
                Is.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.Is.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Is.this.ax.gb(4);
                    }
                }, 300L);
                Is is = Is.this;
                is.postDelayed(is.getHaloAnimation(), 1200L);
            }
        };
    }

    public void gb() {
        postDelayed(getHaloAnimation(), 300L);
    }

    public void pFY() {
        this.gq.cancel();
    }

    public Is(@NonNull Context context) {
        super(context);
        addView(com.bytedance.sdk.component.adexpress.ax.gb.gq(context));
        this.gb = (TextView) findViewById(2097610742);
        this.pFY = (ImageView) findViewById(2097610745);
        this.ax = (Rct) findViewById(2097610744);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.gq = rotateAnimation;
        rotateAnimation.setDuration(300L);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "Slide or click to jump to the details page or third-party application";
        }
        TextView textView = this.gb;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
