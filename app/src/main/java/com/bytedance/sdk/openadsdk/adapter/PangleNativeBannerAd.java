package com.bytedance.sdk.openadsdk.adapter;

import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGViewBinder;
import com.bytedance.sdk.openadsdk.jK.gb;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdBannerView;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PangleNativeBannerAd extends PAGMBannerAd {
    private PAGNativeAd ax;
    private final PAGMBannerAdConfiguration gb;
    private PAGMNativeAdBannerView.PAGMNativeAdInfo gq;
    private PAGMBannerSize jK;
    private final PAGMAdLoadCallback<PAGMBannerAd> pFY;

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public View getBannerView() {
        this.gq.isCloseViewVisible(true);
        PAGMNativeAdBannerView pAGMNativeAdBannerView = new PAGMNativeAdBannerView(this.gq, this.gb.getContext());
        ArrayList arrayList = new ArrayList();
        arrayList.add(pAGMNativeAdBannerView.getTitleTextView());
        arrayList.add(pAGMNativeAdBannerView.getDescriptionTextView());
        arrayList.add(pAGMNativeAdBannerView.getCallToActionButtonView());
        arrayList.add(pAGMNativeAdBannerView.getIconImageView());
        arrayList.add(pAGMNativeAdBannerView.getMediaContentViewGroup());
        this.ax.registerViewForInteraction(new PAGViewBinder.Builder(pAGMNativeAdBannerView).dislikeView(pAGMNativeAdBannerView.getDislikeView()).build(), arrayList, new PAGNativeAdInteractionCallback() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleNativeBannerAd.2
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                PAGMBannerAdCallback pAGMBannerAdCallback = PangleNativeBannerAd.this.pagmBannerAdCallback;
                if (pAGMBannerAdCallback != null) {
                    pAGMBannerAdCallback.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                PAGMBannerAdCallback pAGMBannerAdCallback = PangleNativeBannerAd.this.pagmBannerAdCallback;
                if (pAGMBannerAdCallback != null) {
                    pAGMBannerAdCallback.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                PAGMBannerAdCallback pAGMBannerAdCallback = PangleNativeBannerAd.this.pagmBannerAdCallback;
                if (pAGMBannerAdCallback != null) {
                    pAGMBannerAdCallback.onAdShowed();
                    PangleNativeBannerAd.this.pagmBannerAdCallback.onAdReturnRevenue(null);
                }
            }
        });
        return pAGMNativeAdBannerView;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        PAGNativeAd pAGNativeAd = this.ax;
        return pAGNativeAd != null ? pAGNativeAd.getMediaExtraInfo() : super.getMediaExtraInfo();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        Map<String, Object> mediaExtraInfo;
        try {
            PAGNativeAd pAGNativeAd = this.ax;
            return (pAGNativeAd == null || (mediaExtraInfo = pAGNativeAd.getMediaExtraInfo()) == null || !mediaExtraInfo.containsKey("request_id")) ? "" : (String) mediaExtraInfo.get("request_id");
        } catch (Throwable unused) {
            return "";
        }
    }

    public void loadAd() {
        gb gbVar = new gb();
        Bundle serverParameters = this.gb.getServerParameters();
        String string = serverParameters.getString("adn_slot_id");
        String bidResponse = this.gb.getBidResponse();
        PAGMBannerSize pAGMBannerSizeMappingSize = PAGMBannerUtils.mappingSize(serverParameters, this.gb.getPagBannerSize(), PangleBannerAd.getBannerSizeCollection());
        this.jK = pAGMBannerSizeMappingSize;
        if (pAGMBannerSizeMappingSize == null) {
            this.pFY.onFailure(new PAGMErrorModel(101, "Invalid banner size."));
            return;
        }
        PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
        pAGNativeRequest.setAdString(bidResponse);
        PangleMediationAdapter.addExtra(pAGNativeRequest, serverParameters);
        gbVar.createNativeAdLoader().loadAd(string, pAGNativeRequest, new PAGNativeAdLoadListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleNativeBannerAd.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public void onAdLoaded(PAGNativeAd pAGNativeAd) {
                PangleNativeBannerAd.this.gb(pAGNativeAd);
                PangleNativeBannerAd pangleNativeBannerAd = PangleNativeBannerAd.this;
                PangleAdapterUtil.setCpmAfterAdLoaded(pAGNativeAd, pangleNativeBannerAd, pangleNativeBannerAd.gb);
                PangleNativeBannerAd.this.pFY.onSuccess(PangleNativeBannerAd.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
            public void onError(int i, String str) {
                PangleNativeBannerAd.this.pFY.onFailure(new PAGMErrorModel(i, str));
            }
        });
    }

    public PangleNativeBannerAd(PAGMBannerAdConfiguration pAGMBannerAdConfiguration, PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        this.gb = pAGMBannerAdConfiguration;
        this.pFY = pAGMAdLoadCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(PAGNativeAd pAGNativeAd) {
        this.ax = pAGNativeAd;
        PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
        this.gq = new PAGMNativeAdBannerView.PAGMNativeAdInfo().setBannerAdSize(this.jK).setTitle(nativeAdData.getTitle()).setAdDescription(nativeAdData.getDescription()).setActionText(nativeAdData.getButtonText()).setIconUrl(nativeAdData.getIcon() != null ? nativeAdData.getIcon().getImageUrl() : "").setMediaView(nativeAdData.getMediaView()).setAdLogoView(nativeAdData.getAdLogoView()).setAdChoicesView(nativeAdData.getAdChoicesView());
    }
}
