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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq extends LQ {
    public gq(Context context) {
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

    public gq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ
    public void gb(Context context) {
        int iPFY = Lb.pFY(context, 10.0f);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        jKVar.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        jKVar.setOrientation(1);
        jKVar.setPadding(iPFY, iPFY, iPFY, iPFY);
        addView(jKVar);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 3.0f;
        axVar.setLayoutParams(layoutParams2);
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
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        layoutParams3.leftMargin = iPFY;
        layoutParams3.topMargin = iPFY;
        layoutParams3.bottomMargin = iPFY;
        pAGLogoViewOfk.setLayoutParams(layoutParams3);
        axVar.addView(pAGLogoViewOfk);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 1.0f;
        czi.setLayoutParams(layoutParams4);
        jKVar.addView(czi);
        ZMn zMnCzi = Czi(context);
        this.ax = zMnCzi;
        int i = YM.UZV;
        zMnCzi.setId(i);
        int iPFY2 = Lb.pFY(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iPFY2, iPFY2);
        layoutParams5.addRule(15);
        this.ax.setLayoutParams(layoutParams5);
        czi.addView(this.ax);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkPFY = pFY(context);
        this.gq = ofkPFY;
        ofkPFY.setId(YM.Irz);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(15);
        layoutParams6.leftMargin = iPFY;
        layoutParams6.setMarginStart(iPFY);
        layoutParams6.addRule(1, i);
        layoutParams6.addRule(17, i);
        this.gq.setLayoutParams(layoutParams6);
        czi.addView(this.gq);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkGq = gq(context);
        this.cHk = ofkGq;
        ofkGq.setId(YM.bWe);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(Lb.pFY(context, 100.0f), Lb.pFY(context, 32.0f));
        layoutParams7.addRule(11);
        layoutParams7.addRule(21);
        layoutParams7.addRule(15);
        this.cHk.setLayoutParams(layoutParams7);
        czi.addView(this.cHk);
    }

    public gq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
