package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Ofk extends LinearLayout {
    private static ImageView gb(Context context, float f, float f2, float f3, float f4) {
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setClickable(true);
        gqVar.setFocusable(true);
        gqVar.setPadding(Lb.pFY(context, f3), Lb.pFY(context, f4), Lb.pFY(context, f3), Lb.pFY(context, f4));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Lb.pFY(context, 40.0f), Lb.pFY(context, 44.0f));
        if (f > 0.0f) {
            layoutParams.leftMargin = Lb.pFY(context, f);
        }
        if (f2 > 0.0f) {
            layoutParams.rightMargin = Lb.pFY(context, f2);
        }
        gqVar.setLayoutParams(layoutParams);
        return gqVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public Ofk(Context context) {
        super(context);
        gb();
    }

    private void gb() {
        Context context = getContext();
        setId(com.bytedance.sdk.openadsdk.utils.YM.WM);
        setLayoutParams(new ViewGroup.LayoutParams(-1, Lb.pFY(context, 44.5f)));
        setBackgroundColor(-1);
        setClickable(true);
        setFocusable(true);
        setOrientation(1);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        addView(view, new LinearLayout.LayoutParams(-1, Lb.pFY(context, 0.5f)));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setOrientation(0);
        addView(jKVar, new LinearLayout.LayoutParams(-1, Lb.pFY(context, 44.0f)));
        ImageView imageViewGb = gb(context, 16.0f, 0.0f, 14.75f, 12.5f);
        imageViewGb.setId(com.bytedance.sdk.openadsdk.utils.YM.lm);
        imageViewGb.setImageResource(bwT.gq(context, "tt_ad_arrow_backward"));
        jKVar.addView(imageViewGb);
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        jKVar.addView(view2, layoutParams);
        ImageView imageViewGb2 = gb(context, 8.0f, 0.0f, 14.75f, 12.5f);
        imageViewGb2.setId(com.bytedance.sdk.openadsdk.utils.YM.fOT);
        imageViewGb2.setImageResource(bwT.gq(context, "tt_ad_arrow_forward"));
        jKVar.addView(imageViewGb2);
        View view3 = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 0);
        layoutParams2.weight = 1.0f;
        jKVar.addView(view3, layoutParams2);
        ImageView imageViewGb3 = gb(context, 8.0f, 0.0f, 10.0f, 12.0f);
        imageViewGb3.setId(com.bytedance.sdk.openadsdk.utils.YM.yF);
        imageViewGb3.setImageResource(bwT.gq(context, "tt_ad_refresh"));
        jKVar.addView(imageViewGb3);
        View view4 = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        jKVar.addView(view4, layoutParams3);
        ImageView imageViewGb4 = gb(context, 0.0f, 16.0f, 9.0f, 11.0f);
        imageViewGb4.setId(com.bytedance.sdk.openadsdk.utils.YM.gX);
        imageViewGb4.setImageResource(bwT.gq(context, "tt_ad_link"));
        jKVar.addView(imageViewGb4);
    }
}
