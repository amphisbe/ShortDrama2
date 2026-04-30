package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class id extends RelativeLayout {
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

    private void gb() {
        setId(com.bytedance.sdk.openadsdk.utils.YM.TXb);
        setBackgroundColor(-1);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, Lb.pFY(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        int i = com.bytedance.sdk.openadsdk.utils.YM.FR;
        gqVar.setId(i);
        gqVar.setClickable(true);
        gqVar.setFocusable(true);
        gqVar.setPadding(Lb.pFY(context, 12.0f), Lb.pFY(context, 14.0f), Lb.pFY(context, 12.0f), Lb.pFY(context, 14.0f));
        gqVar.setImageResource(bwT.gq(context, "tt_ad_xmark"));
        addView(gqVar, new RelativeLayout.LayoutParams(Lb.pFY(context, 40.0f), Lb.pFY(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        int i2 = com.bytedance.sdk.openadsdk.utils.YM.Kj;
        gqVar2.setId(i2);
        gqVar2.setPadding(Lb.pFY(context, 8.0f), Lb.pFY(context, 10.0f), Lb.pFY(context, 8.0f), Lb.pFY(context, 10.0f));
        gqVar2.setImageResource(bwT.gq(context, "tt_ad_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(Lb.pFY(context, 40.0f), Lb.pFY(context, 44.0f));
        layoutParams.addRule(11);
        addView(gqVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setId(com.bytedance.sdk.openadsdk.utils.YM.wQM);
        ofk.setSingleLine(true);
        ofk.setEllipsize(TextUtils.TruncateAt.END);
        ofk.setGravity(17);
        ofk.setTextColor(Color.parseColor("#222222"));
        ofk.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Lb.pFY(context, 191.0f), Lb.pFY(context, 24.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, i2);
        layoutParams2.addRule(1, i);
        int iPFY = Lb.pFY(context, 10.0f);
        layoutParams2.leftMargin = iPFY;
        layoutParams2.rightMargin = iPFY;
        addView(ofk, layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.cHk chk = new com.bytedance.sdk.openadsdk.core.jK.cHk(context, null, R.style.Widget.ProgressBar.Horizontal);
        chk.setId(com.bytedance.sdk.openadsdk.utils.YM.KiD);
        chk.setProgress(1);
        chk.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, Lb.pFY(context, 2.0f));
        layoutParams3.addRule(12);
        addView(chk, layoutParams3);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, Lb.pFY(context, 0.5f));
        layoutParams4.addRule(12);
        addView(view, layoutParams4);
    }

    public id(Context context) {
        super(context);
        gb();
    }
}
