package com.bytedance.sdk.openadsdk.component;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class jK implements com.bytedance.sdk.openadsdk.gb.gq.pFY {
    private final PAGAppOpenAdInteractionListener gb;
    private final AtomicBoolean pFY = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.gb.gq.pFY
    public void ax() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (this.pFY.getAndSet(true) || (pAGAppOpenAdInteractionListener = this.gb) == null) {
            return;
        }
        pAGAppOpenAdInteractionListener.onAdDismissed();
    }

    @Override // com.bytedance.sdk.openadsdk.gb.gq.pFY
    public void gb() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.gb;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.gb;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gb.gq.pFY
    public void pFY() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (this.pFY.getAndSet(true) || (pAGAppOpenAdInteractionListener = this.gb) == null) {
            return;
        }
        pAGAppOpenAdInteractionListener.onAdDismissed();
    }

    public jK(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.gb = pAGAppOpenAdInteractionListener;
    }
}
