package com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad;

import android.content.Context;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMUtils;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class AdMobNativeAd extends PAGMNativeAd {
    public NativeAdView mAdmobView;
    private final PAGMAdLoadCallback<PAGMNativeAd> mCallback;

    @NonNull
    private final PAGMNativeAdConfiguration mConfiguration;
    private final Context mContext;
    public NativeAd mUnifiedNativeAd;

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareUnifiedNativeAd(@NonNull NativeAd nativeAd) {
        this.mAdmobView = new NativeAdView(this.mContext);
        setTitle(nativeAd.getHeadline());
        setAdDescription(nativeAd.getBody());
        setActionText(nativeAd.getCallToAction());
        setSource(nativeAd.getAdvertiser());
        if (nativeAd.getIcon() != null && nativeAd.getIcon().getUri() != null) {
            setIconUrl(nativeAd.getIcon().getUri().toString());
        }
        MediaView mediaView = new MediaView(this.mContext);
        mediaView.setMediaContent(nativeAd.getMediaContent());
        setMediaView(mediaView);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        ArrayMap arrayMap = new ArrayMap();
        NativeAd nativeAd = this.mUnifiedNativeAd;
        if (nativeAd != null) {
            arrayMap.put("admob_ad", nativeAd);
            arrayMap.put("ad_type", 5);
        }
        return arrayMap;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        NativeAd nativeAd = this.mUnifiedNativeAd;
        if (nativeAd == null || nativeAd.getResponseInfo() == null) {
            return null;
        }
        this.mUnifiedNativeAd.getResponseInfo().getResponseId();
        return null;
    }

    public void loadAd() {
        PAGMUtils.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobNativeAd.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    new NativeBaseAd(AdMobNativeAd.this.mConfiguration).loadAd(AdMobNativeAd.this.mCallback, new NativeBaseAd.NativeAdViewListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.AdMobNativeAd.1.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd.NativeAdViewListener, com.google.android.gms.ads.AdListener
                        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                            AdMobNativeAd.this.mCallback.onFailure(new PAGMErrorModel(loadAdError.getCode(), loadAdError.getMessage()));
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd.NativeAdViewListener, com.google.android.gms.ads.AdListener
                        public void onAdImpression() {
                            PAGMNativeAdCallback pAGMNativeAdCallback = AdMobNativeAd.this.pagmNativeAdCallback;
                            if (pAGMNativeAdCallback != null) {
                                pAGMNativeAdCallback.onAdShowed();
                                AdMobNativeAd.this.pagmNativeAdCallback.onAdReturnRevenue(null);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd.NativeAdViewListener, com.google.android.gms.ads.AdListener
                        public void onAdOpened() {
                            PAGMNativeAdCallback pAGMNativeAdCallback = AdMobNativeAd.this.pagmNativeAdCallback;
                            if (pAGMNativeAdCallback != null) {
                                pAGMNativeAdCallback.onAdClicked();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.admob.ad.NativeBaseAd.NativeAdViewListener, com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
                        public void onNativeAdLoaded(@NonNull NativeAd nativeAd) {
                            AdMobNativeAd adMobNativeAd = AdMobNativeAd.this;
                            adMobNativeAd.mUnifiedNativeAd = nativeAd;
                            adMobNativeAd.prepareUnifiedNativeAd(nativeAd);
                            AdMobNativeAd.this.mCallback.onSuccess(AdMobNativeAd.this);
                        }
                    });
                } catch (Throwable th) {
                    AdMobNativeAd.this.mCallback.onFailure(new PAGMErrorModel(104, "Failed to load banner ad from ADN, internal error: " + th.getMessage()));
                    PAGMLog.e("AMLoadNative", th.getMessage());
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd
    public void unregisterView() {
        this.mUnifiedNativeAd.destroy();
    }

    public AdMobNativeAd(@NonNull PAGMNativeAdConfiguration pAGMNativeAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMNativeAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMNativeAdConfiguration;
        this.mContext = pAGMNativeAdConfiguration.getContext();
        this.mCallback = pAGMAdLoadCallback;
    }

    private void getNativeAdLayout(@NonNull PAGMViewBinder pAGMViewBinder) {
        ViewGroup containerViewGroup = pAGMViewBinder.getContainerViewGroup();
        if (containerViewGroup.getChildAt(0) instanceof NativeAdView) {
            this.mAdmobView = (NativeAdView) containerViewGroup.getChildAt(0);
            return;
        }
        while (containerViewGroup.getChildCount() > 0) {
            View childAt = containerViewGroup.getChildAt(0);
            int iIndexOfChild = containerViewGroup.indexOfChild(childAt);
            containerViewGroup.removeViewInLayout(childAt);
            if (childAt != null) {
                this.mAdmobView.addView(childAt, iIndexOfChild, childAt.getLayoutParams());
            }
        }
        containerViewGroup.removeAllViews();
        containerViewGroup.addView(this.mAdmobView, -1, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd
    public void registerViewForInteraction(@NonNull PAGMViewBinder pAGMViewBinder, @NonNull List<View> list) {
        getNativeAdLayout(pAGMViewBinder);
        NativeAdView nativeAdView = this.mAdmobView;
        if (nativeAdView != null) {
            nativeAdView.setHeadlineView(pAGMViewBinder.getTitleTextView());
            this.mAdmobView.setBodyView(pAGMViewBinder.getDescriptionTextView());
            this.mAdmobView.setCallToActionView(pAGMViewBinder.getCallToActionButtonView());
            this.mAdmobView.setIconView(pAGMViewBinder.getIconImageView());
            this.mAdmobView.setAdvertiserView(pAGMViewBinder.getLogoLayout());
            this.mAdmobView.setMediaView((MediaView) getMediaView());
            this.mAdmobView.setNativeAd(this.mUnifiedNativeAd);
        }
    }
}
