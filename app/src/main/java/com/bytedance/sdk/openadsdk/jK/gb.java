package com.bytedance.sdk.openadsdk.jK;

import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.component.ax.pFY;
import com.bytedance.sdk.openadsdk.component.reward.Db;
import com.bytedance.sdk.openadsdk.component.reward.jK;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id.Czi;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb implements IADTypeLoaderFactory {
    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public PAGAppOpenAd synchronizedGetAd(PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.jK.gb.2
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, final PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.gb.gb.gb(str, pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                com.bytedance.sdk.openadsdk.gb.gb.gb(codeId, pAGBannerRequest);
                if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                    codeId.withBid(pAGBannerRequest.getAdString());
                }
                final PAGBannerSize adSize = pAGBannerRequest.getAdSize();
                if (adSize != null) {
                    if (adSize.getType() == 3) {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getMaxHeight());
                    } else {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getHeight());
                    }
                    codeId.setBannerType(adSize.getType());
                }
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.gb.gb.gb gbVar = new com.bytedance.sdk.openadsdk.gb.gb.gb(pAGBannerAdLoadListener);
                com.bytedance.sdk.openadsdk.gb.gb.gb(new Ofk("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.jK.gb.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int maxHeight;
                        if (!ZMn.gq().pn() && iwK.rpe()) {
                            gbVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.gb.gb.gb(gbVar)) {
                            return;
                        }
                        PAGBannerSize pAGBannerSize = adSize;
                        if (pAGBannerSize != null && ((pAGBannerSize.getType() == 2 || adSize.getType() == 3) && TextUtils.isEmpty(pAGBannerRequest.getAdString()))) {
                            int iGq = Lb.gq(ZMn.gb());
                            int iCzi = Lb.Czi(ZMn.gb());
                            if (adSize.getType() == 2) {
                                maxHeight = adSize.getHeight();
                            } else {
                                maxHeight = adSize.getMaxHeight();
                            }
                            if (adSize.getWidth() > iGq || adSize.getWidth() <= 0 || maxHeight > iCzi || maxHeight < 0) {
                                gbVar.onError(-19, "The banner size invalid width=" + adSize.getWidth() + ",height=" + maxHeight);
                                return;
                            }
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            gbVar.onError(-4, "adslot is null");
                        } else {
                            adSlot.setDurationSlotType(1);
                            Czi.gb(ZMn.gb()).gb(adSlotBuild, 1, gbVar);
                        }
                    }
                }, gbVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.jK.gb.5
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.gb.gb.gb(str, pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                com.bytedance.sdk.openadsdk.gb.gb.gb(codeId, pAGInterstitialRequest);
                if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                    codeId.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot adSlotBuild = codeId.build();
                final com.bytedance.sdk.openadsdk.gb.ax.gb gbVar = new com.bytedance.sdk.openadsdk.gb.ax.gb(pAGInterstitialAdLoadListener);
                com.bytedance.sdk.openadsdk.gb.gb.gb(new Ofk("loadInterstitialAd") { // from class: com.bytedance.sdk.openadsdk.jK.gb.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!ZMn.gq().pn() && iwK.rpe()) {
                            gbVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (!com.bytedance.sdk.openadsdk.gb.gb.gb(gbVar)) {
                            AdSlot adSlot = adSlotBuild;
                            if (adSlot == null) {
                                gbVar.onError(-4, "adslot is null");
                                return;
                            }
                            try {
                                adSlot.setDurationSlotType(8);
                                jK.gb(ZMn.gb()).gb(adSlotBuild, new pFY(gbVar));
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }, gbVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.jK.gb.3
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                String adString;
                if (com.bytedance.sdk.openadsdk.gb.gb.gb(str, pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                final com.bytedance.sdk.openadsdk.gb.pFY.jK jKVar = new com.bytedance.sdk.openadsdk.gb.pFY.jK(pAGNativeAdLoadListener);
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (pAGNativeRequest != null) {
                    adString = pAGNativeRequest.getAdString();
                } else {
                    adString = null;
                }
                AdSlot.Builder builderWithBid = codeId.withBid(adString);
                com.bytedance.sdk.openadsdk.gb.gb.gb(builderWithBid, pAGNativeRequest);
                final AdSlot adSlotBuild = builderWithBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                com.bytedance.sdk.openadsdk.gb.gb.gb(new Ofk("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.jK.gb.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!ZMn.gq().pn() && iwK.rpe()) {
                            jKVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (!com.bytedance.sdk.openadsdk.gb.gb.gb(jKVar)) {
                            AdSlot adSlot = adSlotBuild;
                            if (adSlot == null) {
                                jKVar.onError(-4, "adslot is null");
                                return;
                            }
                            try {
                                adSlot.setDurationSlotType(5);
                                com.bytedance.sdk.openadsdk.component.pFY.gb.gb().gb(ZMn.gb(), adSlotBuild, jKVar);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }, jKVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.jK.gb.1
            private int pFY;

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.gb.gb.gb(str, pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                com.bytedance.sdk.openadsdk.gb.gb.gb(builder, pAGAppOpenRequest);
                if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot adSlotBuild = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                this.pFY = pAGAppOpenRequest.getTimeout();
                final com.bytedance.sdk.openadsdk.gb.gq.gb gbVar = new com.bytedance.sdk.openadsdk.gb.gq.gb(pAGAppOpenAdLoadListener);
                com.bytedance.sdk.openadsdk.gb.gb.gb(new Ofk("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.jK.gb.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!ZMn.gq().pn() && iwK.rpe()) {
                                gbVar.onError(-18, "Blind mode does not allow requesting ads");
                                return;
                            }
                            if (com.bytedance.sdk.openadsdk.gb.gb.gb(gbVar)) {
                                return;
                            }
                            AdSlot adSlot = adSlotBuild;
                            if (adSlot == null) {
                                gbVar.onError(-4, "adslot is null");
                            } else {
                                adSlot.setDurationSlotType(3);
                                com.bytedance.sdk.openadsdk.component.Czi.gb(ZMn.gb()).gb(adSlotBuild, gbVar, AnonymousClass1.this.pFY);
                            }
                        } catch (Throwable th) {
                            CJb.gb("ADNFactory", "open component maybe not exist, please check", th);
                        }
                    }
                }, gbVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.jK.gb.4
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.gb.gb.gb(str, pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                    codeId.withBid(pAGRewardedRequest.getAdString());
                }
                com.bytedance.sdk.openadsdk.gb.gb.gb(codeId, pAGRewardedRequest);
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.gb.jK.pFY pfy = new com.bytedance.sdk.openadsdk.gb.jK.pFY(pAGRewardedAdLoadListener);
                com.bytedance.sdk.openadsdk.gb.gb.gb(new Ofk("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.jK.gb.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!ZMn.gq().pn() && iwK.rpe()) {
                            pfy.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (!com.bytedance.sdk.openadsdk.gb.gb.gb(pfy)) {
                            AdSlot adSlot = adSlotBuild;
                            if (adSlot == null) {
                                pfy.onError(-4, "adslot is null");
                                return;
                            }
                            try {
                                adSlot.setDurationSlotType(7);
                                Db.gb(ZMn.gb()).gb(adSlotBuild, new com.bytedance.sdk.openadsdk.component.reward.Czi(pfy));
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }, pfy, adSlotBuild);
            }
        };
    }
}
