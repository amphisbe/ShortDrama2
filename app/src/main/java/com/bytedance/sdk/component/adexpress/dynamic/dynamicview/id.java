package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class id extends cHk {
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

    public id(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            this.kf = new ImageView(context);
        } else {
            this.kf = new com.bytedance.sdk.component.adexpress.cHk.id(context);
        }
        this.kf.setTag(3);
        addView(this.kf, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.kf);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        super.id();
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            Drawable drawableGb = com.bytedance.sdk.component.adexpress.gq.ax.gb(getContext(), this.Rct);
            if (drawableGb != null) {
                this.kf.setBackground(drawableGb);
            }
            int iGq = com.bytedance.sdk.component.utils.bwT.gq(getContext(), "tt_close_btn");
            if (iGq > 0) {
                ((ImageView) this.kf).setImageResource(iGq);
            }
            ((ImageView) this.kf).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int iGb = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.ZMn());
        View view = this.kf;
        if (view instanceof com.bytedance.sdk.component.adexpress.cHk.id) {
            ((com.bytedance.sdk.component.adexpress.cHk.id) view).setRadius((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.kf()));
            ((com.bytedance.sdk.component.adexpress.cHk.id) this.kf).setStrokeWidth(iGb);
            ((com.bytedance.sdk.component.adexpress.cHk.id) this.kf).setStrokeColor(this.Rct.YM());
            ((com.bytedance.sdk.component.adexpress.cHk.id) this.kf).setBgColor(this.Rct.ixo());
            ((com.bytedance.sdk.component.adexpress.cHk.id) this.kf).setDislikeColor(this.Rct.Czi());
            ((com.bytedance.sdk.component.adexpress.cHk.id) this.kf).setDislikeWidth((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, 1.0f));
        }
        return true;
    }
}
