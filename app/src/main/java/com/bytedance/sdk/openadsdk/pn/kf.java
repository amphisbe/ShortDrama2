package com.bytedance.sdk.openadsdk.pn;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class kf extends com.bytedance.sdk.openadsdk.core.jK.Czi {
    public kf(Context context) {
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

    public kf(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void gb(Context context) {
        setId(YM.FB);
        setBackgroundColor(Color.parseColor("#00000000"));
        setGravity(16);
        setVisibility(8);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        int i = YM.f24976Ii;
        ofk.setId(i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        ofk.setLayoutParams(layoutParams);
        ofk.setIncludeFontPadding(false);
        ofk.setText(bwT.gb(context, "tt_video_without_wifi_tips"));
        ofk.setTextColor(Color.parseColor("#cacaca"));
        ofk.setTextSize(2, 14.0f);
        addView(ofk);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        czi.setId(YM.ZU);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(3, i);
        layoutParams2.addRule(13);
        czi.setLayoutParams(layoutParams2);
        addView(czi);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setId(YM.lka);
        int iPFY = Lb.pFY(context, 44.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iPFY, iPFY);
        layoutParams3.addRule(15);
        gqVar.setLayoutParams(layoutParams3);
        gqVar.setImageDrawable(bwT.ax(context, "tt_new_play_video"));
        gqVar.setScaleType(ImageView.ScaleType.FIT_XY);
        czi.addView(gqVar);
    }

    public kf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        gb(context);
    }
}
