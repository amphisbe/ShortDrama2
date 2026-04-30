package com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad;

import android.content.Context;
import android.util.ArrayMap;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdBannerView;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMUtils;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class AdMobNativeBannerAd extends PAGMBannerAd {
    private final PAGMAdLoadCallback<PAGMBannerAd> mCallback;
    private final PAGMBannerAdConfiguration mConfiguration;
    private final Context mContext;
    public NativeAd mNativeAd;
    public PAGMBannerSize mPagBannerSize;

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public View getBannerView() {
        MediaView mediaView = new MediaView(this.mContext);
        mediaView.setMediaContent(this.mNativeAd.getMediaContent());
        PAGMNativeAdBannerView.PAGMNativeAdInfo mediaView2 = new PAGMNativeAdBannerView.PAGMNativeAdInfo().setBannerAdSize(this.mPagBannerSize).setTitle(this.mNativeAd.getHeadline()).setAdDescription(this.mNativeAd.getBody()).setActionText(this.mNativeAd.getCallToAction()).setMediaView(mediaView);
        if (this.mNativeAd.getIcon() != null) {
            if (this.mNativeAd.getIcon().getUri() != null) {
                mediaView2.setIconUrl(this.mNativeAd.getIcon().getUri().toString());
            } else if (this.mNativeAd.getIcon().getDrawable() != null) {
                mediaView2.setIconDrawable(this.mNativeAd.getIcon().getDrawable());
            }
        }
        PAGMNativeAdBannerView pAGMNativeAdBannerView = new PAGMNativeAdBannerView(mediaView2, this.mContext);
        NativeAdView nativeAdView = new NativeAdView(this.mContext);
        nativeAdView.setHeadlineView(pAGMNativeAdBannerView.getTitleTextView());
        nativeAdView.setBodyView(pAGMNativeAdBannerView.getDescriptionTextView());
        nativeAdView.setCallToActionView(pAGMNativeAdBannerView.getCallToActionButtonView());
        nativeAdView.setIconView(pAGMNativeAdBannerView.getIconImageView());
        nativeAdView.setAdvertiserView(pAGMNativeAdBannerView.getLogoViewContainer());
        nativeAdView.setMediaView(mediaView);
        nativeAdView.setNativeAd(this.mNativeAd);
        nativeAdView.addView(pAGMNativeAdBannerView);
        return nativeAdView;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        ArrayMap arrayMap = new ArrayMap();
        NativeAd nativeAd = this.mNativeAd;
        if (nativeAd != null) {
            arrayMap.put("admob_ad", nativeAd);
            arrayMap.put("ad_type", 5);
        }
        return arrayMap;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        NativeAd nativeAd = this.mNativeAd;
        if (nativeAd == null || nativeAd.getResponseInfo() == null) {
            return null;
        }
        this.mNativeAd.getResponseInfo().getResponseId();
        return null;
    }

    public void loadAd() {
        PAGMBannerSize pAGMBannerSizeMappingSize = PAGMBannerUtils.mappingSize(this.mConfiguration.getServerParameters(), this.mConfiguration.getPagBannerSize(), AdMobUtils.getBannerSizeCollections(this.mConfiguration.getContext()));
        this.mPagBannerSize = pAGMBannerSizeMappingSize;
        if (pAGMBannerSizeMappingSize == null) {
            this.mCallback.onFailure(new PAGMErrorModel(103, "Invalid native banner size."));
        } else {
            PAGMUtils.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobNativeBannerAd.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        new NativeBaseAd(AdMobNativeBannerAd.this.mConfiguration).loadAd(AdMobNativeBannerAd.this.mCallback, new NativeBaseAd.NativeAdViewListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobNativeBannerAd.1.1
                            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd.NativeAdViewListener, com.google.android.gms.ads.AdListener
                            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                AdMobNativeBannerAd.this.mCallback.onFailure(new PAGMErrorModel(loadAdError.getCode(), loadAdError.getMessage()));
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd.NativeAdViewListener, com.google.android.gms.ads.AdListener
                            public void onAdImpression() {
                                PAGMBannerAdCallback pAGMBannerAdCallback = AdMobNativeBannerAd.this.pagmBannerAdCallback;
                                if (pAGMBannerAdCallback != null) {
                                    pAGMBannerAdCallback.onAdShowed();
                                    AdMobNativeBannerAd.this.pagmBannerAdCallback.onAdReturnRevenue(null);
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd.NativeAdViewListener, com.google.android.gms.ads.AdListener
                            public void onAdOpened() {
                                PAGMBannerAdCallback pAGMBannerAdCallback = AdMobNativeBannerAd.this.pagmBannerAdCallback;
                                if (pAGMBannerAdCallback != null) {
                                    pAGMBannerAdCallback.onAdClicked();
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd.NativeAdViewListener, com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
                            public void onNativeAdLoaded(@NonNull NativeAd nativeAd) {
                                AdMobNativeBannerAd adMobNativeBannerAd = AdMobNativeBannerAd.this;
                                adMobNativeBannerAd.mNativeAd = nativeAd;
                                adMobNativeBannerAd.mCallback.onSuccess(AdMobNativeBannerAd.this);
                            }
                        });
                    } catch (Throwable th) {
                        AdMobNativeBannerAd.this.mCallback.onFailure(new PAGMErrorModel(104, "Failed to load banner ad from ADN, internal error: " + th.getMessage()));
                        PAGMLog.e("AMLoadNativeBanner", th.getMessage());
                    }
                }
            });
        }
    }

    public AdMobNativeBannerAd(@NonNull PAGMBannerAdConfiguration pAGMBannerAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMBannerAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
        this.mContext = pAGMBannerAdConfiguration.getContext();
    }
}
