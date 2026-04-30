package com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class jK extends cHk<PAGMBannerAdConfiguration> {
    public PAGMBannerAdConfiguration gb(@NonNull PAGMAdapter pAGMAdapter, @NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk) {
        Is isGq = ofk.gq();
        return new PAGMBannerAdConfiguration(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().YM(), ofk.jK() != null ? ofk.jK().Rct() : null, cHk.gb(ofk), cHk.gb(pAGMAdapter, isGq), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().fw(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().BPf(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ZMn(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb(), new PAGMBannerSize(isGq.id(), isGq.LQ()), isGq.gq());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk
    public void gb(@NonNull final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, @NonNull final pFY pfy) {
        try {
            PAGMAdapter pAGMAdapterPFY = pFY(ofk, pfy);
            if (pAGMAdapterPFY != null) {
                pAGMAdapterPFY.loadBannerAd(gb(pAGMAdapterPFY, ofk), new PAGMAdLoadCallback<PAGMBannerAd>() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.jK.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
                    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(PAGMBannerAd pAGMBannerAd) {
                        pfy.gb(jK.this.gb(ofk, pAGMBannerAd));
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
                    public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                        pfy.pFY(jK.this.gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage())));
                    }
                });
            }
        } catch (Throwable th) {
            pfy.pFY(gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41010, th.getMessage())));
        }
    }

    public static JSONArray gb(Is is, Context context, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONArray.put(jSONObject);
        if (is != null && context != null && pfy != null) {
            try {
                PAGMAdapter pAGMAdapterBwT = pfy.bwT();
                if (pAGMAdapterBwT != null) {
                    PAGMBannerSize pAGMBannerSizeMappingSize = PAGMBannerUtils.mappingSize(cHk.pFY(new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk(is, pfy)), new PAGMBannerSize(is.id(), is.LQ()), pAGMAdapterBwT.supportBannerSizeCollection(context));
                    if (pAGMBannerSizeMappingSize != null) {
                        jSONObject.put("width", pAGMBannerSizeMappingSize.getWidth());
                        jSONObject.put("height", pAGMBannerSizeMappingSize.getHeight());
                        return jSONArray;
                    }
                    jSONObject.put("width", -1);
                    jSONObject.put("height", -1);
                }
            } catch (Throwable unused) {
            }
        }
        return jSONArray;
    }
}
