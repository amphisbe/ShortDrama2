package com.bytedance.sdk.openadsdk.mediation.gb.gb;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class jK extends com.bytedance.sdk.openadsdk.mediation.gb.jK {
    public com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi id;

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public void id() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public String Ofk() {
        try {
            return this.Ofk.getSDKVersionInfo();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK
    public void gb(Context context, Map<String, Object> map) throws JSONException {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy = this.cHk;
        if (!(pfy instanceof com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi)) {
            gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb("ClassCastException：load ad fail mGMAdSlotNative is not GMAdSlotNative"));
            return;
        }
        this.id = (com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi) pfy;
        Bundle bundleGb = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb(this.Czi, jK(), this.pFY.nU(), map);
        if (!bundleGb.containsKey("adn_slot_id")) {
            bundleGb.putString("adn_slot_id", gq());
        }
        Activity activityYM = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().YM();
        Is is = this.ax;
        this.Ofk.loadNativeAd(new PAGMNativeAdConfiguration(context, activityYM, is != null ? is.Rct() : "", bundleGb, com.bytedance.sdk.openadsdk.mediation.gb.gb.gb(this.Ofk, map), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().fw(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().BPf(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ZMn(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb(), com.bytedance.sdk.openadsdk.mediation.gb.gb.gb(map)), new PAGMAdLoadCallback<PAGMNativeAd>() { // from class: com.bytedance.sdk.openadsdk.mediation.gb.gb.jK.1
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public void onSuccess(PAGMNativeAd pAGMNativeAd) {
                jK.this.gb(new com.bytedance.sdk.openadsdk.mediation.ax.ax(pAGMNativeAd));
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
            public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                jK.this.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
            }
        });
    }
}
