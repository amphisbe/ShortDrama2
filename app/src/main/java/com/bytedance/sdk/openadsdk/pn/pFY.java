package com.bytedance.sdk.openadsdk.pn;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY extends LQ {
    public pFY(Context context) {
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

    public pFY(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ
    public void gb(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        jKVar.setOrientation(1);
        addView(jKVar);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 2.0f;
        axVar.setLayoutParams(layoutParams);
        jKVar.addView(axVar);
        com.bytedance.sdk.openadsdk.core.jK.ax axVarJK = jK(context);
        this.gb = axVarJK;
        axVarJK.setId(YM.xz);
        this.gb.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        axVar.addView(this.gb);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVarCHk = cHk(context);
        this.pFY = gqVarCHk;
        gqVarCHk.setId(YM.eE);
        this.pFY.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        axVar.addView(this.pFY);
        PAGLogoView pAGLogoViewOfk = Ofk(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        int iPFY = Lb.pFY(context, 10.0f);
        layoutParams2.leftMargin = iPFY;
        layoutParams2.topMargin = iPFY;
        layoutParams2.bottomMargin = iPFY;
        pAGLogoViewOfk.setLayoutParams(layoutParams2);
        axVar.addView(pAGLogoViewOfk);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        jKVar2.setLayoutParams(layoutParams3);
        jKVar2.setOrientation(1);
        jKVar2.setGravity(81);
        int iPFY2 = Lb.pFY(context, 16.0f);
        jKVar2.setPadding(iPFY2, iPFY2, iPFY2, iPFY2);
        jKVar.addView(jKVar2);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        czi.setId(YM.PeT);
        czi.setLayoutParams(new LinearLayout.LayoutParams(-2, Lb.pFY(context, 40.0f)));
        czi.setGravity(17);
        jKVar2.addView(czi);
        ZMn zMnCzi = Czi(context);
        this.ax = zMnCzi;
        zMnCzi.setId(YM.UZV);
        int iPFY3 = Lb.pFY(context, 35.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iPFY3, iPFY3);
        layoutParams4.addRule(20);
        layoutParams4.addRule(9);
        layoutParams4.addRule(15);
        this.ax.setLayoutParams(layoutParams4);
        czi.addView(this.ax);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkPFY = pFY(context);
        this.gq = ofkPFY;
        ofkPFY.setId(YM.Irz);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, iPFY * 2);
        int iPFY4 = Lb.pFY(context, 6.0f);
        layoutParams5.leftMargin = iPFY4;
        layoutParams5.setMarginStart(iPFY4);
        layoutParams5.addRule(1, this.ax.getId());
        layoutParams5.addRule(17, this.ax.getId());
        this.gq.setLayoutParams(layoutParams5);
        czi.addView(this.gq);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkAx = ax(context);
        this.jK = ofkAx;
        ofkAx.setId(YM.xw);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, Lb.pFY(context, 20.0f));
        layoutParams6.addRule(3, this.gq.getId());
        layoutParams6.addRule(8, this.ax.getId());
        layoutParams6.addRule(17, this.ax.getId());
        layoutParams6.addRule(1, this.ax.getId());
        layoutParams6.leftMargin = iPFY4;
        layoutParams6.setMarginStart(iPFY4);
        this.jK.setLayoutParams(layoutParams6);
        czi.addView(this.jK);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkGq = gq(context);
        this.cHk = ofkGq;
        ofkGq.setId(YM.bWe);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, Lb.pFY(context, 22.0f));
        layoutParams7.topMargin = iPFY2;
        this.cHk.setLayoutParams(layoutParams7);
        jKVar2.addView(this.cHk);
    }

    public pFY(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ
    public com.bytedance.sdk.openadsdk.core.jK.Ofk ax(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkAx = super.ax(context);
        ofkAx.setTextColor(-1);
        return ofkAx;
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ
    public com.bytedance.sdk.openadsdk.core.jK.Ofk pFY(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkPFY = super.pFY(context);
        ofkPFY.setTextColor(-1);
        ofkPFY.setTextSize(2, 13.0f);
        ofkPFY.setText("Pangle");
        return ofkPFY;
    }
}
