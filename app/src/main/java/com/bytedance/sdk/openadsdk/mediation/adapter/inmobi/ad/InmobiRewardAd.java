package com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.ad;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.InmobiAdapterUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardItem;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class InmobiRewardAd extends PAGMRewardAd {
    private final PAGMAdLoadCallback<PAGMRewardAd> mCallback;
    private final PAGMRewardAdConfiguration mConfiguration;
    private InMobiInterstitial mInMobiInterstitial;

    private InterstitialAdEventListener getRewardAdEventListener() {
        return new InterstitialAdEventListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.ad.InmobiRewardAd.1
            @Override // com.inmobi.ads.listeners.AdEventListener
            public /* bridge */ /* synthetic */ void onAdClicked(@NonNull InMobiInterstitial inMobiInterstitial, Map map) {
                onAdClicked2(inMobiInterstitial, (Map<Object, Object>) map);
            }

            @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
            public void onAdDismissed(@NonNull InMobiInterstitial inMobiInterstitial) {
                PAGMLog.d(InmobiAdapterUtils.TAG, "trigger inmobi reward onAdDismissed()");
                PAGMRewardAdCallback pAGMRewardAdCallback = InmobiRewardAd.this.pagmRewardAdCallback;
                if (pAGMRewardAdCallback != null) {
                    pAGMRewardAdCallback.onAdDismissed();
                }
            }

            @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
            public void onAdDisplayFailed(@NonNull InMobiInterstitial inMobiInterstitial) {
                PAGMLog.d(InmobiAdapterUtils.TAG, "trigger inmobi reward onAdDisplayFailed()");
                PAGMRewardAdCallback pAGMRewardAdCallback = InmobiRewardAd.this.pagmRewardAdCallback;
                if (pAGMRewardAdCallback != null) {
                    pAGMRewardAdCallback.onAdShowFailed(InmobiAdapterUtils.getInmobiAdnError(300));
                }
            }

            @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
            public void onAdDisplayed(@NonNull InMobiInterstitial inMobiInterstitial, @NonNull AdMetaInfo adMetaInfo) {
                PAGMLog.d(InmobiAdapterUtils.TAG, "trigger inmobi reward onAdDisplayed()");
                PAGMRewardAdCallback pAGMRewardAdCallback = InmobiRewardAd.this.pagmRewardAdCallback;
                if (pAGMRewardAdCallback != null) {
                    pAGMRewardAdCallback.onAdShowed();
                }
            }

            @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
            public void onRewardsUnlocked(@NonNull InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
                int i = 1;
                if (map == null || map.size() == 0) {
                    if (InmobiRewardAd.this.pagmRewardAdCallback != null) {
                        InmobiRewardAd.this.pagmRewardAdCallback.onUserEarnedRewardFail(InmobiAdapterUtils.getInmobiAdnError(301));
                        return;
                    }
                    return;
                }
                Iterator<Object> it = map.keySet().iterator();
                String string = "";
                String str = "";
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String string2 = next.toString();
                    Object obj = map.get(next);
                    if (obj != null) {
                        string = obj.toString();
                    }
                    if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                        str = string2;
                        break;
                    }
                    str = string2;
                }
                if (!TextUtils.isEmpty(string)) {
                    try {
                        i = Integer.parseInt(string);
                    } catch (NumberFormatException unused) {
                        PAGMLog.e(InmobiAdapterUtils.TAG, "NumberFormatException occurred when getting reward, reward amount = 1 by default");
                    }
                }
                if (InmobiRewardAd.this.pagmRewardAdCallback != null) {
                    InmobiRewardAd.this.pagmRewardAdCallback.onUserEarnedReward(new PAGMRewardItem(i, str));
                }
            }

            /* JADX INFO: renamed from: onAdClicked, reason: avoid collision after fix types in other method */
            public void onAdClicked2(@NonNull InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
                PAGMLog.d(InmobiAdapterUtils.TAG, "trigger inmobi reward onAdClicked()");
                PAGMRewardAdCallback pAGMRewardAdCallback = InmobiRewardAd.this.pagmRewardAdCallback;
                if (pAGMRewardAdCallback != null) {
                    pAGMRewardAdCallback.onAdClicked();
                }
            }

            @Override // com.inmobi.ads.listeners.AdEventListener
            public void onAdImpression(@NonNull InMobiInterstitial inMobiInterstitial) {
                PAGMLog.d(InmobiAdapterUtils.TAG, "trigger inmobi reward onAdImpression()");
                super.onAdImpression(inMobiInterstitial);
            }

            @Override // com.inmobi.ads.listeners.AdEventListener
            public void onAdLoadFailed(@NonNull InMobiInterstitial inMobiInterstitial, @NonNull InMobiAdRequestStatus inMobiAdRequestStatus) {
                PAGMErrorModel inmobiAdnError = InmobiAdapterUtils.getInmobiAdnError(inMobiAdRequestStatus);
                InmobiRewardAd.this.mCallback.onFailure(inmobiAdnError);
                PAGMLog.e(InmobiAdapterUtils.TAG, "load inmobi reward ad fail, reason is:" + inmobiAdnError.getErrorMessage());
            }

            @Override // com.inmobi.ads.listeners.AdEventListener
            public void onAdLoadSucceeded(@NonNull InMobiInterstitial inMobiInterstitial, @NonNull AdMetaInfo adMetaInfo) {
                PAGMLog.d(InmobiAdapterUtils.TAG, "trigger inmobi reward onAdLoadSucceeded()");
                InmobiRewardAd inmobiRewardAd = InmobiRewardAd.this;
                InmobiAdapterUtils.setCpmAfterAdLoaded(inmobiRewardAd, inmobiRewardAd.mConfiguration, adMetaInfo);
                InmobiRewardAd.this.mCallback.onSuccess(InmobiRewardAd.this);
            }
        };
    }

    public void loadAd() {
        Context context = this.mConfiguration.getContext();
        long placementId = InmobiAdapterUtils.getPlacementId(this.mConfiguration.getServerParameters());
        if (context == null) {
            this.mCallback.onFailure(InmobiAdapterUtils.getAdapterError(101));
            return;
        }
        if (placementId == 0) {
            this.mCallback.onFailure(InmobiAdapterUtils.getAdapterError(104));
            return;
        }
        InterstitialAdEventListener rewardAdEventListener = getRewardAdEventListener();
        InmobiAdapterUtils.updatePrivacyStatus(this.mConfiguration.getGdprConsent(), this.mConfiguration.getDoNotSell(), this.mConfiguration.getChildDirected());
        this.mInMobiInterstitial = new InMobiInterstitial(context, placementId, rewardAdEventListener);
        PAGMLog.d(InmobiAdapterUtils.TAG, "begin to load inmobi reward ad");
        this.mInMobiInterstitial.load();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd
    public void showAd(Activity activity, Map<String, Object> map) {
        this.mInMobiInterstitial.show();
    }

    public InmobiRewardAd(PAGMRewardAdConfiguration pAGMRewardAdConfiguration, PAGMAdLoadCallback<PAGMRewardAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMRewardAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }
}
