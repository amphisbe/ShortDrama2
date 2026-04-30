package com.bytedance.sdk.openadsdk.gb.gq;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb implements PAGAppOpenAdLoadListener {
    private final PAGAppOpenAdLoadListener gb;

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGAppOpenAd pAGAppOpenAd) {
        if (this.gb == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.gq.gb.2
            @Override // java.lang.Runnable
            public void run() {
                if (gb.this.gb != null) {
                    gb.this.gb.onAdLoaded(pAGAppOpenAd);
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
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gb.gq.gb.1
            @Override // java.lang.Runnable
            public void run() {
                if (gb.this.gb != null) {
                    gb.this.gb.onError(i, str);
                }
            }
        });
    }

    public gb(PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        this.gb = pAGAppOpenAdLoadListener;
    }
}
