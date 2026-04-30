package com.bytedance.sdk.openadsdk.component.ax;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY implements PAGInterstitialAdLoadListener {
    final PAGInterstitialAdLoadListener gb;

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.gb != null) {
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.ax.pFY.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = pFY.this.gb;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
    public void onError(final int i, final String str) {
        if (this.gb != null) {
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.ax.pFY.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = pFY.this.gb;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onError(i, str);
                    }
                }
            });
        }
    }

    public pFY(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.gb = pAGInterstitialAdLoadListener;
    }
}
