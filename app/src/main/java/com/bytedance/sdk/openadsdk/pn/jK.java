package com.bytedance.sdk.openadsdk.pn;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK extends LQ {
    private com.bytedance.sdk.openadsdk.core.jK.gq Czi;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk Ofk;

    public jK(Context context) {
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

    public jK(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.pn.LQ
    public void gb(Context context) {
        int iPFY = Lb.pFY(context, 6.0f);
        setPadding(iPFY, iPFY, iPFY, iPFY);
        com.bytedance.sdk.openadsdk.core.jK.ax axVarJK = jK(context);
        this.gb = axVarJK;
        axVarJK.setId(YM.xz);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int iPFY2 = Lb.pFY(context, 26.0f);
        layoutParams.topMargin = iPFY2;
        this.gb.setLayoutParams(layoutParams);
        addView(this.gb);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        this.Czi = gqVar;
        gqVar.setId(YM.hZZ);
        this.Czi.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = iPFY2;
        this.Czi.setLayoutParams(layoutParams2);
        addView(this.Czi);
        PAGLogoView pAGLogoViewOfk = Ofk(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        int iPFY3 = Lb.pFY(context, 10.0f);
        layoutParams3.leftMargin = iPFY3;
        layoutParams3.topMargin = iPFY3;
        layoutParams3.bottomMargin = iPFY3;
        pAGLogoViewOfk.setLayoutParams(layoutParams3);
        addView(pAGLogoViewOfk);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        jKVar.setOrientation(0);
        jKVar.setGravity(17);
        addView(jKVar);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.Ofk = ofk;
        ofk.setId(YM.Bt);
        this.Ofk.setEllipsize(TextUtils.TruncateAt.END);
        this.Ofk.setMaxLines(1);
        this.Ofk.setTextColor(-1);
        this.Ofk.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        this.Ofk.setLayoutParams(layoutParams4);
        jKVar.addView(this.Ofk);
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk getTtBuDescTV() {
        return this.Ofk;
    }

    public com.bytedance.sdk.openadsdk.core.jK.gq getTtBuImg() {
        return this.Czi;
    }

    public jK(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
