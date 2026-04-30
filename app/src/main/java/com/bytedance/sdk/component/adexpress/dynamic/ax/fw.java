package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class fw implements Czi<com.bytedance.sdk.component.adexpress.cHk.Is> {
    private final com.bytedance.sdk.component.adexpress.cHk.Is gb;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        com.bytedance.sdk.component.adexpress.cHk.Is is = this.gb;
        if (is != null) {
            is.gb();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.cHk.Is ax() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        com.bytedance.sdk.component.adexpress.cHk.Is is = this.gb;
        if (is != null) {
            is.pFY();
        }
    }

    public fw(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        int iTd;
        com.bytedance.sdk.component.adexpress.cHk.Is is = new com.bytedance.sdk.component.adexpress.cHk.Is(context);
        this.gb = is;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        if (czi.td() > 0) {
            iTd = czi.td();
        } else if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            iTd = 0;
        } else {
            iTd = 120;
        }
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, iTd);
        is.setLayoutParams(layoutParams);
        is.setClipChildren(false);
        is.setText(czi.xQf());
    }
}
