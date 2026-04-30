package com.bytedance.sdk.openadsdk.gb.pFY;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Czi implements cHk {
    private final PAGNativeAdInteractionListener gb;

    @Override // com.bytedance.sdk.openadsdk.gb.pFY.cHk
    public void gb(PAGNativeAd pAGNativeAd) {
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.Czi.2
            @Override // java.lang.Runnable
            public void run() {
                if (Czi.this.gb != null) {
                    Czi.this.gb.onAdShowed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.Czi.1
            @Override // java.lang.Runnable
            public void run() {
                if (Czi.this.gb != null) {
                    Czi.this.gb.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.gb.pFY.cHk
    public boolean pFY() {
        return this.gb != null;
    }

    public Czi(PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        this.gb = pAGNativeAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.gb.pFY.cHk
    public void gb() {
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.Czi.3
            @Override // java.lang.Runnable
            public void run() {
                if (Czi.this.gb != null) {
                    Czi.this.gb.onAdDismissed();
                }
            }
        });
    }
}
