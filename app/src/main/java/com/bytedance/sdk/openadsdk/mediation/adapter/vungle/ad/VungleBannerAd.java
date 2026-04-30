package com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleAdapterUtils;
import com.vungle.ads.BannerAd;
import com.vungle.ads.BannerAdListener;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class VungleBannerAd extends PAGMBannerAd implements BannerAdListener {
    private static final int TYPE_BANNER = 3;
    private static final int TYPE_MREC = 11;
    private BannerAdSize bannerSize;
    private BannerAd mBannerAd;
    private final PAGMAdLoadCallback<PAGMBannerAd> mCallback;
    private final PAGMBannerAdConfiguration mConfiguration;
    private String placementId;

    @Override // com.vungle.ads.BaseAdListener
    public void onAdEnd(BaseAd baseAd) {
        PAGMLog.d("vungleLog", "trigger onAdEnd()");
        PAGMBannerAdCallback pAGMBannerAdCallback = this.pagmBannerAdCallback;
        if (pAGMBannerAdCallback != null) {
            pAGMBannerAdCallback.onAdDismissed();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLeftApplication(BaseAd baseAd) {
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdStart(BaseAd baseAd) {
    }

    private BannerAdSize vungleBannerSizeFromPangleBannerSize() {
        PAGMBannerSize pAGMBannerSizeMappingSize = PAGMBannerUtils.mappingSize(this.mConfiguration.getServerParameters(), this.mConfiguration.getPagBannerSize(), VungleAdapterUtils.getBannerSizeCollection());
        if (pAGMBannerSizeMappingSize == null) {
            return null;
        }
        if (pAGMBannerSizeMappingSize.getWidth() == 300 && pAGMBannerSizeMappingSize.getHeight() == 50) {
            return BannerAdSize.BANNER_SHORT;
        }
        if (pAGMBannerSizeMappingSize.getWidth() == 320 && pAGMBannerSizeMappingSize.getHeight() == 50) {
            return BannerAdSize.BANNER;
        }
        if (pAGMBannerSizeMappingSize.getWidth() == 728 && pAGMBannerSizeMappingSize.getHeight() == 90) {
            return BannerAdSize.BANNER_LEADERBOARD;
        }
        if (pAGMBannerSizeMappingSize.getWidth() == 300 && pAGMBannerSizeMappingSize.getHeight() == 250) {
            return BannerAdSize.VUNGLE_MREC;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public View getBannerView() {
        return this.mBannerAd.getBannerView();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        return MediaExtra.extra(this.mBannerAd);
    }

    public void loadAd() throws Throwable {
        Integer numValueOf;
        Context context = this.mConfiguration.getContext();
        Bundle serverParameters = this.mConfiguration.getServerParameters();
        if (serverParameters != null) {
            this.placementId = serverParameters.getString("adn_slot_id");
            numValueOf = Integer.valueOf(serverParameters.getInt("sub_ad_type"));
        } else {
            numValueOf = null;
        }
        if (TextUtils.isEmpty(this.placementId)) {
            this.mCallback.onFailure(VungleAdapterUtils.getAdapterError(102));
            return;
        }
        if (context == null) {
            this.mCallback.onFailure(VungleAdapterUtils.getAdapterError(106));
            return;
        }
        if (numValueOf == null || !(numValueOf.intValue() == 3 || numValueOf.intValue() == 11)) {
            this.mCallback.onFailure(VungleAdapterUtils.getAdapterError(107));
            return;
        }
        BannerAdSize bannerAdSizeVungleBannerSizeFromPangleBannerSize = vungleBannerSizeFromPangleBannerSize();
        this.bannerSize = bannerAdSizeVungleBannerSizeFromPangleBannerSize;
        if (bannerAdSizeVungleBannerSizeFromPangleBannerSize == null) {
            this.mCallback.onFailure(VungleAdapterUtils.getAdapterError(103));
            return;
        }
        if ((numValueOf.intValue() == 11 && this.bannerSize != BannerAdSize.VUNGLE_MREC) || (this.bannerSize == BannerAdSize.VUNGLE_MREC && numValueOf.intValue() != 11)) {
            this.mCallback.onFailure(VungleAdapterUtils.getAdapterError(105));
            return;
        }
        VungleAdapterUtils.setPAConsent(this.mConfiguration.getPAConsent());
        BannerAd bannerAd = new BannerAd(context, this.placementId, this.bannerSize);
        this.mBannerAd = bannerAd;
        bannerAd.setAdListener(this);
        this.mBannerAd.load(this.mConfiguration.getBidResponse());
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdClicked(BaseAd baseAd) {
        PAGMBannerAdCallback pAGMBannerAdCallback = this.pagmBannerAdCallback;
        if (pAGMBannerAdCallback != null) {
            pAGMBannerAdCallback.onAdClicked();
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        this.mCallback.onFailure(VungleAdapterUtils.getAdnError(vungleError));
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        PAGMBannerAdCallback pAGMBannerAdCallback = this.pagmBannerAdCallback;
        if (pAGMBannerAdCallback != null) {
            pAGMBannerAdCallback.onAdShowFailed(VungleAdapterUtils.getAdnError(vungleError));
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdImpression(BaseAd baseAd) {
        PAGMBannerAdCallback pAGMBannerAdCallback = this.pagmBannerAdCallback;
        if (pAGMBannerAdCallback != null) {
            pAGMBannerAdCallback.onAdShowed();
            this.pagmBannerAdCallback.onAdReturnRevenue(null);
        }
    }

    @Override // com.vungle.ads.BaseAdListener
    public void onAdLoaded(BaseAd baseAd) {
        this.mCallback.onSuccess(this);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public void onDestroy() {
        if (this.mBannerAd != null) {
            PAGMLog.d("vungleLog", "trigger mBannerAd.finishAd()");
            this.mBannerAd.finishAd();
            this.mBannerAd.setAdListener(null);
            this.mBannerAd = null;
        }
    }

    public VungleBannerAd(PAGMBannerAdConfiguration pAGMBannerAdConfiguration, PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMBannerAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }
}
