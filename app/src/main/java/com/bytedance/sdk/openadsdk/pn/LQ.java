package com.bytedance.sdk.openadsdk.pn;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LQ extends com.bytedance.sdk.openadsdk.core.jK.ax {
    protected ZMn ax;
    protected com.bytedance.sdk.openadsdk.core.jK.Ofk cHk;
    protected com.bytedance.sdk.openadsdk.core.jK.ax gb;
    protected com.bytedance.sdk.openadsdk.core.jK.Ofk gq;
    protected com.bytedance.sdk.openadsdk.core.jK.Ofk jK;
    protected com.bytedance.sdk.openadsdk.core.jK.gq pFY;

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public abstract void gb(Context context);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public ZMn Czi(Context context) {
        ZMn zMn = new ZMn(context);
        zMn.setScaleType(ImageView.ScaleType.FIT_XY);
        zMn.setBackgroundColor(0);
        return zMn;
    }

    public PAGLogoView Ofk(Context context) {
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        pAGLogoView.setId(520093739);
        return pAGLogoView;
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk ax(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setEllipsize(TextUtils.TruncateAt.END);
        ofk.setMaxLines(1);
        ofk.setSingleLine();
        ofk.setTextColor(Color.parseColor("#FF999999"));
        ofk.setTextSize(2, 12.0f);
        return ofk;
    }

    public com.bytedance.sdk.openadsdk.core.jK.gq cHk(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return gqVar;
    }

    public FrameLayout getTtAdContainer() {
        return this.gb;
    }

    public TextView getTtFullAdAppName() {
        return this.gq;
    }

    public TextView getTtFullAdDesc() {
        return this.jK;
    }

    public TextView getTtFullAdDownload() {
        return this.cHk;
    }

    public ZMn getTtFullAdIcon() {
        return this.ax;
    }

    public ImageView getTtFullImg() {
        return this.pFY;
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk gq(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_backup_btn_1"));
        ofk.setGravity(17);
        ofk.setText(bwT.gb(context, "tt_video_download_apk"));
        ofk.setTextColor(-1);
        ofk.setTextSize(2, 14.0f);
        return ofk;
    }

    public com.bytedance.sdk.openadsdk.core.jK.ax jK(Context context) {
        return new com.bytedance.sdk.openadsdk.core.jK.ax(context);
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk pFY(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setEllipsize(TextUtils.TruncateAt.END);
        ofk.setMaxLines(1);
        ofk.setTextColor(Color.parseColor("#FF999999"));
        ofk.setTextSize(2, 16.0f);
        return ofk;
    }

    public LQ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        gb(context);
    }
}
