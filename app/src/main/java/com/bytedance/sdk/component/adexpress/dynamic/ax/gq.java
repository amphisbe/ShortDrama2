package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.cHk.ED;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq extends ZMn<com.bytedance.sdk.component.adexpress.cHk.Czi> {
    private void gb(com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        this.gb = new com.bytedance.sdk.component.adexpress.cHk.Czi(this.pFY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.pFY, czi.td());
        this.gb.setLayoutParams(layoutParams);
        this.gb.setSlideText(this.gq.xQf());
        ED ed = this.gb;
        if (ed instanceof com.bytedance.sdk.component.adexpress.cHk.Czi) {
            ((com.bytedance.sdk.component.adexpress.cHk.Czi) ed).setButtonText(this.gq.LQ());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.ZMn
    public void gq() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.ZMn, com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        this.gb.pFY();
    }

    public gq(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        super(context, jKVar, czi);
        gb(czi);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.ZMn, com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        this.gb.gb();
    }
}
