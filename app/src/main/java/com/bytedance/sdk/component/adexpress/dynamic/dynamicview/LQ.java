package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LQ extends cHk {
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

    public LQ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            ImageView imageView = new ImageView(context);
            this.kf = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.Czi = this.Ofk;
        } else {
            this.kf = new TextView(context);
        }
        this.kf.setTag(3);
        addView(this.kf, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.kf);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().Ofk() || !dynamicRootView.getRenderRequest().lK()) {
                this.kf.setVisibility(8);
                setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        super.id();
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            Drawable drawableGb = com.bytedance.sdk.component.adexpress.gq.ax.gb(getContext(), this.Rct);
            if (drawableGb != null) {
                ((ImageView) this.kf).setBackground(drawableGb);
            }
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int iGq = com.bytedance.sdk.component.utils.bwT.gq(getContext(), "tt_reward_full_feedback");
            if (iGq > 0) {
                ((ImageView) this.kf).setImageResource(iGq);
            }
        }
        return true;
    }
}
