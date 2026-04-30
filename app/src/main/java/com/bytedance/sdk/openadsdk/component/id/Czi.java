package com.bytedance.sdk.openadsdk.component.id;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi extends com.bytedance.sdk.openadsdk.core.jK.Czi {
    private final com.bytedance.sdk.openadsdk.core.jK.Ofk ax;
    private final com.bytedance.sdk.openadsdk.core.jK.gq gb;
    private final com.bytedance.sdk.openadsdk.core.jK.gq pFY;

    @Override // com.bytedance.sdk.openadsdk.core.jK.Czi, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.Czi, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk getTopCountDown() {
        return this.ax;
    }

    public View getTopDislike() {
        return this.gb;
    }

    public com.bytedance.sdk.openadsdk.core.jK.gq getTopSkip() {
        return this.pFY;
    }

    public Czi(@NonNull Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int iPFY = Lb.pFY(context, 12.0f);
        int iPFY2 = Lb.pFY(context, 16.0f);
        int iPFY3 = Lb.pFY(context, 20.0f);
        int iPFY4 = Lb.pFY(context, 24.0f);
        int iPFY5 = Lb.pFY(context, 28.0f);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        this.gb = gqVar;
        gqVar.setId(520093713);
        int iPFY6 = Lb.pFY(getContext(), 5.0f);
        gqVar.setPadding(iPFY6, iPFY6, iPFY6, iPFY6);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        gqVar.setScaleType(scaleType);
        gqVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.gb());
        gqVar.setImageResource(bwT.gq(ZMn.gb(), "tt_reward_full_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iPFY5, iPFY5);
        layoutParams.topMargin = iPFY3;
        layoutParams.leftMargin = iPFY2;
        layoutParams.setMarginStart(iPFY2);
        gqVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        this.pFY = gqVar2;
        gqVar2.setId(520093714);
        gqVar2.setPadding(iPFY6, iPFY6, iPFY6, iPFY6);
        gqVar2.setScaleType(scaleType);
        gqVar2.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.gb());
        gqVar2.setImageResource(bwT.gq(ZMn.gb(), "tt_close_btn"));
        if (gqVar2.getDrawable() != null) {
            gqVar2.getDrawable().setAutoMirrored(true);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iPFY5, iPFY5);
        layoutParams2.topMargin = iPFY3;
        layoutParams2.rightMargin = iPFY2;
        layoutParams2.setMarginEnd(iPFY2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(21);
        gqVar2.setLayoutParams(layoutParams2);
        gqVar2.setVisibility(4);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.ax = ofk;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, iPFY4);
        layoutParams3.topMargin = iPFY3;
        layoutParams3.rightMargin = iPFY2;
        layoutParams3.addRule(11);
        layoutParams3.setMarginEnd(iPFY2);
        layoutParams3.addRule(21);
        ofk.setLayoutParams(layoutParams3);
        ofk.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.pFY());
        ofk.setGravity(17);
        ofk.setPadding(iPFY, 0, iPFY, 0);
        ofk.setTextColor(-1);
        ofk.setTextSize(1, 14.0f);
        ofk.setVisibility(4);
        addView(gqVar);
        addView(ofk);
        addView(gqVar2);
    }
}
