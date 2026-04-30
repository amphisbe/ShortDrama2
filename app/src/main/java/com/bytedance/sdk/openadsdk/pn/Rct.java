package com.bytedance.sdk.openadsdk.pn;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Rct extends com.bytedance.sdk.openadsdk.core.jK.Czi {
    public Rct(Context context) {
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

    public Rct(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void gb(Context context) {
        setId(YM.rQe);
        setVisibility(8);
        setBackgroundColor(Color.parseColor("#7f000000"));
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(getContext());
        gqVar.setId(YM.BbD);
        gqVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        gqVar.setImageTintMode(PorterDuff.Mode.SRC_OVER);
        gqVar.setImageTintList(ColorStateList.valueOf(Color.parseColor("#7f000000")));
        gqVar.setBackgroundColor(Color.parseColor("#7f000000"));
        gqVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(gqVar);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        czi.setId(YM.Kq);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        czi.setLayoutParams(layoutParams);
        addView(czi);
        int iPFY = Lb.pFY(context, 44.0f);
        com.bytedance.sdk.openadsdk.core.widget.gb gbVar = new com.bytedance.sdk.openadsdk.core.widget.gb(context);
        int i = YM.Dy;
        gbVar.setId(i);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iPFY, iPFY);
        layoutParams2.addRule(14);
        gbVar.setLayoutParams(layoutParams2);
        gbVar.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        czi.addView(gbVar);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setId(YM.HzY);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iPFY, iPFY);
        layoutParams3.addRule(8, i);
        layoutParams3.addRule(19, i);
        layoutParams3.addRule(5, i);
        layoutParams3.addRule(7, i);
        layoutParams3.addRule(18, i);
        layoutParams3.addRule(6, i);
        layoutParams3.addRule(14);
        ofk.setLayoutParams(layoutParams3);
        ofk.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_circle_solid_mian"));
        ofk.setGravity(17);
        ofk.setTextColor(-1);
        ofk.setTextSize(2, 19.0f);
        ofk.setTypeface(Typeface.defaultFromStyle(1));
        ofk.setVisibility(8);
        czi.addView(ofk);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        int i2 = YM.jnv;
        ofk2.setId(i2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(3, i);
        layoutParams4.addRule(14);
        layoutParams4.topMargin = Lb.pFY(context, 6.0f);
        ofk2.setLayoutParams(layoutParams4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk2.setEllipsize(truncateAt);
        ofk2.setMaxLines(1);
        ofk2.setTextColor(-1);
        ofk2.setTextSize(2, 12.0f);
        czi.addView(ofk2);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk3.setId(YM.QLD);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(Lb.pFY(context, 100.0f), Lb.pFY(context, 28.0f));
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, i2);
        layoutParams5.topMargin = Lb.pFY(context, 20.0f);
        ofk3.setLayoutParams(layoutParams5);
        ofk3.setMinWidth(Lb.pFY(context, 72.0f));
        ofk3.setMaxLines(1);
        ofk3.setEllipsize(truncateAt);
        ofk3.setTextColor(-1);
        ofk3.setTextSize(2, 14.0f);
        ofk3.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_ad_cover_btn_begin_bg"));
        ofk3.setGravity(17);
        int iPFY2 = Lb.pFY(context, 10.0f);
        int iPFY3 = Lb.pFY(context, 2.0f);
        ofk3.setPadding(iPFY2, iPFY3, iPFY2, iPFY3);
        ofk3.setVisibility(8);
        czi.addView(ofk3);
    }

    public Rct(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        gb(context);
    }
}
