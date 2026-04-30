package com.bytedance.sdk.openadsdk.gb.gb;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb implements PAGBannerAdLoadListener {
    private final PAGBannerAdLoadListener gb;

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGBannerAd pAGBannerAd) {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.gb.gb.2
            @Override // java.lang.Runnable
            public void run() {
                gb.this.gb.onAdLoaded(pAGBannerAd);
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
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.gb.gb.1
            @Override // java.lang.Runnable
            public void run() {
                gb.this.gb.onError(i, str);
            }
        });
    }

    public gb(PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.gb = pAGBannerAdLoadListener;
    }
}
