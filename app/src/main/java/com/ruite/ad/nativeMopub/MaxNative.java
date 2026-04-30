package com.ruite.ad.nativeMopub;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class MaxNative {
    public final String AdMob;
    public final String MAX;
    public final String PANGLE;
    public final String TopOn;
    public MaxNativeAdLoader adLoader;
    public MaxNativeAdView adView;
    public NativeAd admobNativeAd;
    public long loadTime;
    public MaxAd maxAd;
    public PAGNativeAd pagNativeAd;
    public String platform;
    public com.thinkup.nativead.api.NativeAd topOnNativeAd;

    public MaxNative(MaxNativeAdLoader maxNativeAdLoader, MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        this.MAX = AppLovinMediationProvider.MAX;
        this.PANGLE = PAGMConst.ADN_NAME_PANGLE;
        this.AdMob = "admob";
        this.TopOn = "TopOn";
        this.adLoader = maxNativeAdLoader;
        this.adView = maxNativeAdView;
        this.maxAd = maxAd;
        this.loadTime = System.currentTimeMillis();
        this.platform = AppLovinMediationProvider.MAX;
    }

    public MaxNative(PAGNativeAd pAGNativeAd) {
        this.MAX = AppLovinMediationProvider.MAX;
        this.PANGLE = PAGMConst.ADN_NAME_PANGLE;
        this.AdMob = "admob";
        this.TopOn = "TopOn";
        this.pagNativeAd = pAGNativeAd;
        this.loadTime = System.currentTimeMillis();
        this.platform = PAGMConst.ADN_NAME_PANGLE;
    }

    public MaxNative(NativeAd nativeAd) {
        this.MAX = AppLovinMediationProvider.MAX;
        this.PANGLE = PAGMConst.ADN_NAME_PANGLE;
        this.AdMob = "admob";
        this.TopOn = "TopOn";
        this.admobNativeAd = nativeAd;
        this.loadTime = System.currentTimeMillis();
        this.platform = "admob";
    }

    public MaxNative(com.thinkup.nativead.api.NativeAd nativeAd) {
        this.MAX = AppLovinMediationProvider.MAX;
        this.PANGLE = PAGMConst.ADN_NAME_PANGLE;
        this.AdMob = "admob";
        this.TopOn = "TopOn";
        this.topOnNativeAd = nativeAd;
        this.loadTime = System.currentTimeMillis();
        this.platform = "TopOn";
    }
}
