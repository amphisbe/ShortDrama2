package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ED extends cHk implements com.bytedance.sdk.component.adexpress.dynamic.ax {
    private int CJb;
    private int gb;
    private int pFY;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax
    public void gb(CharSequence charSequence, boolean z, int i, boolean z2) {
        this.CJb = i;
    }

    private void gb() {
        List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> listIs = this.Db.Is();
        if (listIs == null || listIs.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk : listIs) {
            if (ofk.LQ().gb() == 21) {
                this.gb = (int) (this.Czi - com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, ofk.Ofk()));
            }
            if (ofk.LQ().gb() == 20) {
                this.pFY = (int) (this.Czi - com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, ofk.Ofk()));
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK
    public void cHk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i = this.id;
        layoutParams.leftMargin = i;
        layoutParams.topMargin = this.LQ;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ED(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        gb();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.ax()), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.pFY()), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.gq()), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.gb()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.CJb == 0) {
            setMeasuredDimension(this.pFY, this.Ofk);
        } else {
            setMeasuredDimension(this.gb, this.Ofk);
        }
    }
}
