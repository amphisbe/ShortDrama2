package com.ruite.ad.banner;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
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
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.ruite.ad.ADManage;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.utils.PangleAdInfoUtils;
import com.ruite.ad.utils.TopOnATAdInfoUtils;
import com.ruite.ad.views.ResizableImageView;
import com.ruite.easyad.R;
import com.smartdigimkt.f3.b;
import com.thinkup.banner.api.TUBannerListener;
import com.thinkup.banner.api.TUBannerView;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class BannerADUtil {
    private final String adMobString;
    private AdView adView;
    private final String applovinMaxString;
    private boolean hasPadding;
    private LinearLayout ll_ad_view;
    private AdListPositionResponse mAdListPositionResponse;
    private Activity mContext;
    private Handler mHandler;
    private TUBannerView mTopOnBannerView;
    private MaxAdView maxAdView;
    private PAGBannerAd pangleBanner;
    private Runnable pangleRunnable;
    private final String pangleString;
    private final String topOnString;

    public class I1I implements BannerMyselfPlatformLoadListener {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29149I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ResizableImageView f29150IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f29151ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ int f29152Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ boolean f13919IL;

        public I1I(ResizableImageView resizableImageView, String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            this.f29150IL1Iii = resizableImageView;
            this.f29151ILil = str;
            this.f29149I1I = adListPositionResponse;
            this.f13919IL = z;
            this.f29152Ilil = i;
        }

        @Override // com.ruite.ad.banner.BannerMyselfPlatformLoadListener
        public void click(View.OnClickListener onClickListener) {
            if (onClickListener != null) {
                this.f29150IL1Iii.setOnClickListener(onClickListener);
            }
        }

        @Override // com.ruite.ad.banner.BannerMyselfPlatformLoadListener
        public void loadADFail() {
            BannerADUtil.this.loadNextAd(this.f29151ILil, this.f29149I1I, this.f13919IL, this.f29152Ilil);
        }

        @Override // com.ruite.ad.banner.BannerMyselfPlatformLoadListener
        public void loadADSuccess(String str) {
            com.bumptech.glide.IiL iiL = (com.bumptech.glide.IiL) com.bumptech.glide.ILil.iIlLiL(BannerADUtil.this.mContext).m4203ILl(str).m14001il();
            int i = R.drawable.ad_loading;
            ((com.bumptech.glide.IiL) ((com.bumptech.glide.IiL) iiL.Lil(i)).m139951(i)).m4194iLI(this.f29150IL1Iii);
        }
    }

    public class IL1Iii extends AdListener {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f13922L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ int f13923LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f13924ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ AdListPositionResponse f13925;

        /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class RunnableC0685IL1Iii implements Runnable {
            public RunnableC0685IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                IL1Iii iL1Iii = IL1Iii.this;
                BannerADUtil.this.loadNextAd(iL1Iii.f13924ill, iL1Iii.f13925, iL1Iii.f13922L11, iL1Iii.f13923LlIl);
            }
        }

        public class ILil implements Runnable {
            public ILil() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerADUtil.this.ll_ad_view != null) {
                    BannerADUtil.this.ll_ad_view.removeAllViews();
                }
                if (BannerADUtil.this.ll_ad_view != null) {
                    BannerADUtil.this.ll_ad_view.addView(BannerADUtil.this.adView);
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
            this.f13924ill = str;
            this.f13925 = adListPositionResponse;
            this.f13922L11 = z;
            this.f13923LlIl = i;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            if (BannerADUtil.this.mContext == null || BannerADUtil.this.mContext.isFinishing()) {
                return;
            }
            BannerADUtil.this.mContext.runOnUiThread(new RunnableC0685IL1Iii());
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            if (BannerADUtil.this.mContext == null || BannerADUtil.this.mContext.isFinishing()) {
                return;
            }
            BannerADUtil.this.mContext.runOnUiThread(new ILil());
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
                    jSONObject = new JSONObject(BannerADUtil.this.adView.getResponseInfo().toString());
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                    jSONObject.put("parse_error", true);
                }
                jSONObject2.put("returnJson", jSONObject);
                jSONObject2.put("currency", adValue.getCurrencyCode());
                jSONObject2.put("publisherRevenue", adValue.getValueMicros());
                jSONObject2.put("networkName", BannerADUtil.this.adView.getResponseInfo().getMediationAdapterClassName());
                jSONObject2.put("adCode", BannerADUtil.this.mAdListPositionResponse.getAdpositioncode());
                jSONObject2.put("adPositionClass", "banner");
                jSONObject2.put("adgroupName", BannerADUtil.this.mAdListPositionResponse.adPositionName);
                jSONObject2.put("adunitId", BannerADUtil.this.mAdListPositionResponse.getAdrespositionid());
                jSONObject2.put("impressionId", BannerADUtil.this.adView.getResponseInfo().getResponseId());
                jSONObject2.put("adType", "admob");
                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject2);
                ADManage.getInstance().getRewardListener().logAdmobAdRevenue(BannerADUtil.this.adView.getAdUnitId(), BannerADUtil.this.adView.getResponseInfo(), adValue, "banner");
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$I丨L, reason: invalid class name */
    public class IL implements PAGBannerAdLoadCallback {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ boolean f29154I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f29155IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29156ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f13928IL;

        /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$I丨L$IL1Iii */
        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                IL il2 = IL.this;
                BannerADUtil.this.loadNextAd(il2.f29155IL1Iii, il2.f29156ILil, il2.f29154I1I, il2.f13928IL);
            }
        }

        /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$I丨L$ILil */
        public class ILil extends PAGBannerAdInteractionCallback {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ PAGBannerAd f13931ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ AdListPositionResponse f13932;

            public ILil(PAGBannerAd pAGBannerAd, AdListPositionResponse adListPositionResponse) {
                this.f13931ill = pAGBannerAd;
                this.f13932 = adListPositionResponse;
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
                PAGRevenueInfo pAGRevenueInfo = this.f13931ill.getPAGRevenueInfo();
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
                        jSONObject.put("adCode", this.f13932.getAdpositioncode());
                        jSONObject.put("adPositionClass", "banner");
                        jSONObject.put("adgroupName", this.f13932.adPositionName);
                        jSONObject.put("adunitId", this.f13932.getAdrespositionid());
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

        public IL(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            this.f29155IL1Iii = str;
            this.f29156ILil = adListPositionResponse;
            this.f29154I1I = z;
            this.f13928IL = i;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(final PAGBannerAd pAGBannerAd) {
            if (BannerADUtil.this.mContext == null || BannerADUtil.this.mContext.isFinishing()) {
                return;
            }
            Activity activity = BannerADUtil.this.mContext;
            final AdListPositionResponse adListPositionResponse = this.f29156ILil;
            activity.runOnUiThread(new Runnable() { // from class: 丨LLi1丨丨.ILil
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19685ill.ILil(pAGBannerAd, adListPositionResponse);
                }
            });
        }

        public final /* synthetic */ void ILil(PAGBannerAd pAGBannerAd, AdListPositionResponse adListPositionResponse) {
            if (BannerADUtil.this.ll_ad_view != null) {
                BannerADUtil.this.ll_ad_view.removeAllViews();
                BannerADUtil.this.ll_ad_view.addView(pAGBannerAd.getBannerView());
                BannerADUtil.this.pangleBanner = pAGBannerAd;
                pAGBannerAd.setAdInteractionCallback(new ILil(pAGBannerAd, adListPositionResponse));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        public void onError(PAGErrorModel pAGErrorModel) {
            if (BannerADUtil.this.mContext == null || BannerADUtil.this.mContext.isFinishing()) {
                return;
            }
            BannerADUtil.this.mContext.runOnUiThread(new IL1Iii());
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$I丨iL, reason: invalid class name */
    public class IiL implements TUAdRevenueListener {
        public IiL() {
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
                    jSONObject.put("adCode", BannerADUtil.this.mAdListPositionResponse.getAdpositioncode());
                    jSONObject.put("adPositionClass", "banner");
                    jSONObject.put("adgroupName", BannerADUtil.this.mAdListPositionResponse.adPositionName);
                    jSONObject.put("adunitId", BannerADUtil.this.mAdListPositionResponse.getAdrespositionid());
                    jSONObject.put("impressionId", tUAdInfo.getPlacementId());
                    jSONObject.put("adType", "topon");
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements TUBannerListener {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ boolean f29159I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f29160IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29161ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f13933IL;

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

        public L11I(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            this.f29160IL1Iii = str;
            this.f29161ILil = adListPositionResponse;
            this.f29159I1I = z;
            this.f13933IL = i;
        }

        public final /* synthetic */ void I1I(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            BannerADUtil.this.loadNextAd(str, adListPositionResponse, z, i);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ void m8945IL() {
            if (BannerADUtil.this.ll_ad_view != null) {
                BannerADUtil.this.ll_ad_view.removeAllViews();
            }
            if (BannerADUtil.this.ll_ad_view != null) {
                BannerADUtil.this.ll_ad_view.addView(BannerADUtil.this.mTopOnBannerView);
            }
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerClose(TUAdInfo tUAdInfo) {
            if (BannerADUtil.this.mTopOnBannerView == null || BannerADUtil.this.mTopOnBannerView.getParent() == null) {
                return;
            }
            ((ViewGroup) BannerADUtil.this.mTopOnBannerView.getParent()).removeView(BannerADUtil.this.mTopOnBannerView);
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerFailed(AdError adError) {
            if (BannerADUtil.this.mContext == null || BannerADUtil.this.mContext.isFinishing()) {
                return;
            }
            Activity activity = BannerADUtil.this.mContext;
            final String str = this.f29160IL1Iii;
            final AdListPositionResponse adListPositionResponse = this.f29161ILil;
            final boolean z = this.f29159I1I;
            final int i = this.f13933IL;
            activity.runOnUiThread(new Runnable() { // from class: 丨LLi1丨丨.I1I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19681ill.I1I(str, adListPositionResponse, z, i);
                }
            });
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerLoaded() {
            if (BannerADUtil.this.mContext == null || BannerADUtil.this.mContext.isFinishing()) {
                return;
            }
            BannerADUtil.this.mContext.runOnUiThread(new Runnable() { // from class: 丨LLi1丨丨.I丨L
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19687ill.m8945IL();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements MaxAdRevenueListener {
        public iILLL1() {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("returnJson", new JSONObject());
                jSONObject.put("currency", "USD");
                jSONObject.put("publisherRevenue", maxAd.getRevenue());
                jSONObject.put("networkName", maxAd.getNetworkName());
                jSONObject.put("adCode", BannerADUtil.this.mAdListPositionResponse.getAdpositioncode());
                jSONObject.put("adPositionClass", "banner");
                jSONObject.put("adgroupName", BannerADUtil.this.mAdListPositionResponse.adPositionName);
                jSONObject.put("adunitId", BannerADUtil.this.mAdListPositionResponse.getAdrespositionid());
                jSONObject.put("impressionId", maxAd.getCreativeId());
                jSONObject.put("adType", AppLovinMediationProvider.MAX);
                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                ADManage.getInstance().getRewardListener().logMaxAdRevenue(maxAd);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements MaxAdViewAdListener {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f13936L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ int f13937LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f13938ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ AdListPositionResponse f13939;

        /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$l丨Li1LL$IL1Iii */
        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BannerADUtil.this.ll_ad_view != null) {
                    BannerADUtil.this.ll_ad_view.removeAllViews();
                }
                if (BannerADUtil.this.ll_ad_view != null) {
                    BannerADUtil.this.ll_ad_view.addView(BannerADUtil.this.maxAdView);
                }
            }
        }

        /* JADX INFO: renamed from: com.ruite.ad.banner.BannerADUtil$l丨Li1LL$ILil */
        public class ILil implements Runnable {
            public ILil() {
            }

            @Override // java.lang.Runnable
            public void run() {
                lLi1LL lli1ll = lLi1LL.this;
                BannerADUtil.this.loadNextAd(lli1ll.f13938ill, lli1ll.f13939, lli1ll.f13936L11, lli1ll.f13937LlIl);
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

        public lLi1LL(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
            this.f13938ill = str;
            this.f13939 = adListPositionResponse;
            this.f13936L11 = z;
            this.f13937LlIl = i;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            if (BannerADUtil.this.mContext == null || BannerADUtil.this.mContext.isFinishing()) {
                return;
            }
            BannerADUtil.this.mContext.runOnUiThread(new ILil());
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            if (BannerADUtil.this.mContext == null || BannerADUtil.this.mContext.isFinishing()) {
                return;
            }
            BannerADUtil.this.mContext.runOnUiThread(new IL1Iii());
        }
    }

    public BannerADUtil(Activity activity, LinearLayout linearLayout) {
        this.hasPadding = true;
        this.pangleString = b.j;
        this.applovinMaxString = "10";
        this.mHandler = new Handler(Looper.getMainLooper());
        this.pangleRunnable = new Runnable() { // from class: 丨LLi1丨丨.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                this.f19683ill.lambda$new$0();
            }
        };
        this.adMobString = "11";
        this.topOnString = "12";
        this.mContext = activity;
        this.ll_ad_view = linearLayout;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f4 A[Catch: Exception -> 0x02d3, TryCatch #3 {Exception -> 0x02d3, blocks: (B:64:0x00fb, B:66:0x0131, B:68:0x013a, B:69:0x013d, B:72:0x014b, B:74:0x014f, B:75:0x0152, B:77:0x0156, B:84:0x0161, B:85:0x0164, B:87:0x018d, B:88:0x0192, B:93:0x019c, B:96:0x01b2, B:98:0x01bb, B:100:0x01bf, B:101:0x01c2, B:103:0x01c6, B:104:0x01c9, B:106:0x01cd, B:113:0x01d8, B:114:0x01db, B:119:0x01f0, B:121:0x01f4, B:123:0x01fd, B:124:0x0200, B:126:0x0204, B:127:0x0207, B:129:0x020b, B:136:0x0216, B:137:0x0219, B:139:0x0223, B:141:0x0229, B:145:0x0238, B:148:0x024c, B:150:0x0251, B:152:0x0255, B:154:0x025a, B:172:0x02cc, B:174:0x02d0, B:157:0x0261, B:159:0x026a, B:160:0x026d, B:162:0x0271, B:163:0x0274, B:165:0x0278, B:166:0x027b, B:171:0x02ba), top: B:178:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x024c A[Catch: Exception -> 0x02d3, TryCatch #3 {Exception -> 0x02d3, blocks: (B:64:0x00fb, B:66:0x0131, B:68:0x013a, B:69:0x013d, B:72:0x014b, B:74:0x014f, B:75:0x0152, B:77:0x0156, B:84:0x0161, B:85:0x0164, B:87:0x018d, B:88:0x0192, B:93:0x019c, B:96:0x01b2, B:98:0x01bb, B:100:0x01bf, B:101:0x01c2, B:103:0x01c6, B:104:0x01c9, B:106:0x01cd, B:113:0x01d8, B:114:0x01db, B:119:0x01f0, B:121:0x01f4, B:123:0x01fd, B:124:0x0200, B:126:0x0204, B:127:0x0207, B:129:0x020b, B:136:0x0216, B:137:0x0219, B:139:0x0223, B:141:0x0229, B:145:0x0238, B:148:0x024c, B:150:0x0251, B:152:0x0255, B:154:0x025a, B:172:0x02cc, B:174:0x02d0, B:157:0x0261, B:159:0x026a, B:160:0x026d, B:162:0x0271, B:163:0x0274, B:165:0x0278, B:166:0x027b, B:171:0x02ba), top: B:178:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0255 A[Catch: Exception -> 0x02d3, TryCatch #3 {Exception -> 0x02d3, blocks: (B:64:0x00fb, B:66:0x0131, B:68:0x013a, B:69:0x013d, B:72:0x014b, B:74:0x014f, B:75:0x0152, B:77:0x0156, B:84:0x0161, B:85:0x0164, B:87:0x018d, B:88:0x0192, B:93:0x019c, B:96:0x01b2, B:98:0x01bb, B:100:0x01bf, B:101:0x01c2, B:103:0x01c6, B:104:0x01c9, B:106:0x01cd, B:113:0x01d8, B:114:0x01db, B:119:0x01f0, B:121:0x01f4, B:123:0x01fd, B:124:0x0200, B:126:0x0204, B:127:0x0207, B:129:0x020b, B:136:0x0216, B:137:0x0219, B:139:0x0223, B:141:0x0229, B:145:0x0238, B:148:0x024c, B:150:0x0251, B:152:0x0255, B:154:0x025a, B:172:0x02cc, B:174:0x02d0, B:157:0x0261, B:159:0x026a, B:160:0x026d, B:162:0x0271, B:163:0x0274, B:165:0x0278, B:166:0x027b, B:171:0x02ba), top: B:178:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0261 A[Catch: Exception -> 0x02d3, TryCatch #3 {Exception -> 0x02d3, blocks: (B:64:0x00fb, B:66:0x0131, B:68:0x013a, B:69:0x013d, B:72:0x014b, B:74:0x014f, B:75:0x0152, B:77:0x0156, B:84:0x0161, B:85:0x0164, B:87:0x018d, B:88:0x0192, B:93:0x019c, B:96:0x01b2, B:98:0x01bb, B:100:0x01bf, B:101:0x01c2, B:103:0x01c6, B:104:0x01c9, B:106:0x01cd, B:113:0x01d8, B:114:0x01db, B:119:0x01f0, B:121:0x01f4, B:123:0x01fd, B:124:0x0200, B:126:0x0204, B:127:0x0207, B:129:0x020b, B:136:0x0216, B:137:0x0219, B:139:0x0223, B:141:0x0229, B:145:0x0238, B:148:0x024c, B:150:0x0251, B:152:0x0255, B:154:0x025a, B:172:0x02cc, B:174:0x02d0, B:157:0x0261, B:159:0x026a, B:160:0x026d, B:162:0x0271, B:163:0x0274, B:165:0x0278, B:166:0x027b, B:171:0x02ba), top: B:178:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02d0 A[Catch: Exception -> 0x02d3, TRY_LEAVE, TryCatch #3 {Exception -> 0x02d3, blocks: (B:64:0x00fb, B:66:0x0131, B:68:0x013a, B:69:0x013d, B:72:0x014b, B:74:0x014f, B:75:0x0152, B:77:0x0156, B:84:0x0161, B:85:0x0164, B:87:0x018d, B:88:0x0192, B:93:0x019c, B:96:0x01b2, B:98:0x01bb, B:100:0x01bf, B:101:0x01c2, B:103:0x01c6, B:104:0x01c9, B:106:0x01cd, B:113:0x01d8, B:114:0x01db, B:119:0x01f0, B:121:0x01f4, B:123:0x01fd, B:124:0x0200, B:126:0x0204, B:127:0x0207, B:129:0x020b, B:136:0x0216, B:137:0x0219, B:139:0x0223, B:141:0x0229, B:145:0x0238, B:148:0x024c, B:150:0x0251, B:152:0x0255, B:154:0x025a, B:172:0x02cc, B:174:0x02d0, B:157:0x0261, B:159:0x026a, B:160:0x026d, B:162:0x0271, B:163:0x0274, B:165:0x0278, B:166:0x027b, B:171:0x02ba), top: B:178:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092 A[Catch: Exception -> 0x0004, TryCatch #2 {Exception -> 0x0004, blocks: (B:5:0x0007, B:9:0x0035, B:10:0x0038, B:38:0x008f, B:39:0x0092, B:41:0x0096, B:42:0x0099, B:44:0x009d, B:46:0x00a1, B:48:0x00a5, B:49:0x00a8, B:51:0x00ac, B:52:0x00af, B:54:0x00b3, B:61:0x00be, B:62:0x00c1, B:89:0x0194, B:115:0x01e8, B:167:0x02b2, B:12:0x003c, B:15:0x0046, B:18:0x0050, B:21:0x005a, B:24:0x0064, B:27:0x006e, B:30:0x0078, B:33:0x0082), top: B:181:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a1 A[Catch: Exception -> 0x0004, TryCatch #2 {Exception -> 0x0004, blocks: (B:5:0x0007, B:9:0x0035, B:10:0x0038, B:38:0x008f, B:39:0x0092, B:41:0x0096, B:42:0x0099, B:44:0x009d, B:46:0x00a1, B:48:0x00a5, B:49:0x00a8, B:51:0x00ac, B:52:0x00af, B:54:0x00b3, B:61:0x00be, B:62:0x00c1, B:89:0x0194, B:115:0x01e8, B:167:0x02b2, B:12:0x003c, B:15:0x0046, B:18:0x0050, B:21:0x005a, B:24:0x0064, B:27:0x006e, B:30:0x0078, B:33:0x0082), top: B:181:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0131 A[Catch: Exception -> 0x02d3, TryCatch #3 {Exception -> 0x02d3, blocks: (B:64:0x00fb, B:66:0x0131, B:68:0x013a, B:69:0x013d, B:72:0x014b, B:74:0x014f, B:75:0x0152, B:77:0x0156, B:84:0x0161, B:85:0x0164, B:87:0x018d, B:88:0x0192, B:93:0x019c, B:96:0x01b2, B:98:0x01bb, B:100:0x01bf, B:101:0x01c2, B:103:0x01c6, B:104:0x01c9, B:106:0x01cd, B:113:0x01d8, B:114:0x01db, B:119:0x01f0, B:121:0x01f4, B:123:0x01fd, B:124:0x0200, B:126:0x0204, B:127:0x0207, B:129:0x020b, B:136:0x0216, B:137:0x0219, B:139:0x0223, B:141:0x0229, B:145:0x0238, B:148:0x024c, B:150:0x0251, B:152:0x0255, B:154:0x025a, B:172:0x02cc, B:174:0x02d0, B:157:0x0261, B:159:0x026a, B:160:0x026d, B:162:0x0271, B:163:0x0274, B:165:0x0278, B:166:0x027b, B:171:0x02ba), top: B:178:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b2 A[Catch: Exception -> 0x02d3, TryCatch #3 {Exception -> 0x02d3, blocks: (B:64:0x00fb, B:66:0x0131, B:68:0x013a, B:69:0x013d, B:72:0x014b, B:74:0x014f, B:75:0x0152, B:77:0x0156, B:84:0x0161, B:85:0x0164, B:87:0x018d, B:88:0x0192, B:93:0x019c, B:96:0x01b2, B:98:0x01bb, B:100:0x01bf, B:101:0x01c2, B:103:0x01c6, B:104:0x01c9, B:106:0x01cd, B:113:0x01d8, B:114:0x01db, B:119:0x01f0, B:121:0x01f4, B:123:0x01fd, B:124:0x0200, B:126:0x0204, B:127:0x0207, B:129:0x020b, B:136:0x0216, B:137:0x0219, B:139:0x0223, B:141:0x0229, B:145:0x0238, B:148:0x024c, B:150:0x0251, B:152:0x0255, B:154:0x025a, B:172:0x02cc, B:174:0x02d0, B:157:0x0261, B:159:0x026a, B:160:0x026d, B:162:0x0271, B:163:0x0274, B:165:0x0278, B:166:0x027b, B:171:0x02ba), top: B:178:0x008f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void loadBannerAd(java.lang.String r12, com.ruite.ad.AdListPositionResponse r13, boolean r14, int r15) {
        /*
            Method dump skipped, instruction units count: 764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ruite.ad.banner.BannerADUtil.loadBannerAd(java.lang.String, com.ruite.ad.AdListPositionResponse, boolean, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        AdListPositionResponse adListPositionResponse = this.mAdListPositionResponse;
        if (adListPositionResponse != null) {
            loadBannerAd(adListPositionResponse.getAdpositioncode(), this.mAdListPositionResponse, true, 0);
            this.mHandler.postDelayed(this.pangleRunnable, this.mAdListPositionResponse.getDisplayinterval() * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadNextAd(String str, AdListPositionResponse adListPositionResponse, boolean z, int i) {
        AdListPositionResponse adListPositionResponse2 = this.mAdListPositionResponse;
        if (adListPositionResponse2 == null || adListPositionResponse2.getItem() == null || ((!z || this.mAdListPositionResponse.getItem().size() <= i) && (z || this.mAdListPositionResponse.getItem().size() <= i + 1))) {
            if (adListPositionResponse == null || !b.j.equals(adListPositionResponse.getAdresourceid()) || adListPositionResponse.getDisplayinterval() <= 0) {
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
        if (adListPositionResponse == null || !b.j.equals(adListPositionResponse.getAdresourceid()) || adListPositionResponse.getDisplayinterval() <= 0) {
            LinearLayout linearLayout3 = this.ll_ad_view;
            if (linearLayout3 != null) {
                linearLayout3.removeAllViews();
            }
            LinearLayout linearLayout4 = this.ll_ad_view;
            if (linearLayout4 != null) {
                linearLayout4.setPadding(0, 0, 0, 0);
            }
        }
    }

    public void initBannerAd(String str, AdListPositionResponse adListPositionResponse) {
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
        PAGBannerAd pAGBannerAd = this.pangleBanner;
        if (pAGBannerAd != null) {
            pAGBannerAd.destroy();
        }
        LinearLayout linearLayout = this.ll_ad_view;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.ll_ad_view = null;
        }
        AdView adView = this.adView;
        if (adView != null) {
            adView.destroy();
        }
        TUBannerView tUBannerView = this.mTopOnBannerView;
        if (tUBannerView != null) {
            tUBannerView.destroy();
        }
        this.mHandler.removeCallbacks(this.pangleRunnable);
    }

    public void setAutoRefreshEnabled(boolean z) {
        MaxAdView maxAdView = this.maxAdView;
        if (maxAdView != null) {
            if (z) {
                maxAdView.startAutoRefresh();
            } else {
                maxAdView.stopAutoRefresh();
            }
        }
        AdListPositionResponse adListPositionResponse = this.mAdListPositionResponse;
        if (adListPositionResponse == null || !b.j.equals(adListPositionResponse.getAdresourceid()) || this.mAdListPositionResponse.getDisplayinterval() <= 0) {
            return;
        }
        if (z) {
            this.mHandler.postDelayed(this.pangleRunnable, this.mAdListPositionResponse.getDisplayinterval() * 1000);
        } else {
            this.mHandler.removeCallbacks(this.pangleRunnable);
        }
    }

    public AdSize getAdSize(Activity activity) {
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int iWidth = displayMetrics.widthPixels;
        if (Build.VERSION.SDK_INT >= 30) {
            iWidth = activity.getWindowManager().getCurrentWindowMetrics().getBounds().width();
        }
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity, (int) (iWidth / displayMetrics.density));
    }

    public BannerADUtil(Activity activity, LinearLayout linearLayout, boolean z) {
        this.hasPadding = true;
        this.pangleString = b.j;
        this.applovinMaxString = "10";
        this.mHandler = new Handler(Looper.getMainLooper());
        this.pangleRunnable = new Runnable() { // from class: 丨LLi1丨丨.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                this.f19683ill.lambda$new$0();
            }
        };
        this.adMobString = "11";
        this.topOnString = "12";
        this.mContext = activity;
        this.ll_ad_view = linearLayout;
        this.hasPadding = z;
    }
}
