package com.bytedance.sdk.openadsdk.pn;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Db extends com.bytedance.sdk.openadsdk.core.jK.Czi {
    public Db(Context context) {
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

    public Db(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void gb(Context context) {
        setId(520093726);
        setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        czi.setId(YM.Id);
        czi.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        czi.setBackgroundColor(0);
        czi.setGravity(17);
        addView(czi);
        View gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setId(YM.HSF);
        gqVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        czi.addView(gqVar);
        com.bytedance.sdk.openadsdk.core.jK.cHk chk = new com.bytedance.sdk.openadsdk.core.jK.cHk(context);
        chk.setId(YM.bzC);
        int iPFY = Lb.pFY(context, 60.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iPFY, iPFY);
        layoutParams.addRule(13);
        chk.setLayoutParams(layoutParams);
        chk.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_video_loading_progress_bar"));
        czi.addView(chk);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setId(YM.SMs);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        jKVar.setLayoutParams(layoutParams2);
        jKVar.setGravity(1);
        jKVar.setOrientation(1);
        jKVar.setVisibility(8);
        czi.addView(jKVar);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar2.setId(YM.EHN);
        gqVar2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        gqVar2.setImageDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_refreshing_video_textpage"));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        gqVar2.setScaleType(scaleType);
        jKVar.addView(gqVar2);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setId(YM.zC);
        ofk.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ofk.setText(bwT.gb(context, "tt_video_retry_des_txt"));
        ofk.setTextColor(Color.parseColor("#999999"));
        jKVar.addView(ofk);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar3 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar3.setId(YM.AHb);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(13);
        gqVar3.setLayoutParams(layoutParams3);
        gqVar3.setScaleType(scaleType);
        gqVar3.setImageDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_play_movebar_textpage"));
        gqVar3.setVisibility(8);
        addView(gqVar3);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar4 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar4.setId(YM.lbW);
        int iPFY2 = Lb.pFY(context, 30.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iPFY2, iPFY2);
        layoutParams4.addRule(21);
        layoutParams4.addRule(11);
        int iPFY3 = Lb.pFY(context, 7.0f);
        layoutParams4.setMarginEnd(iPFY3);
        layoutParams4.rightMargin = iPFY3;
        layoutParams4.topMargin = iPFY3;
        gqVar4.setLayoutParams(layoutParams4);
        gqVar4.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_detail_video_btn_bg"));
        gqVar4.setScaleType(scaleType);
        gqVar4.setImageDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_close_move_detail"));
        addView(gqVar4);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk2.setId(YM.Qyb);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(9);
        layoutParams5.addRule(20);
        layoutParams5.addRule(10);
        ofk2.setLayoutParams(layoutParams5);
        ofk2.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_video_black_desc_gradient"));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk2.setEllipsize(truncateAt);
        ofk2.setMaxLines(2);
        int iPFY4 = Lb.pFY(context, 15.0f);
        ofk2.setPadding(iPFY4, Lb.pFY(context, 14.0f), iPFY4, 0);
        ofk2.setSingleLine(false);
        ofk2.setTextColor(-1);
        ofk2.setTextSize(2, 17.0f);
        ofk2.setVisibility(8);
        addView(ofk2);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi2 = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        czi2.setId(YM.sS);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(10);
        czi2.setLayoutParams(layoutParams6);
        czi2.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_video_black_desc_gradient"));
        czi2.setGravity(16);
        czi2.setVisibility(8);
        addView(czi2);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar5 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        int i = YM.xRg;
        gqVar5.setId(i);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams7.addRule(15);
        int iPFY5 = Lb.pFY(context, 12.0f);
        layoutParams7.leftMargin = iPFY5;
        layoutParams7.setMarginStart(iPFY5);
        gqVar5.setLayoutParams(layoutParams7);
        gqVar5.setScaleType(scaleType);
        gqVar5.setImageDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_leftbackbutton_titlebar_photo_preview"));
        czi2.addView(gqVar5);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk3.setId(YM.GwD);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams8.addRule(15);
        int iPFY6 = Lb.pFY(context, 16.0f);
        layoutParams8.leftMargin = iPFY6;
        layoutParams8.rightMargin = iPFY;
        layoutParams8.setMarginStart(iPFY6);
        layoutParams8.setMarginEnd(iPFY);
        layoutParams8.addRule(17, i);
        int i2 = YM.Aqy;
        layoutParams8.addRule(0, i2);
        layoutParams8.addRule(1, i);
        layoutParams8.addRule(16, i2);
        ofk3.setLayoutParams(layoutParams8);
        ofk3.setEllipsize(truncateAt);
        ofk3.setGravity(16);
        ofk3.setMaxLines(1);
        ofk3.setSingleLine(true);
        ofk3.setTextColor(-1);
        ofk3.setTextSize(2, 17.0f);
        czi2.addView(ofk3);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar2.setId(i2);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(21);
        layoutParams9.addRule(11);
        int iPFY7 = Lb.pFY(context, 14.0f);
        layoutParams9.rightMargin = iPFY7;
        layoutParams9.setMarginEnd(iPFY7);
        jKVar2.setLayoutParams(layoutParams9);
        jKVar2.setGravity(16);
        jKVar2.setOrientation(1);
        czi2.addView(jKVar2);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk4 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk4.setId(YM.Iye);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams10.gravity = 1;
        ofk4.setLayoutParams(layoutParams10);
        ofk4.setGravity(16);
        ofk4.setMaxLines(1);
        ofk4.setSingleLine(true);
        ofk4.setTextColor(-1);
        ofk4.setTextSize(2, 12.0f);
        jKVar2.addView(ofk4);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar3 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar3.setId(YM.Joy);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, Lb.pFY(context, 40.0f));
        layoutParams11.addRule(12);
        layoutParams11.addRule(21);
        layoutParams11.addRule(11);
        jKVar3.setLayoutParams(layoutParams11);
        jKVar3.setGravity(16);
        jKVar3.setOrientation(0);
        jKVar3.setVisibility(8);
        addView(jKVar3);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk5 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk5.setId(YM.Pi);
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.leftMargin = iPFY6;
        layoutParams12.rightMargin = iPFY5;
        layoutParams12.setMarginEnd(iPFY5);
        layoutParams12.setMarginStart(iPFY6);
        ofk5.setLayoutParams(layoutParams12);
        ofk5.setText(bwT.gb(context, "tt_00_00"));
        ofk5.setTextColor(-1);
        ofk5.setTextSize(2, 10.0f);
        jKVar3.addView(ofk5);
        SeekBar seekBar = new SeekBar(context);
        seekBar.setId(YM.yP);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(0, Lb.pFY(context, 5.0f));
        layoutParams13.gravity = 16;
        seekBar.setLayoutParams(layoutParams13);
        seekBar.setMax(100);
        seekBar.setPadding(0, 0, 0, 0);
        seekBar.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_seek_progress"));
        seekBar.setThumb(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_seek_thumb"));
        seekBar.setThumbOffset(0);
        jKVar3.addView(seekBar);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk6 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk6.setId(YM.Oft);
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams14.leftMargin = iPFY5;
        layoutParams14.rightMargin = iPFY6;
        layoutParams14.setMarginEnd(iPFY6);
        layoutParams14.setMarginStart(iPFY5);
        ofk6.setLayoutParams(layoutParams14);
        ofk6.setText(bwT.gb(context, "tt_00_00"));
        ofk6.setTextColor(-1);
        ofk6.setTextSize(2, 10.0f);
        jKVar3.addView(ofk6);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar6 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar6.setId(YM.Ebt);
        gqVar6.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        gqVar6.setPadding(iPFY6, 0, iPFY6, 0);
        gqVar6.setScaleType(scaleType);
        gqVar6.setVisibility(8);
        gqVar6.setImageDrawable(bwT.ax(context, "tt_enlarge_video"));
        jKVar3.addView(gqVar6);
        View rct = new Rct(context);
        rct.setId(YM.rQe);
        rct.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(rct);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk7 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk7.setId(YM.pqc);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams15.leftMargin = iPFY5;
        layoutParams15.addRule(9);
        layoutParams15.addRule(20);
        ofk7.setLayoutParams(layoutParams15);
        ofk7.setBackgroundColor(Color.parseColor("#00000000"));
        ofk7.setText("close");
        ofk7.setMinHeight(Lb.pFY(context, 44.0f));
        ofk7.setCompoundDrawablesWithIntrinsicBounds(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_shadow_btn_back"), (Drawable) null, (Drawable) null, (Drawable) null);
        addView(ofk7);
    }

    public Db(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        gb(context);
    }
}
