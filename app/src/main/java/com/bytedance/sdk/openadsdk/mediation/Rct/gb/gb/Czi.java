package com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Czi extends cHk<PAGMInterstitialAdConfiguration> {
    public PAGMInterstitialAdConfiguration gb(@NonNull PAGMAdapter pAGMAdapter, @NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk) {
        Is isGq = ofk.gq();
        return new PAGMInterstitialAdConfiguration(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().YM(), ofk.jK() != null ? ofk.jK().Rct() : null, cHk.gb(ofk), cHk.gb(pAGMAdapter, isGq), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().fw(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().BPf(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ZMn(), com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb(), isGq.gq());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk
    public void gb(@NonNull final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk, @NonNull final pFY pfy) {
        try {
            PAGMAdapter pAGMAdapterPFY = pFY(ofk, pfy);
            if (pAGMAdapterPFY != null) {
                pAGMAdapterPFY.loadInterstitialAd(gb(pAGMAdapterPFY, ofk), new PAGMAdLoadCallback<PAGMInterstitialAd>() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.Czi.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
                    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(PAGMInterstitialAd pAGMInterstitialAd) {
                        pfy.gb(Czi.this.gb(ofk, pAGMInterstitialAd));
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback
                    public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                        pfy.pFY(Czi.this.gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage())));
                    }
                });
            }
        } catch (Throwable th) {
            pfy.pFY(gb(ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41010, th.getMessage())));
        }
    }
}
