package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class OR extends cHk implements com.bytedance.sdk.component.adexpress.dynamic.ax {
    private boolean gb;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax
    public void gb(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        setVisibility(i2);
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

    public OR(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        this.Czi = this.Ofk;
        ImageView imageView = new ImageView(context);
        this.kf = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.kf, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().lK()) {
                this.kf.setVisibility(8);
                setVisibility(8);
            }
            this.gb = dynamicRootView.getRenderRequest().Db();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        Drawable drawableAx;
        super.id();
        View view = this.kf;
        if (view != null) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
            Drawable drawableGb = com.bytedance.sdk.component.adexpress.gq.ax.gb(getContext(), this.Rct);
            if (drawableGb != null) {
                ((ImageView) this.kf).setBackground(drawableGb);
            }
            if (this.gb) {
                drawableAx = com.bytedance.sdk.component.utils.bwT.ax(getContext(), "tt_close_btn");
            } else {
                drawableAx = com.bytedance.sdk.component.utils.bwT.ax(getContext(), "tt_skip_btn");
            }
            if (drawableAx != null) {
                drawableAx.setAutoMirrored(true);
                ((ImageView) this.kf).setImageDrawable(drawableAx);
            }
            int iGb = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.pFY());
            this.kf.setPadding(iGb, iGb, iGb, iGb);
        }
        setVisibility(8);
        return true;
    }
}
