package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class LQ extends RelativeLayout {
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public LQ(Context context) {
        super(context);
        gb();
    }

    private void gb() {
        Context context = getContext();
        int iPFY = Lb.pFY(context, 12.0f);
        setLayoutParams(new ViewGroup.LayoutParams(-1, Lb.pFY(context, 44.0f)));
        setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setId(520093720);
        gqVar.setClickable(true);
        gqVar.setFocusable(true);
        gqVar.setImageDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_leftbackicon_selector"));
        int iPFY2 = Lb.pFY(context, 24.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iPFY2, iPFY2);
        layoutParams.leftMargin = iPFY;
        layoutParams.addRule(15);
        addView(gqVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar2.setId(520093716);
        gqVar2.setClickable(true);
        gqVar2.setFocusable(true);
        gqVar2.setImageDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_titlebar_close_seletor"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iPFY2, iPFY2);
        layoutParams2.leftMargin = iPFY;
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, 520093720);
        addView(gqVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar3 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        int i = com.bytedance.sdk.openadsdk.utils.YM.MIe;
        gqVar3.setId(i);
        gqVar3.setImageDrawable(bwT.ax(context, "tt_ad_feedback_new"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iPFY2, iPFY2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = iPFY;
        addView(gqVar3, layoutParams3);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setId(com.bytedance.sdk.openadsdk.utils.YM.eff);
        ofk.setSingleLine(true);
        ofk.setEllipsize(TextUtils.TruncateAt.END);
        ofk.setGravity(17);
        ofk.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        ofk.setTextSize(1, 16.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(Lb.pFY(context, 240.0f), -2);
        layoutParams4.addRule(15);
        layoutParams4.addRule(1, 520093716);
        layoutParams4.addRule(0, i);
        int iPFY3 = Lb.pFY(context, 25.0f);
        layoutParams4.rightMargin = iPFY3;
        layoutParams4.leftMargin = iPFY3;
        addView(ofk, layoutParams4);
    }
}
