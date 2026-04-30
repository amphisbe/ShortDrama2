package com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.ad;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralAdapterUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralMediationAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class MintegralInterstitialAd extends PAGMInterstitialAd implements NewInterstitialListener {
    protected String adUnitId;
    protected boolean isLoadSuccess = false;
    protected final PAGMAdLoadCallback<PAGMInterstitialAd> mCallback;
    protected final PAGMInterstitialAdConfiguration mConfiguration;
    private MBBidNewInterstitialHandler mbBidNewInterstitialHandler;
    private MBNewInterstitialHandler mbNewInterstitialHandler;
    protected String placementId;

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onAdCloseWithNIReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onEndcardShow(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onLoadCampaignSuccess(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onResourceLoadSuccess(MBridgeIds mBridgeIds) {
        this.isLoadSuccess = true;
        this.mCallback.onSuccess(this);
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onVideoComplete(MBridgeIds mBridgeIds) {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        MBNewInterstitialHandler mBNewInterstitialHandler = this.mbNewInterstitialHandler;
        if (mBNewInterstitialHandler != null && this.isLoadSuccess) {
            return mBNewInterstitialHandler.getRequestId();
        }
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.mbBidNewInterstitialHandler;
        return mBBidNewInterstitialHandler != null ? mBBidNewInterstitialHandler.getRequestId() : super.getReqId();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public PAGMBaseAd.AdIsReadyStatus isReadyStatus() {
        MBNewInterstitialHandler mBNewInterstitialHandler = this.mbNewInterstitialHandler;
        if (mBNewInterstitialHandler != null) {
            return mBNewInterstitialHandler.isReady() ? PAGMBaseAd.AdIsReadyStatus.AD_IS_READY : PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY;
        }
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.mbBidNewInterstitialHandler;
        return mBBidNewInterstitialHandler != null ? mBBidNewInterstitialHandler.isBidReady() ? PAGMBaseAd.AdIsReadyStatus.AD_IS_READY : PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY : PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY;
    }

    public void loadAd() {
        Bundle serverParameters = this.mConfiguration.getServerParameters();
        Context context = this.mConfiguration.getContext();
        this.placementId = serverParameters.getString(MintegralAdapterUtils.KEY_PLACEMENT_ID);
        this.adUnitId = serverParameters.getString("adn_slot_id");
        if (context == null) {
            this.mCallback.onFailure(MintegralAdapterUtils.getAdapterError(106));
            return;
        }
        if (TextUtils.isEmpty(this.placementId)) {
            this.placementId = "";
        }
        if (TextUtils.isEmpty(this.adUnitId)) {
            this.mCallback.onFailure(MintegralAdapterUtils.getAdapterError(103));
            return;
        }
        MintegralAdapterUtils.setPAConsent(this.mConfiguration.getPAConsent());
        if (!TextUtils.isEmpty(this.mConfiguration.getBidResponse())) {
            this.mbBidNewInterstitialHandler = new MBBidNewInterstitialHandler(context, this.placementId, this.adUnitId);
            int muteAudioStatus = MintegralAdapterUtils.getMuteAudioStatus(this.mConfiguration);
            if (muteAudioStatus != -1) {
                this.mbBidNewInterstitialHandler.playVideoMute(muteAudioStatus == 1 ? 1 : 2);
            }
            this.mbBidNewInterstitialHandler.setInterstitialVideoListener(this);
            this.mbBidNewInterstitialHandler.loadFromBid(this.mConfiguration.getBidResponse());
            return;
        }
        Map<String, MBNewInterstitialHandler> map = MintegralMediationAdapter.S_INTERSTITIAL_VIDEO_HANDLER_HASH_MAP;
        if (map.containsKey(this.adUnitId)) {
            this.mbNewInterstitialHandler = map.get(this.adUnitId);
        } else {
            MBNewInterstitialHandler mBNewInterstitialHandler = new MBNewInterstitialHandler(context, this.placementId, this.adUnitId);
            this.mbNewInterstitialHandler = mBNewInterstitialHandler;
            map.put(this.adUnitId, mBNewInterstitialHandler);
        }
        int muteAudioStatus2 = MintegralAdapterUtils.getMuteAudioStatus(this.mConfiguration);
        if (muteAudioStatus2 != -1) {
            this.mbNewInterstitialHandler.playVideoMute(muteAudioStatus2 == 1 ? 1 : 2);
        }
        this.mbNewInterstitialHandler.setInterstitialVideoListener(this);
        if (this.mbNewInterstitialHandler.isReady()) {
            this.mCallback.onSuccess(this);
        } else {
            this.mbNewInterstitialHandler.load();
        }
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onAdClicked(MBridgeIds mBridgeIds) {
        PAGMInterstitialAdCallback pAGMInterstitialAdCallback = this.pagmInterstitialAdCallback;
        if (pAGMInterstitialAdCallback != null) {
            pAGMInterstitialAdCallback.onAdClicked();
        }
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        PAGMInterstitialAdCallback pAGMInterstitialAdCallback = this.pagmInterstitialAdCallback;
        if (pAGMInterstitialAdCallback != null) {
            pAGMInterstitialAdCallback.onAdDismissed();
        }
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onAdShow(MBridgeIds mBridgeIds) {
        PAGMInterstitialAdCallback pAGMInterstitialAdCallback = this.pagmInterstitialAdCallback;
        if (pAGMInterstitialAdCallback != null) {
            pAGMInterstitialAdCallback.onAdShowed();
            this.pagmInterstitialAdCallback.onAdReturnRevenue(null);
        }
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onResourceLoadFail(MBridgeIds mBridgeIds, String str) {
        this.mCallback.onFailure(MintegralAdapterUtils.getAdnError(str));
        PAGMLog.e(MintegralAdapterUtils.TAG, "Mintegral Interstitial onResourceLoadFail, reason is:", str);
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onShowFail(MBridgeIds mBridgeIds, String str) {
        PAGMInterstitialAdCallback pAGMInterstitialAdCallback = this.pagmInterstitialAdCallback;
        if (pAGMInterstitialAdCallback != null) {
            pAGMInterstitialAdCallback.onAdShowFailed(MintegralAdapterUtils.getAdnError(str));
        }
        PAGMLog.e(MintegralAdapterUtils.TAG, "Mintegral Interstitial onAdShowFailed, reason is:", str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd
    public void showAd(Activity activity, Map<String, Object> map) {
        MBNewInterstitialHandler mBNewInterstitialHandler = this.mbNewInterstitialHandler;
        if (mBNewInterstitialHandler != null) {
            mBNewInterstitialHandler.show();
        }
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.mbBidNewInterstitialHandler;
        if (mBBidNewInterstitialHandler != null) {
            mBBidNewInterstitialHandler.showFromBid();
        }
    }

    public MintegralInterstitialAd(PAGMInterstitialAdConfiguration pAGMInterstitialAdConfiguration, PAGMAdLoadCallback<PAGMInterstitialAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMInterstitialAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }
}
