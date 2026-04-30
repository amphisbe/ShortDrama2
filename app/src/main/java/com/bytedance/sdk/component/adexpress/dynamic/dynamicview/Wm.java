package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Wm extends cHk {
    private int gb;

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

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK
    public void cHk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.Czi, this.Ofk);
        layoutParams.topMargin = this.LQ;
        int i = this.id + this.gb;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public Wm(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        this.gb = 0;
        com.bytedance.sdk.component.adexpress.cHk.Wm wm = new com.bytedance.sdk.component.adexpress.cHk.Wm(context, null);
        this.kf = wm;
        wm.setTag(Integer.valueOf(getClickArea()));
        addView(this.kf, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int iGb = (int) ((com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.jK()) * 5.0f) + com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.ax() + com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.gq())));
        if (this.Czi > iGb && 4 == this.Rct.Ofk()) {
            this.gb = (this.Czi - iGb) / 2;
        }
        this.Czi = iGb;
        return new FrameLayout.LayoutParams(this.Czi, this.Ofk);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        double d;
        DynamicRootView dynamicRootView;
        super.id();
        double dDb = this.Rct.Db();
        if (com.bytedance.sdk.component.adexpress.gq.pFY() && (dDb < 0.0d || dDb > 5.0d || ((dynamicRootView = this.pn) != null && dynamicRootView.getRenderRequest() != null && this.pn.getRenderRequest().LQ() != 4))) {
            this.kf.setVisibility(8);
            return true;
        }
        if (dDb >= 0.0d && dDb <= 5.0d) {
            d = dDb;
        } else {
            d = 5.0d;
        }
        this.kf.setVisibility(0);
        ((com.bytedance.sdk.component.adexpress.cHk.Wm) this.kf).gb(d, this.Rct.Czi(), (int) this.Rct.jK(), ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.pFY())) + ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.gb())) + ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.jK())));
        return true;
    }
}
