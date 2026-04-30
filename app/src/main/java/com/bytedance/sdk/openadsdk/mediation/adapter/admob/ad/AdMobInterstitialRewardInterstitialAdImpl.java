package com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad;

import android.app.Activity;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class AdMobInterstitialRewardInterstitialAdImpl extends PAGMInterstitialAd {
    private final PAGMAdLoadCallback<PAGMInterstitialAd> callback;
    private final PAGMInterstitialAdConfiguration configuration;
    public RewardedInterstitialAd mInterstitialAd;

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        ArrayMap arrayMap = new ArrayMap();
        RewardedInterstitialAd rewardedInterstitialAd = this.mInterstitialAd;
        if (rewardedInterstitialAd != null) {
            arrayMap.put("admob_ad", rewardedInterstitialAd);
        }
        return arrayMap;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        RewardedInterstitialAd rewardedInterstitialAd = this.mInterstitialAd;
        if (rewardedInterstitialAd != null) {
            return rewardedInterstitialAd.getResponseInfo().getResponseId();
        }
        return null;
    }

    public void loadAd() {
        final String string = this.configuration.getServerParameters().getString("adn_slot_id");
        if (TextUtils.isEmpty(string)) {
            this.callback.onFailure(new PAGMErrorModel(101, "Failed to load interstitial ad from AdMob. Missing or invalid adUnitId."));
        } else {
            final AdRequest adRequestCreateAdRequest = AdMobUtils.createAdRequest(this.configuration);
            PAGMUtils.getUiThreadHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobInterstitialRewardInterstitialAdImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        RewardedInterstitialAd.load(AdMobInterstitialRewardInterstitialAdImpl.this.configuration.getContext(), string, adRequestCreateAdRequest, new RewardedInterstitialAdLoadCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobInterstitialRewardInterstitialAdImpl.1.1
                            @Override // com.google.android.gms.ads.AdLoadCallback
                            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                AdMobInterstitialRewardInterstitialAdImpl adMobInterstitialRewardInterstitialAdImpl = AdMobInterstitialRewardInterstitialAdImpl.this;
                                adMobInterstitialRewardInterstitialAdImpl.mInterstitialAd = null;
                                adMobInterstitialRewardInterstitialAdImpl.callback.onFailure(new PAGMErrorModel(loadAdError.getCode(), loadAdError.getMessage()));
                            }

                            @Override // com.google.android.gms.ads.AdLoadCallback
                            public void onAdLoaded(@NonNull RewardedInterstitialAd rewardedInterstitialAd) {
                                AdMobInterstitialRewardInterstitialAdImpl adMobInterstitialRewardInterstitialAdImpl = AdMobInterstitialRewardInterstitialAdImpl.this;
                                adMobInterstitialRewardInterstitialAdImpl.mInterstitialAd = rewardedInterstitialAd;
                                adMobInterstitialRewardInterstitialAdImpl.callback.onSuccess(AdMobInterstitialRewardInterstitialAdImpl.this);
                            }
                        });
                    } catch (Throwable th) {
                        AdMobInterstitialRewardInterstitialAdImpl.this.callback.onFailure(new PAGMErrorModel(104, "Failed to load banner ad from ADN, internal error: " + th.getMessage()));
                        PAGMLog.e("AMLoadInterstitial", th.getMessage());
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd
    public void showAd(Activity activity, Map<String, Object> map) {
        RewardedInterstitialAd rewardedInterstitialAd = this.mInterstitialAd;
        if (rewardedInterstitialAd != null) {
            rewardedInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobInterstitialRewardInterstitialAdImpl.2
                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdClicked() {
                    PAGMInterstitialAdCallback pAGMInterstitialAdCallback = AdMobInterstitialRewardInterstitialAdImpl.this.pagmInterstitialAdCallback;
                    if (pAGMInterstitialAdCallback != null) {
                        pAGMInterstitialAdCallback.onAdClicked();
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdDismissedFullScreenContent() {
                    PAGMInterstitialAdCallback pAGMInterstitialAdCallback = AdMobInterstitialRewardInterstitialAdImpl.this.pagmInterstitialAdCallback;
                    if (pAGMInterstitialAdCallback != null) {
                        pAGMInterstitialAdCallback.onAdDismissed();
                    }
                    AdMobInterstitialRewardInterstitialAdImpl.this.mInterstitialAd = null;
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                    PAGMInterstitialAdCallback pAGMInterstitialAdCallback = AdMobInterstitialRewardInterstitialAdImpl.this.pagmInterstitialAdCallback;
                    if (pAGMInterstitialAdCallback != null) {
                        pAGMInterstitialAdCallback.onAdShowFailed(new PAGMErrorModel(adError.getCode(), adError.getMessage()));
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdImpression() {
                    PAGMInterstitialAdCallback pAGMInterstitialAdCallback = AdMobInterstitialRewardInterstitialAdImpl.this.pagmInterstitialAdCallback;
                    if (pAGMInterstitialAdCallback != null) {
                        pAGMInterstitialAdCallback.onAdShowed();
                        AdMobInterstitialRewardInterstitialAdImpl.this.pagmInterstitialAdCallback.onAdReturnRevenue(null);
                    }
                }
            });
            this.mInterstitialAd.show(activity, new OnUserEarnedRewardListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobInterstitialRewardInterstitialAdImpl.3
                @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                public void onUserEarnedReward(RewardItem rewardItem) {
                }
            });
        } else {
            PAGMInterstitialAdCallback pAGMInterstitialAdCallback = this.pagmInterstitialAdCallback;
            if (pAGMInterstitialAdCallback != null) {
                pAGMInterstitialAdCallback.onAdShowFailed(new PAGMErrorModel(102, "Interstitial ad is not available"));
            }
        }
    }

    public AdMobInterstitialRewardInterstitialAdImpl(PAGMInterstitialAdConfiguration pAGMInterstitialAdConfiguration, PAGMAdLoadCallback<PAGMInterstitialAd> pAGMAdLoadCallback) {
        this.configuration = pAGMInterstitialAdConfiguration;
        this.callback = pAGMAdLoadCallback;
    }
}
