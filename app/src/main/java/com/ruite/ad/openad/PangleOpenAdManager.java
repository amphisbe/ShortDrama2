package com.ruite.ad.openad;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.ruite.ad.ADManage;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.utils.PangleAdInfoUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0003J\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/ruite/ad/openad/PangleOpenAdManager;", "", "activity", "Landroid/app/Activity;", "adCallback", "Lcom/ruite/ad/openad/AdCallback;", "adPosition", "", "<init>", "(Landroid/app/Activity;Lcom/ruite/ad/openad/AdCallback;Ljava/lang/String;)V", "mAppOpenAd", "Lcom/bytedance/sdk/openadsdk/api/open/PAGAppOpenAd;", "isLoading", "", "isLoadEnd", "loadAd", "", "isReady", "showAd", "currentActivity", "getPAGAppOpenRequest", "Lcom/bytedance/sdk/openadsdk/api/open/PAGAppOpenRequest;", "easyad_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PangleOpenAdManager {

    @Nullable
    private AdCallback adCallback;
    private boolean isLoadEnd;
    private boolean isLoading;

    @Nullable
    private PAGAppOpenAd mAppOpenAd;

    public PangleOpenAdManager(@NotNull Activity activity, @NotNull AdCallback adCallback, @NotNull String adPosition) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        this.adCallback = adCallback;
        loadAd(activity, adPosition);
    }

    private final PAGAppOpenRequest getPAGAppOpenRequest(Activity activity) {
        PAGAppOpenRequest pAGAppOpenRequest = new PAGAppOpenRequest(activity);
        pAGAppOpenRequest.setTimeout(3500);
        return pAGAppOpenRequest;
    }

    /* JADX INFO: renamed from: isLoadEnd, reason: from getter */
    public final boolean getIsLoadEnd() {
        return this.isLoadEnd;
    }

    public final boolean isReady() {
        return (this.mAppOpenAd == null || !PAGSdk.isInitSuccess() || this.mAppOpenAd == null) ? false : true;
    }

    public final void loadAd(@NotNull Activity activity, @NotNull String adPosition) {
        final AdListPositionResponse adListPositionResponse;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        if (this.isLoading || (adListPositionResponse = ADUtil.getAdListPositionResponse(adPosition)) == null) {
            return;
        }
        this.isLoading = true;
        PAGAppOpenAd.loadAd(adListPositionResponse.getAdrespositionid(), getPAGAppOpenRequest(activity), new PAGAppOpenAdLoadCallback() { // from class: com.ruite.ad.openad.PangleOpenAdManager.loadAd.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
            public void onAdLoaded(PAGAppOpenAd appOpenAd) {
                Intrinsics.checkNotNullParameter(appOpenAd, "appOpenAd");
                PangleOpenAdManager.this.isLoading = false;
                PangleOpenAdManager.this.isLoadEnd = true;
                PangleOpenAdManager.this.mAppOpenAd = appOpenAd;
                PAGAppOpenAd pAGAppOpenAd = PangleOpenAdManager.this.mAppOpenAd;
                if (pAGAppOpenAd != null) {
                    final PangleOpenAdManager pangleOpenAdManager = PangleOpenAdManager.this;
                    final AdListPositionResponse adListPositionResponse2 = adListPositionResponse;
                    pAGAppOpenAd.setAdInteractionCallback(new PAGAppOpenAdInteractionCallback() { // from class: com.ruite.ad.openad.PangleOpenAdManager$loadAd$1$onAdLoaded$1
                        @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback
                        public void onAdShowFailed(PAGErrorModel pagErrorModel) {
                            Intrinsics.checkNotNullParameter(pagErrorModel, "pagErrorModel");
                            super.onAdShowFailed(pagErrorModel);
                            pangleOpenAdManager.mAppOpenAd = null;
                            AdCallback adCallback = pangleOpenAdManager.adCallback;
                            if (adCallback != null) {
                                adCallback.close();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                        public void onAdShowed() {
                            PAGAdEcpmInfo showEcpm;
                            PAGAppOpenAd pAGAppOpenAd2 = pangleOpenAdManager.mAppOpenAd;
                            PAGRevenueInfo pAGRevenueInfo = pAGAppOpenAd2 != null ? pAGAppOpenAd2.getPAGRevenueInfo() : null;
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
                                jSONObject.put("adCode", adListPositionResponse2.getAdpositioncode());
                                jSONObject.put("adPositionClass", "appOpen_video");
                                jSONObject.put("adgroupName", adListPositionResponse2.adPositionName);
                                jSONObject.put("adunitId", adListPositionResponse2.getAdrespositionid());
                                jSONObject.put("impressionId", showEcpm.getAdUnit());
                                jSONObject.put("adType", PAGMConst.ADN_NAME_PANGLE);
                                ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                                ADManage.getInstance().getRewardListener().logPangleAdRevenue(pAGRevenueInfo);
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                        public void onAdClicked() {
                            super.onAdClicked();
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                        public void onAdDismissed() {
                            super.onAdDismissed();
                            pangleOpenAdManager.mAppOpenAd = null;
                            AdCallback adCallback = pangleOpenAdManager.adCallback;
                            if (adCallback != null) {
                                adCallback.close();
                            }
                        }
                    });
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadCallback
            public void onError(PAGErrorModel p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                PangleOpenAdManager.this.isLoading = false;
                PangleOpenAdManager.this.isLoadEnd = true;
            }
        });
    }

    public final void showAd(@NotNull Activity currentActivity) {
        PAGAppOpenAd pAGAppOpenAd;
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        if (this.mAppOpenAd == null || !PAGSdk.isInitSuccess() || (pAGAppOpenAd = this.mAppOpenAd) == null) {
            return;
        }
        pAGAppOpenAd.show(currentActivity);
    }
}
