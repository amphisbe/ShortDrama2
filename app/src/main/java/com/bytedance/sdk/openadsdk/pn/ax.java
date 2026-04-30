package com.bytedance.sdk.openadsdk.pn;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax extends LQ {
    public ax(Context context) {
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

    public ax(Context context, AttributeSet attributeSet) {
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
        layoutParams.weight = 337.0f;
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
        layoutParams3.weight = 263.0f;
        jKVar2.setLayoutParams(layoutParams3);
        jKVar2.setOrientation(1);
        jKVar2.setGravity(81);
        int iPFY2 = Lb.pFY(context, 16.0f);
        jKVar2.setPadding(iPFY2, iPFY2, iPFY2, iPFY2);
        jKVar.addView(jKVar2);
        ZMn zMnCzi = Czi(context);
        this.ax = zMnCzi;
        zMnCzi.setId(YM.UZV);
        int iPFY3 = Lb.pFY(context, 45.0f);
        this.ax.setLayoutParams(new LinearLayout.LayoutParams(iPFY3, iPFY3));
        jKVar2.addView(this.ax);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkPFY = pFY(context);
        this.gq = ofkPFY;
        ofkPFY.setId(YM.Irz);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = Lb.pFY(context, 4.0f);
        this.gq.setLayoutParams(layoutParams4);
        jKVar2.addView(this.gq);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkAx = ax(context);
        this.jK = ofkAx;
        ofkAx.setId(YM.xw);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = iPFY;
        layoutParams5.bottomMargin = Lb.pFY(context, 25.0f);
        this.jK.setLayoutParams(layoutParams5);
        jKVar2.addView(this.jK);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkGq = gq(context);
        this.cHk = ofkGq;
        ofkGq.setId(YM.bWe);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, Lb.pFY(context, 32.0f));
        layoutParams6.topMargin = iPFY2;
        this.cHk.setLayoutParams(layoutParams6);
        jKVar2.addView(this.cHk);
    }

    public ax(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ
    public com.bytedance.sdk.openadsdk.core.jK.Ofk pFY(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkPFY = super.pFY(context);
        ofkPFY.setTextColor(-1);
        return ofkPFY;
    }
}
