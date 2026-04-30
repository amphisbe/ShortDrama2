package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ZMn extends cHk {
    private TextView CJb;
    private TextView ED;
    private LinearLayout bwT;
    private TextView eo;
    private TextView gb;
    private TextView pFY;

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

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.Czi, this.Ofk);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK
    public boolean gq() {
        this.gb.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.gb.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.pFY.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.pFY.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.CJb.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.CJb.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        this.CJb.setText("Function");
        this.pFY.setText("Permission list");
        this.eo.setText(" | ");
        this.ED.setText(" | ");
        this.gb.setText("Privacy policy");
        com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi = this.Rct;
        if (czi != null) {
            this.CJb.setTextColor(czi.Czi());
            this.CJb.setTextSize(this.Rct.jK());
            this.pFY.setTextColor(this.Rct.Czi());
            this.pFY.setTextSize(this.Rct.jK());
            this.eo.setTextColor(this.Rct.Czi());
            this.ED.setTextColor(this.Rct.Czi());
            this.gb.setTextColor(this.Rct.Czi());
            this.gb.setTextSize(this.Rct.jK());
            return false;
        }
        this.CJb.setTextColor(-1);
        this.CJb.setTextSize(12.0f);
        this.pFY.setTextColor(-1);
        this.pFY.setTextSize(12.0f);
        this.eo.setTextColor(-1);
        this.ED.setTextColor(-1);
        this.gb.setTextColor(-1);
        this.gb.setTextSize(12.0f);
        return false;
    }

    public ZMn(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        this.gb = new TextView(this.Is);
        this.pFY = new TextView(this.Is);
        this.CJb = new TextView(this.Is);
        this.bwT = new LinearLayout(this.Is);
        this.eo = new TextView(this.Is);
        this.ED = new TextView(this.Is);
        this.gb.setTag(9);
        this.pFY.setTag(10);
        this.CJb.setTag(12);
        this.bwT.addView(this.CJb);
        this.bwT.addView(this.ED);
        this.bwT.addView(this.pFY);
        this.bwT.addView(this.eo);
        this.bwT.addView(this.gb);
        addView(this.bwT, getWidgetLayoutParams());
    }
}
