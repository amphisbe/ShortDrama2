package com.bytedance.sdk.openadsdk.component.id;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YM;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class cHk extends ax {
    private final com.bytedance.sdk.openadsdk.core.jK.jK Db;
    private final YM pn;

    @Override // com.bytedance.sdk.openadsdk.component.id.ax, com.bytedance.sdk.openadsdk.core.jK.Czi, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public com.bytedance.sdk.openadsdk.core.jK.gq getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public com.bytedance.sdk.openadsdk.core.jK.Ofk getAdTitleTextView() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.component.id.ax, com.bytedance.sdk.openadsdk.core.jK.Czi, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public cHk(Context context, bwT bwt) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#EDFCFF"), Color.parseColor("#FFF6FD")}));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        this.Db = jKVar;
        jKVar.setId(520093758);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = Lb.pFY(context, 24.0f);
        layoutParams.topMargin = Lb.pFY(context, 56.0f);
        jKVar.setLayoutParams(layoutParams);
        jKVar.setClickable(false);
        jKVar.setGravity(16);
        jKVar.setOrientation(0);
        ZMn zMn = new ZMn(context);
        this.cHk = zMn;
        zMn.setId(520093759);
        this.cHk.setLayoutParams(new LinearLayout.LayoutParams(Lb.pFY(context, 24.0f), Lb.pFY(context, 24.0f)));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.Czi = ofk;
        ofk.setId(520093761);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = Lb.pFY(context, 8.0f);
        this.Czi.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = this.Czi;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk2.setEllipsize(truncateAt);
        this.Czi.setMaxLines(2);
        this.Czi.setTextColor(Color.parseColor("#161823"));
        this.Czi.setTextSize(12.0f);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(Lb.pFY(context, 327.0f), -2);
        layoutParams3.addRule(13);
        layoutParams3.leftMargin = Lb.pFY(context, 24.0f);
        layoutParams3.rightMargin = Lb.pFY(context, 24.0f);
        czi.setLayoutParams(layoutParams3);
        ZMn zMn2 = new ZMn(context);
        this.id = zMn2;
        int i = com.bytedance.sdk.openadsdk.utils.YM.riD;
        zMn2.setId(i);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(Lb.pFY(context, 80.0f), Lb.pFY(context, 80.0f));
        layoutParams4.addRule(14);
        this.id.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.LQ = ofk3;
        int i2 = com.bytedance.sdk.openadsdk.utils.YM.sD;
        ofk3.setId(i2);
        this.LQ.setTextSize(24.0f);
        this.LQ.setTextColor(Color.parseColor("#161823"));
        this.LQ.setGravity(17);
        this.LQ.setMaxLines(1);
        this.LQ.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, i);
        layoutParams5.topMargin = Lb.pFY(context, 12.0f);
        layoutParams5.addRule(14);
        this.LQ.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk4 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.Is = ofk4;
        int i3 = com.bytedance.sdk.openadsdk.utils.YM.QU;
        ofk4.setId(i3);
        this.Is.setTextSize(16.0f);
        this.Is.setTextColor(Color.parseColor("#80161823"));
        this.Is.setGravity(17);
        this.Is.setMaxLines(2);
        this.Is.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, i2);
        layoutParams6.topMargin = Lb.pFY(context, 4.0f);
        layoutParams6.addRule(14);
        this.Is.setLayoutParams(layoutParams6);
        YM ym = new YM(context);
        this.pn = ym;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = Lb.pFY(context, 12.0f);
        ym.setLayoutParams(layoutParams7);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk5 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.jK = ofk5;
        ofk5.setId(520093717);
        this.jK.setBackground(Is.gb(context, "tt_reward_full_video_backup_btn_bg"));
        this.jK.setEllipsize(truncateAt);
        this.jK.setLines(1);
        this.jK.setGravity(17);
        this.jK.setTextColor(-1);
        this.jK.setTextSize(16.0f);
        this.jK.setTag("open_ad_click_button_tag");
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, Lb.pFY(context, 44.0f));
        layoutParams8.addRule(3, i3);
        layoutParams8.topMargin = Lb.pFY(context, 54.0f);
        layoutParams8.addRule(14);
        this.jK.setLayoutParams(layoutParams8);
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, bwt);
        this.gq = pAGLogoViewCreatePAGLogoViewByMaterial;
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, Lb.pFY(context, 14.0f));
        layoutParams9.leftMargin = Lb.pFY(context, 16.0f);
        layoutParams9.bottomMargin = Lb.pFY(context, 24.0f);
        layoutParams9.addRule(12);
        this.gq.setLayoutParams(layoutParams9);
        addView(this.Ofk);
        jKVar.addView(this.cHk);
        jKVar.addView(this.Czi);
        addView(jKVar);
        czi.addView(this.id);
        czi.addView(this.LQ);
        czi.addView(this.Is);
        czi.addView(ym);
        czi.addView(this.jK);
        addView(czi);
        addView(this.gq);
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public YM getScoreBar() {
        return this.pn;
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public View getUserInfo() {
        return this.Db;
    }
}
