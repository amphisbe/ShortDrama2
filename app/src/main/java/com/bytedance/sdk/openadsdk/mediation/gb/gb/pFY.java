package com.bytedance.sdk.openadsdk.mediation.gb.gb;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY extends com.bytedance.sdk.openadsdk.mediation.gb.jK {
    private Context LQ;
    public com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.ax id;

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public String Ofk() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public void id() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public void gb(Context context, Map<String, Object> map) {
        this.LQ = context;
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy = this.cHk;
        if (pfy instanceof com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.ax) {
            this.id = (com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.ax) pfy;
        } else {
            gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb("ClassCastException：load ad fail mGMAdSlotDraw is not GMAdSlotDraw"));
        }
    }
}
