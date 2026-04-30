package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pn implements Czi<com.bytedance.sdk.component.adexpress.cHk.YM> {
    private com.bytedance.sdk.component.adexpress.cHk.YM gb;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        this.gb.gb();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.cHk.YM ax() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        this.gb.pFY();
    }

    public pn(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        this.gb = new com.bytedance.sdk.component.adexpress.cHk.YM(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, 180.0f));
        layoutParams.gravity = 17;
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, 20.0f);
        this.gb.setLayoutParams(layoutParams);
        this.gb.setGuideText(czi.xQf());
    }
}
