package com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleAdapterUtils;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ui.view.MediaView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class VungleNativeAd extends PAGMNativeAd implements NativeAdListener {
    private final PAGMAdLoadCallback<PAGMNativeAd> mCallback;
    private final PAGMNativeAdConfiguration mConfiguration;
    private Context mContext;
    private MediaView mMediaView;
    private NativeAd mNativeAd;
    private String placementId;

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLeftApplication(BaseAd baseAd) {
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdStart(BaseAd baseAd) {
    }

    public void destroyAd() {
        NativeAd nativeAd = this.mNativeAd;
        if (nativeAd != null) {
            nativeAd.unregisterView();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        return MediaExtra.extra(this.mNativeAd);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public PAGMBaseAd.AdIsReadyStatus isReadyStatus() {
        return this.mNativeAd.canPlayAd().booleanValue() ? PAGMBaseAd.AdIsReadyStatus.AD_IS_READY : PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY;
    }

    public void loadAd() throws Throwable {
        this.placementId = this.mConfiguration.getServerParameters().getString("adn_slot_id");
        Bundle mediationExtras = this.mConfiguration.getMediationExtras();
        this.mContext = this.mConfiguration.getContext();
        if (TextUtils.isEmpty(this.placementId)) {
            this.mCallback.onFailure(VungleAdapterUtils.getAdapterError(102));
            return;
        }
        VungleAdapterUtils.setPAConsent(this.mConfiguration.getPAConsent());
        int adOptionsPosition = VungleAdapterUtils.getAdOptionsPosition(mediationExtras);
        this.mMediaView = new MediaView(this.mContext);
        NativeAd nativeAd = new NativeAd(this.mContext, this.placementId);
        this.mNativeAd = nativeAd;
        nativeAd.setAdOptionsPosition(adOptionsPosition);
        this.mNativeAd.setAdListener(this);
        this.mNativeAd.load(this.mConfiguration.getBidResponse());
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdClicked(BaseAd baseAd) {
        PAGMNativeAdCallback pAGMNativeAdCallback = this.pagmNativeAdCallback;
        if (pAGMNativeAdCallback != null) {
            pAGMNativeAdCallback.onAdClicked();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdEnd(BaseAd baseAd) {
        PAGMNativeAdCallback pAGMNativeAdCallback = this.pagmNativeAdCallback;
        if (pAGMNativeAdCallback != null) {
            pAGMNativeAdCallback.onAdDismissed();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        this.mCallback.onFailure(VungleAdapterUtils.getAdnError(vungleError));
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        PAGMNativeAdCallback pAGMNativeAdCallback = this.pagmNativeAdCallback;
        if (pAGMNativeAdCallback != null) {
            pAGMNativeAdCallback.onAdShowFailed(VungleAdapterUtils.getAdnError(vungleError));
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdImpression(BaseAd baseAd) {
        PAGMNativeAdCallback pAGMNativeAdCallback = this.pagmNativeAdCallback;
        if (pAGMNativeAdCallback != null) {
            pAGMNativeAdCallback.onAdShowed();
            this.pagmNativeAdCallback.onAdReturnRevenue(null);
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLoaded(BaseAd baseAd) {
        prepareUnifiedNativeAd(this.mNativeAd);
        this.mCallback.onSuccess(this);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd
    public void registerViewForInteraction(PAGMViewBinder pAGMViewBinder, List<View> list) {
        if (this.mNativeAd != null) {
            View iconImageView = pAGMViewBinder.getIconImageView();
            ImageView imageView = iconImageView instanceof ImageView ? (ImageView) iconImageView : null;
            ViewGroup containerViewGroup = pAGMViewBinder.getContainerViewGroup();
            if (containerViewGroup instanceof FrameLayout) {
                this.mNativeAd.registerViewForInteraction((FrameLayout) containerViewGroup, this.mMediaView, imageView, list);
                return;
            }
            FrameLayout frameLayout = new FrameLayout(this.mContext);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            containerViewGroup.addView(frameLayout);
            this.mNativeAd.registerViewForInteraction(frameLayout, this.mMediaView, imageView, list);
        }
    }

    public VungleNativeAd(PAGMNativeAdConfiguration pAGMNativeAdConfiguration, PAGMAdLoadCallback<PAGMNativeAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMNativeAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }

    private void prepareUnifiedNativeAd(NativeAd nativeAd) {
        setTitle(nativeAd.getAdTitle());
        setAdDescription(nativeAd.getAdBodyText());
        setActionText(nativeAd.getAdCallToActionText());
        if (TextUtils.isEmpty(nativeAd.getAppIcon())) {
            setIconUrl(nativeAd.getAppIcon());
        }
        setMediaView(this.mMediaView);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd
    public void unregisterView() {
        destroyAd();
    }
}
