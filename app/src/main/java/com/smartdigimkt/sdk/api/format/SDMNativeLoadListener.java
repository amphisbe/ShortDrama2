package com.smartdigimkt.sdk.api.format;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface SDMNativeLoadListener {
    void onAdLoadFail(AdError adError);

    void onAdLoaded(SDMNativeAd sDMNativeAd);
}
