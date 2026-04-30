package com.ruite.easyad.interstitial;

import android.app.Activity;
import android.os.Handler;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.ruite.ad.ADManage;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.SpConstant;
import com.ruite.ad.utils.PangleAdInfoUtils;
import com.ruite.ad.utils.SPUtils;
import com.ruite.ad.utils.TopOnATAdInfoUtils;
import com.smartdigimkt.f3.b;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import com.thinkup.core.api.TUShowConfig;
import com.thinkup.interstitial.api.TUInterstitial;
import com.thinkup.interstitial.api.TUInterstitialListener;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class VideoAdForShortWebUtil {
    public static String clickPositionCode = "";
    public static boolean init;
    private static VideoAdForShortWebUtil videoAdForWebUtil;
    private InterstitialAd adMobInterstitialAd;
    AdListPositionResponse currentPLayAdResponse;
    private DismissInterface dismissInterface;
    private boolean isRequest;
    private Activity mContext;
    private TUInterstitial mTopOnInterstitialAd;
    private MaxInterstitialAd maxInterstitialAd;
    private PAGInterstitialAd pangleInterstitialAd;
    private AdListPositionResponse requestAdResponse;
    private long requestTime;
    public Long playletId = 0L;
    private final String pangleString = b.j;
    private final String admobString = "11";
    private final String applovinMaxString = "10";
    private final String topOnString = "12";
    private int retryAttempt = 1;
    private Handler handler = new Handler();
    private Runnable runnable = new ILil();
    private Runnable admobRunnable = new I1I();
    private Runnable pangleRunnable = new IL();
    private Runnable topOnRunnable = new lLi1LL();

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VideoAdForShortWebUtil.this.mContext == null || VideoAdForShortWebUtil.this.requestAdResponse == null) {
                return;
            }
            VideoAdForShortWebUtil videoAdForShortWebUtil = VideoAdForShortWebUtil.this;
            videoAdForShortWebUtil.loadAdmobAd(videoAdForShortWebUtil.requestAdResponse);
        }
    }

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
                jSONObject.put("adCode", VideoAdForShortWebUtil.this.currentPLayAdResponse.getAdpositioncode());
                jSONObject.put("adPositionClass", "interstitial");
                jSONObject.put("adgroupName", VideoAdForShortWebUtil.this.currentPLayAdResponse.adPositionName);
                jSONObject.put("adunitId", VideoAdForShortWebUtil.this.currentPLayAdResponse.getAdrespositionid());
                jSONObject.put("impressionId", maxAd.getCreativeId());
                jSONObject.put("playletId", VideoAdForShortWebUtil.this.playletId);
                jSONObject.put("adType", AppLovinMediationProvider.MAX);
                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                ADManage.getInstance().getRewardListener().uploadPlayLetAdValueInfo(jSONObject);
                ADManage.getInstance().getRewardListener().logMaxAdRevenue(maxAd);
            } catch (JSONException unused) {
            }
        }
    }

    public class ILL implements MaxAdListener {
        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        public ILL() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            VideoAdForShortWebUtil.this.isRequest = true;
            VideoAdForShortWebUtil.this.requestTime = System.currentTimeMillis();
            if (VideoAdForShortWebUtil.this.maxInterstitialAd != null) {
                VideoAdForShortWebUtil.this.maxInterstitialAd.loadAd();
            }
            if (VideoAdForShortWebUtil.this.dismissInterface != null) {
                VideoAdForShortWebUtil.this.dismissInterface.dismiss();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            VideoAdForShortWebUtil.this.isRequest = true;
            VideoAdForShortWebUtil.this.requestTime = System.currentTimeMillis();
            if (VideoAdForShortWebUtil.this.maxInterstitialAd != null) {
                VideoAdForShortWebUtil.this.maxInterstitialAd.loadAd();
            }
            if (VideoAdForShortWebUtil.this.dismissInterface != null) {
                VideoAdForShortWebUtil.this.dismissInterface.dismiss();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            VideoAdForShortWebUtil.this.isRequest = false;
            VideoAdForShortWebUtil.this.retryAttempt++;
            long millis = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, Math.min(8, VideoAdForShortWebUtil.this.retryAttempt)));
            if (VideoAdForShortWebUtil.this.handler == null || VideoAdForShortWebUtil.this.runnable == null || VideoAdForShortWebUtil.this.retryAttempt > 8) {
                return;
            }
            VideoAdForShortWebUtil.this.handler.postDelayed(VideoAdForShortWebUtil.this.runnable, millis);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            VideoAdForShortWebUtil.this.isRequest = false;
            VideoAdForShortWebUtil.this.retryAttempt = 1;
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VideoAdForShortWebUtil.this.maxInterstitialAd == null || VideoAdForShortWebUtil.this.mContext == null) {
                return;
            }
            VideoAdForShortWebUtil.this.isRequest = true;
            VideoAdForShortWebUtil.this.requestTime = System.currentTimeMillis();
            VideoAdForShortWebUtil.this.maxInterstitialAd.loadAd();
        }
    }

    /* JADX INFO: renamed from: com.ruite.easyad.interstitial.VideoAdForShortWebUtil$I丨L, reason: invalid class name */
    public class IL implements Runnable {
        public IL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VideoAdForShortWebUtil.this.mContext == null || VideoAdForShortWebUtil.this.requestAdResponse == null) {
                return;
            }
            VideoAdForShortWebUtil videoAdForShortWebUtil = VideoAdForShortWebUtil.this;
            videoAdForShortWebUtil.loadPangleAd(videoAdForShortWebUtil.requestAdResponse);
        }
    }

    /* JADX INFO: renamed from: com.ruite.easyad.interstitial.VideoAdForShortWebUtil$I丨iL, reason: invalid class name */
    public class IiL implements TUInterstitialListener {
        @Override // com.thinkup.interstitial.api.TUInterstitialListener
        public void onInterstitialAdClicked(TUAdInfo tUAdInfo) {
        }

        @Override // com.thinkup.interstitial.api.TUInterstitialListener
        public void onInterstitialAdShow(TUAdInfo tUAdInfo) {
        }

        @Override // com.thinkup.interstitial.api.TUInterstitialListener
        public void onInterstitialAdVideoEnd(TUAdInfo tUAdInfo) {
        }

        @Override // com.thinkup.interstitial.api.TUInterstitialListener
        public void onInterstitialAdVideoStart(TUAdInfo tUAdInfo) {
        }

        public IiL() {
        }

        @Override // com.thinkup.interstitial.api.TUInterstitialListener
        public void onInterstitialAdClose(TUAdInfo tUAdInfo) {
            if (VideoAdForShortWebUtil.this.mTopOnInterstitialAd != null) {
                VideoAdForShortWebUtil.this.isRequest = true;
                VideoAdForShortWebUtil.this.requestTime = System.currentTimeMillis();
                VideoAdForShortWebUtil.this.mTopOnInterstitialAd.load();
            }
            if (VideoAdForShortWebUtil.this.dismissInterface != null) {
                VideoAdForShortWebUtil.this.dismissInterface.dismiss();
            }
        }

        @Override // com.thinkup.interstitial.api.TUInterstitialListener
        public void onInterstitialAdLoadFail(AdError adError) {
            VideoAdForShortWebUtil.this.isRequest = false;
            VideoAdForShortWebUtil.this.retryAttempt++;
            long millis = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, Math.min(8, VideoAdForShortWebUtil.this.retryAttempt)));
            if (VideoAdForShortWebUtil.this.handler == null || VideoAdForShortWebUtil.this.topOnRunnable == null || VideoAdForShortWebUtil.this.retryAttempt > 8) {
                return;
            }
            VideoAdForShortWebUtil.this.handler.postDelayed(VideoAdForShortWebUtil.this.topOnRunnable, millis);
        }

        @Override // com.thinkup.interstitial.api.TUInterstitialListener
        public void onInterstitialAdLoaded() {
            VideoAdForShortWebUtil.this.isRequest = false;
            VideoAdForShortWebUtil.this.retryAttempt = 1;
        }

        @Override // com.thinkup.interstitial.api.TUInterstitialListener
        public void onInterstitialAdVideoError(AdError adError) {
            if (VideoAdForShortWebUtil.this.mTopOnInterstitialAd != null) {
                VideoAdForShortWebUtil.this.isRequest = true;
                VideoAdForShortWebUtil.this.requestTime = System.currentTimeMillis();
                VideoAdForShortWebUtil.this.mTopOnInterstitialAd.load();
            }
            if (VideoAdForShortWebUtil.this.dismissInterface != null) {
                VideoAdForShortWebUtil.this.dismissInterface.dismiss();
            }
        }
    }

    public interface JuanBingReadyListener {
        void JuanBingReady(boolean z);
    }

    /* JADX INFO: renamed from: com.ruite.easyad.interstitial.VideoAdForShortWebUtil$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements PAGInterstitialAdLoadCallback {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29218IL1Iii;

        /* JADX INFO: renamed from: com.ruite.easyad.interstitial.VideoAdForShortWebUtil$L丨1丨1丨I$IL1Iii */
        public class IL1Iii extends PAGInterstitialAdInteractionCallback {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ PAGInterstitialAd f13995ill;

            @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
            }

            public IL1Iii(PAGInterstitialAd pAGInterstitialAd) {
                this.f13995ill = pAGInterstitialAd;
            }

            @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                VideoAdForShortWebUtil.this.pangleInterstitialAd = null;
                L11I l11i = L11I.this;
                VideoAdForShortWebUtil.this.loadPangleAd(l11i.f29218IL1Iii);
                if (VideoAdForShortWebUtil.this.dismissInterface != null) {
                    VideoAdForShortWebUtil.this.dismissInterface.dismiss();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback
            public void onAdShowFailed(PAGErrorModel pAGErrorModel) {
                VideoAdForShortWebUtil.this.pangleInterstitialAd = null;
                L11I l11i = L11I.this;
                VideoAdForShortWebUtil.this.loadPangleAd(l11i.f29218IL1Iii);
                if (VideoAdForShortWebUtil.this.dismissInterface != null) {
                    VideoAdForShortWebUtil.this.dismissInterface.dismiss();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                PAGAdEcpmInfo showEcpm;
                PAGRevenueInfo pAGRevenueInfo = this.f13995ill.getPAGRevenueInfo();
                if (pAGRevenueInfo == null || (showEcpm = pAGRevenueInfo.getShowEcpm()) == null) {
                    return;
                }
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
                    jSONObject.put("adCode", VideoAdForShortWebUtil.this.currentPLayAdResponse.getAdpositioncode());
                    jSONObject.put("adPositionClass", "interstitial");
                    jSONObject.put("adgroupName", VideoAdForShortWebUtil.this.currentPLayAdResponse.adPositionName);
                    jSONObject.put("adunitId", VideoAdForShortWebUtil.this.currentPLayAdResponse.getAdrespositionid());
                    jSONObject.put("impressionId", showEcpm.getAdUnit());
                    jSONObject.put("playletId", VideoAdForShortWebUtil.this.playletId);
                    jSONObject.put("adType", PAGMConst.ADN_NAME_PANGLE);
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                    ADManage.getInstance().getRewardListener().uploadPlayLetAdValueInfo(jSONObject);
                    ADManage.getInstance().getRewardListener().logPangleAdRevenue(pAGRevenueInfo);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        public L11I(AdListPositionResponse adListPositionResponse) {
            this.f29218IL1Iii = adListPositionResponse;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            VideoAdForShortWebUtil.this.pangleInterstitialAd = pAGInterstitialAd;
            VideoAdForShortWebUtil.this.isRequest = false;
            VideoAdForShortWebUtil.this.retryAttempt = 1;
            pAGInterstitialAd.setAdInteractionCallback(new IL1Iii(pAGInterstitialAd));
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        public void onError(PAGErrorModel pAGErrorModel) {
            VideoAdForShortWebUtil.this.pangleInterstitialAd = null;
            VideoAdForShortWebUtil.this.isRequest = false;
            VideoAdForShortWebUtil.this.retryAttempt++;
            long millis = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, Math.min(8, VideoAdForShortWebUtil.this.retryAttempt)));
            if (VideoAdForShortWebUtil.this.handler == null || VideoAdForShortWebUtil.this.pangleRunnable == null || VideoAdForShortWebUtil.this.retryAttempt > 3) {
                return;
            }
            VideoAdForShortWebUtil.this.handler.postDelayed(VideoAdForShortWebUtil.this.pangleRunnable, millis);
        }
    }

    /* JADX INFO: renamed from: com.ruite.easyad.interstitial.VideoAdForShortWebUtil$iI丨LLL1, reason: invalid class name */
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
                    jSONObject.put("adCode", VideoAdForShortWebUtil.this.currentPLayAdResponse.getAdpositioncode());
                    jSONObject.put("adPositionClass", "interstitial");
                    jSONObject.put("adgroupName", VideoAdForShortWebUtil.this.currentPLayAdResponse.adPositionName);
                    jSONObject.put("adunitId", VideoAdForShortWebUtil.this.currentPLayAdResponse.getAdrespositionid());
                    jSONObject.put("impressionId", tUAdInfo.getPlacementId());
                    jSONObject.put("adType", "topon");
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                    ADManage.getInstance().getRewardListener().uploadPlayLetAdValueInfo(jSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.easyad.interstitial.VideoAdForShortWebUtil$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {
        public lLi1LL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VideoAdForShortWebUtil.this.mContext == null || VideoAdForShortWebUtil.this.requestAdResponse == null) {
                return;
            }
            VideoAdForShortWebUtil videoAdForShortWebUtil = VideoAdForShortWebUtil.this;
            videoAdForShortWebUtil.loadTopOnAd(videoAdForShortWebUtil.requestAdResponse);
        }
    }

    /* JADX INFO: renamed from: com.ruite.easyad.interstitial.VideoAdForShortWebUtil$丨il, reason: invalid class name and case insensitive filesystem */
    public class C3214il extends InterstitialAdLoadCallback {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29221IL1Iii;

        /* JADX INFO: renamed from: com.ruite.easyad.interstitial.VideoAdForShortWebUtil$丨il$IL1Iii */
        public class IL1Iii extends FullScreenContentCallback {
            public IL1Iii() {
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdClicked() {
                super.onAdClicked();
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdDismissedFullScreenContent() {
                super.onAdDismissedFullScreenContent();
                VideoAdForShortWebUtil.this.adMobInterstitialAd = null;
                C3214il c3214il = C3214il.this;
                VideoAdForShortWebUtil.this.loadAdmobAd(c3214il.f29221IL1Iii);
                if (VideoAdForShortWebUtil.this.dismissInterface != null) {
                    VideoAdForShortWebUtil.this.dismissInterface.dismiss();
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
                super.onAdFailedToShowFullScreenContent(adError);
                VideoAdForShortWebUtil.this.adMobInterstitialAd = null;
                C3214il c3214il = C3214il.this;
                VideoAdForShortWebUtil.this.loadAdmobAd(c3214il.f29221IL1Iii);
                if (VideoAdForShortWebUtil.this.dismissInterface != null) {
                    VideoAdForShortWebUtil.this.dismissInterface.dismiss();
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdImpression() {
                super.onAdImpression();
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdShowedFullScreenContent() {
                super.onAdShowedFullScreenContent();
            }
        }

        /* JADX INFO: renamed from: com.ruite.easyad.interstitial.VideoAdForShortWebUtil$丨il$ILil */
        public class ILil implements OnPaidEventListener {
            public ILil() {
            }

            @Override // com.google.android.gms.ads.OnPaidEventListener
            public void onPaidEvent(AdValue adValue) {
                JSONObject jSONObject;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject = new JSONObject(VideoAdForShortWebUtil.this.adMobInterstitialAd.getResponseInfo().toString());
                    } catch (Exception unused) {
                        jSONObject = new JSONObject();
                        jSONObject.put("parse_error", true);
                    }
                    jSONObject2.put("returnJson", jSONObject);
                    jSONObject2.put("currency", adValue.getCurrencyCode());
                    jSONObject2.put("publisherRevenue", adValue.getValueMicros());
                    jSONObject2.put("networkName", VideoAdForShortWebUtil.this.adMobInterstitialAd.getResponseInfo().getMediationAdapterClassName());
                    jSONObject2.put("adCode", VideoAdForShortWebUtil.this.currentPLayAdResponse.getAdpositioncode());
                    jSONObject2.put("adPositionClass", "interstitial");
                    jSONObject2.put("adgroupName", VideoAdForShortWebUtil.this.currentPLayAdResponse.adPositionName);
                    jSONObject2.put("adunitId", VideoAdForShortWebUtil.this.currentPLayAdResponse.getAdrespositionid());
                    jSONObject2.put("impressionId", VideoAdForShortWebUtil.this.adMobInterstitialAd.getResponseInfo().getResponseId());
                    jSONObject2.put("playletId", VideoAdForShortWebUtil.this.playletId);
                    jSONObject2.put("adType", "admob");
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject2);
                    ADManage.getInstance().getRewardListener().uploadPlayLetAdValueInfo(jSONObject2);
                    ADManage.getInstance().getRewardListener().logAdmobAdRevenue(VideoAdForShortWebUtil.this.adMobInterstitialAd.getAdUnitId(), VideoAdForShortWebUtil.this.adMobInterstitialAd.getResponseInfo(), adValue, "interstitial");
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        public C3214il(AdListPositionResponse adListPositionResponse) {
            this.f29221IL1Iii = adListPositionResponse;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            VideoAdForShortWebUtil.this.adMobInterstitialAd = null;
            VideoAdForShortWebUtil.this.isRequest = false;
            VideoAdForShortWebUtil.this.retryAttempt++;
            long millis = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, Math.min(8, VideoAdForShortWebUtil.this.retryAttempt)));
            if (VideoAdForShortWebUtil.this.handler == null || VideoAdForShortWebUtil.this.admobRunnable == null || VideoAdForShortWebUtil.this.retryAttempt > 8) {
                return;
            }
            VideoAdForShortWebUtil.this.handler.postDelayed(VideoAdForShortWebUtil.this.admobRunnable, millis);
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(InterstitialAd interstitialAd) {
            VideoAdForShortWebUtil.this.adMobInterstitialAd = interstitialAd;
            VideoAdForShortWebUtil.this.isRequest = false;
            VideoAdForShortWebUtil.this.retryAttempt = 1;
            VideoAdForShortWebUtil.this.adMobInterstitialAd.setFullScreenContentCallback(new IL1Iii());
            VideoAdForShortWebUtil.this.adMobInterstitialAd.setOnPaidEventListener(new ILil());
        }
    }

    public void isJuanBingReady(JuanBingReadyListener juanBingReadyListener) {
        MaxInterstitialAd maxInterstitialAd = this.maxInterstitialAd;
        if (maxInterstitialAd != null && maxInterstitialAd.isReady()) {
            juanBingReadyListener.JuanBingReady(true);
            return;
        }
        if (this.adMobInterstitialAd != null) {
            juanBingReadyListener.JuanBingReady(true);
            return;
        }
        PAGInterstitialAd pAGInterstitialAd = this.pangleInterstitialAd;
        if (pAGInterstitialAd != null && pAGInterstitialAd.isReady()) {
            juanBingReadyListener.JuanBingReady(true);
            return;
        }
        TUInterstitial tUInterstitial = this.mTopOnInterstitialAd;
        if (tUInterstitial == null || !tUInterstitial.isAdReady()) {
            juanBingReadyListener.JuanBingReady(false);
        } else {
            juanBingReadyListener.JuanBingReady(true);
        }
    }

    public static VideoAdForShortWebUtil getInstance() {
        if (videoAdForWebUtil == null) {
            synchronized (VideoAdForShortWebUtil.class) {
                try {
                    if (videoAdForWebUtil == null) {
                        videoAdForWebUtil = new VideoAdForShortWebUtil();
                    }
                } finally {
                }
            }
        }
        return videoAdForWebUtil;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAdmobAd(AdListPositionResponse adListPositionResponse) {
        Runnable runnable;
        if (this.adMobInterstitialAd == null && this.mContext != null) {
            if (System.currentTimeMillis() - this.requestTime > 60000) {
                this.isRequest = false;
            }
            if (this.isRequest || this.adMobInterstitialAd != null) {
                return;
            }
            this.isRequest = true;
            this.requestTime = System.currentTimeMillis();
            Handler handler = this.handler;
            if (handler != null && (runnable = this.admobRunnable) != null) {
                handler.removeCallbacks(runnable);
            }
            InterstitialAd.load(this.mContext, adListPositionResponse.getAdrespositionid(), new AdRequest.Builder().build(), new C3214il(adListPositionResponse));
        }
    }

    private void loadApplovinMaxAd(AdListPositionResponse adListPositionResponse) {
        Runnable runnable;
        MaxInterstitialAd maxInterstitialAd = this.maxInterstitialAd;
        if (maxInterstitialAd == null || !maxInterstitialAd.isReady()) {
            if (!(ADManage.getInstance().activity == null && this.mContext == null) && AppLovinSdk.getInstance(this.mContext).isInitialized()) {
                if (System.currentTimeMillis() - this.requestTime > 60000) {
                    this.isRequest = false;
                }
                if (this.isRequest) {
                    return;
                }
                if (this.maxInterstitialAd == null) {
                    MaxInterstitialAd maxInterstitialAd2 = new MaxInterstitialAd(adListPositionResponse.getAdrespositionid(), this.mContext);
                    this.maxInterstitialAd = maxInterstitialAd2;
                    maxInterstitialAd2.setListener(new ILL());
                    this.maxInterstitialAd.setRevenueListener(new IL1Iii());
                }
                MaxInterstitialAd maxInterstitialAd3 = this.maxInterstitialAd;
                if (maxInterstitialAd3 != null) {
                    maxInterstitialAd3.loadAd();
                    Handler handler = this.handler;
                    if (handler != null && (runnable = this.runnable) != null) {
                        handler.removeCallbacks(runnable);
                    }
                }
                this.isRequest = true;
                this.requestTime = System.currentTimeMillis();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadPangleAd(AdListPositionResponse adListPositionResponse) {
        Runnable runnable;
        PAGInterstitialAd pAGInterstitialAd = this.pangleInterstitialAd;
        if ((pAGInterstitialAd == null || !pAGInterstitialAd.isReady()) && this.mContext != null) {
            if (System.currentTimeMillis() - this.requestTime > 60000) {
                this.isRequest = false;
            }
            if (this.isRequest) {
                return;
            }
            PAGInterstitialAd pAGInterstitialAd2 = this.pangleInterstitialAd;
            if (pAGInterstitialAd2 == null || !(pAGInterstitialAd2 == null || pAGInterstitialAd2.isReady())) {
                this.isRequest = true;
                this.requestTime = System.currentTimeMillis();
                Handler handler = this.handler;
                if (handler != null && (runnable = this.pangleRunnable) != null) {
                    handler.removeCallbacks(runnable);
                }
                PAGInterstitialAd.loadAd(adListPositionResponse.getAdrespositionid(), new PAGInterstitialRequest(this.mContext), new L11I(adListPositionResponse));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadTopOnAd(AdListPositionResponse adListPositionResponse) {
        Runnable runnable;
        TUInterstitial tUInterstitial = this.mTopOnInterstitialAd;
        if ((tUInterstitial == null || !tUInterstitial.isAdReady()) && this.mContext != null) {
            if (System.currentTimeMillis() - this.requestTime > 60000) {
                this.isRequest = false;
            }
            if (this.isRequest) {
                return;
            }
            if (this.mTopOnInterstitialAd == null) {
                TUInterstitial tUInterstitial2 = new TUInterstitial(this.mContext, adListPositionResponse.getAdrespositionid());
                this.mTopOnInterstitialAd = tUInterstitial2;
                tUInterstitial2.setAdRevenueListener(new iILLL1());
                this.mTopOnInterstitialAd.setAdListener(new IiL());
            }
            this.mTopOnInterstitialAd.load();
            this.isRequest = true;
            this.requestTime = System.currentTimeMillis();
            Handler handler = this.handler;
            if (handler == null || (runnable = this.topOnRunnable) == null) {
                return;
            }
            handler.removeCallbacks(runnable);
        }
    }

    private VideoAdForShortWebUtil setDismissInterface(DismissInterface dismissInterface) {
        this.dismissInterface = dismissInterface;
        return this;
    }

    public void destroy() {
        Runnable runnable;
        Runnable runnable2;
        Runnable runnable3;
        Runnable runnable4;
        MaxInterstitialAd maxInterstitialAd = this.maxInterstitialAd;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        this.dismissInterface = null;
        this.maxInterstitialAd = null;
        this.adMobInterstitialAd = null;
        this.pangleInterstitialAd = null;
        this.mTopOnInterstitialAd = null;
        Handler handler = this.handler;
        if (handler != null && (runnable4 = this.runnable) != null) {
            handler.removeCallbacks(runnable4);
        }
        Handler handler2 = this.handler;
        if (handler2 != null && (runnable3 = this.admobRunnable) != null) {
            handler2.removeCallbacks(runnable3);
        }
        Handler handler3 = this.handler;
        if (handler3 != null && (runnable2 = this.pangleRunnable) != null) {
            handler3.removeCallbacks(runnable2);
        }
        Handler handler4 = this.handler;
        if (handler4 == null || (runnable = this.topOnRunnable) == null) {
            return;
        }
        handler4.removeCallbacks(runnable);
    }

    public void playJuanBingAd(String str, DismissInterface dismissInterface, Long l) {
        this.playletId = l;
        clickPositionCode = str;
        setDismissInterface(dismissInterface);
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
        if (adListPositionResponse == null) {
            if (dismissInterface != null) {
                dismissInterface.dismiss();
                return;
            }
            return;
        }
        this.currentPLayAdResponse = adListPositionResponse;
        if (!adListPositionResponse.getEnableflag().equals("1")) {
            if (dismissInterface != null) {
                dismissInterface.dismiss();
                return;
            }
            return;
        }
        if ("10".equals(adListPositionResponse.getAdresourceid())) {
            playApplovinMaxAd(adListPositionResponse);
            return;
        }
        if ("11".equals(adListPositionResponse.getAdresourceid())) {
            playAdmobAd(adListPositionResponse);
            return;
        }
        if (b.j.equals(adListPositionResponse.getAdresourceid())) {
            playPangleAd(adListPositionResponse);
        } else if ("12".equals(adListPositionResponse.getAdresourceid())) {
            playTopOnAd(adListPositionResponse);
        } else if (dismissInterface != null) {
            dismissInterface.dismiss();
        }
    }

    public void setCurrentActivity(Activity activity) {
        this.mContext = activity;
    }

    private VideoAdForShortWebUtil() {
    }

    private void playAdmobAd(AdListPositionResponse adListPositionResponse) {
        long displayinterval = 0;
        long jCurrentTimeMillis = System.currentTimeMillis() - SPUtils.getLong(SpConstant.juanbingShowTime + clickPositionCode, 0L);
        if (adListPositionResponse != null) {
            displayinterval = adListPositionResponse.getDisplayinterval() * 1000;
        }
        if (jCurrentTimeMillis < displayinterval) {
            DismissInterface dismissInterface = this.dismissInterface;
            if (dismissInterface != null) {
                dismissInterface.dismiss();
                return;
            }
            return;
        }
        InterstitialAd interstitialAd = this.adMobInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.show(this.mContext);
            SPUtils.putLong(SpConstant.juanbingShowTime + clickPositionCode, Long.valueOf(System.currentTimeMillis()));
            return;
        }
        DismissInterface dismissInterface2 = this.dismissInterface;
        if (dismissInterface2 != null) {
            dismissInterface2.dismiss();
        }
        loadAdmobAd(adListPositionResponse);
    }

    private void playApplovinMaxAd(AdListPositionResponse adListPositionResponse) {
        long displayinterval = 0;
        long jCurrentTimeMillis = System.currentTimeMillis() - SPUtils.getLong(SpConstant.juanbingShowTime + clickPositionCode, 0L);
        if (adListPositionResponse != null) {
            displayinterval = adListPositionResponse.getDisplayinterval() * 1000;
        }
        if (jCurrentTimeMillis < displayinterval) {
            DismissInterface dismissInterface = this.dismissInterface;
            if (dismissInterface != null) {
                dismissInterface.dismiss();
                return;
            }
            return;
        }
        MaxInterstitialAd maxInterstitialAd = this.maxInterstitialAd;
        if (maxInterstitialAd != null && maxInterstitialAd.isReady()) {
            this.maxInterstitialAd.showAd(adListPositionResponse.adPositionName);
            SPUtils.putLong(SpConstant.juanbingShowTime + clickPositionCode, Long.valueOf(System.currentTimeMillis()));
            return;
        }
        DismissInterface dismissInterface2 = this.dismissInterface;
        if (dismissInterface2 != null) {
            dismissInterface2.dismiss();
        }
        MaxInterstitialAd maxInterstitialAd2 = this.maxInterstitialAd;
        if (maxInterstitialAd2 != null) {
            maxInterstitialAd2.loadAd();
        }
    }

    private void playPangleAd(AdListPositionResponse adListPositionResponse) {
        long displayinterval = 0;
        long jCurrentTimeMillis = System.currentTimeMillis() - SPUtils.getLong(SpConstant.juanbingShowTime + clickPositionCode, 0L);
        if (adListPositionResponse != null) {
            displayinterval = adListPositionResponse.getDisplayinterval() * 1000;
        }
        if (jCurrentTimeMillis < displayinterval) {
            DismissInterface dismissInterface = this.dismissInterface;
            if (dismissInterface != null) {
                dismissInterface.dismiss();
                return;
            }
            return;
        }
        PAGInterstitialAd pAGInterstitialAd = this.pangleInterstitialAd;
        if (pAGInterstitialAd != null && pAGInterstitialAd.isReady()) {
            this.pangleInterstitialAd.show(this.mContext);
            SPUtils.putLong(SpConstant.juanbingShowTime + clickPositionCode, Long.valueOf(System.currentTimeMillis()));
            return;
        }
        DismissInterface dismissInterface2 = this.dismissInterface;
        if (dismissInterface2 != null) {
            dismissInterface2.dismiss();
        }
        loadPangleAd(adListPositionResponse);
    }

    private void playTopOnAd(AdListPositionResponse adListPositionResponse) {
        long displayinterval = 0;
        long jCurrentTimeMillis = System.currentTimeMillis() - SPUtils.getLong(SpConstant.juanbingShowTime + clickPositionCode, 0L);
        if (adListPositionResponse != null) {
            displayinterval = adListPositionResponse.getDisplayinterval() * 1000;
        }
        if (jCurrentTimeMillis < displayinterval) {
            DismissInterface dismissInterface = this.dismissInterface;
            if (dismissInterface != null) {
                dismissInterface.dismiss();
                return;
            }
            return;
        }
        TUInterstitial tUInterstitial = this.mTopOnInterstitialAd;
        if (tUInterstitial != null && tUInterstitial.isAdReady()) {
            this.mTopOnInterstitialAd.show(this.mContext, new TUShowConfig.Builder().scenarioId(adListPositionResponse.adPositionName).build());
            SPUtils.putLong(SpConstant.juanbingShowTime + VideoAdForWebUtil.clickPositionCode, Long.valueOf(System.currentTimeMillis()));
            return;
        }
        DismissInterface dismissInterface2 = this.dismissInterface;
        if (dismissInterface2 != null) {
            dismissInterface2.dismiss();
        }
        loadTopOnAd(adListPositionResponse);
    }

    public void loadJuanBingAd(String str) {
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
        this.requestAdResponse = adListPositionResponse;
        if (adListPositionResponse != null && adListPositionResponse.getEnableflag().equals("1")) {
            if ("10".equals(adListPositionResponse.getAdresourceid())) {
                loadApplovinMaxAd(adListPositionResponse);
                return;
            }
            if ("11".equals(adListPositionResponse.getAdresourceid())) {
                loadAdmobAd(adListPositionResponse);
            } else if (b.j.equals(adListPositionResponse.getAdresourceid())) {
                loadPangleAd(adListPositionResponse);
            } else if ("12".equals(adListPositionResponse.getAdresourceid())) {
                loadTopOnAd(adListPositionResponse);
            }
        }
    }

    public boolean isJuanBingReady() {
        MaxInterstitialAd maxInterstitialAd = this.maxInterstitialAd;
        if ((maxInterstitialAd != null && maxInterstitialAd.isReady()) || this.adMobInterstitialAd != null) {
            return true;
        }
        PAGInterstitialAd pAGInterstitialAd = this.pangleInterstitialAd;
        if (pAGInterstitialAd != null && pAGInterstitialAd.isReady()) {
            return true;
        }
        TUInterstitial tUInterstitial = this.mTopOnInterstitialAd;
        return tUInterstitial != null && tUInterstitial.isAdReady();
    }
}
