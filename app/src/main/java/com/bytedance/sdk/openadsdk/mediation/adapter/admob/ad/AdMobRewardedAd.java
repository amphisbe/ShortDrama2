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
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class AdMobRewardedAd extends PAGMRewardAd {
    private static final String TAG = "AdMobRewardedAd";
    public RewardedAd admobRewardedAd;
    private final PAGMAdLoadCallback<PAGMRewardAd> mCallback;
    private final PAGMRewardAdConfiguration mConfiguration;

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        ArrayMap arrayMap = new ArrayMap();
        RewardedAd rewardedAd = this.admobRewardedAd;
        if (rewardedAd != null) {
            arrayMap.put("admob_ad", rewardedAd);
            arrayMap.put("ad_type", 7);
        }
        return arrayMap;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        RewardedAd rewardedAd = this.admobRewardedAd;
        if (rewardedAd == null) {
            return null;
        }
        rewardedAd.getResponseInfo().getResponseId();
        return null;
    }

    public void loadAd() {
        final String string = this.mConfiguration.getServerParameters().getString("adn_slot_id");
        if (TextUtils.isEmpty(string)) {
            this.mCallback.onFailure(new PAGMErrorModel(101, "Failed to load rewarded ad from AdMob. Missing or invalid adUnitId."));
        } else {
            final AdRequest adRequestCreateAdRequest = AdMobUtils.createAdRequest(this.mConfiguration);
            PAGMUtils.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobRewardedAd.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        RewardedAd.load(AdMobRewardedAd.this.mConfiguration.getContext(), string, adRequestCreateAdRequest, new RewardedAdLoadCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobRewardedAd.1.1
                            @Override // com.google.android.gms.ads.AdLoadCallback
                            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                AdMobRewardedAd adMobRewardedAd = AdMobRewardedAd.this;
                                adMobRewardedAd.admobRewardedAd = null;
                                adMobRewardedAd.mCallback.onFailure(new PAGMErrorModel(loadAdError.getCode(), loadAdError.getMessage()));
                            }

                            @Override // com.google.android.gms.ads.AdLoadCallback
                            public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                                AdMobRewardedAd adMobRewardedAd = AdMobRewardedAd.this;
                                adMobRewardedAd.admobRewardedAd = rewardedAd;
                                adMobRewardedAd.mCallback.onSuccess(AdMobRewardedAd.this);
                            }
                        });
                    } catch (Throwable th) {
                        AdMobRewardedAd.this.mCallback.onFailure(new PAGMErrorModel(104, "Failed to load banner ad from ADN, internal error: " + th.getMessage()));
                        PAGMLog.e("AMLoadReward", th.getMessage());
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd
    public void showAd(Activity activity, Map<String, Object> map) {
        RewardedAd rewardedAd = this.admobRewardedAd;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobRewardedAd.2
                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdClicked() {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedAd.this.pagmRewardAdCallback;
                    if (pAGMRewardAdCallback != null) {
                        pAGMRewardAdCallback.onAdClicked();
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdDismissedFullScreenContent() {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedAd.this.pagmRewardAdCallback;
                    if (pAGMRewardAdCallback != null) {
                        pAGMRewardAdCallback.onAdDismissed();
                    }
                    AdMobRewardedAd.this.admobRewardedAd = null;
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedAd.this.pagmRewardAdCallback;
                    if (pAGMRewardAdCallback != null) {
                        pAGMRewardAdCallback.onAdShowFailed(new PAGMErrorModel(adError.getCode(), adError.getMessage()));
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdImpression() {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedAd.this.pagmRewardAdCallback;
                    if (pAGMRewardAdCallback != null) {
                        pAGMRewardAdCallback.onAdShowed();
                        AdMobRewardedAd.this.pagmRewardAdCallback.onAdReturnRevenue(null);
                    }
                }
            });
            this.admobRewardedAd.show(activity, new OnUserEarnedRewardListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobRewardedAd.3
                @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
                    PAGMRewardAdCallback pAGMRewardAdCallback = AdMobRewardedAd.this.pagmRewardAdCallback;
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

    public AdMobRewardedAd(PAGMRewardAdConfiguration pAGMRewardAdConfiguration, PAGMAdLoadCallback<PAGMRewardAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMRewardAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }
}
