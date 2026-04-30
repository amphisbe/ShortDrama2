package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class eo extends Czi implements com.bytedance.sdk.component.adexpress.dynamic.ax {
    private int CJb;
    private int[] gb;
    private int pFY;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Czi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax
    public void gb(CharSequence charSequence, boolean z, int i, boolean z2) {
        String strGb = com.bytedance.sdk.component.utils.bwT.gb(com.bytedance.sdk.component.adexpress.gq.gb(), "tt_reward_screen_skip_tx");
        if (i == 0) {
            this.kf.setVisibility(0);
            ((TextView) this.kf).setText("| ".concat(String.valueOf(strGb)));
            this.kf.measure(-2, -2);
            this.gb = new int[]{this.kf.getMeasuredWidth() + 1, this.kf.getMeasuredHeight()};
            View view = this.kf;
            int[] iArr = this.gb;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.kf).setGravity(17);
            ((TextView) this.kf).setIncludeFontPadding(false);
            gb();
            this.kf.setPadding(this.Rct.ax(), this.pFY, this.Rct.gq(), this.CJb);
        }
        requestLayout();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK
    public void cHk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.Czi, this.Ofk);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public eo(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Czi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        super.id();
        ((TextView) this.kf).setText("");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Czi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.kf).getText())) {
            setMeasuredDimension(0, this.Ofk);
        } else {
            setMeasuredDimension(this.Czi, this.Ofk);
        }
    }

    private void gb() {
        int iGb = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.jK());
        this.pFY = ((this.Ofk - iGb) / 2) - this.Rct.gb();
        this.CJb = 0;
    }
}
