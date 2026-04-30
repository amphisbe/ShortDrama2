package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class rpe extends cHk implements com.bytedance.sdk.component.adexpress.dynamic.ax {
    private int CJb;
    private boolean ED;
    private int eo;
    int gb;
    boolean pFY;

    private void gb() {
        List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> listIs = this.Db.Is();
        if (listIs == null || listIs.size() <= 0) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> it = listIs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk next = it.next();
            if (TextUtils.equals("skip-with-time-skip-btn", next.LQ().pFY())) {
                int iGb = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, next.Ofk() + (com.bytedance.sdk.component.adexpress.gq.pFY() ? next.Db() : 0));
                this.CJb = iGb;
                this.gb = this.Czi - iGb;
            }
        }
        this.eo = this.Czi - this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK
    public void cHk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.pFY) {
            layoutParams.leftMargin = this.id;
        } else {
            layoutParams.leftMargin = this.id + this.eo;
        }
        if (this.ED && this.Rct != null) {
            layoutParams.leftMargin = ((this.id + this.eo) - ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.ax()))) - ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.gq()));
        }
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            layoutParams.topMargin = this.LQ - ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.pFY()));
        } else {
            layoutParams.topMargin = this.LQ;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        if (com.bytedance.sdk.component.adexpress.gq.cHk.pFY(this.pn.getRenderRequest().gq())) {
            return true;
        }
        super.id();
        setPadding((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.ax()), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.pFY()), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.gq()), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.gb()));
        return true;
    }

    public rpe(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        this.eo = 0;
        setTag(Integer.valueOf(getClickArea()));
        gb();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().lK()) {
            View view = this.kf;
            if (view != null) {
                view.setVisibility(8);
            }
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.ED && this.Rct != null) {
            setMeasuredDimension(this.CJb + ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.ax())) + ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.Rct.gq())), this.Ofk);
        } else if (this.pFY) {
            setMeasuredDimension(this.Czi, this.Ofk);
        } else {
            setMeasuredDimension(this.gb, this.Ofk);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax
    public void gb(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 && this.ED != z2) {
            this.ED = z2;
            cHk();
            return;
        }
        if (z && this.pFY != z) {
            this.pFY = z;
            cHk();
        }
        this.pFY = z;
    }
}
