package com.bytedance.sdk.openadsdk.mediation.adapter.applovin;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinSdk;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ApplovinInitManager;
import com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ad.AppLovinBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ad.AppLovinInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ad.AppLovinInterstitialRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ad.AppLovinRewardedAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdConfiguration;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class AppLovinMediationAdapter extends PAGMAdapter {
    private static final AtomicBoolean initialized = new AtomicBoolean();
    private String sdkKey;

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getAdapterVersion() {
        return BuildConfig.ADAPTER_VERSION;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getSDKVersionInfo() {
        return AppLovinSdk.VERSION;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void initialize(@NonNull PAGMInitConfiguration pAGMInitConfiguration, @NonNull final PAGMInitializationCompleteCallback pAGMInitializationCompleteCallback) {
        if (initialized.compareAndSet(false, true)) {
            this.sdkKey = pAGMInitConfiguration.getServerParameters().getString("app_key");
            Context context = pAGMInitConfiguration.getContext();
            if (TextUtils.isEmpty(this.sdkKey)) {
                pAGMInitializationCompleteCallback.onInitializationFailed(AppLovinUtils.getAdapterError(101));
            } else if (context == null) {
                pAGMInitializationCompleteCallback.onInitializationFailed(AppLovinUtils.getAdError(105));
            } else {
                ApplovinInitManager.getInstance().privacySetting(pAGMInitConfiguration);
                ApplovinInitManager.getInstance().initSdk(this.sdkKey, context, new ApplovinInitManager.OnInitializeSuccessListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.applovin.AppLovinMediationAdapter.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ApplovinInitManager.OnInitializeSuccessListener
                    public void onInitializeSuccess() {
                        pAGMInitializationCompleteCallback.onInitializationSucceeded();
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadBannerAd(@NonNull PAGMBannerAdConfiguration pAGMBannerAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        new AppLovinBannerAd(pAGMBannerAdConfiguration, pAGMAdLoadCallback).loadAd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadRewardAd(@NonNull PAGMRewardAdConfiguration pAGMRewardAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMRewardAd> pAGMAdLoadCallback) {
        new AppLovinRewardedAd(pAGMRewardAdConfiguration, pAGMAdLoadCallback).loadAd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadInterstitialAd(@NonNull PAGMInterstitialAdConfiguration pAGMInterstitialAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMInterstitialAd> pAGMAdLoadCallback) {
        if (pAGMInterstitialAdConfiguration.getServerParameters().getInt("sub_ad_type", 16) == 17) {
            new AppLovinInterstitialRewardAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
        } else {
            new AppLovinInterstitialAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public PAGMBannerUtils.PAGMBannerCollection supportBannerSizeCollection(@NonNull Context context) {
        return AppLovinUtils.getBannerSizeCollections();
    }
}
