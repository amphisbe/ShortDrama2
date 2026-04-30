package com.bytedance.sdk.openadsdk.pn;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ofk extends LQ {
    public Ofk(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.pn.LQ, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public Ofk(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ
    public void gb(Context context) {
        int iPFY = Lb.pFY(context, 10.0f);
        int iPFY2 = Lb.pFY(context, 16.0f);
        int iPFY3 = Lb.pFY(context, 15.0f);
        int iPFY4 = Lb.pFY(context, 20.0f);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        czi.setLayoutParams(layoutParams);
        addView(czi);
        com.bytedance.sdk.openadsdk.core.jK.ax axVarJK = jK(context);
        this.gb = axVarJK;
        axVarJK.setId(YM.xz);
        this.gb.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        czi.addView(this.gb);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVarCHk = cHk(context);
        this.pFY = gqVarCHk;
        gqVarCHk.setId(YM.eE);
        this.pFY.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        czi.addView(this.pFY);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi2 = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        int i = YM.KY;
        czi2.setId(i);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, Lb.pFY(context, 60.0f));
        layoutParams2.addRule(12);
        layoutParams2.rightMargin = iPFY3;
        layoutParams2.leftMargin = iPFY3;
        layoutParams2.bottomMargin = iPFY3;
        layoutParams2.setMarginEnd(iPFY3);
        layoutParams2.setMarginStart(iPFY3);
        czi2.setBackgroundColor(Color.parseColor("#26000000"));
        czi2.setLayoutParams(layoutParams2);
        czi.addView(czi2);
        ZMn zMnCzi = Czi(context);
        this.ax = zMnCzi;
        int i2 = YM.UZV;
        zMnCzi.setId(i2);
        int iPFY5 = Lb.pFY(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iPFY5, iPFY5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.ax.setLayoutParams(layoutParams3);
        czi2.addView(this.ax);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkPFY = pFY(context);
        this.gq = ofkPFY;
        ofkPFY.setId(YM.Irz);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.leftMargin = iPFY4;
        layoutParams4.setMarginStart(iPFY4);
        layoutParams4.addRule(1, i2);
        layoutParams4.addRule(17, i2);
        this.gq.setLayoutParams(layoutParams4);
        czi2.addView(this.gq);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkGq = gq(context);
        this.cHk = ofkGq;
        ofkGq.setId(YM.bWe);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(Lb.pFY(context, 100.0f), Lb.pFY(context, 30.0f));
        layoutParams5.addRule(21);
        layoutParams5.addRule(11);
        layoutParams5.addRule(15);
        layoutParams5.rightMargin = iPFY;
        layoutParams5.setMarginEnd(iPFY);
        this.cHk.setLayoutParams(layoutParams5);
        czi2.addView(this.cHk);
        View viewOfk = Ofk(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(2, i);
        layoutParams6.leftMargin = iPFY2;
        layoutParams6.bottomMargin = iPFY;
        viewOfk.setLayoutParams(layoutParams6);
        czi.addView(viewOfk);
    }

    public Ofk(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ
    public com.bytedance.sdk.openadsdk.core.jK.Ofk gq(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkGq = super.gq(context);
        ofkGq.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_download_corner_bg"));
        ofkGq.setTextSize(2, 15.0f);
        return ofkGq;
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ
    public com.bytedance.sdk.openadsdk.core.jK.Ofk pFY(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkPFY = super.pFY(context);
        ofkPFY.setGravity(16);
        ofkPFY.setMaxWidth(Lb.pFY(context, 250.0f));
        ofkPFY.setTextColor(-1);
        ofkPFY.setTextSize(2, 17.0f);
        ofkPFY.setText("APP NAME");
        return ofkPFY;
    }
}
