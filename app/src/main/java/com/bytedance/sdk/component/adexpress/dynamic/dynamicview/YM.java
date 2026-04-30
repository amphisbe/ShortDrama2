package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class YM extends cHk implements com.bytedance.sdk.component.adexpress.dynamic.pFY {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK
    public boolean jK() {
        return true;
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

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pFY
    public void setSoundMute(boolean z) {
        ((ImageView) this.kf).setImageResource(z ? com.bytedance.sdk.component.utils.bwT.gq(getContext(), "tt_reward_full_mute") : com.bytedance.sdk.component.utils.bwT.gq(getContext(), "tt_reward_full_unmute"));
        if (((ImageView) this.kf).getDrawable() != null) {
            ((ImageView) this.kf).getDrawable().setAutoMirrored(true);
        }
    }

    public YM(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        ImageView imageView = new ImageView(context);
        this.kf = imageView;
        imageView.setTag(5);
        addView(this.kf, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().lK()) {
            this.kf.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        super.id();
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.pn.mIsMute);
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            Drawable drawableGb = com.bytedance.sdk.component.adexpress.gq.ax.gb(getContext(), this.Rct);
            if (drawableGb != null) {
                ((ImageView) this.kf).setBackground(drawableGb);
                return true;
            }
            return true;
        }
        ((ImageView) this.kf).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.gq.Ofk.gb(0, Integer.valueOf(this.Rct.ixo()), new int[]{this.Ofk / 2}, null, null, null));
        return true;
    }
}
