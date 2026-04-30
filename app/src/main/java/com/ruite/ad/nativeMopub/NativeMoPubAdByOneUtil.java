package com.ruite.ad.nativeMopub;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.ruite.ad.ADManage;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.nativeMopub.NativeTemplateStyle;
import com.ruite.ad.utils.TopOnATAdInfoUtils;
import com.ruite.easyad.R;
import com.smartdigimkt.f3.b;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import com.thinkup.nativead.api.TUNative;
import com.thinkup.nativead.api.TUNativeNetworkListener;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class NativeMoPubAdByOneUtil {
    private static HashMap<String, MaxNative> nativeBannerAdHashMap = new HashMap<>();
    private static HashMap<String, Long> lastRequestTimeHashMap = new HashMap<>();
    private static HashMap<String, Boolean> isLoadAdHashMap = new HashMap<>();
    private static HashMap<String, MaxNative> nativeMaxHashMap = new HashMap<>();
    private HashMap<String, MaxNativeAdLoader> nativeAdLoaderHashMap = new HashMap<>();
    private HashMap<String, AdLoader> admobNativeAdLoaderHashMap = new HashMap<>();
    private HashMap<String, TUNative> topOnATNativeLoaderHashMap = new HashMap<>();
    private final String applovinMaxString = "10";
    private final String pangleString = b.j;
    private final String adMobString = "11";
    private final String topOnString = "12";

    public class I1I implements NativeAd.OnNativeAdLoadedListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f13972ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ AdListPositionResponse f13973;

        public class IL1Iii implements OnPaidEventListener {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ NativeAd f29185IL1Iii;

            public IL1Iii(NativeAd nativeAd) {
                this.f29185IL1Iii = nativeAd;
            }

            @Override // com.google.android.gms.ads.OnPaidEventListener
            public void onPaidEvent(AdValue adValue) {
                JSONObject jSONObject;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject = new JSONObject(this.f29185IL1Iii.getResponseInfo().toString());
                    } catch (Exception unused) {
                        jSONObject = new JSONObject();
                        jSONObject.put("parse_error", true);
                    }
                    jSONObject2.put("returnJson", jSONObject);
                    jSONObject2.put("currency", adValue.getCurrencyCode());
                    jSONObject2.put("publisherRevenue", adValue.getValueMicros());
                    jSONObject2.put("networkName", this.f29185IL1Iii.getResponseInfo().getMediationAdapterClassName());
                    jSONObject2.put("adCode", I1I.this.f13973.getAdpositioncode());
                    jSONObject2.put("adPositionClass", "news_feed");
                    jSONObject2.put("adgroupName", I1I.this.f13973.adPositionName);
                    jSONObject2.put("adunitId", I1I.this.f13973.getAdrespositionid());
                    jSONObject2.put("impressionId", this.f29185IL1Iii.getResponseInfo().getResponseId());
                    jSONObject2.put("adType", "admob");
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject2);
                    ADManage.getInstance().getRewardListener().logAdmobAdRevenue(I1I.this.f13973.getAdrespositionid(), this.f29185IL1Iii.getResponseInfo(), adValue, "native");
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        public I1I(String str, AdListPositionResponse adListPositionResponse) {
            this.f13972ill = str;
            this.f13973 = adListPositionResponse;
        }

        @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
        public void onNativeAdLoaded(NativeAd nativeAd) {
            MaxNative maxNative = new MaxNative(nativeAd);
            if (NativeMoPubAdByOneUtil.nativeBannerAdHashMap.get(this.f13972ill) == null) {
                NativeMoPubAdByOneUtil.nativeBannerAdHashMap.put(this.f13972ill, maxNative);
            } else {
                NativeMoPubAdByOneUtil.nativeMaxHashMap.put(this.f13972ill, maxNative);
            }
            NativeMoPubAdByOneUtil.isLoadAdHashMap.put(this.f13972ill, Boolean.FALSE);
            NativeMoPubAdByOneUtil.lastRequestTimeHashMap.put(this.f13972ill, Long.valueOf(System.currentTimeMillis()));
            nativeAd.setOnPaidEventListener(new IL1Iii(nativeAd));
        }
    }

    public class IL1Iii implements TUNativeNetworkListener {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ String f29187I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ TUNative f29188IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29189ILil;

        /* JADX INFO: renamed from: com.ruite.ad.nativeMopub.NativeMoPubAdByOneUtil$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0688IL1Iii implements TUAdRevenueListener {
            public C0688IL1Iii() {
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
                        jSONObject.put("adCode", IL1Iii.this.f29189ILil.getAdpositioncode());
                        jSONObject.put("adPositionClass", "news_feed");
                        jSONObject.put("adgroupName", IL1Iii.this.f29189ILil.adPositionName);
                        jSONObject.put("adunitId", IL1Iii.this.f29189ILil.getAdrespositionid());
                        jSONObject.put("impressionId", tUAdInfo.getPlacementId());
                        jSONObject.put("adType", "topon");
                        ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
            }
        }

        public IL1Iii(TUNative tUNative, AdListPositionResponse adListPositionResponse, String str) {
            this.f29188IL1Iii = tUNative;
            this.f29189ILil = adListPositionResponse;
            this.f29187I1I = str;
        }

        @Override // com.thinkup.nativead.api.TUNativeNetworkListener
        public void onNativeAdLoaded() {
            if (!this.f29188IL1Iii.checkAdStatus().isReady()) {
                NativeMoPubAdByOneUtil.isLoadAdHashMap.put(this.f29187I1I, Boolean.FALSE);
                return;
            }
            com.thinkup.nativead.api.NativeAd nativeAd = this.f29188IL1Iii.getNativeAd();
            nativeAd.setAdRevenueListener(new C0688IL1Iii());
            MaxNative maxNative = new MaxNative(nativeAd);
            if (NativeMoPubAdByOneUtil.nativeBannerAdHashMap.get(this.f29187I1I) == null) {
                NativeMoPubAdByOneUtil.nativeBannerAdHashMap.put(this.f29187I1I, maxNative);
            } else {
                NativeMoPubAdByOneUtil.nativeMaxHashMap.put(this.f29187I1I, maxNative);
            }
            NativeMoPubAdByOneUtil.isLoadAdHashMap.put(this.f29187I1I, Boolean.FALSE);
            NativeMoPubAdByOneUtil.lastRequestTimeHashMap.put(this.f29187I1I, Long.valueOf(System.currentTimeMillis()));
        }

        @Override // com.thinkup.nativead.api.TUNativeNetworkListener
        public void onNativeAdLoadFail(AdError adError) {
            NativeMoPubAdByOneUtil.isLoadAdHashMap.put(this.f29187I1I, Boolean.FALSE);
        }
    }

    public class ILil extends AdListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f13975ill;

        public ILil(String str) {
            this.f13975ill = str;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
            super.onAdClicked();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            NativeMoPubAdByOneUtil.isLoadAdHashMap.put(this.f13975ill, Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.nativeMopub.NativeMoPubAdByOneUtil$I丨L, reason: invalid class name */
    public class IL extends MaxNativeAdListener {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ String f13977L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ MaxNativeAdLoader f13979ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ AdListPositionResponse f13980;

        /* JADX INFO: renamed from: com.ruite.ad.nativeMopub.NativeMoPubAdByOneUtil$I丨L$IL1Iii */
        public class IL1Iii implements MaxAdRevenueListener {
            public IL1Iii() {
            }

            @Override // com.applovin.mediation.MaxAdRevenueListener
            public void onAdRevenuePaid(MaxAd maxAd) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("returnJson", new JSONObject());
                    jSONObject.put("currency", "USD");
                    jSONObject.put("publisherRevenue", maxAd.getRevenue());
                    jSONObject.put("networkName", maxAd.getNetworkName());
                    jSONObject.put("adCode", IL.this.f13980.getAdpositioncode());
                    jSONObject.put("adPositionClass", "news_feed");
                    jSONObject.put("adgroupName", IL.this.f13980.adPositionName);
                    jSONObject.put("adunitId", IL.this.f13980.getAdrespositionid());
                    jSONObject.put("impressionId", maxAd.getCreativeId());
                    jSONObject.put("adType", AppLovinMediationProvider.MAX);
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                    ADManage.getInstance().getRewardListener().logMaxAdRevenue(maxAd);
                } catch (JSONException unused) {
                }
            }
        }

        public IL(MaxNativeAdLoader maxNativeAdLoader, AdListPositionResponse adListPositionResponse, String str) {
            this.f13979ill = maxNativeAdLoader;
            this.f13980 = adListPositionResponse;
            this.f13977L11 = str;
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            super.onNativeAdLoadFailed(str, maxError);
            NativeMoPubAdByOneUtil.isLoadAdHashMap.put(this.f13977L11, Boolean.FALSE);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            super.onNativeAdLoaded(maxNativeAdView, maxAd);
            this.f13979ill.setRevenueListener(new IL1Iii());
            MaxNative maxNative = new MaxNative(this.f13979ill, maxNativeAdView, maxAd);
            if (NativeMoPubAdByOneUtil.nativeBannerAdHashMap.get(this.f13977L11) == null) {
                NativeMoPubAdByOneUtil.nativeBannerAdHashMap.put(this.f13977L11, maxNative);
            } else {
                NativeMoPubAdByOneUtil.nativeMaxHashMap.put(this.f13977L11, maxNative);
            }
            NativeMoPubAdByOneUtil.isLoadAdHashMap.put(this.f13977L11, Boolean.FALSE);
            NativeMoPubAdByOneUtil.lastRequestTimeHashMap.put(this.f13977L11, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.nativeMopub.NativeMoPubAdByOneUtil$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements PAGNativeAdLoadCallback {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f29191IL1Iii;

        public lLi1LL(String str) {
            this.f29191IL1Iii = str;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGNativeAd pAGNativeAd) {
            MaxNative maxNative = new MaxNative(pAGNativeAd);
            if (NativeMoPubAdByOneUtil.nativeBannerAdHashMap.get(this.f29191IL1Iii) == null) {
                NativeMoPubAdByOneUtil.nativeBannerAdHashMap.put(this.f29191IL1Iii, maxNative);
            } else {
                NativeMoPubAdByOneUtil.nativeMaxHashMap.put(this.f29191IL1Iii, maxNative);
            }
            NativeMoPubAdByOneUtil.isLoadAdHashMap.put(this.f29191IL1Iii, Boolean.FALSE);
            NativeMoPubAdByOneUtil.lastRequestTimeHashMap.put(this.f29191IL1Iii, Long.valueOf(System.currentTimeMillis()));
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        public void onError(PAGErrorModel pAGErrorModel) {
            NativeMoPubAdByOneUtil.isLoadAdHashMap.put(this.f29191IL1Iii, Boolean.FALSE);
        }
    }

    public void destroy() {
        NativeAd nativeAd;
        MaxNativeAdLoader maxNativeAdLoader;
        NativeAd nativeAd2;
        MaxNativeAdLoader maxNativeAdLoader2;
        HashMap<String, MaxNative> map = nativeBannerAdHashMap;
        if (map != null) {
            for (MaxNative maxNative : map.values()) {
                if (maxNative != null && (maxNativeAdLoader2 = maxNative.adLoader) != null) {
                    MaxAd maxAd = maxNative.maxAd;
                    if (maxAd != null) {
                        maxNativeAdLoader2.destroy(maxAd);
                    } else {
                        maxNativeAdLoader2.destroy();
                    }
                    MaxNativeAdView maxNativeAdView = maxNative.adView;
                    if (maxNativeAdView != null) {
                        maxNativeAdView.removeAllViews();
                    }
                    maxNative.adView = null;
                    maxNative.maxAd = null;
                    maxNative.adLoader = null;
                }
                if (maxNative != null && (nativeAd2 = maxNative.admobNativeAd) != null) {
                    nativeAd2.destroy();
                }
            }
            nativeBannerAdHashMap.clear();
        }
        HashMap<String, MaxNative> map2 = nativeMaxHashMap;
        if (map2 != null) {
            for (MaxNative maxNative2 : map2.values()) {
                if (maxNative2 != null && (maxNativeAdLoader = maxNative2.adLoader) != null) {
                    MaxAd maxAd2 = maxNative2.maxAd;
                    if (maxAd2 != null) {
                        maxNativeAdLoader.destroy(maxAd2);
                    } else {
                        maxNativeAdLoader.destroy();
                    }
                    MaxNativeAdView maxNativeAdView2 = maxNative2.adView;
                    if (maxNativeAdView2 != null) {
                        maxNativeAdView2.removeAllViews();
                    }
                    maxNative2.adView = null;
                    maxNative2.maxAd = null;
                    maxNative2.adLoader = null;
                }
                if (maxNative2 != null && (nativeAd = maxNative2.admobNativeAd) != null) {
                    nativeAd.destroy();
                }
            }
            nativeMaxHashMap.clear();
        }
    }

    public void loadNativeAd(Context context, String str) {
        loadNativeAd(context, ADUtil.getAdListPositionResponse(str));
    }

    private MaxNativeAdView createNativeAdView(Context context) {
        return new MaxNativeAdView(new MaxNativeAdViewBinder.Builder(R.layout.item_native_ad_applovin_max).setTitleTextViewId(R.id.native_title).setBodyTextViewId(R.id.native_text).setAdvertiserTextViewId(R.id.advertiser_textView).setIconImageViewId(R.id.native_icon_image).setMediaContentViewGroupId(R.id.native_main_image).setOptionsContentViewGroupId(R.id.ad_options_view).setCallToActionButtonId(R.id.native_cta).build(), context);
    }

    private MaxNativeAdView createNativeAdViewDialog(Context context) {
        return new MaxNativeAdView(new MaxNativeAdViewBinder.Builder(R.layout.item_native_ad_applovin_dialog_max).setTitleTextViewId(R.id.native_title).setBodyTextViewId(R.id.native_text).setAdvertiserTextViewId(R.id.advertiser_textView).setIconImageViewId(R.id.native_icon_image).setMediaContentViewGroupId(R.id.native_main_image).setOptionsContentViewGroupId(R.id.ad_options_view).setCallToActionButtonId(R.id.native_cta).build(), context);
    }

    public static NativeMoPubAdByOneUtil getInstance() {
        NativeMoPubAdByOneUtil nativeMoPubAdByOneUtil;
        synchronized (NativeMoPubAdByOneUtil.class) {
            nativeMoPubAdByOneUtil = new NativeMoPubAdByOneUtil();
        }
        return nativeMoPubAdByOneUtil;
    }

    private void loadAdmobNativeAD(Context context, AdListPositionResponse adListPositionResponse) {
        if (adListPositionResponse == null) {
            return;
        }
        String adpositioncode = adListPositionResponse.getAdpositioncode();
        if (this.admobNativeAdLoaderHashMap.isEmpty() || this.admobNativeAdLoaderHashMap.get(adpositioncode) == null) {
            this.admobNativeAdLoaderHashMap.put(adpositioncode, new AdLoader.Builder(context.getApplicationContext(), adListPositionResponse.getAdrespositionid()).forNativeAd(new I1I(adpositioncode, adListPositionResponse)).withAdListener(new ILil(adpositioncode)).withNativeAdOptions(new NativeAdOptions.Builder().build()).build());
        }
        this.admobNativeAdLoaderHashMap.get(adpositioncode).loadAd(new AdRequest.Builder().build());
        isLoadAdHashMap.put(adpositioncode, Boolean.TRUE);
    }

    private void loadTopOnNativeAD(Context context, AdListPositionResponse adListPositionResponse) {
        if (adListPositionResponse == null) {
            return;
        }
        String adpositioncode = adListPositionResponse.getAdpositioncode();
        if (this.topOnATNativeLoaderHashMap.isEmpty() || this.topOnATNativeLoaderHashMap.get(adpositioncode) == null) {
            TUNative tUNative = new TUNative(context, adListPositionResponse.getAdrespositionid(), null);
            tUNative.setAdListener(new IL1Iii(tUNative, adListPositionResponse, adpositioncode));
            this.topOnATNativeLoaderHashMap.put(adpositioncode, tUNative);
        }
        this.topOnATNativeLoaderHashMap.get(adpositioncode).makeAdRequest();
        isLoadAdHashMap.put(adpositioncode, Boolean.TRUE);
    }

    public void loadPangleNativeAD(Context context, AdListPositionResponse adListPositionResponse) {
        if (adListPositionResponse == null) {
            return;
        }
        String adpositioncode = adListPositionResponse.getAdpositioncode();
        PAGNativeAd.loadAd(adListPositionResponse.getAdrespositionid(), new PAGNativeRequest(context), new lLi1LL(adpositioncode));
        isLoadAdHashMap.put(adpositioncode, Boolean.TRUE);
    }

    private void loadNativeAd(Context context, AdListPositionResponse adListPositionResponse) {
        if (adListPositionResponse != null) {
            String enableflag = adListPositionResponse.getEnableflag();
            if (TextUtils.isEmpty(enableflag) || !enableflag.equals("1") || TextUtils.isEmpty(adListPositionResponse.getAdresourceid())) {
                return;
            }
            if (adListPositionResponse.getAdresourceid().equals("10")) {
                loadMAXNativeAD(context, adListPositionResponse);
                return;
            }
            if (adListPositionResponse.getAdresourceid().equals(b.j)) {
                loadPangleNativeAD(context, adListPositionResponse);
            } else if (adListPositionResponse.getAdresourceid().equals("11")) {
                loadAdmobNativeAD(context, adListPositionResponse);
            } else if (adListPositionResponse.getAdresourceid().equals("12")) {
                loadTopOnNativeAD(context, adListPositionResponse);
            }
        }
    }

    public View getAdmobNativeView(Activity activity, NativeAd nativeAd, Boolean bool) {
        int i;
        LayoutInflater layoutInflater = activity.getLayoutInflater();
        if (bool.booleanValue()) {
            i = R.layout.item_native_ad_dialog_layout;
        } else {
            i = R.layout.item_native_ad_layout;
        }
        View viewInflate = layoutInflater.inflate(i, (ViewGroup) null);
        NativeTemplateStyle nativeTemplateStyleBuild = new NativeTemplateStyle.Builder().build();
        TemplateView templateView = (TemplateView) viewInflate.findViewById(R.id.tmy_template);
        templateView.setStyles(nativeTemplateStyleBuild);
        templateView.setNativeAd(nativeAd);
        return viewInflate;
    }

    public MaxNative getNativeAds(Context context, String str) {
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
        MaxNative maxNative = null;
        if (adListPositionResponse == null) {
            return null;
        }
        if (!nativeBannerAdHashMap.isEmpty()) {
            maxNative = nativeBannerAdHashMap.get(str);
        }
        boolean zBooleanValue = false;
        if (!isLoadAdHashMap.isEmpty() && isLoadAdHashMap.get(str) != null) {
            zBooleanValue = isLoadAdHashMap.get(str).booleanValue();
        }
        if (!zBooleanValue) {
            if (maxNative == null) {
                loadNativeAd(context.getApplicationContext(), adListPositionResponse);
                return maxNative;
            }
            MaxAd maxAd = maxNative.maxAd;
            if (maxAd != null && maxAd.getNativeAd() != null && maxNative.maxAd.getNativeAd().isExpired()) {
                loadNativeAd(context.getApplicationContext(), adListPositionResponse);
            }
        }
        return maxNative;
    }

    public MaxNative getShowNativeAds(Context context, String str) {
        MaxNative maxNative;
        MaxNative maxNative2;
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
        if (adListPositionResponse == null) {
            return null;
        }
        if (nativeBannerAdHashMap.isEmpty()) {
            maxNative = null;
        } else {
            maxNative = nativeBannerAdHashMap.get(str);
        }
        boolean zBooleanValue = false;
        if (!isLoadAdHashMap.isEmpty() && isLoadAdHashMap.get(str) != null) {
            zBooleanValue = isLoadAdHashMap.get(str).booleanValue();
        }
        if (maxNative != null) {
            if (!zBooleanValue) {
                if (nativeMaxHashMap.isEmpty()) {
                    maxNative2 = null;
                } else {
                    maxNative2 = nativeMaxHashMap.get(str);
                }
                if (maxNative2 != null) {
                    MaxNativeAdLoader maxNativeAdLoader = maxNative.adLoader;
                    if (maxNativeAdLoader != null) {
                        MaxAd maxAd = maxNative.maxAd;
                        if (maxAd != null) {
                            maxNativeAdLoader.destroy(maxAd);
                        } else {
                            maxNativeAdLoader.destroy();
                        }
                    }
                    MaxNativeAdView maxNativeAdView = maxNative.adView;
                    if (maxNativeAdView != null) {
                        maxNativeAdView.removeAllViews();
                        if (maxNative.adView.getParent() != null && (maxNative.adView.getParent() instanceof ViewGroup)) {
                            ((ViewGroup) maxNative.adView.getParent()).setVisibility(4);
                        }
                        maxNative.adView = null;
                    }
                    maxNative.maxAd = null;
                    maxNative.adLoader = null;
                    PAGNativeAd pAGNativeAd = maxNative.pagNativeAd;
                    if (pAGNativeAd != null) {
                        pAGNativeAd.unregisterView();
                        maxNative.pagNativeAd = null;
                    }
                    NativeAd nativeAd = maxNative.admobNativeAd;
                    if (nativeAd != null) {
                        nativeAd.destroy();
                    }
                    com.thinkup.nativead.api.NativeAd nativeAd2 = maxNative.topOnNativeAd;
                    if (nativeAd2 != null) {
                        nativeAd2.destory();
                    }
                    nativeBannerAdHashMap.put(str, maxNative2);
                    nativeMaxHashMap.put(str, null);
                    maxNative = maxNative2;
                }
                loadNativeAd(context, adListPositionResponse);
            }
            return maxNative;
        }
        if (!zBooleanValue) {
            loadNativeAd(context, adListPositionResponse);
        }
        return null;
    }

    public void loadMAXNativeAD(Context context, AdListPositionResponse adListPositionResponse) {
        if (!AppLovinSdk.getInstance(context).isInitialized() || adListPositionResponse == null) {
            return;
        }
        String adpositioncode = adListPositionResponse.getAdpositioncode();
        if (this.nativeAdLoaderHashMap.isEmpty() || this.nativeAdLoaderHashMap.get(adpositioncode) == null) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(adListPositionResponse.getAdrespositionid(), context.getApplicationContext());
            maxNativeAdLoader.setNativeAdListener(new IL(maxNativeAdLoader, adListPositionResponse, adpositioncode));
            this.nativeAdLoaderHashMap.put(adpositioncode, maxNativeAdLoader);
        }
        if (!GoogleADConstant.POPUP_BELOW_NATIVE.equals(adListPositionResponse.getAdpositioncode()) && !GoogleADConstant.NOVEL_POPUP_BELOW_NATIVE.equals(adListPositionResponse.getAdpositioncode()) && !GoogleADConstant.SHORT_PLAY_POPUP_BELOW_NATIVE.equals(adListPositionResponse.getAdpositioncode()) && !GoogleADConstant.OTHER_POPUP_BELOW_NATIVE.equals(adListPositionResponse.getAdpositioncode())) {
            this.nativeAdLoaderHashMap.get(adpositioncode).loadAd(createNativeAdView(context));
        } else {
            this.nativeAdLoaderHashMap.get(adpositioncode).loadAd(createNativeAdViewDialog(context));
        }
        isLoadAdHashMap.put(adpositioncode, Boolean.TRUE);
    }

    public void destroy(String str) {
        PAGNativeAd pAGNativeAd;
        NativeAd nativeAd;
        MaxNativeAdLoader maxNativeAdLoader;
        PAGNativeAd pAGNativeAd2;
        NativeAd nativeAd2;
        MaxNativeAdLoader maxNativeAdLoader2;
        HashMap<String, MaxNative> map = nativeBannerAdHashMap;
        if (map != null && map.get(str) != null) {
            MaxNative maxNative = nativeBannerAdHashMap.get(str);
            if (maxNative != null && (maxNativeAdLoader2 = maxNative.adLoader) != null) {
                MaxAd maxAd = maxNative.maxAd;
                if (maxAd != null) {
                    maxNativeAdLoader2.destroy(maxAd);
                } else {
                    maxNativeAdLoader2.destroy();
                }
                MaxNativeAdView maxNativeAdView = maxNative.adView;
                if (maxNativeAdView != null) {
                    maxNativeAdView.removeAllViews();
                }
                maxNative.adView = null;
                maxNative.maxAd = null;
                maxNative.adLoader = null;
            }
            if (maxNative != null && (nativeAd2 = maxNative.admobNativeAd) != null) {
                nativeAd2.destroy();
            }
            if (maxNative != null && (pAGNativeAd2 = maxNative.pagNativeAd) != null) {
                pAGNativeAd2.unregisterView();
            }
            nativeBannerAdHashMap.remove(str);
        }
        HashMap<String, MaxNative> map2 = nativeMaxHashMap;
        if (map2 != null && map2.get(str) != null) {
            MaxNative maxNative2 = nativeMaxHashMap.get(str);
            if (maxNative2 != null && (maxNativeAdLoader = maxNative2.adLoader) != null) {
                MaxAd maxAd2 = maxNative2.maxAd;
                if (maxAd2 != null) {
                    maxNativeAdLoader.destroy(maxAd2);
                } else {
                    maxNativeAdLoader.destroy();
                }
                MaxNativeAdView maxNativeAdView2 = maxNative2.adView;
                if (maxNativeAdView2 != null) {
                    maxNativeAdView2.removeAllViews();
                }
                maxNative2.adView = null;
                maxNative2.maxAd = null;
                maxNative2.adLoader = null;
            }
            if (maxNative2 != null && (nativeAd = maxNative2.admobNativeAd) != null) {
                nativeAd.destroy();
            }
            if (maxNative2 != null && (pAGNativeAd = maxNative2.pagNativeAd) != null) {
                pAGNativeAd.unregisterView();
            }
            nativeMaxHashMap.remove(str);
        }
        HashMap<String, Boolean> map3 = isLoadAdHashMap;
        if (map3 != null && map3.get(str) != null) {
            isLoadAdHashMap.remove(str);
        }
        HashMap<String, Long> map4 = lastRequestTimeHashMap;
        if (map4 == null || map4.get(str) == null) {
            return;
        }
        lastRequestTimeHashMap.remove(str);
    }
}
