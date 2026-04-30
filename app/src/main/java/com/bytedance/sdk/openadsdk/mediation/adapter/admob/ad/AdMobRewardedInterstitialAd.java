package com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad;

import android.app.Activity;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardItem;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class AdMobRewardedInterstitialAd extends PAGMRewardAd {
    private final PAGMAdLoadCallback<PAGMRewardAd> mCallback;
    private final PAGMRewardAdConfiguration mConfiguration;
    public RewardedInterstitialAd mRewardedInterstitialAd;

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        ArrayMap arrayMap = new ArrayMap();
        RewardedInterstitialAd rewardedInterstitialAd = this.mRewardedInterstitialAd;
        if (rewardedInterstitialAd != null) {
            arrayMap.put("admob_ad", rewardedInterstitialAd);
        }
        return arrayMap;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        RewardedInterstitialAd rewardedInterstitialAd = this.mRewardedInterstitialAd;
        if (rewardedInterstitialAd == null) {
            return null;
        }
        rewardedInterstitialAd.getResponseInfo().getResponseId();
        return null;
    }

    public void loadAd() {
        final String string = this.mConfiguration.getServerParameters().getString("adn_slot_id");
        if (TextUtils.isEmpty(string)) {
            this.mCallback.onFailure(new PAGMErrorModel(101, "Failed to load rewarded ad from AdMob. Missing or invalid adUnitId."));
        } else {
            final AdRequest adRequestCreateAdRequest = AdMobUtils.createAdRequest(this.mConfiguration);
            PAGMUtils.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobRewardedInterstitialAd.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        RewardedInterstitialAd.load(AdMobRewardedInterstitialAd.this.mConfiguration.getContext(), string, adRequestCreateAdRequest, new RewardedInterstitialAdLoadCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobRewardedInterstitialAd.1.1
                            @Override // com.google.android.gms.ads.AdLoadCallback
                            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                AdMobRewardedInterstitialAd adMobRewardedInterstitialAd = AdMobRewardedInterstitialAd.this;
                                adMobRewardedInterstitialAd.mRewardedInterstitialAd = null;
                                adMobRewardedInterstitialAd.mCallback.onFailure(new PAGMErrorModel(loadAdError.getCode(), loadAdError.getMessage()));
                            }

                            @Override // com.google.android.gms.ads.AdLoadCallback
                            public void onAdLoaded(@NonNull RewardedInterstitialAd rewardedInterstitialAd) {
                                AdMobRewardedInterstitialAd adMobRewardedInterstitialAd = AdMobRewardedInterstitialAd.this;
                                adMobRewardedInterstitialAd.mRewardedInterstitialAd = rewardedInterstitialAd;
                                adMobRewardedInterstitialAd.mCallback.onSuccess(AdMobRewardedInterstitialAd.this);
                            }
                        });
                    } catch (Throwable th) {
                        AdMobRewardedInterstitialAd.this.mCallback.onFailure(new PAGMErrorModel(104, "Failed to load banner ad from ADN, internal error: " + th.getMessage()));
                        PAGMLog.e("AMLoadReward", th.getMessage());
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd
    public void showAd(Activity activity, Map<String, Object> map) {
        RewardedInterstitialAd rewardedInterstitialAd = this.mRewardedInterstitialAd;
        if (rewardedInterstitialAd != null) {
            rewardedInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobRewardedInterstitialAd.2
                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdClicked() {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedInterstitialAd.this.pagmRewardAdCallback;
                    if (pAGMRewardAdCallback != null) {
                        pAGMRewardAdCallback.onAdClicked();
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdDismissedFullScreenContent() {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedInterstitialAd.this.pagmRewardAdCallback;
                    if (pAGMRewardAdCallback != null) {
                        pAGMRewardAdCallback.onAdDismissed();
                    }
                    AdMobRewardedInterstitialAd.this.mRewardedInterstitialAd = null;
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedInterstitialAd.this.pagmRewardAdCallback;
                    if (pAGMRewardAdCallback != null) {
                        pAGMRewardAdCallback.onAdShowFailed(new PAGMErrorModel(adError.getCode(), adError.getMessage()));
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdImpression() {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedInterstitialAd.this.pagmRewardAdCallback;
                    if (pAGMRewardAdCallback != null) {
                        pAGMRewardAdCallback.onAdShowed();
                        AdMobRewardedInterstitialAd.this.pagmRewardAdCallback.onAdReturnRevenue(null);
                    }
                }
            });
            this.mRewardedInterstitialAd.show(activity, new OnUserEarnedRewardListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobRewardedInterstitialAd.3
                @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedInterstitialAd.this.pagmRewardAdCallback;
                    if (pAGMRewardAdCallback != null) {
                        pAGMRewardAdCallback.onUserEarnedReward(new PAGMRewardItem(rewardItem.getAmount(), rewardItem.getType()));
                    }
                }
            });
        } else {
            PAGMRewardAdCallback pAGMRewardAdCallback = this.pagmRewardAdCallback;
            if (pAGMRewardAdCallback != null) {
                pAGMRewardAdCallback.onAdShowFailed(new PAGMErrorModel(102, "Reward ad is not available"));
            }
        }
    }

    public AdMobRewardedInterstitialAd(PAGMRewardAdConfiguration pAGMRewardAdConfiguration, PAGMAdLoadCallback<PAGMRewardAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMRewardAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }
}
