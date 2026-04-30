package com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.ad;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralAdapterUtils;
import com.mbridge.msdk.out.MBSplashHandler;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class MintegralAppOpenAd extends PAGMAppOpenAd implements MBSplashLoadListener, MBSplashShowListener {
    protected String adUnitId;
    protected boolean isLoadSuccess = false;
    private String mBidResponse;
    protected final PAGMAdLoadCallback<PAGMAppOpenAd> mCallback;
    protected final PAGMAppOpenAdConfiguration mConfiguration;
    private MBSplashHandler mbNewInterstitialHandler;
    protected String placementId;

    @Override // com.mbridge.msdk.out.MBSplashLoadListener
    public void isSupportZoomOut(MBridgeIds mBridgeIds, boolean z) {
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public void onAdTick(MBridgeIds mBridgeIds, long j) {
    }

    @Override // com.mbridge.msdk.out.MBSplashLoadListener
    public void onLoadSuccessed(MBridgeIds mBridgeIds, int i) {
        this.isLoadSuccess = true;
        this.mCallback.onSuccess(this);
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public void onZoomOutPlayFinish(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public void onZoomOutPlayStart(MBridgeIds mBridgeIds) {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        MBSplashHandler mBSplashHandler = this.mbNewInterstitialHandler;
        return (mBSplashHandler == null || !this.isLoadSuccess) ? super.getReqId() : mBSplashHandler.getRequestId();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public PAGMBaseAd.AdIsReadyStatus isReadyStatus() {
        return this.mbNewInterstitialHandler != null ? TextUtils.isEmpty(this.mBidResponse) ? this.mbNewInterstitialHandler.isReady() ? PAGMBaseAd.AdIsReadyStatus.AD_IS_READY : PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY : this.mbNewInterstitialHandler.isReady(this.mBidResponse) ? PAGMBaseAd.AdIsReadyStatus.AD_IS_READY : PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY : PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY;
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
        this.mBidResponse = this.mConfiguration.getBidResponse();
        MBSplashHandler mBSplashHandler = new MBSplashHandler(this.placementId, this.adUnitId, true, 5);
        this.mbNewInterstitialHandler = mBSplashHandler;
        mBSplashHandler.setSplashLoadListener(this);
        if (TextUtils.isEmpty(this.mBidResponse)) {
            this.mbNewInterstitialHandler.preLoad();
        } else {
            this.mbNewInterstitialHandler.preLoadByToken(this.mConfiguration.getBidResponse());
        }
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public void onAdClicked(MBridgeIds mBridgeIds) {
        PAGMAppOpenAdCallback pAGMAppOpenAdCallback = this.pagmAppOpenAdCallback;
        if (pAGMAppOpenAdCallback != null) {
            pAGMAppOpenAdCallback.onAdClicked();
        }
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public void onDismiss(MBridgeIds mBridgeIds, int i) {
        PAGMAppOpenAdCallback pAGMAppOpenAdCallback = this.pagmAppOpenAdCallback;
        if (pAGMAppOpenAdCallback != null) {
            pAGMAppOpenAdCallback.onAdDismissed();
        }
        MBSplashHandler mBSplashHandler = this.mbNewInterstitialHandler;
        if (mBSplashHandler != null) {
            mBSplashHandler.onDestroy();
        }
    }

    @Override // com.mbridge.msdk.out.MBSplashLoadListener
    public void onLoadFailed(MBridgeIds mBridgeIds, String str, int i) {
        this.mCallback.onFailure(MintegralAdapterUtils.getAdnError(str));
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public void onShowFailed(MBridgeIds mBridgeIds, String str) {
        PAGMAppOpenAdCallback pAGMAppOpenAdCallback = this.pagmAppOpenAdCallback;
        if (pAGMAppOpenAdCallback != null) {
            pAGMAppOpenAdCallback.onAdShowFailed(MintegralAdapterUtils.getAdnError(str));
        }
        MBSplashHandler mBSplashHandler = this.mbNewInterstitialHandler;
        if (mBSplashHandler != null) {
            mBSplashHandler.onDestroy();
        }
    }

    @Override // com.mbridge.msdk.out.MBSplashShowListener
    public void onShowSuccessed(MBridgeIds mBridgeIds) {
        PAGMAppOpenAdCallback pAGMAppOpenAdCallback = this.pagmAppOpenAdCallback;
        if (pAGMAppOpenAdCallback != null) {
            pAGMAppOpenAdCallback.onAdShowed();
            this.pagmAppOpenAdCallback.onAdReturnRevenue(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd
    public void showAd(Activity activity, Map<String, Object> map) {
        MBSplashHandler mBSplashHandler = this.mbNewInterstitialHandler;
        if (mBSplashHandler != null) {
            mBSplashHandler.setSplashShowListener(this);
            RelativeLayout relativeLayout = new RelativeLayout(activity);
            ((ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content)).addView(relativeLayout);
            if (TextUtils.isEmpty(this.mBidResponse)) {
                this.mbNewInterstitialHandler.show(relativeLayout);
            } else {
                this.mbNewInterstitialHandler.show(relativeLayout, this.mBidResponse);
            }
        }
    }

    public MintegralAppOpenAd(PAGMAppOpenAdConfiguration pAGMAppOpenAdConfiguration, PAGMAdLoadCallback<PAGMAppOpenAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMAppOpenAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }
}
