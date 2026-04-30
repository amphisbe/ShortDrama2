package com.ruite.ad.reward;

import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.ruite.ad.ADManage;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.utils.PangleAdInfoUtils;
import com.ruite.ad.utils.ToastUtils;
import com.ruite.ad.utils.TopOnATAdInfoUtils;
import com.ruite.easyad.R;
import com.smartdigimkt.f3.b;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import com.thinkup.core.api.TUShowConfig;
import com.thinkup.rewardvideo.api.TURewardVideoAd;
import com.thinkup.rewardvideo.api.TURewardVideoListener;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class RewardAdUtil {
    private static boolean isExit;
    private static RewardAdUtil rewardAdUtil;
    private RewardedAd adMobRewardedAd;
    AdListPositionResponse currentPLayAdResponse;
    private boolean isRequest;
    private Activity mContext;
    private TURewardVideoAd mTopOnRewardVideoAd;
    private MaxRewardedAd maxRewardedAd;
    private PAGRewardedAd pangleRewardedAd;
    private AdListPositionResponse requestAdResponse;
    private long requestTime;
    private RewardInterface rewardInterface;
    private final String pangleString = b.j;
    private final String applovinMaxString = "10";
    private final String adMobString = "11";
    private final String topOnString = "12";
    private int retryAttempt = 1;
    private Handler handler = new Handler();
    private Runnable runnable = new IL();
    private Runnable admobRunnable = new lLi1LL();
    private Runnable pangleRunnable = new iILLL1();
    private Runnable topOnRunnable = new IiL();

    public class I1I implements MaxAdRevenueListener {
        public I1I() {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("returnJson", new JSONObject());
                jSONObject.put("currency", "USD");
                jSONObject.put("publisherRevenue", maxAd.getRevenue());
                jSONObject.put("networkName", maxAd.getNetworkName());
                jSONObject.put("adCode", RewardAdUtil.this.currentPLayAdResponse.getAdpositioncode());
                jSONObject.put("adPositionClass", "rewarded_video");
                jSONObject.put("adgroupName", RewardAdUtil.this.currentPLayAdResponse.adPositionName);
                jSONObject.put("adunitId", RewardAdUtil.this.currentPLayAdResponse.getAdrespositionid());
                jSONObject.put("impressionId", maxAd.getCreativeId());
                jSONObject.put("adType", AppLovinMediationProvider.MAX);
                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                ADManage.getInstance().getRewardListener().logMaxAdRevenue(maxAd);
            } catch (JSONException unused) {
            }
        }
    }

    public class IL1Iii implements OnUserEarnedRewardListener {
        public IL1Iii() {
        }

        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
        public void onUserEarnedReward(RewardItem rewardItem) {
            String str;
            if (rewardItem != null) {
                RewardAdUtil rewardAdUtil = RewardAdUtil.this;
                String str2 = rewardItem.getAmount() + "";
                AdListPositionResponse adListPositionResponse = RewardAdUtil.this.currentPLayAdResponse;
                String adrespositionid = adListPositionResponse != null ? adListPositionResponse.getAdrespositionid() : "";
                AdListPositionResponse adListPositionResponse2 = RewardAdUtil.this.currentPLayAdResponse;
                String adpositioncode = adListPositionResponse2 != null ? adListPositionResponse2.getAdpositioncode() : "";
                AdListPositionResponse adListPositionResponse3 = RewardAdUtil.this.currentPLayAdResponse;
                rewardAdUtil.saveIncentiveVideoReward(str2, adrespositionid, adpositioncode, "admob", adListPositionResponse3 != null ? adListPositionResponse3.getAdpositioncode() : "");
            }
            if (RewardAdUtil.this.rewardInterface != null) {
                RewardInterface rewardInterface = RewardAdUtil.this.rewardInterface;
                if (rewardItem != null) {
                    str = rewardItem.getAmount() + "";
                } else {
                    str = "";
                }
                AdListPositionResponse adListPositionResponse4 = RewardAdUtil.this.currentPLayAdResponse;
                String adrespositionid2 = adListPositionResponse4 != null ? adListPositionResponse4.getAdrespositionid() : "";
                AdListPositionResponse adListPositionResponse5 = RewardAdUtil.this.currentPLayAdResponse;
                String adpositioncode2 = adListPositionResponse5 != null ? adListPositionResponse5.getAdpositioncode() : "";
                AdListPositionResponse adListPositionResponse6 = RewardAdUtil.this.currentPLayAdResponse;
                rewardInterface.onReward(true, str, adrespositionid2, adpositioncode2, "admob", adListPositionResponse6 != null ? adListPositionResponse6.getAdpositioncode() : "");
            }
        }
    }

    public class ILL implements PAGRewardedAdLoadCallback {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29203IL1Iii;

        public class IL1Iii extends PAGRewardedAdInteractionCallback {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ PAGRewardedAd f29205IL1Iii;

            @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback
            public void onAdClicked() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback
            public void onAdReturnRevenue(PAGAdEcpmInfo pAGAdEcpmInfo) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback
            public void onUserEarnedRewardFail(PAGErrorModel pAGErrorModel) {
            }

            public IL1Iii(PAGRewardedAd pAGRewardedAd) {
                this.f29205IL1Iii = pAGRewardedAd;
            }

            @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback
            public void onAdDismissed() {
                RewardAdUtil.this.pangleRewardedAd = null;
                ILL ill = ILL.this;
                RewardAdUtil.this.loadPangleAd(ill.f29203IL1Iii);
            }

            @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback
            public void onAdShowFailed(PAGErrorModel pAGErrorModel) {
                RewardAdUtil.this.pangleRewardedAd = null;
                ILL ill = ILL.this;
                RewardAdUtil.this.loadPangleAd(ill.f29203IL1Iii);
            }

            @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback
            public void onAdShowed() {
                PAGAdEcpmInfo showEcpm;
                PAGRevenueInfo pAGRevenueInfo = this.f29205IL1Iii.getPAGRevenueInfo();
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
                    jSONObject.put("adCode", RewardAdUtil.this.currentPLayAdResponse.getAdpositioncode());
                    jSONObject.put("adPositionClass", "rewarded_video");
                    jSONObject.put("adgroupName", RewardAdUtil.this.currentPLayAdResponse.adPositionName);
                    jSONObject.put("adunitId", RewardAdUtil.this.currentPLayAdResponse.getAdrespositionid());
                    jSONObject.put("impressionId", showEcpm.getAdUnit());
                    jSONObject.put("adType", PAGMConst.ADN_NAME_PANGLE);
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                    ADManage.getInstance().getRewardListener().logPangleAdRevenue(pAGRevenueInfo);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback
            public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
                if (pAGRewardItem != null) {
                    RewardAdUtil rewardAdUtil = RewardAdUtil.this;
                    String str = pAGRewardItem.getRewardAmount() + "";
                    AdListPositionResponse adListPositionResponse = RewardAdUtil.this.currentPLayAdResponse;
                    String adrespositionid = adListPositionResponse != null ? adListPositionResponse.getAdrespositionid() : "";
                    AdListPositionResponse adListPositionResponse2 = RewardAdUtil.this.currentPLayAdResponse;
                    String adpositioncode = adListPositionResponse2 != null ? adListPositionResponse2.getAdpositioncode() : "";
                    AdListPositionResponse adListPositionResponse3 = RewardAdUtil.this.currentPLayAdResponse;
                    rewardAdUtil.saveIncentiveVideoReward(str, adrespositionid, adpositioncode, PAGMConst.ADN_NAME_PANGLE, adListPositionResponse3 != null ? adListPositionResponse3.getAdpositioncode() : "");
                    if (RewardAdUtil.this.rewardInterface != null) {
                        RewardInterface rewardInterface = RewardAdUtil.this.rewardInterface;
                        String str2 = pAGRewardItem.getRewardAmount() + "";
                        AdListPositionResponse adListPositionResponse4 = RewardAdUtil.this.currentPLayAdResponse;
                        String adrespositionid2 = adListPositionResponse4 != null ? adListPositionResponse4.getAdrespositionid() : "";
                        AdListPositionResponse adListPositionResponse5 = RewardAdUtil.this.currentPLayAdResponse;
                        String adpositioncode2 = adListPositionResponse5 != null ? adListPositionResponse5.getAdpositioncode() : "";
                        AdListPositionResponse adListPositionResponse6 = RewardAdUtil.this.currentPLayAdResponse;
                        rewardInterface.onReward(true, str2, adrespositionid2, adpositioncode2, PAGMConst.ADN_NAME_PANGLE, adListPositionResponse6 != null ? adListPositionResponse6.getAdpositioncode() : "");
                    }
                }
            }
        }

        public ILL(AdListPositionResponse adListPositionResponse) {
            this.f29203IL1Iii = adListPositionResponse;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            RewardAdUtil.this.pangleRewardedAd = pAGRewardedAd;
            RewardAdUtil.this.isRequest = false;
            RewardAdUtil.this.retryAttempt = 1;
            pAGRewardedAd.setAdInteractionCallback(new IL1Iii(pAGRewardedAd));
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
        public void onError(PAGErrorModel pAGErrorModel) {
            RewardAdUtil.this.pangleRewardedAd = null;
            RewardAdUtil.this.isRequest = false;
            RewardAdUtil.this.retryAttempt++;
            long millis = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, Math.min(8, RewardAdUtil.this.retryAttempt)));
            if (RewardAdUtil.this.handler == null || RewardAdUtil.this.pangleRunnable == null || RewardAdUtil.this.retryAttempt > 3) {
                return;
            }
            RewardAdUtil.this.handler.postDelayed(RewardAdUtil.this.pangleRunnable, millis);
        }
    }

    public class ILil implements MaxRewardedAdListener {
        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        public ILil() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            if (RewardAdUtil.this.maxRewardedAd != null) {
                RewardAdUtil.this.isRequest = true;
                RewardAdUtil.this.requestTime = System.currentTimeMillis();
                RewardAdUtil.this.maxRewardedAd.loadAd();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            if (RewardAdUtil.this.maxRewardedAd != null) {
                RewardAdUtil.this.isRequest = true;
                RewardAdUtil.this.requestTime = System.currentTimeMillis();
                RewardAdUtil.this.maxRewardedAd.loadAd();
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            RewardAdUtil.this.isRequest = false;
            RewardAdUtil.this.retryAttempt++;
            long millis = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, Math.min(8, RewardAdUtil.this.retryAttempt)));
            if (RewardAdUtil.this.handler == null || RewardAdUtil.this.runnable == null || RewardAdUtil.this.retryAttempt > 8) {
                return;
            }
            RewardAdUtil.this.handler.postDelayed(RewardAdUtil.this.runnable, millis);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            RewardAdUtil.this.isRequest = false;
            RewardAdUtil.this.retryAttempt = 1;
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            if (maxReward != null) {
                RewardAdUtil rewardAdUtil = RewardAdUtil.this;
                String str = maxReward.getAmount() + "";
                AdListPositionResponse adListPositionResponse = RewardAdUtil.this.currentPLayAdResponse;
                String adrespositionid = adListPositionResponse != null ? adListPositionResponse.getAdrespositionid() : "";
                AdListPositionResponse adListPositionResponse2 = RewardAdUtil.this.currentPLayAdResponse;
                String adpositioncode = adListPositionResponse2 != null ? adListPositionResponse2.getAdpositioncode() : "";
                AdListPositionResponse adListPositionResponse3 = RewardAdUtil.this.currentPLayAdResponse;
                rewardAdUtil.saveIncentiveVideoReward(str, adrespositionid, adpositioncode, "applovinMax", adListPositionResponse3 != null ? adListPositionResponse3.getAdpositioncode() : "");
            }
            if (RewardAdUtil.this.rewardInterface != null) {
                RewardInterface rewardInterface = RewardAdUtil.this.rewardInterface;
                String str2 = maxReward.getAmount() + "";
                AdListPositionResponse adListPositionResponse4 = RewardAdUtil.this.currentPLayAdResponse;
                String adrespositionid2 = adListPositionResponse4 != null ? adListPositionResponse4.getAdrespositionid() : "";
                AdListPositionResponse adListPositionResponse5 = RewardAdUtil.this.currentPLayAdResponse;
                String adpositioncode2 = adListPositionResponse5 != null ? adListPositionResponse5.getAdpositioncode() : "";
                AdListPositionResponse adListPositionResponse6 = RewardAdUtil.this.currentPLayAdResponse;
                rewardInterface.onReward(true, str2, adrespositionid2, adpositioncode2, "applovinMax", adListPositionResponse6 != null ? adListPositionResponse6.getAdpositioncode() : "");
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$I丨L, reason: invalid class name */
    public class IL implements Runnable {
        public IL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RewardAdUtil.this.maxRewardedAd == null || RewardAdUtil.this.mContext == null) {
                return;
            }
            RewardAdUtil.this.isRequest = true;
            RewardAdUtil.this.requestTime = System.currentTimeMillis();
            RewardAdUtil.this.maxRewardedAd.loadAd();
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$I丨iL, reason: invalid class name */
    public class IiL implements Runnable {
        public IiL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RewardAdUtil.this.mContext == null || RewardAdUtil.this.requestAdResponse == null) {
                return;
            }
            RewardAdUtil rewardAdUtil = RewardAdUtil.this;
            rewardAdUtil.loadTopOnAd(rewardAdUtil.requestAdResponse);
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$Ll丨1, reason: invalid class name */
    public class Ll1 extends RewardedAdLoadCallback {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ AdListPositionResponse f29207IL1Iii;

        /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$Ll丨1$IL1Iii */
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
                RewardAdUtil.this.adMobRewardedAd = null;
                Ll1 ll1 = Ll1.this;
                RewardAdUtil.this.loadAdmobAd(ll1.f29207IL1Iii);
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdFailedToShowFullScreenContent(AdError adError) {
                super.onAdFailedToShowFullScreenContent(adError);
                RewardAdUtil.this.adMobRewardedAd = null;
                Ll1 ll1 = Ll1.this;
                RewardAdUtil.this.loadAdmobAd(ll1.f29207IL1Iii);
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

        /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$Ll丨1$ILil */
        public class ILil implements OnPaidEventListener {
            public ILil() {
            }

            @Override // com.google.android.gms.ads.OnPaidEventListener
            public void onPaidEvent(AdValue adValue) {
                JSONObject jSONObject;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject = new JSONObject(RewardAdUtil.this.adMobRewardedAd.getResponseInfo().toString());
                    } catch (Exception unused) {
                        jSONObject = new JSONObject();
                        jSONObject.put("parse_error", true);
                    }
                    jSONObject2.put("returnJson", jSONObject);
                    jSONObject2.put("currency", adValue.getCurrencyCode());
                    jSONObject2.put("publisherRevenue", adValue.getValueMicros());
                    jSONObject2.put("networkName", RewardAdUtil.this.adMobRewardedAd.getResponseInfo().getMediationAdapterClassName());
                    jSONObject2.put("adCode", RewardAdUtil.this.currentPLayAdResponse.getAdpositioncode());
                    jSONObject2.put("adPositionClass", "rewarded_video");
                    jSONObject2.put("adgroupName", RewardAdUtil.this.currentPLayAdResponse.adPositionName);
                    jSONObject2.put("adunitId", RewardAdUtil.this.currentPLayAdResponse.getAdrespositionid());
                    jSONObject2.put("impressionId", RewardAdUtil.this.adMobRewardedAd.getResponseInfo().getResponseId());
                    jSONObject2.put("adType", "admob");
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject2);
                    ADManage.getInstance().getRewardListener().logAdmobAdRevenue(RewardAdUtil.this.adMobRewardedAd.getAdUnitId(), RewardAdUtil.this.adMobRewardedAd.getResponseInfo(), adValue, "rewarded");
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        public Ll1(AdListPositionResponse adListPositionResponse) {
            this.f29207IL1Iii = adListPositionResponse;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            RewardAdUtil.this.adMobRewardedAd = null;
            RewardAdUtil.this.isRequest = false;
            RewardAdUtil.this.retryAttempt++;
            long millis = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, Math.min(8, RewardAdUtil.this.retryAttempt)));
            if (RewardAdUtil.this.handler == null || RewardAdUtil.this.admobRunnable == null || RewardAdUtil.this.retryAttempt > 8) {
                return;
            }
            RewardAdUtil.this.handler.postDelayed(RewardAdUtil.this.admobRunnable, millis);
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(RewardedAd rewardedAd) {
            RewardAdUtil.this.adMobRewardedAd = rewardedAd;
            RewardAdUtil.this.isRequest = false;
            RewardAdUtil.this.retryAttempt = 1;
            RewardAdUtil.this.adMobRewardedAd.setFullScreenContentCallback(new IL1Iii());
            RewardAdUtil.this.adMobRewardedAd.setOnPaidEventListener(new ILil());
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements TUAdRevenueListener {
        public L11I() {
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
                    jSONObject.put("adCode", RewardAdUtil.this.currentPLayAdResponse.getAdpositioncode());
                    jSONObject.put("adPositionClass", "rewarded_video");
                    jSONObject.put("adgroupName", RewardAdUtil.this.currentPLayAdResponse.adPositionName);
                    jSONObject.put("adunitId", RewardAdUtil.this.currentPLayAdResponse.getAdrespositionid());
                    jSONObject.put("impressionId", tUAdInfo.getPlacementId());
                    jSONObject.put("adType", "topon");
                    ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public interface RewardAdReadyListener {
        void isRewardAdReady(boolean z);
    }

    /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Runnable {
        public iILLL1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RewardAdUtil.this.mContext == null || RewardAdUtil.this.requestAdResponse == null) {
                return;
            }
            RewardAdUtil rewardAdUtil = RewardAdUtil.this;
            rewardAdUtil.loadPangleAd(rewardAdUtil.requestAdResponse);
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$lIi丨I, reason: invalid class name */
    public class lIiI implements OnUserEarnedRewardListener {
        public lIiI() {
        }

        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
        public void onUserEarnedReward(RewardItem rewardItem) {
            String str;
            if (rewardItem != null) {
                RewardAdUtil rewardAdUtil = RewardAdUtil.this;
                String str2 = rewardItem.getAmount() + "";
                AdListPositionResponse adListPositionResponse = RewardAdUtil.this.currentPLayAdResponse;
                String adrespositionid = adListPositionResponse != null ? adListPositionResponse.getAdrespositionid() : "";
                AdListPositionResponse adListPositionResponse2 = RewardAdUtil.this.currentPLayAdResponse;
                String adpositioncode = adListPositionResponse2 != null ? adListPositionResponse2.getAdpositioncode() : "";
                AdListPositionResponse adListPositionResponse3 = RewardAdUtil.this.currentPLayAdResponse;
                rewardAdUtil.saveIncentiveVideoReward(str2, adrespositionid, adpositioncode, "admob", adListPositionResponse3 != null ? adListPositionResponse3.getAdpositioncode() : "");
            }
            if (RewardAdUtil.this.rewardInterface != null) {
                RewardInterface rewardInterface = RewardAdUtil.this.rewardInterface;
                if (rewardItem != null) {
                    str = rewardItem.getAmount() + "";
                } else {
                    str = "";
                }
                AdListPositionResponse adListPositionResponse4 = RewardAdUtil.this.currentPLayAdResponse;
                String adrespositionid2 = adListPositionResponse4 != null ? adListPositionResponse4.getAdrespositionid() : "";
                AdListPositionResponse adListPositionResponse5 = RewardAdUtil.this.currentPLayAdResponse;
                String adpositioncode2 = adListPositionResponse5 != null ? adListPositionResponse5.getAdpositioncode() : "";
                AdListPositionResponse adListPositionResponse6 = RewardAdUtil.this.currentPLayAdResponse;
                rewardInterface.onReward(true, str, adrespositionid2, adpositioncode2, "admob", adListPositionResponse6 != null ? adListPositionResponse6.getAdpositioncode() : "");
            }
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {
        public lLi1LL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RewardAdUtil.this.mContext == null || RewardAdUtil.this.requestAdResponse == null) {
                return;
            }
            RewardAdUtil rewardAdUtil = RewardAdUtil.this;
            rewardAdUtil.loadAdmobAd(rewardAdUtil.requestAdResponse);
        }
    }

    /* JADX INFO: renamed from: com.ruite.ad.reward.RewardAdUtil$丨il, reason: invalid class name and case insensitive filesystem */
    public class C3213il implements TURewardVideoListener {
        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdPlayClicked(TUAdInfo tUAdInfo) {
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdPlayEnd(TUAdInfo tUAdInfo) {
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdPlayStart(TUAdInfo tUAdInfo) {
        }

        public C3213il() {
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onReward(TUAdInfo tUAdInfo) {
            if (tUAdInfo != null) {
                RewardAdUtil rewardAdUtil = RewardAdUtil.this;
                String str = tUAdInfo.getScenarioRewardNumber() + "";
                AdListPositionResponse adListPositionResponse = RewardAdUtil.this.currentPLayAdResponse;
                String adrespositionid = adListPositionResponse != null ? adListPositionResponse.getAdrespositionid() : "";
                AdListPositionResponse adListPositionResponse2 = RewardAdUtil.this.currentPLayAdResponse;
                String adpositioncode = adListPositionResponse2 != null ? adListPositionResponse2.getAdpositioncode() : "";
                AdListPositionResponse adListPositionResponse3 = RewardAdUtil.this.currentPLayAdResponse;
                rewardAdUtil.saveIncentiveVideoReward(str, adrespositionid, adpositioncode, "topon", adListPositionResponse3 != null ? adListPositionResponse3.getAdpositioncode() : "");
            }
            if (RewardAdUtil.this.rewardInterface != null) {
                RewardInterface rewardInterface = RewardAdUtil.this.rewardInterface;
                String str2 = tUAdInfo.getScenarioRewardNumber() + "";
                AdListPositionResponse adListPositionResponse4 = RewardAdUtil.this.currentPLayAdResponse;
                String adrespositionid2 = adListPositionResponse4 != null ? adListPositionResponse4.getAdrespositionid() : "";
                AdListPositionResponse adListPositionResponse5 = RewardAdUtil.this.currentPLayAdResponse;
                String adpositioncode2 = adListPositionResponse5 != null ? adListPositionResponse5.getAdpositioncode() : "";
                AdListPositionResponse adListPositionResponse6 = RewardAdUtil.this.currentPLayAdResponse;
                rewardInterface.onReward(true, str2, adrespositionid2, adpositioncode2, "topon", adListPositionResponse6 != null ? adListPositionResponse6.getAdpositioncode() : "");
            }
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdClosed(TUAdInfo tUAdInfo) {
            if (RewardAdUtil.this.mTopOnRewardVideoAd != null) {
                RewardAdUtil.this.isRequest = true;
                RewardAdUtil.this.requestTime = System.currentTimeMillis();
                RewardAdUtil.this.mTopOnRewardVideoAd.load();
            }
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdFailed(com.thinkup.core.api.AdError adError) {
            RewardAdUtil.this.isRequest = false;
            RewardAdUtil.this.retryAttempt++;
            long millis = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, Math.min(8, RewardAdUtil.this.retryAttempt)));
            if (RewardAdUtil.this.handler == null || RewardAdUtil.this.topOnRunnable == null || RewardAdUtil.this.retryAttempt > 8) {
                return;
            }
            RewardAdUtil.this.handler.postDelayed(RewardAdUtil.this.topOnRunnable, millis);
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdLoaded() {
            RewardAdUtil.this.isRequest = false;
            RewardAdUtil.this.retryAttempt = 1;
        }

        @Override // com.thinkup.rewardvideo.api.TURewardVideoListener
        public void onRewardedVideoAdPlayFailed(com.thinkup.core.api.AdError adError, TUAdInfo tUAdInfo) {
            if (RewardAdUtil.this.mTopOnRewardVideoAd != null) {
                RewardAdUtil.this.isRequest = true;
                RewardAdUtil.this.requestTime = System.currentTimeMillis();
                RewardAdUtil.this.mTopOnRewardVideoAd.load();
            }
        }
    }

    private void playAdmobAd(AdListPositionResponse adListPositionResponse) {
        Activity activity;
        RewardedAd rewardedAd = this.adMobRewardedAd;
        if (rewardedAd == null || (activity = this.mContext) == null) {
            return;
        }
        rewardedAd.show(activity, new lIiI());
    }

    private void playApplovinMaxAd(AdListPositionResponse adListPositionResponse) {
        MaxRewardedAd maxRewardedAd = this.maxRewardedAd;
        if (maxRewardedAd == null || !maxRewardedAd.isReady()) {
            ToastUtils.showLong(this.mContext, R.string.show_video_coins);
        } else {
            this.maxRewardedAd.showAd(adListPositionResponse.adPositionName);
        }
    }

    private void playPangleAd(AdListPositionResponse adListPositionResponse) {
        PAGRewardedAd pAGRewardedAd = this.pangleRewardedAd;
        if (pAGRewardedAd == null || !pAGRewardedAd.isReady()) {
            ToastUtils.showLong(this.mContext, R.string.show_video_coins);
        } else {
            this.pangleRewardedAd.show(this.mContext);
        }
    }

    private void playTopOnAd(AdListPositionResponse adListPositionResponse) {
        TURewardVideoAd tURewardVideoAd = this.mTopOnRewardVideoAd;
        if (tURewardVideoAd == null || !tURewardVideoAd.isAdReady()) {
            ToastUtils.showLong(this.mContext, R.string.show_video_coins);
        } else {
            this.mTopOnRewardVideoAd.show(this.mContext, new TUShowConfig.Builder().scenarioId(adListPositionResponse.adPositionName).build());
        }
    }

    public void destroy() {
        Runnable runnable;
        Runnable runnable2;
        Runnable runnable3;
        Runnable runnable4;
        this.rewardInterface = null;
        MaxRewardedAd maxRewardedAd = this.maxRewardedAd;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        this.maxRewardedAd = null;
        Handler handler = this.handler;
        if (handler != null && (runnable4 = this.runnable) != null) {
            handler.removeCallbacks(runnable4);
        }
        this.adMobRewardedAd = null;
        Handler handler2 = this.handler;
        if (handler2 != null && (runnable3 = this.admobRunnable) != null) {
            handler2.removeCallbacks(runnable3);
        }
        this.pangleRewardedAd = null;
        Handler handler3 = this.handler;
        if (handler3 != null && (runnable2 = this.pangleRunnable) != null) {
            handler3.removeCallbacks(runnable2);
        }
        this.mTopOnRewardVideoAd = null;
        Handler handler4 = this.handler;
        if (handler4 == null || (runnable = this.topOnRunnable) == null) {
            return;
        }
        handler4.removeCallbacks(runnable);
    }

    public boolean isRewardAdReady() {
        MaxRewardedAd maxRewardedAd = this.maxRewardedAd;
        if ((maxRewardedAd != null && maxRewardedAd.isReady()) || this.adMobRewardedAd != null) {
            return true;
        }
        PAGRewardedAd pAGRewardedAd = this.pangleRewardedAd;
        if (pAGRewardedAd != null && pAGRewardedAd.isReady()) {
            return true;
        }
        TURewardVideoAd tURewardVideoAd = this.mTopOnRewardVideoAd;
        return tURewardVideoAd != null && tURewardVideoAd.isAdReady();
    }

    public void playRewardAd(String str, RewardInterface rewardInterface) {
        this.rewardInterface = rewardInterface;
        isExit = false;
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
        if (adListPositionResponse == null || !adListPositionResponse.getEnableflag().equals("1")) {
            return;
        }
        if ("10".equals(adListPositionResponse.getAdresourceid())) {
            this.currentPLayAdResponse = adListPositionResponse;
            playApplovinMaxAd(adListPositionResponse);
            return;
        }
        if ("11".equals(adListPositionResponse.getAdresourceid())) {
            this.currentPLayAdResponse = adListPositionResponse;
            playAdmobAd(adListPositionResponse);
        } else if (b.j.equals(adListPositionResponse.getAdresourceid())) {
            this.currentPLayAdResponse = adListPositionResponse;
            playPangleAd(adListPositionResponse);
        } else if ("12".equals(adListPositionResponse.getAdresourceid())) {
            this.currentPLayAdResponse = adListPositionResponse;
            playTopOnAd(adListPositionResponse);
        }
    }

    public static RewardAdUtil getInstance() {
        if (rewardAdUtil == null) {
            synchronized (RewardAdUtil.class) {
                try {
                    if (rewardAdUtil == null) {
                        rewardAdUtil = new RewardAdUtil();
                    }
                } finally {
                }
            }
        }
        return rewardAdUtil;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAdmobAd(AdListPositionResponse adListPositionResponse) {
        Runnable runnable;
        if (this.adMobRewardedAd == null && this.mContext != null) {
            if (System.currentTimeMillis() - this.requestTime > 60000) {
                this.isRequest = false;
            }
            if (this.isRequest || this.adMobRewardedAd != null) {
                return;
            }
            this.isRequest = true;
            this.requestTime = System.currentTimeMillis();
            Handler handler = this.handler;
            if (handler != null && (runnable = this.admobRunnable) != null) {
                handler.removeCallbacks(runnable);
            }
            RewardedAd.load(this.mContext, adListPositionResponse.getAdrespositionid(), new AdRequest.Builder().build(), new Ll1(adListPositionResponse));
        }
    }

    private void loadApplovinMaxAd(AdListPositionResponse adListPositionResponse) {
        Runnable runnable;
        Activity activity;
        MaxRewardedAd maxRewardedAd = this.maxRewardedAd;
        if (maxRewardedAd == null || !maxRewardedAd.isReady()) {
            if (!(ADManage.getInstance().activity == null && this.mContext == null) && AppLovinSdk.getInstance(this.mContext).isInitialized()) {
                if (!TextUtils.isEmpty(ADManage.getInstance().getUserID()) && (activity = this.mContext) != null && activity.getApplicationContext() != null) {
                    AppLovinSdk.getInstance(this.mContext.getApplicationContext()).getSettings().setUserIdentifier(ADManage.getInstance().getUserID());
                }
                if (System.currentTimeMillis() - this.requestTime > 60000) {
                    this.isRequest = false;
                }
                if (this.isRequest) {
                    return;
                }
                this.maxRewardedAd = MaxRewardedAd.getInstance(adListPositionResponse.getAdrespositionid(), ADManage.getInstance().activity == null ? this.mContext : ADManage.getInstance().activity);
                setMaxListener();
                this.maxRewardedAd.loadAd();
                this.isRequest = true;
                this.requestTime = System.currentTimeMillis();
                Handler handler = this.handler;
                if (handler == null || (runnable = this.runnable) == null) {
                    return;
                }
                handler.removeCallbacks(runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadPangleAd(AdListPositionResponse adListPositionResponse) {
        Activity activity;
        Runnable runnable;
        PAGRewardedAd pAGRewardedAd = this.pangleRewardedAd;
        if ((pAGRewardedAd == null || !pAGRewardedAd.isReady()) && this.mContext != null) {
            if (System.currentTimeMillis() - this.requestTime > 60000) {
                this.isRequest = false;
            }
            if (this.isRequest) {
                return;
            }
            PAGRewardedAd pAGRewardedAd2 = this.pangleRewardedAd;
            if (pAGRewardedAd2 == null || !(pAGRewardedAd2 == null || pAGRewardedAd2.isReady())) {
                this.isRequest = true;
                this.requestTime = System.currentTimeMillis();
                Handler handler = this.handler;
                if (handler != null && (runnable = this.pangleRunnable) != null) {
                    handler.removeCallbacks(runnable);
                }
                PAGRewardedRequest pAGRewardedRequest = new PAGRewardedRequest(this.mContext);
                if (!TextUtils.isEmpty(ADManage.getInstance().getUserID()) && (activity = this.mContext) != null && activity.getApplicationContext() != null) {
                    HashMap map = new HashMap();
                    map.put("media_extra", ADManage.getInstance().getUserID());
                    pAGRewardedRequest.setExtraInfo(map);
                }
                PAGRewardedAd.loadAd(adListPositionResponse.getAdrespositionid(), pAGRewardedRequest, new ILL(adListPositionResponse));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadTopOnAd(AdListPositionResponse adListPositionResponse) {
        Runnable runnable;
        TURewardVideoAd tURewardVideoAd = this.mTopOnRewardVideoAd;
        if ((tURewardVideoAd == null || !tURewardVideoAd.isAdReady()) && this.mContext != null) {
            if (System.currentTimeMillis() - this.requestTime > 60000) {
                this.isRequest = false;
            }
            if (this.isRequest) {
                return;
            }
            if (this.mTopOnRewardVideoAd == null) {
                this.mTopOnRewardVideoAd = new TURewardVideoAd(this.mContext, adListPositionResponse.getAdrespositionid());
                if (!TextUtils.isEmpty(ADManage.getInstance().getUserID())) {
                    HashMap map = new HashMap();
                    map.put("user_id", ADManage.getInstance().getUserID());
                    this.mTopOnRewardVideoAd.setLocalExtra(map);
                }
                this.mTopOnRewardVideoAd.setAdRevenueListener(new L11I());
                this.mTopOnRewardVideoAd.setAdListener(new C3213il());
            }
            this.mTopOnRewardVideoAd.load();
            this.isRequest = true;
            this.requestTime = System.currentTimeMillis();
            Handler handler = this.handler;
            if (handler == null || (runnable = this.topOnRunnable) == null) {
                return;
            }
            handler.removeCallbacks(runnable);
        }
    }

    private void setMaxListener() {
        MaxRewardedAd maxRewardedAd = this.maxRewardedAd;
        if (maxRewardedAd == null) {
            return;
        }
        maxRewardedAd.setListener(new ILil());
        this.maxRewardedAd.setRevenueListener(new I1I());
    }

    public void loadRewardAd() {
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(GoogleADConstant.ACTIVE_CHECK_IN);
        if (adListPositionResponse != null) {
            this.requestAdResponse = adListPositionResponse;
            if (adListPositionResponse.getEnableflag().equals("1")) {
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
    }

    public void setCurrentActivity(Activity activity) {
        this.mContext = activity;
    }

    private void playAdmobAd(boolean z, AdListPositionResponse adListPositionResponse) {
        Activity activity;
        RewardedAd rewardedAd = this.adMobRewardedAd;
        if (rewardedAd != null && (activity = this.mContext) != null) {
            rewardedAd.show(activity, new IL1Iii());
        } else {
            if (z) {
                if (ADManage.getInstance().getRewardListener() != null) {
                    ADManage.getInstance().getRewardListener().showAdNotAvailableDialog();
                    return;
                }
                return;
            }
            ToastUtils.showLong(this.mContext, R.string.show_video_coins);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveIncentiveVideoReward(String str, String str2, String str3, String str4, String str5) {
        if (ADManage.getInstance().getRewardListener() == null) {
            String str6 = ADManage.TAG;
        } else {
            ADManage.getInstance().getRewardListener().uploadInfo(str, str2, str3, str4, str5);
        }
    }

    private void playApplovinMaxAd(boolean z, AdListPositionResponse adListPositionResponse) {
        MaxRewardedAd maxRewardedAd = this.maxRewardedAd;
        if (maxRewardedAd != null && maxRewardedAd.isReady()) {
            this.maxRewardedAd.showAd(adListPositionResponse.adPositionName);
        } else {
            if (z) {
                if (ADManage.getInstance().getRewardListener() != null) {
                    ADManage.getInstance().getRewardListener().showAdNotAvailableDialog();
                    return;
                }
                return;
            }
            ToastUtils.showLong(this.mContext, R.string.show_video_coins);
        }
    }

    private void playPangleAd(boolean z, AdListPositionResponse adListPositionResponse) {
        PAGRewardedAd pAGRewardedAd = this.pangleRewardedAd;
        if (pAGRewardedAd != null && pAGRewardedAd.isReady()) {
            this.pangleRewardedAd.show(this.mContext);
        } else {
            if (z) {
                if (ADManage.getInstance().getRewardListener() != null) {
                    ADManage.getInstance().getRewardListener().showAdNotAvailableDialog();
                    return;
                }
                return;
            }
            ToastUtils.showLong(this.mContext, R.string.show_video_coins);
        }
    }

    public boolean isRewardAdReady(String str) {
        if (!ADUtil.isShowAdViewByCode(str)) {
            return false;
        }
        MaxRewardedAd maxRewardedAd = this.maxRewardedAd;
        if ((maxRewardedAd != null && maxRewardedAd.isReady()) || this.adMobRewardedAd != null) {
            return true;
        }
        PAGRewardedAd pAGRewardedAd = this.pangleRewardedAd;
        if (pAGRewardedAd != null && pAGRewardedAd.isReady()) {
            return true;
        }
        TURewardVideoAd tURewardVideoAd = this.mTopOnRewardVideoAd;
        return tURewardVideoAd != null && tURewardVideoAd.isAdReady();
    }

    private void playTopOnAd(boolean z, AdListPositionResponse adListPositionResponse) {
        TURewardVideoAd tURewardVideoAd = this.mTopOnRewardVideoAd;
        if (tURewardVideoAd != null && tURewardVideoAd.isAdReady()) {
            this.mTopOnRewardVideoAd.show(this.mContext, new TUShowConfig.Builder().scenarioId(adListPositionResponse.adPositionName).build());
        } else {
            if (z) {
                if (ADManage.getInstance().getRewardListener() != null) {
                    ADManage.getInstance().getRewardListener().showAdNotAvailableDialog();
                    return;
                }
                return;
            }
            ToastUtils.showLong(this.mContext, R.string.show_video_coins);
        }
    }

    public void isRewardAdReady(RewardAdReadyListener rewardAdReadyListener) {
        MaxRewardedAd maxRewardedAd = this.maxRewardedAd;
        if (maxRewardedAd != null && maxRewardedAd.isReady()) {
            rewardAdReadyListener.isRewardAdReady(true);
            return;
        }
        if (this.adMobRewardedAd != null) {
            rewardAdReadyListener.isRewardAdReady(true);
            return;
        }
        PAGRewardedAd pAGRewardedAd = this.pangleRewardedAd;
        if (pAGRewardedAd != null && pAGRewardedAd.isReady()) {
            rewardAdReadyListener.isRewardAdReady(true);
            return;
        }
        TURewardVideoAd tURewardVideoAd = this.mTopOnRewardVideoAd;
        if (tURewardVideoAd != null && tURewardVideoAd.isAdReady()) {
            rewardAdReadyListener.isRewardAdReady(true);
        } else {
            rewardAdReadyListener.isRewardAdReady(false);
        }
    }

    public void playRewardAd(String str, RewardInterface rewardInterface, boolean z) {
        this.rewardInterface = rewardInterface;
        isExit = false;
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
        if (adListPositionResponse == null || !adListPositionResponse.getEnableflag().equals("1")) {
            return;
        }
        if ("10".equals(adListPositionResponse.getAdresourceid())) {
            this.currentPLayAdResponse = adListPositionResponse;
            playApplovinMaxAd(z, adListPositionResponse);
            return;
        }
        if ("11".equals(adListPositionResponse.getAdresourceid())) {
            this.currentPLayAdResponse = adListPositionResponse;
            playAdmobAd(z, adListPositionResponse);
        } else if (b.j.equals(adListPositionResponse.getAdresourceid())) {
            this.currentPLayAdResponse = adListPositionResponse;
            playPangleAd(z, adListPositionResponse);
        } else if ("12".equals(adListPositionResponse.getAdresourceid())) {
            this.currentPLayAdResponse = adListPositionResponse;
            playTopOnAd(z, adListPositionResponse);
        }
    }
}
