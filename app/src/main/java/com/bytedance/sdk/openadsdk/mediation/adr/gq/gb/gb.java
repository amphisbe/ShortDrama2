package com.bytedance.sdk.openadsdk.mediation.adr.gq.gb;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
abstract class gb implements com.bytedance.sdk.openadsdk.mediation.adr.gq.gb {
    protected final com.bytedance.sdk.openadsdk.mediation.adr.gq.pFY gb = new com.bytedance.sdk.openadsdk.mediation.adr.gq.pFY(gb());

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(View view, com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(String str) {
    }

    public void gb(String str, com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfy) {
        if (TextUtils.isEmpty(str) || pfy == null || !pfy.gb()) {
            return;
        }
        this.gb.gb(str, pfy);
    }
}
