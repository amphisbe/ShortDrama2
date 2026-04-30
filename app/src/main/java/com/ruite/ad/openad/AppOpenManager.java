package com.ruite.ad.openad;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.ruite.ad.ADManage;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.openad.AppOpenManager;
import com.ruite.ad.reward.RewardListener;
import com.ruite.ad.utils.TopOnATAdInfoUtils;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import com.thinkup.core.common.om.n;
import com.thinkup.splashad.api.TUSplashAd;
import com.thinkup.splashad.api.TUSplashAdEZListener;
import com.thinkup.splashad.api.TUSplashAdExtraInfo;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0014H\u0002J\u0018\u0010\"\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0014H\u0002J\u0006\u0010#\u001a\u00020\rJ\u0016\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020 J\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010*\u001a\u00020 J\u0010\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u0018H\u0002J\b\u0010-\u001a\u00020\rH\u0002J\b\u0010.\u001a\u00020 H\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/ruite/ad/openad/AppOpenManager;", "Landroidx/lifecycle/LifecycleObserver;", AdminPermission.CONTEXT, "Landroid/content/Context;", "adPosition", "", "adCallback", "Lcom/ruite/ad/openad/AdCallback;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/ruite/ad/openad/AdCallback;)V", "appOpenAd", "Lcom/applovin/mediation/ads/MaxAppOpenAd;", "isLoading", "", "isLoadEnd", "applovinMaxString", "adMobString", "topOnString", "adPlatFrom", "requestAdListPositionResponse", "Lcom/ruite/ad/AdListPositionResponse;", "appOpenAdAdMob", "Lcom/google/android/gms/ads/appopen/AppOpenAd;", "loadTime", "", "getLoadTime", "()J", "setLoadTime", "(J)V", "splashAd", "Lcom/thinkup/splashad/api/TUSplashAd;", "loadTopOnOpenAd", "", "adListPositionResponse", "loadAdmobOpenAd", "isReady", "showAd", "activity", "Landroid/app/Activity;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "loadAd", "destroyAd", "wasLoadTimeLessThanNHoursAgo", "numHours", "isAdmobAvailable", "onStart", "easyad_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppOpenManager implements LifecycleObserver {

    @Nullable
    private AdCallback adCallback;

    @NotNull
    private final String adMobString;

    @NotNull
    private String adPlatFrom;

    @Nullable
    private MaxAppOpenAd appOpenAd;

    @Nullable
    private AppOpenAd appOpenAdAdMob;

    @NotNull
    private final String applovinMaxString;

    @Nullable
    private Context context;
    private boolean isLoadEnd;
    private boolean isLoading;
    private long loadTime;

    @Nullable
    private AdListPositionResponse requestAdListPositionResponse;

    @Nullable
    private TUSplashAd splashAd;

    @NotNull
    private final String topOnString;

    /* JADX INFO: renamed from: com.ruite.ad.openad.AppOpenManager$loadAdmobOpenAd$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/ruite/ad/openad/AppOpenManager$loadAdmobOpenAd$1", "Lcom/google/android/gms/ads/appopen/AppOpenAd$AppOpenAdLoadCallback;", "onAdLoaded", "", "ad", "Lcom/google/android/gms/ads/appopen/AppOpenAd;", "onAdFailedToLoad", "loadAdError", "Lcom/google/android/gms/ads/LoadAdError;", "easyad_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends AppOpenAd.AppOpenAdLoadCallback {
        final /* synthetic */ AdListPositionResponse $adListPositionResponse;
        final /* synthetic */ Context $context;

        public AnonymousClass1(Context context, AdListPositionResponse adListPositionResponse) {
            this.$context = context;
            this.$adListPositionResponse = adListPositionResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAdLoaded$lambda$1(AppOpenManager appOpenManager, AdValue adValue) {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(adValue, "adValue");
            try {
                if (appOpenManager.appOpenAdAdMob != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        AppOpenAd appOpenAd = appOpenManager.appOpenAdAdMob;
                        Intrinsics.checkNotNull(appOpenAd);
                        jSONObject = new JSONObject(appOpenAd.getResponseInfo().toString());
                    } catch (Exception unused) {
                        jSONObject = new JSONObject();
                        jSONObject.put("parse_error", true);
                    }
                    jSONObject2.put("returnJson", jSONObject);
                    jSONObject2.put("currency", adValue.getCurrencyCode());
                    jSONObject2.put("publisherRevenue", adValue.getValueMicros());
                    AppOpenAd appOpenAd2 = appOpenManager.appOpenAdAdMob;
                    Intrinsics.checkNotNull(appOpenAd2);
                    jSONObject2.put("networkName", appOpenAd2.getResponseInfo().getMediationAdapterClassName());
                    AdListPositionResponse adListPositionResponse = appOpenManager.requestAdListPositionResponse;
                    jSONObject2.put("adCode", adListPositionResponse != null ? adListPositionResponse.getAdpositioncode() : null);
                    jSONObject2.put("adPositionClass", "appOpen_video");
                    AdListPositionResponse adListPositionResponse2 = appOpenManager.requestAdListPositionResponse;
                    jSONObject2.put("adgroupName", adListPositionResponse2 != null ? adListPositionResponse2.adPositionName : null);
                    AdListPositionResponse adListPositionResponse3 = appOpenManager.requestAdListPositionResponse;
                    jSONObject2.put("adunitId", adListPositionResponse3 != null ? adListPositionResponse3.getAdrespositionid() : null);
                    AppOpenAd appOpenAd3 = appOpenManager.appOpenAdAdMob;
                    Intrinsics.checkNotNull(appOpenAd3);
                    jSONObject2.put("impressionId", appOpenAd3.getResponseInfo().getResponseId());
                    jSONObject2.put("adType", "admob");
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject2);
                    RewardListener rewardListener = ADManage.getInstance().getRewardListener();
                    AppOpenAd appOpenAd4 = appOpenManager.appOpenAdAdMob;
                    String adUnitId = appOpenAd4 != null ? appOpenAd4.getAdUnitId() : null;
                    AppOpenAd appOpenAd5 = appOpenManager.appOpenAdAdMob;
                    rewardListener.logAdmobAdRevenue(adUnitId, appOpenAd5 != null ? appOpenAd5.getResponseInfo() : null, adValue, "splash");
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            Intrinsics.checkNotNullParameter(loadAdError, "loadAdError");
            AppOpenManager.this.isLoading = false;
            AppOpenManager.this.isLoadEnd = true;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(AppOpenAd ad) {
            Intrinsics.checkNotNullParameter(ad, "ad");
            AppOpenManager.this.appOpenAdAdMob = ad;
            AppOpenManager.this.isLoading = false;
            AppOpenManager.this.isLoadEnd = true;
            AppOpenManager.this.setLoadTime(new Date().getTime());
            AppOpenAd appOpenAd = AppOpenManager.this.appOpenAdAdMob;
            if (appOpenAd != null) {
                final AppOpenManager appOpenManager = AppOpenManager.this;
                final Context context = this.$context;
                final AdListPositionResponse adListPositionResponse = this.$adListPositionResponse;
                appOpenAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.ruite.ad.openad.AppOpenManager$loadAdmobOpenAd$1$onAdLoaded$1
                    @Override // com.google.android.gms.ads.FullScreenContentCallback
                    public void onAdShowedFullScreenContent() {
                    }

                    @Override // com.google.android.gms.ads.FullScreenContentCallback
                    public void onAdDismissedFullScreenContent() {
                        appOpenManager.appOpenAdAdMob = null;
                        AdCallback adCallback = appOpenManager.adCallback;
                        if (adCallback != null) {
                            adCallback.close();
                        }
                        appOpenManager.loadAdmobOpenAd(context, adListPositionResponse);
                    }

                    @Override // com.google.android.gms.ads.FullScreenContentCallback
                    public void onAdFailedToShowFullScreenContent(AdError adError) {
                        Intrinsics.checkNotNullParameter(adError, "adError");
                        appOpenManager.appOpenAdAdMob = null;
                        AdCallback adCallback = appOpenManager.adCallback;
                        if (adCallback != null) {
                            adCallback.close();
                        }
                        appOpenManager.loadAdmobOpenAd(context, adListPositionResponse);
                    }

                    @Override // com.google.android.gms.ads.FullScreenContentCallback
                    public void onAdClicked() {
                        super.onAdClicked();
                    }
                });
            }
            AppOpenAd appOpenAd2 = AppOpenManager.this.appOpenAdAdMob;
            if (appOpenAd2 != null) {
                final AppOpenManager appOpenManager2 = AppOpenManager.this;
                appOpenAd2.setOnPaidEventListener(new OnPaidEventListener() { // from class: com.ruite.ad.openad.I1I
                    @Override // com.google.android.gms.ads.OnPaidEventListener
                    public final void onPaidEvent(AdValue adValue) {
                        AppOpenManager.AnonymousClass1.onAdLoaded$lambda$1(appOpenManager2, adValue);
                    }
                });
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
    }

    public AppOpenManager(@NotNull Context context, @NotNull String adPosition, @NotNull final AdCallback adCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        this.applovinMaxString = "10";
        this.adMobString = "11";
        this.topOnString = "12";
        this.adPlatFrom = "";
        this.context = context;
        this.adCallback = adCallback;
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(this);
        final AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(adPosition);
        if (adListPositionResponse == null) {
            return;
        }
        this.requestAdListPositionResponse = adListPositionResponse;
        String adresourceid = adListPositionResponse.getAdresourceid();
        this.adPlatFrom = adresourceid;
        if (!Intrinsics.areEqual("10", adresourceid)) {
            if (Intrinsics.areEqual("11", this.adPlatFrom)) {
                loadAdmobOpenAd(context, adListPositionResponse);
                return;
            } else {
                if (Intrinsics.areEqual("12", this.adPlatFrom)) {
                    loadTopOnOpenAd(context, adListPositionResponse);
                    return;
                }
                return;
            }
        }
        if (!AppLovinSdk.getInstance(context).isInitialized()) {
            this.isLoading = false;
            this.isLoadEnd = true;
            return;
        }
        MaxAppOpenAd maxAppOpenAd = new MaxAppOpenAd(adListPositionResponse.getAdrespositionid(), context);
        this.appOpenAd = maxAppOpenAd;
        maxAppOpenAd.setListener(new MaxAdListener() { // from class: com.ruite.ad.openad.AppOpenManager$1$1
            @Override // com.applovin.mediation.MaxAdListener
            public void onAdClicked(MaxAd ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdDisplayed(MaxAd ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdDisplayFailed(MaxAd ad, MaxError error) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(error, "error");
                MaxAppOpenAd maxAppOpenAd2 = this.this$0.appOpenAd;
                if (maxAppOpenAd2 != null) {
                    maxAppOpenAd2.loadAd();
                }
                this.this$0.isLoading = true;
                AdCallback adCallback2 = adCallback;
                if (adCallback2 != null) {
                    adCallback2.close();
                }
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdHidden(MaxAd ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                MaxAppOpenAd maxAppOpenAd2 = this.this$0.appOpenAd;
                if (maxAppOpenAd2 != null) {
                    maxAppOpenAd2.loadAd();
                }
                this.this$0.isLoading = true;
                AdCallback adCallback2 = adCallback;
                if (adCallback2 != null) {
                    adCallback2.close();
                }
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String adUnitId, MaxError error) {
                Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
                Intrinsics.checkNotNullParameter(error, "error");
                this.this$0.isLoading = false;
                this.this$0.isLoadEnd = true;
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                this.this$0.isLoading = false;
                this.this$0.isLoadEnd = true;
            }
        });
        MaxAppOpenAd maxAppOpenAd2 = this.appOpenAd;
        if (maxAppOpenAd2 != null) {
            maxAppOpenAd2.setRevenueListener(new MaxAdRevenueListener() { // from class: com.ruite.ad.openad.IL1Iii
                @Override // com.applovin.mediation.MaxAdRevenueListener
                public final void onAdRevenuePaid(MaxAd maxAd) {
                    AppOpenManager._init_$lambda$1$lambda$0(adListPositionResponse, maxAd);
                }
            });
        }
        MaxAppOpenAd maxAppOpenAd3 = this.appOpenAd;
        if (maxAppOpenAd3 != null) {
            maxAppOpenAd3.loadAd();
        }
        this.isLoading = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1$lambda$0(AdListPositionResponse adListPositionResponse, MaxAd maxAd) {
        Intrinsics.checkNotNullParameter(maxAd, "maxAd");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("returnJson", new JSONObject());
            jSONObject.put("currency", "USD");
            jSONObject.put("publisherRevenue", maxAd.getRevenue());
            jSONObject.put("networkName", maxAd.getNetworkName());
            jSONObject.put("adCode", adListPositionResponse.getAdpositioncode());
            jSONObject.put("adPositionClass", "appOpen_video");
            jSONObject.put("adgroupName", adListPositionResponse.adPositionName);
            jSONObject.put("adunitId", adListPositionResponse.getAdrespositionid());
            jSONObject.put("impressionId", maxAd.getCreativeId());
            jSONObject.put("adType", AppLovinMediationProvider.MAX);
            ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
            ADManage.getInstance().getRewardListener().logMaxAdRevenue(maxAd);
        } catch (JSONException unused) {
        }
    }

    private final boolean isAdmobAvailable() {
        return this.appOpenAdAdMob != null && wasLoadTimeLessThanNHoursAgo(4L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAdmobOpenAd(Context context, AdListPositionResponse adListPositionResponse) {
        if (this.isLoading) {
            return;
        }
        AdRequest adRequestBuild = new AdRequest.Builder().build();
        Intrinsics.checkNotNullExpressionValue(adRequestBuild, "build(...)");
        this.isLoading = true;
        AppOpenAd.load(context, adListPositionResponse.getAdrespositionid(), adRequestBuild, new AnonymousClass1(context, adListPositionResponse));
    }

    private final void loadTopOnOpenAd(Context context, final AdListPositionResponse adListPositionResponse) {
        if (this.isLoading) {
            return;
        }
        if (this.splashAd == null) {
            TUSplashAd tUSplashAd = new TUSplashAd(context, adListPositionResponse.getAdrespositionid(), new TUSplashAdEZListener() { // from class: com.ruite.ad.openad.AppOpenManager.loadTopOnOpenAd.1
                @Override // com.thinkup.splashad.api.TUSplashAdListener
                public void onAdClick(TUAdInfo p0) {
                }

                @Override // com.thinkup.splashad.api.TUSplashAdListener
                public void onAdShow(TUAdInfo p0) {
                }

                @Override // com.thinkup.splashad.api.TUSplashAdListener
                public void onAdDismiss(TUAdInfo p0, TUSplashAdExtraInfo p1) {
                    TUSplashAd tUSplashAd2 = AppOpenManager.this.splashAd;
                    if (tUSplashAd2 != null) {
                        tUSplashAd2.loadAd();
                    }
                    AppOpenManager.this.isLoading = true;
                    AdCallback adCallback = AppOpenManager.this.adCallback;
                    if (adCallback != null) {
                        adCallback.close();
                    }
                }

                @Override // com.thinkup.splashad.api.TUSplashAdEZListener
                public void onAdLoaded() {
                    AppOpenManager.this.isLoading = false;
                    AppOpenManager.this.isLoadEnd = true;
                }

                @Override // com.thinkup.splashad.api.TUSplashAdListener
                public void onNoAdError(com.thinkup.core.api.AdError p0) {
                    AppOpenManager.this.isLoading = false;
                    AppOpenManager.this.isLoadEnd = true;
                }
            }, 6000);
            this.splashAd = tUSplashAd;
            tUSplashAd.setAdRevenueListener(new TUAdRevenueListener() { // from class: com.ruite.ad.openad.ILil
                @Override // com.thinkup.core.api.TUAdRevenueListener
                public final void onAdRevenuePaid(TUAdInfo tUAdInfo) {
                    AppOpenManager.loadTopOnOpenAd$lambda$2(adListPositionResponse, tUAdInfo);
                }
            });
        }
        TUSplashAd tUSplashAd2 = this.splashAd;
        if (tUSplashAd2 != null) {
            tUSplashAd2.loadAd();
        }
        this.isLoading = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadTopOnOpenAd$lambda$2(AdListPositionResponse adListPositionResponse, TUAdInfo tUAdInfo) {
        if (tUAdInfo != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("returnJson", TopOnATAdInfoUtils.convertToJson(tUAdInfo));
                jSONObject.put("currency", tUAdInfo.getCurrency());
                Double publisherRevenue = tUAdInfo.getPublisherRevenue();
                Intrinsics.checkNotNullExpressionValue(publisherRevenue, "getPublisherRevenue(...)");
                jSONObject.put("publisherRevenue", publisherRevenue.doubleValue());
                jSONObject.put("networkName", tUAdInfo.getNetworkName());
                jSONObject.put("adCode", adListPositionResponse.getAdpositioncode());
                jSONObject.put("adPositionClass", "appOpen_video");
                jSONObject.put("adgroupName", adListPositionResponse.adPositionName);
                jSONObject.put("adunitId", adListPositionResponse.getAdrespositionid());
                jSONObject.put("impressionId", tUAdInfo.getPlacementId());
                jSONObject.put("adType", "topon");
                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
            } catch (JSONException unused) {
            }
        }
    }

    private final boolean wasLoadTimeLessThanNHoursAgo(long numHours) {
        return new Date().getTime() - this.loadTime < numHours * n.m;
    }

    public final void destroyAd() {
        if (!Intrinsics.areEqual(this.applovinMaxString, this.adPlatFrom)) {
            this.appOpenAdAdMob = null;
            return;
        }
        MaxAppOpenAd maxAppOpenAd = this.appOpenAd;
        if (maxAppOpenAd != null) {
            maxAppOpenAd.destroy();
        }
    }

    public final long getLoadTime() {
        return this.loadTime;
    }

    /* JADX INFO: renamed from: isLoadEnd, reason: from getter */
    public final boolean getIsLoadEnd() {
        return this.isLoadEnd;
    }

    public final boolean isReady() {
        MaxAppOpenAd maxAppOpenAd;
        if (Intrinsics.areEqual(this.applovinMaxString, this.adPlatFrom)) {
            return this.appOpenAd != null && AppLovinSdk.getInstance(this.context).isInitialized() && (maxAppOpenAd = this.appOpenAd) != null && maxAppOpenAd.isReady();
        }
        if (!Intrinsics.areEqual(this.topOnString, this.adPlatFrom)) {
            return isAdmobAvailable();
        }
        TUSplashAd tUSplashAd = this.splashAd;
        return (tUSplashAd == null || tUSplashAd == null || !tUSplashAd.isAdReady()) ? false : true;
    }

    public final void loadAd() {
        Context context;
        Context context2;
        if (this.isLoading) {
            return;
        }
        if (Intrinsics.areEqual(this.applovinMaxString, this.adPlatFrom)) {
            if (this.appOpenAd == null || !AppLovinSdk.getInstance(this.context).isInitialized()) {
                return;
            }
            MaxAppOpenAd maxAppOpenAd = this.appOpenAd;
            if (maxAppOpenAd == null || !maxAppOpenAd.isReady()) {
                MaxAppOpenAd maxAppOpenAd2 = this.appOpenAd;
                if (maxAppOpenAd2 != null) {
                    maxAppOpenAd2.loadAd();
                }
                this.isLoading = true;
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.topOnString, this.adPlatFrom)) {
            AdListPositionResponse adListPositionResponse = this.requestAdListPositionResponse;
            if (adListPositionResponse == null || (context2 = this.context) == null) {
                return;
            }
            loadTopOnOpenAd(context2, adListPositionResponse);
            return;
        }
        AdListPositionResponse adListPositionResponse2 = this.requestAdListPositionResponse;
        if (adListPositionResponse2 == null || (context = this.context) == null) {
            return;
        }
        loadAdmobOpenAd(context, adListPositionResponse2);
    }

    public final void setLoadTime(long j) {
        this.loadTime = j;
    }

    public final void showAd(@NotNull Activity activity, @NotNull ViewGroup container) {
        TUSplashAd tUSplashAd;
        MaxAppOpenAd maxAppOpenAd;
        MaxAppOpenAd maxAppOpenAd2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        if (Intrinsics.areEqual(this.applovinMaxString, this.adPlatFrom)) {
            if (this.appOpenAd == null || !AppLovinSdk.getInstance(this.context).isInitialized() || (maxAppOpenAd = this.appOpenAd) == null || !maxAppOpenAd.isReady() || (maxAppOpenAd2 = this.appOpenAd) == null) {
                return;
            }
            maxAppOpenAd2.showAd();
            return;
        }
        if (!Intrinsics.areEqual(this.topOnString, this.adPlatFrom)) {
            AppOpenAd appOpenAd = this.appOpenAdAdMob;
            if (appOpenAd != null) {
                appOpenAd.show(activity);
                return;
            }
            return;
        }
        TUSplashAd tUSplashAd2 = this.splashAd;
        if (tUSplashAd2 == null || tUSplashAd2 == null || !tUSplashAd2.isAdReady() || (tUSplashAd = this.splashAd) == null) {
            return;
        }
        tUSplashAd.show(activity, container);
    }
}
