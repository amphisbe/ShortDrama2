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
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class AdMobInterstitialAdImpl extends PAGMInterstitialAd {
    private final PAGMAdLoadCallback<PAGMInterstitialAd> callback;
    private final PAGMInterstitialAdConfiguration configuration;
    public InterstitialAd mInterstitialAd;

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        ArrayMap arrayMap = new ArrayMap();
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            arrayMap.put("admob_ad", interstitialAd);
            arrayMap.put("ad_type", 8);
        }
        return arrayMap;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            return interstitialAd.getResponseInfo().getResponseId();
        }
        return null;
    }

    public void loadAd() {
        final String string = this.configuration.getServerParameters().getString("adn_slot_id");
        if (TextUtils.isEmpty(string)) {
            this.callback.onFailure(new PAGMErrorModel(101, "Failed to load interstitial ad from AdMob. Missing or invalid adUnitId."));
        } else {
            final AdRequest adRequestCreateAdRequest = AdMobUtils.createAdRequest(this.configuration);
            PAGMUtils.getUiThreadHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobInterstitialAdImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        InterstitialAd.load(AdMobInterstitialAdImpl.this.configuration.getContext(), string, adRequestCreateAdRequest, new InterstitialAdLoadCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobInterstitialAdImpl.1.1
                            @Override // com.google.android.gms.ads.AdLoadCallback
                            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                AdMobInterstitialAdImpl.this.callback.onFailure(new PAGMErrorModel(loadAdError.getCode(), loadAdError.getMessage()));
                                AdMobInterstitialAdImpl.this.mInterstitialAd = null;
                            }

                            @Override // com.google.android.gms.ads.AdLoadCallback
                            public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                                AdMobInterstitialAdImpl adMobInterstitialAdImpl = AdMobInterstitialAdImpl.this;
                                adMobInterstitialAdImpl.mInterstitialAd = interstitialAd;
                                adMobInterstitialAdImpl.callback.onSuccess(AdMobInterstitialAdImpl.this);
                            }
                        });
                    } catch (Throwable th) {
                        AdMobInterstitialAdImpl.this.callback.onFailure(new PAGMErrorModel(104, "Failed to load banner ad from ADN, internal error: " + th.getMessage()));
                        PAGMLog.e("AMLoadInterstitial", th.getMessage());
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd
    public void showAd(Activity activity, Map<String, Object> map) {
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobInterstitialAdImpl.2
                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdClicked() {
                    PAGMInterstitialAdCallback pAGMInterstitialAdCallback = AdMobInterstitialAdImpl.this.pagmInterstitialAdCallback;
                    if (pAGMInterstitialAdCallback != null) {
                        pAGMInterstitialAdCallback.onAdClicked();
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdDismissedFullScreenContent() {
                    PAGMInterstitialAdCallback pAGMInterstitialAdCallback = AdMobInterstitialAdImpl.this.pagmInterstitialAdCallback;
                    if (pAGMInterstitialAdCallback != null) {
                        pAGMInterstitialAdCallback.onAdDismissed();
                    }
                    AdMobInterstitialAdImpl.this.mInterstitialAd = null;
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                    PAGMInterstitialAdCallback pAGMInterstitialAdCallback = AdMobInterstitialAdImpl.this.pagmInterstitialAdCallback;
                    if (pAGMInterstitialAdCallback != null) {
                        pAGMInterstitialAdCallback.onAdShowFailed(new PAGMErrorModel(adError.getCode(), adError.getMessage()));
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdImpression() {
                    PAGMInterstitialAdCallback pAGMInterstitialAdCallback = AdMobInterstitialAdImpl.this.pagmInterstitialAdCallback;
                    if (pAGMInterstitialAdCallback != null) {
                        pAGMInterstitialAdCallback.onAdShowed();
                        AdMobInterstitialAdImpl.this.pagmInterstitialAdCallback.onAdReturnRevenue(null);
                    }
                }
            });
            this.mInterstitialAd.show(activity);
        } else {
            PAGMInterstitialAdCallback pAGMInterstitialAdCallback = this.pagmInterstitialAdCallback;
            if (pAGMInterstitialAdCallback != null) {
                pAGMInterstitialAdCallback.onAdShowFailed(new PAGMErrorModel(102, "Interstitial ad is not available"));
            }
        }
    }

    public AdMobInterstitialAdImpl(PAGMInterstitialAdConfiguration pAGMInterstitialAdConfiguration, PAGMAdLoadCallback<PAGMInterstitialAd> pAGMAdLoadCallback) {
        this.configuration = pAGMInterstitialAdConfiguration;
        this.callback = pAGMAdLoadCallback;
    }
}
