package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Czi extends cHk {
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

    public Czi(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.gb gbVar = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.gb(context);
        this.kf = gbVar;
        gbVar.setTag(Integer.valueOf(getClickArea()));
        addView(this.kf, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (com.bytedance.sdk.component.adexpress.gq.pFY() && "fillButton".equals(this.Db.LQ().pFY())) {
            ((TextView) this.kf).setEllipsize(TextUtils.TruncateAt.END);
            ((TextView) this.kf).setMaxLines(1);
            FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
            widgetLayoutParams.width -= this.Rct.fw() * 2;
            widgetLayoutParams.height -= this.Rct.fw() * 2;
            widgetLayoutParams.topMargin += this.Rct.fw();
            int iFw = widgetLayoutParams.leftMargin + this.Rct.fw();
            widgetLayoutParams.leftMargin = iFw;
            widgetLayoutParams.setMarginStart(iFw);
            widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
            return widgetLayoutParams;
        }
        return super.getWidgetLayoutParams();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        super.id();
        if (TextUtils.equals("download-progress-button", this.Db.LQ().pFY()) && TextUtils.isEmpty(this.Rct.LQ())) {
            this.kf.setVisibility(4);
            return true;
        }
        this.kf.setTextAlignment(this.Rct.Ofk());
        ((TextView) this.kf).setText(this.Rct.LQ());
        ((TextView) this.kf).setTextColor(this.Rct.Czi());
        ((TextView) this.kf).setTextSize(this.Rct.jK());
        ((TextView) this.kf).setGravity(17);
        ((TextView) this.kf).setIncludeFontPadding(false);
        if ("fillButton".equals(this.Db.LQ().pFY())) {
            this.kf.setPadding(0, 0, 0, 0);
        } else {
            this.kf.setPadding(this.Rct.ax(), this.Rct.pFY(), this.Rct.gq(), this.Rct.gb());
        }
        return true;
    }
}
