package com.thinkup.core.common.inner.mixad.n;

import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUNativeAdInfo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class o implements TUNativeAdInfo.AdController {
    private BaseAd o;

    @Override // com.thinkup.core.api.TUNativeAdInfo.AdController
    public final void pauseVideo() {
        BaseAd baseAd = this.o;
        if (baseAd != null) {
            baseAd.pauseVideo();
        }
    }

    @Override // com.thinkup.core.api.TUNativeAdInfo.AdController
    public final void resumeVideo() {
        BaseAd baseAd = this.o;
        if (baseAd != null) {
            baseAd.resumeVideo();
        }
    }

    @Override // com.thinkup.core.api.TUNativeAdInfo.AdController
    public final void setVideoMute(boolean z) {
        BaseAd baseAd = this.o;
        if (baseAd != null) {
            baseAd.setVideoMute(z);
        }
    }

    public o(BaseAd baseAd) {
        this.o = baseAd;
    }
}
