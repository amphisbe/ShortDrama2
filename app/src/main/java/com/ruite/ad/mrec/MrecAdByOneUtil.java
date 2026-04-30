package com.ruite.ad.mrec;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.ruite.ad.ADManage;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.utils.PangleAdInfoUtils;
import com.ruite.ad.utils.ScreenUtils;
import com.ruite.ad.utils.TopOnATAdInfoUtils;
import com.ruite.easyad.R;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.smartdigimkt.f3.b;
import com.thinkup.banner.api.TUBannerListener;
import com.thinkup.banner.api.TUBannerView;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class MrecAdByOneUtil {
    private static volatile MrecAdByOneUtil instance;
    private HashMap<String, MrecBean> firstMrecMap = new HashMap<>();
    private HashMap<String, MrecBean> secondMrecMap = new HashMap<>();
    private HashMap<String, Boolean> isLoading = new HashMap<>();
    private final String pangleString = b.j;
    private final String applovinMaxString = "10";
    private final String adMobString = "11";
    private final String topOnString = "12";

    public class I1I implements TUBannerListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29165IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ TUBannerView f29166ILil;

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

        public I1I(AdListPositionResponse adListPositionResponse, TUBannerView tUBannerView) {
            this.f29165IL1Iii = adListPositionResponse;
            this.f29166ILil = tUBannerView;
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerClose(TUAdInfo tUAdInfo) {
            TUBannerView tUBannerView = this.f29166ILil;
            if (tUBannerView == null || tUBannerView.getParent() == null) {
                return;
            }
            ((ViewGroup) this.f29166ILil.getParent()).removeView(this.f29166ILil);
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerFailed(AdError adError) {
            MrecAdByOneUtil.this.isLoading.put(this.f29165IL1Iii.getAdpositioncode(), Boolean.FALSE);
        }

        @Override // com.thinkup.banner.api.TUBannerListener
        public void onBannerLoaded() {
            MrecAdByOneUtil.this.isLoading.put(this.f29165IL1Iii.getAdpositioncode(), Boolean.FALSE);
            if (MrecAdByOneUtil.this.firstMrecMap.get(this.f29165IL1Iii.getAdpositioncode()) != null && !((MrecBean) MrecAdByOneUtil.this.firstMrecMap.get(this.f29165IL1Iii.getAdpositioncode())).isLoaded) {
                ((MrecBean) MrecAdByOneUtil.this.firstMrecMap.get(this.f29165IL1Iii.getAdpositioncode())).isLoaded = true;
            } else {
                if (MrecAdByOneUtil.this.secondMrecMap.get(this.f29165IL1Iii.getAdpositioncode()) == null || ((MrecBean) MrecAdByOneUtil.this.secondMrecMap.get(this.f29165IL1Iii.getAdpositioncode())).isLoaded) {
                    return;
                }
                ((MrecBean) MrecAdByOneUtil.this.secondMrecMap.get(this.f29165IL1Iii.getAdpositioncode())).isLoaded = true;
            }
        }
    }

    public class IL1Iii implements PAGBannerAdLoadCallback {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29168IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ MrecBean f29169ILil;

        /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecAdByOneUtil$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0686IL1Iii extends PAGBannerAdInteractionCallback {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ PAGBannerAd f13942ill;

            public C0686IL1Iii(PAGBannerAd pAGBannerAd) {
                this.f13942ill = pAGBannerAd;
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
                PAGRevenueInfo pAGRevenueInfo = this.f13942ill.getPAGRevenueInfo();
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
                        jSONObject.put("adCode", IL1Iii.this.f29168IL1Iii.getAdpositioncode());
                        jSONObject.put("adPositionClass", CreativeInfo.aF);
                        jSONObject.put("adgroupName", IL1Iii.this.f29168IL1Iii.adPositionName);
                        jSONObject.put("adunitId", IL1Iii.this.f29168IL1Iii.getAdrespositionid());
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

        public IL1Iii(AdListPositionResponse adListPositionResponse, MrecBean mrecBean) {
            this.f29168IL1Iii = adListPositionResponse;
            this.f29169ILil = mrecBean;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGBannerAd pAGBannerAd) {
            MrecAdByOneUtil.this.isLoading.put(this.f29168IL1Iii.getAdpositioncode(), Boolean.FALSE);
            MrecBean mrecBean = this.f29169ILil;
            mrecBean.pagBannerAd = pAGBannerAd;
            mrecBean.adView = pAGBannerAd.getBannerView();
            this.f29169ILil.isLoaded = true;
            pAGBannerAd.setAdInteractionCallback(new C0686IL1Iii(pAGBannerAd));
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        public void onError(PAGErrorModel pAGErrorModel) {
            MrecAdByOneUtil.this.isLoading.put(this.f29168IL1Iii.getAdpositioncode(), Boolean.FALSE);
        }
    }

    public class ILil implements TUAdRevenueListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29170IL1Iii;

        public ILil(AdListPositionResponse adListPositionResponse) {
            this.f29170IL1Iii = adListPositionResponse;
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
                    jSONObject.put("adCode", this.f29170IL1Iii.getAdpositioncode());
                    jSONObject.put("adPositionClass", CreativeInfo.aF);
                    jSONObject.put("adgroupName", this.f29170IL1Iii.adPositionName);
                    jSONObject.put("adunitId", this.f29170IL1Iii.getAdrespositionid());
                    jSONObject.put("impressionId", tUAdInfo.getPlacementId());
                    jSONObject.put("adType", "topon");
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecAdByOneUtil$I丨L, reason: invalid class name */
    public class IL implements MaxAdViewAdListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ AdListPositionResponse f13944ill;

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

        public IL(AdListPositionResponse adListPositionResponse) {
            this.f13944ill = adListPositionResponse;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            MrecAdByOneUtil.this.isLoading.put(this.f13944ill.getAdpositioncode(), Boolean.FALSE);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            MrecAdByOneUtil.this.isLoading.put(this.f13944ill.getAdpositioncode(), Boolean.FALSE);
            if (MrecAdByOneUtil.this.firstMrecMap.get(this.f13944ill.getAdpositioncode()) != null && !((MrecBean) MrecAdByOneUtil.this.firstMrecMap.get(this.f13944ill.getAdpositioncode())).isLoaded) {
                ((MrecBean) MrecAdByOneUtil.this.firstMrecMap.get(this.f13944ill.getAdpositioncode())).isLoaded = true;
            } else {
                if (MrecAdByOneUtil.this.secondMrecMap.get(this.f13944ill.getAdpositioncode()) == null || ((MrecBean) MrecAdByOneUtil.this.secondMrecMap.get(this.f13944ill.getAdpositioncode())).isLoaded) {
                    return;
                }
                ((MrecBean) MrecAdByOneUtil.this.secondMrecMap.get(this.f13944ill.getAdpositioncode())).isLoaded = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecAdByOneUtil$I丨iL, reason: invalid class name */
    public class IiL implements OnPaidEventListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ AdView f29173IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29174ILil;

        public IiL(AdView adView, AdListPositionResponse adListPositionResponse) {
            this.f29173IL1Iii = adView;
            this.f29174ILil = adListPositionResponse;
        }

        @Override // com.google.android.gms.ads.OnPaidEventListener
        public void onPaidEvent(AdValue adValue) {
            JSONObject jSONObject;
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject = new JSONObject(this.f29173IL1Iii.getResponseInfo().toString());
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                    jSONObject.put("parse_error", true);
                }
                jSONObject2.put("returnJson", jSONObject);
                jSONObject2.put("currency", adValue.getCurrencyCode());
                jSONObject2.put("publisherRevenue", adValue.getValueMicros());
                jSONObject2.put("networkName", this.f29173IL1Iii.getResponseInfo().getMediationAdapterClassName());
                jSONObject2.put("adCode", this.f29174ILil.getAdpositioncode());
                jSONObject2.put("adPositionClass", CreativeInfo.aF);
                jSONObject2.put("adgroupName", this.f29174ILil.adPositionName);
                jSONObject2.put("adunitId", this.f29174ILil.getAdrespositionid());
                jSONObject2.put("impressionId", this.f29173IL1Iii.getResponseInfo().getResponseId());
                jSONObject2.put("adType", "admob");
                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject2);
                ADManage.getInstance().getRewardListener().logAdmobAdRevenue(this.f29173IL1Iii.getAdUnitId(), this.f29173IL1Iii.getResponseInfo(), adValue, "banner");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecAdByOneUtil$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AdListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ AdListPositionResponse f13946ill;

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

        public iILLL1(AdListPositionResponse adListPositionResponse) {
            this.f13946ill = adListPositionResponse;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            MrecAdByOneUtil.this.isLoading.put(this.f13946ill.getAdpositioncode(), Boolean.FALSE);
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            MrecAdByOneUtil.this.isLoading.put(this.f13946ill.getAdpositioncode(), Boolean.FALSE);
            if (MrecAdByOneUtil.this.firstMrecMap.get(this.f13946ill.getAdpositioncode()) != null && !((MrecBean) MrecAdByOneUtil.this.firstMrecMap.get(this.f13946ill.getAdpositioncode())).isLoaded) {
                ((MrecBean) MrecAdByOneUtil.this.firstMrecMap.get(this.f13946ill.getAdpositioncode())).isLoaded = true;
            } else {
                if (MrecAdByOneUtil.this.secondMrecMap.get(this.f13946ill.getAdpositioncode()) == null || ((MrecBean) MrecAdByOneUtil.this.secondMrecMap.get(this.f13946ill.getAdpositioncode())).isLoaded) {
                    return;
                }
                ((MrecBean) MrecAdByOneUtil.this.secondMrecMap.get(this.f13946ill.getAdpositioncode())).isLoaded = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.mrec.MrecAdByOneUtil$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements MaxAdRevenueListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ AdListPositionResponse f13948ill;

        public lLi1LL(AdListPositionResponse adListPositionResponse) {
            this.f13948ill = adListPositionResponse;
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("returnJson", new JSONObject());
                jSONObject.put("currency", "USD");
                jSONObject.put("publisherRevenue", maxAd.getRevenue());
                jSONObject.put("networkName", maxAd.getNetworkName());
                jSONObject.put("adCode", this.f13948ill.getAdpositioncode());
                jSONObject.put("adPositionClass", CreativeInfo.aF);
                jSONObject.put("adgroupName", this.f13948ill.adPositionName);
                jSONObject.put("adunitId", this.f13948ill.getAdrespositionid());
                jSONObject.put("impressionId", maxAd.getCreativeId());
                jSONObject.put("adType", AppLovinMediationProvider.MAX);
                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                ADManage.getInstance().getRewardListener().logMaxAdRevenue(maxAd);
            } catch (JSONException unused) {
            }
        }
    }

    public void destroy() {
        HashMap<String, MrecBean> map = this.firstMrecMap;
        if (map != null) {
            Iterator<MrecBean> it = map.values().iterator();
            while (it.hasNext()) {
                destroyAd(it.next());
            }
            this.firstMrecMap.clear();
        }
        HashMap<String, MrecBean> map2 = this.secondMrecMap;
        if (map2 != null) {
            Iterator<MrecBean> it2 = map2.values().iterator();
            while (it2.hasNext()) {
                destroyAd(it2.next());
            }
            this.secondMrecMap.clear();
        }
    }

    private MaxAdView createMaxAdView(Context context, AdListPositionResponse adListPositionResponse) {
        MaxAdView maxAdView = new MaxAdView(adListPositionResponse.getAdrespositionid(), MaxAdFormat.MREC, context);
        maxAdView.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
        maxAdView.stopAutoRefresh();
        maxAdView.setListener(new IL(adListPositionResponse));
        maxAdView.setRevenueListener(new lLi1LL(adListPositionResponse));
        maxAdView.setLayoutParams(new FrameLayout.LayoutParams(AppLovinSdkUtils.dpToPx(context, 300), AppLovinSdkUtils.dpToPx(context, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION)));
        return maxAdView;
    }

    private PAGBannerRequest createPangleAdRequest(Context context, AdListPositionResponse adListPositionResponse) {
        return new PAGBannerRequest(context, PAGBannerSize.BANNER_W_300_H_250);
    }

    private TUBannerView createTopOnAdView(Context context, AdListPositionResponse adListPositionResponse) {
        TUBannerView tUBannerView = new TUBannerView(context);
        tUBannerView.setPlacementId(adListPositionResponse.getAdrespositionid());
        tUBannerView.setLayoutParams(new FrameLayout.LayoutParams(context.getResources().getDisplayMetrics().widthPixels, -2));
        tUBannerView.setAdRevenueListener(new ILil(adListPositionResponse));
        tUBannerView.setBannerAdListener(new I1I(adListPositionResponse, tUBannerView));
        HashMap map = new HashMap();
        map.put("key_width", Integer.valueOf(ScreenUtils.dip2px(context, 300.0f)));
        map.put("key_height", Integer.valueOf(ScreenUtils.dip2px(context, 250.0f)));
        tUBannerView.setLocalExtra(map);
        return tUBannerView;
    }

    private void destroyAd(MrecBean mrecBean) {
        View view;
        PAGBannerAd pAGBannerAd;
        View view2;
        View view3;
        if (mrecBean != null && (view3 = mrecBean.adView) != null && (view3 instanceof MaxAdView)) {
            ((MaxAdView) view3).destroy();
        }
        if (mrecBean != null && (view2 = mrecBean.adView) != null && (view2 instanceof AdView)) {
            ((AdView) view2).destroy();
        }
        if (mrecBean != null && (pAGBannerAd = mrecBean.pagBannerAd) != null) {
            pAGBannerAd.destroy();
        }
        if (mrecBean == null || (view = mrecBean.adView) == null || !(view instanceof TUBannerView)) {
            return;
        }
        ((TUBannerView) view).destroy();
    }

    public static MrecAdByOneUtil getInstance() {
        if (instance == null) {
            synchronized (MrecAdByOneUtil.class) {
                try {
                    if (instance == null) {
                        instance = new MrecAdByOneUtil();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private AdView createAdmobAdView(Context context, AdListPositionResponse adListPositionResponse) {
        AdSize inlineAdaptiveBannerAdSize = AdSize.getInlineAdaptiveBannerAdSize(AppLovinSdkUtils.pxToDp(context, context.getResources().getDimensionPixelSize(R.dimen.dp_300)), AppLovinSdkUtils.pxToDp(context, context.getResources().getDimensionPixelSize(R.dimen.dp_250)));
        AdView adView = new AdView(context.getApplicationContext());
        adView.setAdUnitId(adListPositionResponse.getAdrespositionid());
        adView.setAdSize(inlineAdaptiveBannerAdSize);
        new AdRequest.Builder().build();
        adView.setAdListener(new iILLL1(adListPositionResponse));
        adView.setOnPaidEventListener(new IiL(adView, adListPositionResponse));
        return adView;
    }

    private void loadAd(Context context, AdListPositionResponse adListPositionResponse, boolean z) {
        HashMap<String, MrecBean> map;
        MrecBean mrecBean;
        HashMap<String, MrecBean> map2;
        HashMap<String, MrecBean> map3;
        HashMap<String, MrecBean> map4;
        if ("10".equals(adListPositionResponse.getAdresourceid())) {
            if (AppLovinSdk.getInstance(context).isInitialized()) {
                String adpositioncode = adListPositionResponse.getAdpositioncode();
                if (z) {
                    map4 = this.firstMrecMap;
                } else {
                    map4 = this.secondMrecMap;
                }
                if (map4.get(adpositioncode) == null || map4.get(adpositioncode).adView == null) {
                    map4.put(adpositioncode, new MrecBean(createMaxAdView(context, adListPositionResponse)));
                }
                MrecBean mrecBean2 = map4.get(adpositioncode);
                if (mrecBean2 != null) {
                    View view = mrecBean2.adView;
                    if (view instanceof MaxAdView) {
                        mrecBean2.isLoaded = false;
                        ((MaxAdView) view).loadAd();
                        this.isLoading.put(adpositioncode, Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if ("11".equals(adListPositionResponse.getAdresourceid())) {
            String adpositioncode2 = adListPositionResponse.getAdpositioncode();
            if (z) {
                map3 = this.firstMrecMap;
            } else {
                map3 = this.secondMrecMap;
            }
            if (map3.get(adpositioncode2) == null || map3.get(adpositioncode2).adView == null) {
                map3.put(adpositioncode2, new MrecBean(createAdmobAdView(context, adListPositionResponse)));
            }
            MrecBean mrecBean3 = map3.get(adpositioncode2);
            if (mrecBean3 != null) {
                View view2 = mrecBean3.adView;
                if (view2 instanceof AdView) {
                    mrecBean3.isLoaded = false;
                    ((AdView) view2).loadAd(new AdRequest.Builder().build());
                    this.isLoading.put(adpositioncode2, Boolean.TRUE);
                    return;
                }
                return;
            }
            return;
        }
        if (b.j.equals(adListPositionResponse.getAdresourceid())) {
            String adpositioncode3 = adListPositionResponse.getAdpositioncode();
            if (z) {
                map2 = this.firstMrecMap;
            } else {
                map2 = this.secondMrecMap;
            }
            if (map2.get(adpositioncode3) == null || map2.get(adpositioncode3).pagBannerRequest == null) {
                map2.put(adpositioncode3, new MrecBean(null, createPangleAdRequest(context, adListPositionResponse)));
            }
            MrecBean mrecBean4 = map2.get(adpositioncode3);
            if (mrecBean4 != null && mrecBean4.pagBannerRequest != null) {
                mrecBean4.isLoaded = false;
                PAGBannerAd.loadAd(adListPositionResponse.getAdrespositionid(), mrecBean4.pagBannerRequest, new IL1Iii(adListPositionResponse, mrecBean4));
                this.isLoading.put(adpositioncode3, Boolean.TRUE);
                return;
            }
            return;
        }
        if ("12".equals(adListPositionResponse.getAdresourceid())) {
            String adpositioncode4 = adListPositionResponse.getAdpositioncode();
            if (z) {
                map = this.firstMrecMap;
            } else {
                map = this.secondMrecMap;
            }
            if (map.get(adpositioncode4) != null && map.get(adpositioncode4).adView != null && (mrecBean = map.get(adpositioncode4)) != null) {
                View view3 = mrecBean.adView;
                if (view3 instanceof TUBannerView) {
                    ((TUBannerView) view3).destroy();
                }
            }
            map.put(adpositioncode4, new MrecBean(createTopOnAdView(context, adListPositionResponse)));
            MrecBean mrecBean5 = map.get(adpositioncode4);
            if (mrecBean5 != null) {
                View view4 = mrecBean5.adView;
                if (view4 instanceof TUBannerView) {
                    mrecBean5.isLoaded = false;
                    ((TUBannerView) view4).loadAd();
                    this.isLoading.put(adpositioncode4, Boolean.TRUE);
                }
            }
        }
    }

    public View getMrecAds(Context context, String str) {
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
        if (adListPositionResponse == null) {
            return null;
        }
        if (this.firstMrecMap.get(str) != null && this.firstMrecMap.get(str).adView != null && this.firstMrecMap.get(str).isLoaded) {
            return this.firstMrecMap.get(str).adView;
        }
        if (this.isLoading.get(str) == null || (this.isLoading.get(str) != null && !this.isLoading.get(str).booleanValue())) {
            loadAd(context, adListPositionResponse, true);
        }
        return null;
    }

    public View getShowNativeAds(Context context, String str) {
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
        if (adListPositionResponse == null) {
            return null;
        }
        if (this.firstMrecMap.get(str) != null && this.firstMrecMap.get(str).adView != null && this.firstMrecMap.get(str).isLoaded) {
            MrecBean mrecBean = this.firstMrecMap.get(str);
            if (this.secondMrecMap.get(str) != null && this.secondMrecMap.get(str).adView != null && this.secondMrecMap.get(str).isLoaded) {
                this.firstMrecMap.put(str, this.secondMrecMap.get(str));
                mrecBean.isLoaded = false;
                this.secondMrecMap.put(str, mrecBean);
                if (this.isLoading.get(str) == null || (this.isLoading.get(str) != null && !this.isLoading.get(str).booleanValue())) {
                    loadAd(context, adListPositionResponse, false);
                }
            } else if (this.isLoading.get(str) == null || (this.isLoading.get(str) != null && !this.isLoading.get(str).booleanValue())) {
                loadAd(context, adListPositionResponse, false);
            }
            return this.firstMrecMap.get(str).adView;
        }
        if (this.isLoading.get(str) == null || (this.isLoading.get(str) != null && !this.isLoading.get(str).booleanValue())) {
            loadAd(context, adListPositionResponse, true);
        }
        return null;
    }

    public void destroy(String str) {
        destroyAd(this.firstMrecMap.get(str));
        destroyAd(this.secondMrecMap.get(str));
        this.firstMrecMap.remove(str);
        this.secondMrecMap.remove(str);
    }
}
