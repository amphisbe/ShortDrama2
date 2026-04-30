package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Rct implements Czi {
    private com.bytedance.sdk.component.adexpress.cHk.pn gb;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public ViewGroup ax() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        this.gb.gb();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        this.gb.pFY();
    }

    public Rct(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        this.gb = new com.bytedance.sdk.component.adexpress.cHk.pn(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, 180.0f));
        layoutParams.gravity = 17;
        this.gb.setLayoutParams(layoutParams);
        this.gb.setGuideText(czi.xQf());
    }
}
