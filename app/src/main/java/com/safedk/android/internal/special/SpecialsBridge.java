package com.safedk.android.internal.special;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.b;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.k;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.safedk.android.utils.n;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes7.dex */
public class SpecialsBridge {
    public static void appLovinAdViewRenderAd(AppLovinAdView targetInstance, AppLovinAd appLovinAd) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->appLovinAdViewRenderAd(Lcom/applovin/adview/AppLovinAdView;Lcom/applovin/sdk/AppLovinAd;)V");
        if (SafeDK.ad()) {
            Logger.d("SafeDK-Special", "appLovinAdViewRenderAd started, ad: ", appLovinAd);
            try {
                if (AppLovinAdSize.INTERSTITIAL.equals(appLovinAd.getSize())) {
                    String clCode = ((AppLovinAdBase) appLovinAd).getClCode();
                    BrandSafetyEvent.AdFormatType adFormatType = BrandSafetyEvent.AdFormatType.INTER;
                    Logger.d("SafeDK-Special", "appLovinAdViewRenderAd clcode:", clCode, " ad: ", appLovinAd, " formatType: ", adFormatType);
                    CreativeInfoManager.a(h.a, "clcode=" + clCode + "&", adFormatType, targetInstance);
                }
            } catch (Throwable th) {
                Logger.d("SafeDK-Special", "appLovinAdViewRenderAd failed");
            }
        }
        targetInstance.renderAd(appLovinAd);
    }

    public static void maxAdViewDestroy(MaxAdView targetInstance) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->maxAdViewDestroy(Lcom/applovin/mediation/ads/MaxAdView;)V");
        if (SafeDK.ad()) {
            try {
                Logger.d("SafeDK-Special", "maxAdViewDestroy started ", ", isOnUiThread = ", Boolean.valueOf(n.c()));
                CreativeInfoManager.a(targetInstance);
            } catch (Throwable th) {
                Logger.d("SafeDK-Special", "maxAdViewDestroy failed");
            }
        }
        targetInstance.destroy();
    }

    public static void maxNativeAdListenerOnNativeAdLoaded(MaxNativeAdListener targetInstance, MaxNativeAdView nativeAdView, MaxAd ad) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->maxNativeAdListenerOnNativeAdLoaded(Lcom/applovin/mediation/nativeAds/MaxNativeAdListener;Lcom/applovin/mediation/nativeAds/MaxNativeAdView;Lcom/applovin/mediation/MaxAd;)V");
        targetInstance.onNativeAdLoaded(nativeAdView, ad);
        if (SafeDK.ad()) {
            try {
                Logger.d("SafeDK-Special", "maxNativeAdListenerOnNativeAdLoaded started, nativeAdView: ", nativeAdView, ", ad: ", ad, ", isOnUiThread = ", Boolean.valueOf(n.c()));
                CreativeInfoManager.onMaxNativeAdLoaded(nativeAdView, ad);
            } catch (Throwable th) {
                Logger.d("SafeDK-Special", "maxNativeAdListenerOnNativeAdLoaded failed", th);
            }
        }
    }

    public static void appLovinAdViewEventListenerAdOpenedFullscreen(AppLovinAdViewEventListener targetInstance, AppLovinAd ad, AppLovinAdView adView) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->appLovinAdViewEventListenerAdOpenedFullscreen(Lcom/applovin/adview/AppLovinAdViewEventListener;Lcom/applovin/sdk/AppLovinAd;Lcom/applovin/adview/AppLovinAdView;)V");
        if (SafeDK.ad()) {
            try {
                Logger.d("SafeDK-Special", "appLovinAdViewEventListenerAdOpenedFullscreen started, ad: ", ad, ", adView: ", adView, ", isOnUiThread = ", Boolean.valueOf(n.c()));
                BrandSafetyUtils.a(h.a, (String) null, (String) null, RedirectEvent.i);
            } catch (Throwable th) {
                Logger.d("SafeDK-Special", "appLovinAdViewEventListenerAdOpenedFullscreen failed", th);
            }
        }
        targetInstance.adOpenedFullscreen(ad, adView);
    }

    public static void appLovinMaxAdViewAdListenerOnAdExpanded(MaxAdViewAdListener targetInstance, MaxAd ad) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->appLovinMaxAdViewAdListenerOnAdExpanded(Lcom/applovin/mediation/MaxAdViewAdListener;Lcom/applovin/mediation/MaxAd;)V");
        if (SafeDK.ad()) {
            try {
                Logger.d("SafeDK-Special", "appLovinMaxAdViewAdListenerOnAdExpanded started, ad: ", ad, ", isOnUiThread = ", Boolean.valueOf(n.c()));
                BrandSafetyUtils.f();
            } catch (Throwable th) {
                Logger.d("SafeDK-Special", "appLovinMaxAdViewAdListenerOnAdExpanded failed", th);
            }
        }
        targetInstance.onAdExpanded(ad);
    }

    public static void MBridgeVideoView_videoOperate(MBridgeVideoView targetHandler, int var) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->MBridgeVideoView_videoOperate(Lcom/mbridge/msdk/video/module/MBridgeVideoView;I)V");
        if (SafeDK.ad()) {
            try {
                Logger.d("SafeDK-Special", "MBridgeVideoView_videoOperate ", targetHandler, ", var = ", Integer.valueOf(var), ", isOnUiThread = ", Boolean.valueOf(n.c()));
                String strA = BrandSafetyUtils.a(targetHandler);
                if (var == 1) {
                    CampaignEx campaign = targetHandler.getCampaign();
                    Logger.d("SafeDK-Special", "MBridgeVideoView_videoOperate ", targetHandler, ", request id ", campaign.getImpressionURL());
                    CreativeInfoManager.a(h.o, k.C(campaign.getImpressionURL()), BrandSafetyEvent.AdFormatType.INTER, targetHandler);
                } else if (var == 3) {
                    CreativeInfoManager.a(h.o, strA, true, "video-view");
                }
            } catch (Throwable th) {
                Logger.d("SafeDK-Special", "MBridgeVideoView_videoOperate error ", th.getMessage());
            }
        }
        targetHandler.videoOperate(var);
    }

    public static void MintegralContainerView_showPlayableView(MBridgeContainerView targetHandler) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->MintegralContainerView_showPlayableView(Lcom/mbridge/msdk/video/module/MBridgeContainerView;)V");
        targetHandler.showPlayableView();
        if (SafeDK.ad()) {
            try {
                CampaignEx campaign = targetHandler.getCampaign();
                Logger.d("SafeDK-Special", "MBridgeContainerView_showPlayableView ", targetHandler, ", request id ", campaign.getImpressionURL());
                CreativeInfoManager.a(h.o, k.C(campaign.getImpressionURL()), BrandSafetyEvent.AdFormatType.INTER, targetHandler);
            } catch (Throwable th) {
                Logger.d("SafeDK-Special", "MBridgeContainerView_showPlayableView error ", th.getMessage());
            }
        }
    }

    public static void MBridgeVideoView_showAlertView(MBridgeVideoView targetHandler) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->MBridgeVideoView_showAlertView(Lcom/mbridge/msdk/video/module/MBridgeVideoView;)V");
        if (SafeDK.ad()) {
            try {
                String strA = BrandSafetyUtils.a(targetHandler);
                Logger.d("SafeDK-Special", Logger.FeatureTag.AD_CAPTURE, "MBridgeVideoView_showAlertView ", targetHandler, ", address=", strA, ", isOnUiThread=", Boolean.valueOf(n.c()));
                b.a(strA, m.q, new m.a[0]);
                CreativeInfoManager.b(h.o, strA);
            } catch (Throwable th) {
                Logger.d("SafeDK-Special", "MBridgeVideoView_showAlertView error ", th.getMessage());
            }
        }
        targetHandler.showAlertView();
    }

    public static void inmobiOnInterstitialAdDisplayed(InterstitialAdEventListener targetInstance, InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->inmobiOnInterstitialAdDisplayed(Lcom/inmobi/ads/listeners/InterstitialAdEventListener;Lcom/inmobi/ads/InMobiInterstitial;Lcom/inmobi/ads/AdMetaInfo;)V");
        if (SafeDK.ad()) {
            try {
                Logger.d("SafeDK-Special", "inmobiOnInterstitialAdDisplayed triggered ", ", isOnUiThread = ", Boolean.valueOf(n.c()));
                CreativeInfoManager.b(h.i, adMetaInfo.getCreativeID(), (Object) null);
            } catch (Throwable th) {
                Logger.e("SafeDK-Special", "Exception in inmobiOnInterstitialAdDisplayed", th);
            }
        }
        targetInstance.onAdDisplayed(inMobiInterstitial, adMetaInfo);
    }

    public static void nativeAdEventListenerOnAdClicked(InMobiNative targetInstance) {
        Logger.d("SafeDK-Special|SafeDK: Special-Specials> Lcom/safedk/android/internal/special/SpecialsBridge;->nativeAdEventListenerOnAdClicked(Lcom/inmobi/ads/InMobiNative;)V");
        if (SafeDK.ad()) {
            Logger.d("SafeDK-Special", "nativeAdEventListenerOnAdClicked triggered, targetInstance = ", targetInstance, ", type = ", targetInstance.getClass().getName(), ", getAdCtaText = ", targetInstance.getAdCtaText(), ", getAdDescription = ", targetInstance.getAdDescription(), ", getAdIconUrl = ", targetInstance.getAdIconUrl(), ", getAdTitle = ", targetInstance.getAdTitle(), ", getAdLandingPageUrl = ", targetInstance.getAdLandingPageUrl(), ", isOnUiThread = ", Boolean.valueOf(n.c()));
            DetectTouchUtils.a(null, h.i, null);
        }
        targetInstance.reportAdClickAndOpenLandingPage();
    }
}
