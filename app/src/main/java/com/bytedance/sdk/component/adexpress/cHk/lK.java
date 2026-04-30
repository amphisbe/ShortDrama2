package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class lK extends LinearLayout {
    private com.bytedance.sdk.component.adexpress.dynamic.gq.LQ Czi;
    private TextView ax;
    private com.bytedance.adsdk.pFY.cHk cHk;
    private TextView gb;
    private gb gq;
    private LinearLayout jK;
    private com.bytedance.sdk.component.utils.Wm pFY;

    public interface gb {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    private void gb(Context context, View view) {
        setClipChildren(false);
        addView(view);
        this.jK = (LinearLayout) findViewById(2097610722);
        this.gb = (TextView) findViewById(2097610719);
        this.ax = (TextView) findViewById(2097610718);
        com.bytedance.adsdk.pFY.cHk chk = (com.bytedance.adsdk.pFY.cHk) findViewById(2097610706);
        this.cHk = chk;
        chk.setAnimation("lottie_json/twist_multi_angle.json");
        this.cHk.setImageAssetsFolder("images/");
        this.cHk.gb(true);
    }

    public TextView getTopTextView() {
        return this.gb;
    }

    public LinearLayout getWriggleLayout() {
        return this.jK;
    }

    public View getWriggleProgressIv() {
        return this.cHk;
    }

    public void setOnShakeViewListener(gb gbVar) {
        this.gq = gbVar;
    }

    public void setShakeText(String str) {
        this.ax.setText(str);
    }

    public lK(Context context, View view, com.bytedance.sdk.component.adexpress.dynamic.gq.LQ lq) {
        super(context);
        this.Czi = lq;
        gb(context, view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.pFY == null) {
                this.pFY = new com.bytedance.sdk.component.utils.Wm(getContext().getApplicationContext(), 2);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.cHk.lK.2
            };
            com.bytedance.sdk.component.adexpress.dynamic.gq.LQ lq = this.Czi;
            if (lq != null) {
                lq.ax();
                this.Czi.jK();
                this.Czi.cHk();
                this.Czi.Ofk();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            com.bytedance.adsdk.pFY.cHk chk = this.cHk;
            if (chk != null) {
                chk.jK();
            }
        } catch (Exception unused) {
        }
    }

    public void gb() {
        postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.cHk.lK.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    lK.this.cHk.gb();
                } catch (Throwable unused) {
                }
            }
        }, 500L);
    }
}
