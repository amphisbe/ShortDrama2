package com.bytedance.sdk.openadsdk.gb.pFY;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class jK implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener gb;

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.jK.2
            @Override // java.lang.Runnable
            public void run() {
                if (jK.this.gb != null) {
                    jK.this.gb.onAdLoaded(pAGNativeAd);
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
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.jK.1
            @Override // java.lang.Runnable
            public void run() {
                if (jK.this.gb != null) {
                    jK.this.gb.onError(i, str);
                }
            }
        });
    }

    public jK(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.gb = pAGNativeAdLoadListener;
    }
}
