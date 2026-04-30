package com.bytedance.sdk.openadsdk.component.ax;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb implements com.bytedance.sdk.openadsdk.gb.ax.pFY {
    private final PAGInterstitialAdInteractionListener gb;
    private final AtomicBoolean pFY = new AtomicBoolean(false);
    private final AtomicBoolean ax = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.gb.ax.pFY
    public void gb() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener;
        if (this.pFY.compareAndSet(false, true) && (pAGInterstitialAdInteractionListener = this.gb) != null) {
            pAGInterstitialAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.gb;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gb.ax.pFY
    public void pFY() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener;
        if (this.ax.compareAndSet(false, true) && (pAGInterstitialAdInteractionListener = this.gb) != null) {
            pAGInterstitialAdInteractionListener.onAdDismissed();
        }
    }

    public gb(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.gb = pAGInterstitialAdInteractionListener;
    }
}
