package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lK extends Czi implements com.bytedance.sdk.component.adexpress.dynamic.ax {
    private boolean CJb;
    private boolean gb;
    private boolean pFY;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Czi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax
    public void gb(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 || this.CJb) {
            ((TextView) this.kf).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z && this.pn.getRenderRequest().gb() && com.bytedance.sdk.component.adexpress.gq.cHk.pFY(this.pn.getRenderRequest().gq())) {
            if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                ((TextView) this.kf).setText(i + CmcdData.STREAMING_FORMAT_SS);
            } else {
                ((TextView) this.kf).setText(String.format(com.bytedance.sdk.component.utils.bwT.gb(com.bytedance.sdk.component.adexpress.gq.gb(), "tt_reward_full_skip"), Integer.valueOf(i)));
            }
            this.gb = true;
            return;
        }
        if (com.bytedance.sdk.component.adexpress.gq.pFY() && !"open_ad".equals(this.pn.getRenderRequest().gq()) && this.pn.getRenderRequest().gb()) {
            this.CJb = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.Db.LQ().pFY())) {
            ((TextView) this.kf).setText(charSequence);
            return;
        }
        ((TextView) this.kf).setText(((Object) charSequence) + CmcdData.STREAMING_FORMAT_SS);
        this.pFY = true;
        if (this.gb) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (com.bytedance.sdk.component.adexpress.dynamic.jK.Is.pFY(((TextView) this.kf).getText() != null ? r5.toString() : "", this.Rct.jK(), true)[0] + com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.ax() + this.Rct.gq())), this.Ofk);
            layoutParams.gravity = 8388629;
            this.kf.setLayoutParams(layoutParams);
            this.gb = false;
            requestLayout();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK
    public void cHk() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.Db.LQ().pFY()) && !TextUtils.equals("skip-with-time-countdown", this.Db.LQ().pFY())) {
            super.cHk();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.Czi, this.Ofk);
        layoutParams.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            layoutParams.leftMargin = this.id;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public lK(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(ofk.LQ().pFY())) {
            dynamicRootView.setTimedown(this.Ofk);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Czi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        super.id();
        if (com.bytedance.sdk.component.adexpress.gq.cHk.pFY(this.pn.getRenderRequest().gq())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.Db.LQ().pFY())) {
            ((TextView) this.kf).setText(String.valueOf((int) Double.parseDouble(this.Rct.LQ())));
            return true;
        }
        ((TextView) this.kf).setText(((int) Double.parseDouble(this.Rct.LQ())) + CmcdData.STREAMING_FORMAT_SS);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Czi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.kf).getText())) {
            setMeasuredDimension(0, this.Ofk);
        }
    }
}
