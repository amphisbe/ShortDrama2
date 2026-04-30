package com.ruite.ad.mrec;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.ruite.ad.ADManage;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.utils.PangleAdInfoUtils;
import com.ruite.ad.utils.TopOnATAdInfoUtils;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.smartdigimkt.f3.b;
import com.thinkup.banner.api.TUBannerListener;
import com.thinkup.banner.api.TUBannerView;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class MrecByViewADUtil {
    private AdView adMobBannerView;
    private LinearLayout ll_ad_view;
    private AdListPositionResponse mAdListPositionResponse;
    private Activity mContext;
    private TUBannerView mTopOnBannerView;
    private MaxAdView maxAdView;
    private PAGBannerAd pangleBanner;
    private final String pangleString = b.j;
    private final String applovinMaxString = "10";
    private final String adMobString = "11";
    private final String topOnString = "12";
    private boolean isLoadSuccess = false;

    public class I1I implements PAGBannerAdLoadCallback {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ boolean f29175I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f29176IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29177ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f13950IL;

        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                I1I i1i = I1I.this;
                MrecByViewADUtil.this.loadNextAd(i1i.f29176IL1Iii, i1i.f29177ILil, i1i.f29175I1I, i1i.f13950IL);
            }
        }

        public class ILil extends PAGBannerAdInteractionCallback {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ PAGBannerAd f13953ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ AdListPositionResponse f13954;

            public ILil(PAGBannerAd pAGBannerAd, AdListPositionResponse adListPositionResponse) {
                this.f13953ill = pAGBannerAd;
                this.f13954 = adListPositionResponse;
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                super.onAdClicked();
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                super.onAdDismissed();
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
            public void onAdReturnRevenue(PAGAdEcpmInfo pAGAdEcpmInfo) {
                super.onAdReturnRevenue(pAGAdEcpmInfo);
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
            public void onAdShowFailed(PAGErrorModel pAGErrorModel) {
                super.onAdShowFailed(pAGErrorModel);
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                PAGAdEcpmInfo showEcpm;
                super.onAdShowed();
                PAGRevenueInfo pAGRevenueInfo = this.f13953ill.getPAGRevenueInfo();
                if (pAGRevenueInfo != null && (showEcpm = pAGRevenueInfo.getShowEcpm()) != null) {
                    showEcpm.getAdnName();
                    showEcpm.getCpm();
                    showEcpm.getCurrency();
                    showEcpm.getAdUnit();
                    showEcpm.getPlacement();
                    showEcpm.getCountry();
                    showEcpm.getABTest();
                    showEcpm.getAdFormat();
                    showEcpm.getBiddingType();
                    showEcpm.getRevenue();
                    showEcpm.getPrecision();
                    showEcpm.getSegmentID();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("returnJson", PangleAdInfoUtils.convertToJson(showEcpm));
                        jSONObject.put("currency", showEcpm.getCurrency());
                        jSONObject.put("publisherRevenue", showEcpm.getRevenue());
                        jSONObject.put("networkName", showEcpm.getAdnName());
                        jSONObject.put("adCode", this.f13954.getAdpositioncode());
                        jSONObject.put("adPositionClass", CreativeInfo.aF);
                        jSONObject.put("adgroupName", this.f13954.adPositionName);
                        jSONObject.put("adunitId", this.f13954.getAdrespositionid());
                        jSONObject.put("impressionId", showEcpm.getAdUnit());
                        jSONObject.put("adType", PAGMConst.ADN_NAME_PANGLE);
                        ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                        ADManage.getInstance().getRewardListener().logPangleAdRevenue(pAGRevenueInfo);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public I1I(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            this.f29176IL1Iii = str;
            this.f29177ILil = adListPositionResponse;
            this.f29175I1I = z;
            this.f13950IL = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void ILil(PAGBannerAd pAGBannerAd, AdListPositionResponse adListPositionResponse) {
            if (MrecByViewADUtil.this.ll_ad_view != null) {
                MrecByViewADUtil.this.ll_ad_view.removeAllViews();
                MrecByViewADUtil.this.ll_ad_view.addView(pAGBannerAd.getBannerView());
                MrecByViewADUtil.this.pangleBanner = pAGBannerAd;
                pAGBannerAd.setAdInteractionCallback(new ILil(pAGBannerAd, adListPositionResponse));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(final PAGBannerAd pAGBannerAd) {
            if (MrecByViewADUtil.this.mContext == null || MrecByViewADUtil.this.mContext.isFinishing()) {
                return;
            }
            Activity activity = MrecByViewADUtil.this.mContext;
            final AdListPositionResponse adListPositionResponse = this.f29177ILil;
            activity.runOnUiThread(new Runnable() { // from class: LIIL.IL1Iii
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1313ill.ILil(pAGBannerAd, adListPositionResponse);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        public void onError(PAGErrorModel pAGErrorModel) {
            if (MrecByViewADUtil.this.mContext == null || MrecByViewADUtil.this.mContext.isFinishing()) {
                return;
            }
            MrecByViewADUtil.this.mContext.runOnUiThread(new IL1Iii());
        }
    }

    public class IL1Iii extends AdListener {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f13956L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ int f13957LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f13958ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ AdListPositionResponse f13959;

        /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecByViewADUtil$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class RunnableC0687IL1Iii implements Runnable {
            public RunnableC0687IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                IL1Iii iL1Iii = IL1Iii.this;
                MrecByViewADUtil.this.loadNextAd(iL1Iii.f13958ill, iL1Iii.f13959, iL1Iii.f13956L11, iL1Iii.f13957LlIl);
            }
        }

        public class ILil implements Runnable {
            public ILil() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (MrecByViewADUtil.this.ll_ad_view != null) {
                    MrecByViewADUtil.this.ll_ad_view.removeAllViews();
                }
                if (MrecByViewADUtil.this.ll_ad_view != null) {
                    MrecByViewADUtil.this.ll_ad_view.addView(MrecByViewADUtil.this.adMobBannerView);
                }
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
        }

        public IL1Iii(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            this.f13958ill = str;
            this.f13959 = adListPositionResponse;
            this.f13956L11 = z;
            this.f13957LlIl = i;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            if (MrecByViewADUtil.this.mContext == null || MrecByViewADUtil.this.mContext.isFinishing()) {
                return;
            }
            MrecByViewADUtil.this.mContext.runOnUiThread(new RunnableC0687IL1Iii());
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            if (MrecByViewADUtil.this.mContext == null || MrecByViewADUtil.this.mContext.isFinishing()) {
                return;
            }
            MrecByViewADUtil.this.mContext.runOnUiThread(new ILil());
        }
    }

    public class ILil implements OnPaidEventListener {
        public ILil() {
        }

        @Override // com.google.android.gms.ads.OnPaidEventListener
        public void onPaidEvent(AdValue adValue) {
            JSONObject jSONObject;
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject = new JSONObject(MrecByViewADUtil.this.adMobBannerView.getResponseInfo().toString());
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                    jSONObject.put("parse_error", true);
                }
                jSONObject2.put("returnJson", jSONObject);
                jSONObject2.put("currency", adValue.getCurrencyCode());
                jSONObject2.put("publisherRevenue", adValue.getValueMicros());
                jSONObject2.put("networkName", MrecByViewADUtil.this.adMobBannerView.getResponseInfo().getMediationAdapterClassName());
                jSONObject2.put("adCode", MrecByViewADUtil.this.mAdListPositionResponse.getAdpositioncode());
                jSONObject2.put("adPositionClass", CreativeInfo.aF);
                jSONObject2.put("adgroupName", MrecByViewADUtil.this.mAdListPositionResponse.adPositionName);
                jSONObject2.put("adunitId", MrecByViewADUtil.this.mAdListPositionResponse.getAdrespositionid());
                jSONObject2.put("impressionId", MrecByViewADUtil.this.adMobBannerView.getResponseInfo().getResponseId());
                jSONObject2.put("adType", "admob");
                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject2);
                ADManage.getInstance().getRewardListener().logAdmobAdRevenue(MrecByViewADUtil.this.adMobBannerView.getAdUnitId(), MrecByViewADUtil.this.adMobBannerView.getResponseInfo(), adValue, "banner");
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecByViewADUtil$I丨L, reason: invalid class name */
    public class IL implements MaxAdViewAdListener {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f13963L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ int f13964LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f13965ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ AdListPositionResponse f13966;

        /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecByViewADUtil$I丨L$IL1Iii */
        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (MrecByViewADUtil.this.ll_ad_view != null) {
                    MrecByViewADUtil.this.ll_ad_view.removeAllViews();
                }
                if (MrecByViewADUtil.this.ll_ad_view != null) {
                    MrecByViewADUtil.this.ll_ad_view.addView(MrecByViewADUtil.this.maxAdView);
                }
            }
        }

        /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecByViewADUtil$I丨L$ILil */
        public class ILil implements Runnable {
            public ILil() {
            }

            @Override // java.lang.Runnable
            public void run() {
                IL il2 = IL.this;
                MrecByViewADUtil.this.loadNextAd(il2.f13965ill, il2.f13966, il2.f13963L11, il2.f13964LlIl);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
        }

        public IL(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            this.f13965ill = str;
            this.f13966 = adListPositionResponse;
            this.f13963L11 = z;
            this.f13964LlIl = i;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            MrecByViewADUtil.this.isLoadSuccess = false;
            if (MrecByViewADUtil.this.mContext == null || MrecByViewADUtil.this.mContext.isFinishing()) {
                return;
            }
            MrecByViewADUtil.this.mContext.runOnUiThread(new ILil());
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            MrecByViewADUtil.this.isLoadSuccess = true;
            if (MrecByViewADUtil.this.mContext == null || MrecByViewADUtil.this.mContext.isFinishing()) {
                return;
            }
            MrecByViewADUtil.this.mContext.runOnUiThread(new IL1Iii());
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecByViewADUtil$I丨iL, reason: invalid class name */
    public class IiL implements TUBannerListener {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ boolean f29180I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f29181IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29182ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f13969IL;

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerAutoRefreshFail(AdError adError) {
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerAutoRefreshed(TUAdInfo tUAdInfo) {
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerClicked(TUAdInfo tUAdInfo) {
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerShow(TUAdInfo tUAdInfo) {
        }

        public IiL(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            this.f29181IL1Iii = str;
            this.f29182ILil = adListPositionResponse;
            this.f29180I1I = z;
            this.f13969IL = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void I1I(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            MrecByViewADUtil.this.loadNextAd(str, adListPositionResponse, z, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public /* synthetic */ void m8951IL() {
            if (MrecByViewADUtil.this.ll_ad_view != null) {
                MrecByViewADUtil.this.ll_ad_view.removeAllViews();
            }
            if (MrecByViewADUtil.this.ll_ad_view != null) {
                MrecByViewADUtil.this.ll_ad_view.addView(MrecByViewADUtil.this.mTopOnBannerView);
            }
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerClose(TUAdInfo tUAdInfo) {
            if (MrecByViewADUtil.this.mTopOnBannerView == null || MrecByViewADUtil.this.mTopOnBannerView.getParent() == null) {
                return;
            }
            ((ViewGroup) MrecByViewADUtil.this.mTopOnBannerView.getParent()).removeView(MrecByViewADUtil.this.mTopOnBannerView);
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerFailed(AdError adError) {
            if (MrecByViewADUtil.this.mContext == null || MrecByViewADUtil.this.mContext.isFinishing()) {
                return;
            }
            Activity activity = MrecByViewADUtil.this.mContext;
            final String str = this.f29181IL1Iii;
            final AdListPositionResponse adListPositionResponse = this.f29182ILil;
            final boolean z = this.f29180I1I;
            final int i = this.f13969IL;
            activity.runOnUiThread(new Runnable() { // from class: LIIL.ILil
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1318ill.I1I(str, adListPositionResponse, z, i);
                }
            });
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerLoaded() {
            if (MrecByViewADUtil.this.mContext == null || MrecByViewADUtil.this.mContext.isFinishing()) {
                return;
            }
            MrecByViewADUtil.this.mContext.runOnUiThread(new Runnable() { // from class: LIIL.I1I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1311ill.m8951IL();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecByViewADUtil$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements TUAdRevenueListener {
        public iILLL1() {
        }

        @Override // com.thinkup.core.api.TUAdRevenueListener
        public void onAdRevenuePaid(TUAdInfo tUAdInfo) {
            if (tUAdInfo != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("returnJson", TopOnATAdInfoUtils.convertToJson(tUAdInfo));
                    jSONObject.put("currency", tUAdInfo.getCurrency());
                    jSONObject.put("publisherRevenue", tUAdInfo.getPublisherRevenue());
                    jSONObject.put("networkName", tUAdInfo.getNetworkName());
                    jSONObject.put("adCode", MrecByViewADUtil.this.mAdListPositionResponse.getAdpositioncode());
                    jSONObject.put("adPositionClass", CreativeInfo.aF);
                    jSONObject.put("adgroupName", MrecByViewADUtil.this.mAdListPositionResponse.adPositionName);
                    jSONObject.put("adunitId", MrecByViewADUtil.this.mAdListPositionResponse.getAdrespositionid());
                    jSONObject.put("impressionId", tUAdInfo.getPlacementId());
                    jSONObject.put("adType", "topon");
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecByViewADUtil$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements MaxAdRevenueListener {
        public lLi1LL() {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("returnJson", new JSONObject());
                jSONObject.put("currency", "USD");
                jSONObject.put("publisherRevenue", maxAd.getRevenue());
                jSONObject.put("networkName", maxAd.getNetworkName());
                jSONObject.put("adCode", MrecByViewADUtil.this.mAdListPositionResponse.getAdpositioncode());
                jSONObject.put("adPositionClass", CreativeInfo.aF);
                jSONObject.put("adgroupName", MrecByViewADUtil.this.mAdListPositionResponse.adPositionName);
                jSONObject.put("adunitId", MrecByViewADUtil.this.mAdListPositionResponse.getAdrespositionid());
                jSONObject.put("impressionId", maxAd.getCreativeId());
                jSONObject.put("adType", AppLovinMediationProvider.MAX);
                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                ADManage.getInstance().getRewardListener().logMaxAdRevenue(maxAd);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074 A[PHI: r2
  0x0074: PHI (r2v13 ??) = (r2v17 ??), (r2v18 ??), (r2v19 ??), (r2v20 ??), (r2v21 ??) binds: [B:19:0x0070, B:16:0x0066, B:13:0x005c, B:10:0x0052, B:8:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a4 A[Catch: Exception -> 0x010d, TryCatch #0 {Exception -> 0x010d, blocks: (B:41:0x00d4, B:68:0x01a0, B:70:0x01a4, B:72:0x01ad, B:73:0x01b0, B:75:0x01b4, B:76:0x01b7), top: B:83:0x0075 }] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void loadBannerAd(java.lang.String r11, com.ruite.ad.AdListPositionResponse r12, boolean r13, int r14) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ruite.ad.mrec.MrecByViewADUtil.loadBannerAd(java.lang.String, com.ruite.ad.AdListPositionResponse, boolean, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadNextAd(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
        AdListPositionResponse adListPositionResponse2 = this.mAdListPositionResponse;
        if (adListPositionResponse2 == null || adListPositionResponse2.getItem() == null || ((!z || this.mAdListPositionResponse.getItem().size() <= i) && (z || this.mAdListPositionResponse.getItem().size() <= i + 1))) {
            LinearLayout linearLayout = this.ll_ad_view;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            LinearLayout linearLayout2 = this.ll_ad_view;
            if (linearLayout2 != null) {
                linearLayout2.setPadding(0, 0, 0, 0);
                return;
            }
            return;
        }
        if (this.mAdListPositionResponse.getItem().get(i).getAdpositioncode().equals(str)) {
            AdListPositionResponse adListPositionResponse3 = this.mAdListPositionResponse.getItem().get(z ? i : i + 1);
            if (!z) {
                i++;
            }
            loadBannerAd(str, adListPositionResponse3, false, i);
            return;
        }
        LinearLayout linearLayout3 = this.ll_ad_view;
        if (linearLayout3 != null) {
            linearLayout3.removeAllViews();
        }
        LinearLayout linearLayout4 = this.ll_ad_view;
        if (linearLayout4 != null) {
            linearLayout4.setPadding(0, 0, 0, 0);
        }
    }

    public void initMrecAd(String str, AdListPositionResponse adListPositionResponse) {
        this.mAdListPositionResponse = adListPositionResponse;
        try {
            loadBannerAd(str, adListPositionResponse, true, 0);
        } catch (Exception unused) {
        }
    }

    public void onDestroy() {
        MaxAdView maxAdView = this.maxAdView;
        if (maxAdView != null) {
            maxAdView.destroy();
            this.maxAdView.removeAllViews();
            this.maxAdView = null;
        }
        AdView adView = this.adMobBannerView;
        if (adView != null) {
            adView.destroy();
        }
        PAGBannerAd pAGBannerAd = this.pangleBanner;
        if (pAGBannerAd != null) {
            pAGBannerAd.destroy();
        }
        LinearLayout linearLayout = this.ll_ad_view;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.ll_ad_view = null;
        }
        TUBannerView tUBannerView = this.mTopOnBannerView;
        if (tUBannerView != null) {
            tUBannerView.destroy();
        }
    }

    public void setAutoRefreshEnabled(boolean z) {
        AdListPositionResponse adListPositionResponse;
        MaxAdView maxAdView = this.maxAdView;
        if (maxAdView != null) {
            if (!z) {
                maxAdView.stopAutoRefresh();
                return;
            }
            maxAdView.startAutoRefresh();
            if (this.isLoadSuccess || (adListPositionResponse = this.mAdListPositionResponse) == null) {
                return;
            }
            initMrecAd(adListPositionResponse.getAdpositioncode(), this.mAdListPositionResponse);
        }
    }

    public MrecByViewADUtil(Activity activity, LinearLayout linearLayout) {
        this.mContext = activity;
        this.ll_ad_view = linearLayout;
    }
}
