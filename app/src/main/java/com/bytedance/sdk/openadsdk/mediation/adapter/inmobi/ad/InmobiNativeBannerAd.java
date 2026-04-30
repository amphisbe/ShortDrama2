package com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.ad;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdBannerView;
import com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.InmobiAdapterUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class InmobiNativeBannerAd extends PAGMBannerAd {
    private PAGMBannerSize bannerSize;
    private final PAGMAdLoadCallback<PAGMBannerAd> mCallback;
    private final PAGMBannerAdConfiguration mConfiguration;
    private Context mContext;
    private InMobiNative mInMobiNative;

    private NativeAdEventListener getNativeAdEventListener() {
        return new NativeAdEventListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.ad.InmobiNativeBannerAd.3
            @Override // com.inmobi.ads.listeners.NativeAdEventListener
            public void onAdClicked(@NonNull InMobiNative inMobiNative) {
                PAGMLog.d(InmobiAdapterUtils.TAG, "trigger inmobi nativeBanner onAdClicked()");
                PAGMBannerAdCallback pAGMBannerAdCallback = InmobiNativeBannerAd.this.pagmBannerAdCallback;
                if (pAGMBannerAdCallback != null) {
                    pAGMBannerAdCallback.onAdClicked();
                }
            }

            @Override // com.inmobi.ads.listeners.AdEventListener
            public void onAdImpression(@NonNull InMobiNative inMobiNative) {
                PAGMLog.d(InmobiAdapterUtils.TAG, "trigger inmobi nativeBanner onAdImpression()");
                PAGMBannerAdCallback pAGMBannerAdCallback = InmobiNativeBannerAd.this.pagmBannerAdCallback;
                if (pAGMBannerAdCallback != null) {
                    pAGMBannerAdCallback.onAdShowed();
                }
            }

            @Override // com.inmobi.ads.listeners.AdEventListener
            public void onAdLoadFailed(@NonNull InMobiNative inMobiNative, @NonNull InMobiAdRequestStatus inMobiAdRequestStatus) {
                PAGMLog.e(InmobiAdapterUtils.TAG, "trigger inmobi nativeBanner onAdLoadFailed()");
                InmobiNativeBannerAd.this.mCallback.onFailure(InmobiAdapterUtils.getInmobiAdnError(inMobiAdRequestStatus));
            }

            @Override // com.inmobi.ads.listeners.AdEventListener
            public void onAdLoadSucceeded(@NonNull InMobiNative inMobiNative, @NonNull AdMetaInfo adMetaInfo) {
                if (InmobiNativeBannerAd.this.mInMobiNative != inMobiNative) {
                    InmobiNativeBannerAd.this.mCallback.onFailure(InmobiAdapterUtils.getAdapterError(107));
                    return;
                }
                InmobiNativeBannerAd inmobiNativeBannerAd = InmobiNativeBannerAd.this;
                InmobiAdapterUtils.setCpmAfterAdLoaded(inmobiNativeBannerAd, inmobiNativeBannerAd.mConfiguration, adMetaInfo);
                PAGMLog.d(InmobiAdapterUtils.TAG, "trigger inmobi nativeBanner onAdLoadSucceeded()");
                InmobiNativeBannerAd.this.mCallback.onSuccess(InmobiNativeBannerAd.this);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public View getBannerView() {
        final FrameLayout frameLayout = new FrameLayout(this.mContext);
        PAGMNativeAdBannerView pAGMNativeAdBannerView = new PAGMNativeAdBannerView(new PAGMNativeAdBannerView.PAGMNativeAdInfo().setBannerAdSize(this.bannerSize).setTitle(this.mInMobiNative.getAdTitle()).setAdDescription(this.mInMobiNative.getAdDescription()).setActionText(this.mInMobiNative.getAdCtaText()).setMediaView(frameLayout).setIconUrl(this.mInMobiNative.getAdIconUrl()), this.mContext);
        frameLayout.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.ad.InmobiNativeBannerAd.1
            @Override // java.lang.Runnable
            public void run() {
                View primaryViewOfWidth = InmobiNativeBannerAd.this.mInMobiNative.getPrimaryViewOfWidth(InmobiNativeBannerAd.this.mContext, null, frameLayout, frameLayout.getWidth());
                if (primaryViewOfWidth != null) {
                    frameLayout.addView(primaryViewOfWidth);
                    return;
                }
                PAGMErrorModel adapterError = InmobiAdapterUtils.getAdapterError(106);
                PAGMBannerAdCallback pAGMBannerAdCallback = InmobiNativeBannerAd.this.pagmBannerAdCallback;
                if (pAGMBannerAdCallback != null) {
                    pAGMBannerAdCallback.onAdShowFailed(adapterError);
                }
            }
        });
        TextView titleTextView = pAGMNativeAdBannerView.getTitleTextView();
        TextView descriptionTextView = pAGMNativeAdBannerView.getDescriptionTextView();
        Button callToActionButtonView = pAGMNativeAdBannerView.getCallToActionButtonView();
        ImageView iconImageView = pAGMNativeAdBannerView.getIconImageView();
        ArrayList<View> arrayList = new ArrayList();
        arrayList.add(titleTextView);
        arrayList.add(descriptionTextView);
        arrayList.add(callToActionButtonView);
        arrayList.add(iconImageView);
        arrayList.add(frameLayout);
        for (View view : arrayList) {
            if (view != null) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.ad.InmobiNativeBannerAd.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/mediation/adapter/inmobi/ad/InmobiNativeBannerAd$2;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view2);
                        safedk_InmobiNativeBannerAd$2_onClick_7a5ab57a9ab7cd0d80567af2183417fe(view2);
                    }

                    public void safedk_InmobiNativeBannerAd$2_onClick_7a5ab57a9ab7cd0d80567af2183417fe(View p0) {
                        PAGMLog.d(InmobiAdapterUtils.TAG, "inmobi bannerNative trigger onClick With " + p0);
                        SpecialsBridge.nativeAdEventListenerOnAdClicked(InmobiNativeBannerAd.this.mInMobiNative);
                    }
                });
            }
        }
        return pAGMNativeAdBannerView;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public PAGMBaseAd.AdIsReadyStatus isReadyStatus() {
        InMobiNative inMobiNative = this.mInMobiNative;
        return (inMobiNative == null || !inMobiNative.isReady()) ? PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY : PAGMBaseAd.AdIsReadyStatus.AD_IS_READY;
    }

    public void loadAd() {
        this.mContext = this.mConfiguration.getContext();
        Bundle serverParameters = this.mConfiguration.getServerParameters();
        long placementId = InmobiAdapterUtils.getPlacementId(serverParameters);
        if (this.mContext == null) {
            this.mCallback.onFailure(InmobiAdapterUtils.getAdapterError(101));
            return;
        }
        if (placementId == 0) {
            this.mCallback.onFailure(InmobiAdapterUtils.getAdapterError(104));
            return;
        }
        PAGMBannerSize pAGMBannerSizeMappingSize = PAGMBannerUtils.mappingSize(serverParameters, this.mConfiguration.getPagBannerSize(), InmobiAdapterUtils.getBannerSizeCollections());
        this.bannerSize = pAGMBannerSizeMappingSize;
        if (pAGMBannerSizeMappingSize == null) {
            this.mCallback.onFailure(InmobiAdapterUtils.getAdapterError(105));
        }
        NativeAdEventListener nativeAdEventListener = getNativeAdEventListener();
        InmobiAdapterUtils.updatePrivacyStatus(this.mConfiguration.getGdprConsent(), this.mConfiguration.getDoNotSell(), this.mConfiguration.getChildDirected());
        InMobiNative inMobiNative = new InMobiNative(this.mContext, placementId, nativeAdEventListener);
        this.mInMobiNative = inMobiNative;
        inMobiNative.load();
    }

    public InmobiNativeBannerAd(PAGMBannerAdConfiguration pAGMBannerAdConfiguration, PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMBannerAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }
}
