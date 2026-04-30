package com.bytedance.sdk.openadsdk.mediation.Czi;

import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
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
import com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb implements IADTypeLoaderFactory {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pFY(PAGRequest pAGRequest, PAGLoadListener pAGLoadListener) {
        if (com.bytedance.sdk.openadsdk.mediation.id.pFY.gb) {
            return false;
        }
        if (pAGLoadListener == null) {
            return true;
        }
        pAGLoadListener.onError(10000, "Please exec TTAdSdk.init before load ad");
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.2
            /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void loadAd(final java.lang.String r9, final com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest r10, final com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener r11) {
                /*
                    r8 = this;
                    boolean r0 = com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb(r10, r11)
                    if (r0 == 0) goto L7
                    return
                L7:
                    com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK r0 = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb()
                    boolean r0 = r0.ax()
                    if (r0 == 0) goto L20
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb$2$1 r1 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb$2$1
                    java.lang.String r3 = "pagm_load_banner"
                    r2 = r8
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    r1.<init>(r3)
                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(r1)
                    return
                L20:
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    boolean r9 = android.text.TextUtils.isEmpty(r5)
                    if (r9 != 0) goto L45
                    java.lang.String r9 = "pagm_test_slot_"
                    boolean r9 = r5.contains(r9)
                    if (r9 == 0) goto L45
                    java.lang.String r9 = "&"
                    java.lang.String[] r9 = r5.split(r9)
                    int r10 = r9.length
                    r11 = 2
                    if (r10 != r11) goto L45
                    r10 = 0
                    r10 = r9[r10]
                    r11 = 1
                    r9 = r9[r11]
                    r7 = r10
                    r10 = r9
                    r9 = r7
                    goto L49
                L45:
                    java.lang.String r9 = ""
                    r10 = r9
                    r9 = r5
                L49:
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb.pFY r11 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb.pFY
                    r11.<init>(r4, r6)
                    r11.gb(r9, r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Czi.gb.AnonymousClass2.loadAd(java.lang.String, com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest, com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener):void");
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.5
            /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void loadAd(final java.lang.String r9, final com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest r10, final com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener r11) {
                /*
                    r8 = this;
                    boolean r0 = com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb(r10, r11)
                    if (r0 == 0) goto L7
                    return
                L7:
                    com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK r0 = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb()
                    boolean r0 = r0.ax()
                    if (r0 == 0) goto L20
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb$5$1 r1 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb$5$1
                    java.lang.String r3 = "pagm_load_interstitial"
                    r2 = r8
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    r1.<init>(r3)
                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(r1)
                    return
                L20:
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    boolean r9 = android.text.TextUtils.isEmpty(r5)
                    if (r9 != 0) goto L45
                    java.lang.String r9 = "pagm_test_slot_"
                    boolean r9 = r5.contains(r9)
                    if (r9 == 0) goto L45
                    java.lang.String r9 = "&"
                    java.lang.String[] r9 = r5.split(r9)
                    int r10 = r9.length
                    r11 = 2
                    if (r10 != r11) goto L45
                    r10 = 0
                    r10 = r9[r10]
                    r11 = 1
                    r9 = r9[r11]
                    r7 = r10
                    r10 = r9
                    r9 = r7
                    goto L49
                L45:
                    java.lang.String r9 = ""
                    r10 = r9
                    r9 = r5
                L49:
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb.ax r11 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb.ax
                    r11.<init>(r4, r6)
                    r11.gb(r9, r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Czi.gb.AnonymousClass5.loadAd(java.lang.String, com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest, com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener):void");
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.3
            /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void loadAd(final java.lang.String r9, final com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest r10, final com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener r11) {
                /*
                    r8 = this;
                    boolean r0 = com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb(r10, r11)
                    if (r0 == 0) goto L7
                    return
                L7:
                    com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK r0 = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb()
                    boolean r0 = r0.ax()
                    if (r0 == 0) goto L20
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb$3$1 r1 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb$3$1
                    java.lang.String r3 = "pagm_load_native"
                    r2 = r8
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    r1.<init>(r3)
                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(r1)
                    return
                L20:
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    boolean r9 = android.text.TextUtils.isEmpty(r5)
                    r10 = 1
                    if (r9 != 0) goto L45
                    java.lang.String r9 = "pagm_test_slot_"
                    boolean r9 = r5.contains(r9)
                    if (r9 == 0) goto L45
                    java.lang.String r9 = "&"
                    java.lang.String[] r9 = r5.split(r9)
                    int r11 = r9.length
                    r0 = 2
                    if (r11 != r0) goto L45
                    r11 = 0
                    r11 = r9[r11]
                    r9 = r9[r10]
                    r7 = r11
                    r11 = r9
                    r9 = r7
                    goto L49
                L45:
                    java.lang.String r9 = ""
                    r11 = r9
                    r9 = r5
                L49:
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb.gq r0 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb.gq
                    r0.<init>(r4, r6)
                    r0.gb(r9, r11, r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Czi.gb.AnonymousClass3.loadAd(java.lang.String, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener):void");
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.1
            /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void loadAd(final java.lang.String r9, final com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest r10, final com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener r11) {
                /*
                    r8 = this;
                    boolean r0 = com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb(r10, r11)
                    if (r0 == 0) goto L7
                    return
                L7:
                    com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK r0 = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb()
                    boolean r0 = r0.ax()
                    if (r0 == 0) goto L20
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb$1$1 r1 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb$1$1
                    java.lang.String r3 = "pamg_load_app_open"
                    r2 = r8
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    r1.<init>(r3)
                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(r1)
                    return
                L20:
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    boolean r9 = android.text.TextUtils.isEmpty(r5)
                    if (r9 != 0) goto L45
                    java.lang.String r9 = "pagm_test_slot_"
                    boolean r9 = r5.contains(r9)
                    if (r9 == 0) goto L45
                    java.lang.String r9 = "&"
                    java.lang.String[] r9 = r5.split(r9)
                    int r10 = r9.length
                    r11 = 2
                    if (r10 != r11) goto L45
                    r10 = 0
                    r10 = r9[r10]
                    r11 = 1
                    r9 = r9[r11]
                    r7 = r10
                    r10 = r9
                    r9 = r7
                    goto L49
                L45:
                    java.lang.String r9 = ""
                    r10 = r9
                    r9 = r5
                L49:
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb r11 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb
                    r11.<init>(r4, r6)
                    r11.gb(r9, r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Czi.gb.AnonymousClass1.loadAd(java.lang.String, com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest, com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener):void");
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.4
            /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void loadAd(final java.lang.String r9, final com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest r10, final com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener r11) {
                /*
                    r8 = this;
                    boolean r0 = com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb(r10, r11)
                    if (r0 == 0) goto L7
                    return
                L7:
                    com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK r0 = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb()
                    boolean r0 = r0.ax()
                    if (r0 == 0) goto L20
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb$4$1 r1 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb$4$1
                    java.lang.String r3 = "pagm_load_reward"
                    r2 = r8
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    r1.<init>(r3)
                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(r1)
                    return
                L20:
                    r5 = r9
                    r4 = r10
                    r6 = r11
                    boolean r9 = android.text.TextUtils.isEmpty(r5)
                    if (r9 != 0) goto L45
                    java.lang.String r9 = "pagm_test_slot_"
                    boolean r9 = r5.contains(r9)
                    if (r9 == 0) goto L45
                    java.lang.String r9 = "&"
                    java.lang.String[] r9 = r5.split(r9)
                    int r10 = r9.length
                    r11 = 2
                    if (r10 != r11) goto L45
                    r10 = 0
                    r10 = r9[r10]
                    r11 = 1
                    r9 = r9[r11]
                    r7 = r10
                    r10 = r9
                    r9 = r7
                    goto L49
                L45:
                    java.lang.String r9 = ""
                    r10 = r9
                    r9 = r5
                L49:
                    com.bytedance.sdk.openadsdk.mediation.Czi.gb.jK r11 = new com.bytedance.sdk.openadsdk.mediation.Czi.gb.jK
                    r11.<init>(r4, r6)
                    r11.gb(r9, r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Czi.gb.AnonymousClass4.loadAd(java.lang.String, com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest, com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener):void");
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public PAGAppOpenAd synchronizedGetAd(PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        if (jK.gb().ax()) {
            return com.bytedance.sdk.openadsdk.mediation.Rct.ax.gb.gb(pAGAppOpenAdLoadListener);
        }
        return com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb.gb(pAGAppOpenAdLoadListener);
    }
}
