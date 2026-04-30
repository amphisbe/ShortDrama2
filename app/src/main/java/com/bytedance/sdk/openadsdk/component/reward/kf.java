package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class kf implements TTClientBidding {
    private final Ofk gb;

    public Ofk gb() {
        return this.gb;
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

    public kf(Context context, com.bytedance.sdk.openadsdk.core.model.gb gbVar, AdSlot adSlot, boolean z) {
        this.gb = new Ofk(context, gbVar, adSlot, z);
    }
}
