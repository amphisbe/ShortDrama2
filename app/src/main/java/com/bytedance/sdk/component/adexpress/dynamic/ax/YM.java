package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.cHk.eo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class YM implements Czi {
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK ax;
    private eo gb;
    private com.bytedance.sdk.component.adexpress.dynamic.gq.Czi gq;
    private Context pFY;

    private void gq() {
        this.gb = new eo(this.pFY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.pFY, 120.0f));
        layoutParams.gravity = 17;
        this.gb.setLayoutParams(layoutParams);
        this.gb.setClipChildren(false);
        this.gb.setGuideText(this.gq.xQf());
        com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar = this.ax;
        if (jKVar != null) {
            this.gb.setOnClickListener((View.OnClickListener) jKVar.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public ViewGroup ax() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        eo eoVar = this.gb;
        if (eoVar != null) {
            eoVar.gb();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        eo eoVar = this.gb;
        if (eoVar != null) {
            eoVar.pFY();
        }
    }

    public YM(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        this.pFY = context;
        this.ax = jKVar;
        this.gq = czi;
        gq();
    }
}
