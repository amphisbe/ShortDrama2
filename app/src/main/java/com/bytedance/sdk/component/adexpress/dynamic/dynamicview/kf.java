package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class kf extends cHk {
    String gb;
    com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk pFY;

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

    private com.bytedance.sdk.component.adexpress.cHk.LQ getLottieView() {
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk = this.Db;
        if (ofk == null || ofk.LQ() == null || this.Is == null || TextUtils.isEmpty(this.gb)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK = this.Db.LQ().jK();
        String strFR = chkJK != null ? chkJK.FR() : "";
        if (TextUtils.isEmpty(strFR)) {
            return null;
        }
        String str = this.gb + "static/lotties/" + strFR + ".json";
        com.bytedance.sdk.component.adexpress.cHk.LQ lq = new com.bytedance.sdk.component.adexpress.cHk.LQ(this.Is);
        lq.setImageLottieTosPath(str);
        lq.Ofk();
        return lq;
    }

    public kf(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, String str) {
        super(context, dynamicRootView, ofk);
        this.gb = str;
        this.pFY = ofk;
        com.bytedance.sdk.component.adexpress.cHk.LQ lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }
}
