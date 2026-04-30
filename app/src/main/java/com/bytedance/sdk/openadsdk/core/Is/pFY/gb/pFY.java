package com.bytedance.sdk.openadsdk.core.Is.pFY.gb;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.adsdk.pFY.cHk;
import com.bytedance.adsdk.ugeno.gq;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY extends cHk {
    private gq gb;

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void gb(gq gqVar) {
        this.gb = gqVar;
    }

    public pFY(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.pFY.cHk, android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.Czi();
        }
    }

    @Override // com.bytedance.adsdk.pFY.cHk, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.Ofk();
        }
    }
}
