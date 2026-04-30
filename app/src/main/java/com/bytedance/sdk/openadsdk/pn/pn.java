package com.bytedance.sdk.openadsdk.pn;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pn extends com.bytedance.sdk.openadsdk.core.jK.Czi {
    public pn(Context context) {
        this(context, null);
    }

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

    public pn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void gb(Context context) {
        setBackgroundColor(Color.parseColor("#000000"));
        setId(520093726);
        int iPFY = Lb.pFY(context, 60.0f);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar.setId(YM.Id);
        axVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        axVar.setBackgroundColor(0);
        addView(axVar);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setId(YM.HSF);
        gqVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        gqVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        axVar.addView(gqVar);
        com.bytedance.sdk.openadsdk.core.jK.cHk chk = new com.bytedance.sdk.openadsdk.core.jK.cHk(context);
        chk.setId(YM.bzC);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iPFY, iPFY);
        layoutParams.gravity = 17;
        chk.setLayoutParams(layoutParams);
        chk.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_video_loading_progress_bar"));
        axVar.addView(chk);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar2.setId(YM.AHb);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        gqVar2.setLayoutParams(layoutParams2);
        gqVar2.setScaleType(ImageView.ScaleType.CENTER);
        gqVar2.setImageDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_play_movebar_textpage"));
        gqVar2.setVisibility(8);
        addView(gqVar2);
        View rct = new Rct(context);
        rct.setId(YM.rQe);
        rct.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(rct);
    }

    public pn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        gb(context);
    }
}
