package com.bytedance.sdk.openadsdk.mediation.gb.gb;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gq extends com.bytedance.sdk.openadsdk.mediation.gb.jK {
    public com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.jK id;

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public String Ofk() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public void id() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public void gb(Context context, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy = this.cHk;
        if (pfy instanceof com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.cHk) {
            this.id = ((com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.cHk) pfy).pFY();
        } else if (pfy instanceof com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.jK) {
            this.id = (com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.jK) pfy;
        } else {
            gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb("ClassCastException：load ad fail mGMAdSlotFullVideo is not GMAdSlotInterstitialFull or GMAdSlotInterstitial"));
        }
    }
}
