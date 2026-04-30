package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pn extends cHk {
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

    public pn(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        ImageView imageView = new ImageView(context);
        this.kf = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            this.Ofk = Math.max(dynamicRootView.getLogoUnionHeight(), this.Ofk);
        }
        addView(this.kf, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        super.id();
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        DynamicRootView dynamicRootView = this.pn;
        if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null && !TextUtils.isEmpty(this.pn.getRenderRequest().rpe())) {
            String strRpe = this.pn.getRenderRequest().rpe();
            if (strRpe.equals("logo")) {
                ((ImageView) this.kf).setImageResource(com.bytedance.sdk.component.utils.bwT.gq(getContext(), "tt_ad_logo"));
            } else {
                com.bytedance.sdk.component.jK.LQ lqJK = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().jK().gb(strRpe).gb(this.Czi).pFY(this.Ofk).gq(this.Czi).jK(this.Ofk);
                String strPn = this.pn.getRenderRequest().pn();
                if (!TextUtils.isEmpty(strPn)) {
                    lqJK.pFY(strPn);
                }
                lqJK.gb((ImageView) this.kf);
            }
        } else {
            setVisibility(8);
        }
        ((ImageView) this.kf).setColorFilter(this.Rct.Czi(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
