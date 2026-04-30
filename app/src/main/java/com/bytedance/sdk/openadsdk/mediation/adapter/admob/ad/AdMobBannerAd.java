package com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMUtils;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class AdMobBannerAd extends PAGMBannerAd {
    public AdView adView;
    private final PAGMAdLoadCallback<PAGMBannerAd> mCallback;
    private final PAGMBannerAdConfiguration mConfiguration;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobBannerAd$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            final AdSize adSize;
            try {
                Bundle serverParameters = AdMobBannerAd.this.mConfiguration.getServerParameters();
                final String string = serverParameters.getString("adn_slot_id");
                if (TextUtils.isEmpty(string)) {
                    AdMobBannerAd.this.mCallback.onFailure(new PAGMErrorModel(101, "Failed to load banner ad from AdMob. Missing or invalid adUnitId."));
                    return;
                }
                PAGMBannerSize pagBannerSize = AdMobBannerAd.this.mConfiguration.getPagBannerSize();
                if (serverParameters.getInt("sub_ad_type", 3) != 19) {
                    PAGMBannerSize pAGMBannerSizeMappingSize = PAGMBannerUtils.mappingSize(AdMobBannerAd.this.mConfiguration.getServerParameters(), pagBannerSize, AdMobUtils.getBannerSizeCollections(AdMobBannerAd.this.mConfiguration.getContext()));
                    if (pAGMBannerSizeMappingSize == null) {
                        AdMobBannerAd.this.mCallback.onFailure(new PAGMErrorModel(103, "Invalid banner size."));
                        return;
                    }
                    adSize = pAGMBannerSizeMappingSize.getMappingModel() == PAGMBannerSize.MappingModel.DEFAULT_PENETRATE ? new AdSize(pAGMBannerSizeMappingSize.getWidth(), pAGMBannerSizeMappingSize.getHeight()) : pAGMBannerSizeMappingSize.getWidth() == 320 ? pAGMBannerSizeMappingSize.getHeight() == 50 ? AdSize.BANNER : AdSize.LARGE_BANNER : pAGMBannerSizeMappingSize.getWidth() == 300 ? AdSize.MEDIUM_RECTANGLE : pAGMBannerSizeMappingSize.getWidth() == 468 ? AdSize.FULL_BANNER : pAGMBannerSizeMappingSize.getWidth() == 728 ? AdSize.LEADERBOARD : null;
                } else {
                    if (pagBannerSize == null) {
                        AdMobBannerAd.this.mCallback.onFailure(new PAGMErrorModel(103, "Invalid banner size."));
                        return;
                    }
                    adSize = AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(AdMobBannerAd.this.mConfiguration.getContext(), pagBannerSize.getWidth());
                }
                PAGMUtils.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobBannerAd.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AdRequest adRequestCreateAdRequest = AdMobUtils.createAdRequest(AdMobBannerAd.this.mConfiguration);
                        AdMobBannerAd.this.adView = new AdView(AdMobBannerAd.this.mConfiguration.getContext());
                        AdMobBannerAd.this.adView.setAdSize(adSize);
                        AdMobBannerAd.this.adView.setAdUnitId(string);
                        AdMobBannerAd.this.adView.setAdListener(new AdListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobBannerAd.1.1.1
                            @Override // com.google.android.gms.ads.AdListener
                            public void onAdClicked() {
                                PAGMBannerAdCallback pAGMBannerAdCallback = AdMobBannerAd.this.pagmBannerAdCallback;
                                if (pAGMBannerAdCallback != null) {
                                    pAGMBannerAdCallback.onAdClicked();
                                }
                            }

                            @Override // com.google.android.gms.ads.AdListener
                            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                AdMobBannerAd.this.mCallback.onFailure(new PAGMErrorModel(loadAdError.getCode(), loadAdError.getMessage()));
                            }

                            @Override // com.google.android.gms.ads.AdListener
                            public void onAdImpression() {
                                PAGMBannerAdCallback pAGMBannerAdCallback = AdMobBannerAd.this.pagmBannerAdCallback;
                                if (pAGMBannerAdCallback != null) {
                                    pAGMBannerAdCallback.onAdShowed();
                                    AdMobBannerAd.this.pagmBannerAdCallback.onAdReturnRevenue(null);
                                }
                            }

                            @Override // com.google.android.gms.ads.AdListener
                            public void onAdLoaded() {
                                AdMobBannerAd.this.mCallback.onSuccess(AdMobBannerAd.this);
                            }

                            @Override // com.google.android.gms.ads.AdListener
                            public void onAdClosed() {
                                super.onAdOpened();
                            }

                            @Override // com.google.android.gms.ads.AdListener
                            public void onAdOpened() {
                                super.onAdOpened();
                            }
                        });
                        AdMobBannerAd.this.adView.loadAd(adRequestCreateAdRequest);
                    }
                });
            } catch (Throwable th) {
                AdMobBannerAd.this.mCallback.onFailure(new PAGMErrorModel(104, "Failed to load banner ad from ADN, internal error: " + th.getMessage()));
                PAGMLog.e("AMLoadBanner", th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public View getBannerView() {
        return this.adView;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        ArrayMap arrayMap = new ArrayMap();
        AdView adView = this.adView;
        if (adView != null) {
            arrayMap.put("admob_ad", adView);
            arrayMap.put("ad_type", 1);
        }
        return arrayMap;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        AdView adView = this.adView;
        if (adView == null || adView.getResponseInfo() == null) {
            return null;
        }
        return this.adView.getResponseInfo().getResponseId();
    }

    public void loadAd() {
        PAGMUtils.runOnUiThread(new AnonymousClass1());
    }

    public AdMobBannerAd(PAGMBannerAdConfiguration pAGMBannerAdConfiguration, PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMBannerAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }
}
