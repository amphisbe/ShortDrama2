package com.bytedance.sdk.openadsdk.gb.jK;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY implements PAGRewardedAdLoadListener {
    private final PAGRewardedAdLoadListener gb;

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.jK.pFY.2
            @Override // java.lang.Runnable
            public void run() {
                if (pFY.this.gb != null) {
                    pFY.this.gb.onAdLoaded(pAGRewardedAd);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
    public void onError(final int i, final String str) {
        if (this.gb == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.jK.pFY.1
            @Override // java.lang.Runnable
            public void run() {
                if (pFY.this.gb != null) {
                    pFY.this.gb.onError(i, str);
                }
            }
        });
    }

    public pFY(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.gb = pAGRewardedAdLoadListener;
    }
}
