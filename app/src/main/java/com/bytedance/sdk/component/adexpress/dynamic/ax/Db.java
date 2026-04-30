package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Db implements Czi {
    private com.bytedance.sdk.component.adexpress.cHk.kf gb;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        this.gb.gb();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.cHk.kf ax() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        this.gb.pFY();
    }

    public Db(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        this.gb = new com.bytedance.sdk.component.adexpress.cHk.kf(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(jKVar.getDynamicHeight(), jKVar.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.gb.setLayoutParams(layoutParams);
    }
}
