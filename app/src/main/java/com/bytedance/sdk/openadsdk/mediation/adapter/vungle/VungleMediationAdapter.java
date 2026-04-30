package com.bytedance.sdk.openadsdk.mediation.adapter.vungle;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleAppOpenAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleAppOpenInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleInterstitialRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleNativeBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleRewardAd;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VungleWrapperFramework;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class VungleMediationAdapter extends PAGMAdapter {
    private static final AtomicBoolean initialized = new AtomicBoolean();

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getAdapterVersion() {
        return "7.6.1.0";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getSDKVersionInfo() {
        return com.vungle.ads.BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void initialize(PAGMInitConfiguration pAGMInitConfiguration, final PAGMInitializationCompleteCallback pAGMInitializationCompleteCallback) throws Throwable {
        if (initialized.compareAndSet(false, true)) {
            String string = pAGMInitConfiguration.getServerParameters().getString("app_id");
            Context context = pAGMInitConfiguration.getContext();
            if (TextUtils.isEmpty(string)) {
                pAGMInitializationCompleteCallback.onInitializationFailed(VungleAdapterUtils.getAdapterError(101));
                return;
            }
            if (context == null) {
                pAGMInitializationCompleteCallback.onInitializationFailed(VungleAdapterUtils.getAdapterError(106));
                return;
            }
            VungleAdapterUtils.updatePrivacyStatus(context, pAGMInitConfiguration.getDoNotSell(), pAGMInitConfiguration.getChildDirected(), pAGMInitConfiguration.getGdprConsent());
            VungleAdapterUtils.setPAConsent(pAGMInitConfiguration.getPaConsent());
            VungleAds.setIntegrationName(VungleWrapperFramework.vunglehbs, "36");
            VungleAds.init(context, string, new InitializationListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleMediationAdapter.1
                @Override // com.vungle.ads.InitializationListener
                public void onError(VungleError vungleError) {
                    pAGMInitializationCompleteCallback.onInitializationFailed(VungleAdapterUtils.getAdnError(vungleError));
                }

                @Override // com.vungle.ads.InitializationListener
                public void onSuccess() {
                    pAGMInitializationCompleteCallback.onInitializationSucceeded();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadNativeAd(PAGMNativeAdConfiguration pAGMNativeAdConfiguration, PAGMAdLoadCallback<PAGMNativeAd> pAGMAdLoadCallback) throws Throwable {
        new VungleNativeAd(pAGMNativeAdConfiguration, pAGMAdLoadCallback).loadAd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadRewardAd(PAGMRewardAdConfiguration pAGMRewardAdConfiguration, PAGMAdLoadCallback<PAGMRewardAd> pAGMAdLoadCallback) {
        new VungleRewardAd(pAGMRewardAdConfiguration, pAGMAdLoadCallback).loadAd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void getBiddingToken(PAGMRtbConfiguration pAGMRtbConfiguration, final PAGMRtbCallback pAGMRtbCallback) {
        if (!VungleAds.isInitialized()) {
            pAGMRtbCallback.onFailure(VungleAdapterUtils.getAdapterError(111));
        } else {
            VungleAds.getBiddingToken(pAGMRtbConfiguration.getContext(), new BidTokenCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleMediationAdapter.2
                @Override // com.vungle.ads.BidTokenCallback
                public void onBidTokenCollected(@NonNull String str) {
                    pAGMRtbCallback.onSuccess(str);
                }

                @Override // com.vungle.ads.BidTokenCallback
                public void onBidTokenError(@NonNull String str) {
                    pAGMRtbCallback.onFailure(VungleAdapterUtils.getAdapterError(110));
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadAppOpenAd(PAGMAppOpenAdConfiguration pAGMAppOpenAdConfiguration, PAGMAdLoadCallback<PAGMAppOpenAd> pAGMAdLoadCallback) {
        if (pAGMAppOpenAdConfiguration.getServerParameters().getInt("sub_ad_type") == 15) {
            new VungleAppOpenInterstitialAd(pAGMAppOpenAdConfiguration, pAGMAdLoadCallback).loadAd();
        } else {
            new VungleAppOpenAd(pAGMAppOpenAdConfiguration, pAGMAdLoadCallback).loadAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadBannerAd(PAGMBannerAdConfiguration pAGMBannerAdConfiguration, PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) throws Throwable {
        if (pAGMBannerAdConfiguration.getServerParameters().getInt("sub_ad_type", 3) == 4) {
            new VungleNativeBannerAd(pAGMBannerAdConfiguration, pAGMAdLoadCallback).loadAd();
        } else {
            new VungleBannerAd(pAGMBannerAdConfiguration, pAGMAdLoadCallback).loadAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadInterstitialAd(PAGMInterstitialAdConfiguration pAGMInterstitialAdConfiguration, PAGMAdLoadCallback<PAGMInterstitialAd> pAGMAdLoadCallback) {
        if (pAGMInterstitialAdConfiguration.getServerParameters().getInt("sub_ad_type", 16) == 17) {
            new VungleInterstitialRewardAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
        } else {
            new VungleInterstitialAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public PAGMBannerUtils.PAGMBannerCollection supportBannerSizeCollection(Context context) {
        return VungleAdapterUtils.getBannerSizeCollection();
    }
}
