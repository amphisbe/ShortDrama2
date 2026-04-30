package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class pn implements TTClientBidding {
    private final cHk gb;

    public cHk gb() {
        return this.gb;
    }

    public void gb(boolean z) {
        this.gb.gb(z);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d, String str, String str2) {
        this.gb.loss(d, str, str2);
    }

    public void pFY() {
        this.gb.gb();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d) {
        this.gb.win(d);
    }

    public pn(Context context, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        this.gb = new cHk(context, gbVar);
    }
}
