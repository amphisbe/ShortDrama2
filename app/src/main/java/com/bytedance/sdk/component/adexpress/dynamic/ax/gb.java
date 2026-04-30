package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb implements Czi {
    private com.bytedance.sdk.component.adexpress.cHk.pFY gb;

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

    public gb(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        double dCp = czi.Cp();
        dCp = dCp == 0.0d ? 1.0d : dCp;
        double dTXb = czi.TXb();
        double d = dTXb != 0.0d ? dTXb : 1.0d;
        int dynamicWidth = (int) (((double) jKVar.getDynamicWidth()) * 0.32d * dCp);
        int dynamicWidth2 = (int) (((double) jKVar.getDynamicWidth()) * 0.32d * d);
        this.gb = new com.bytedance.sdk.component.adexpress.cHk.pFY(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, czi.Ah() - 7);
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, czi.sF() - 3);
        this.gb.setLayoutParams(layoutParams);
    }
}
