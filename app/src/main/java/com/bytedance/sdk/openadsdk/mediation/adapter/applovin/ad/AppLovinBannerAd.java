package com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ad;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.applovin.adview.AppLovinAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.applovin.AppLovinUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMUtils;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class AppLovinBannerAd extends PAGMBannerAd implements AppLovinAdLoadListener {
    private final AtomicBoolean isShowed = new AtomicBoolean(false);
    private AppLovinAd mAd;
    private AppLovinAdView mAdView;
    private final PAGMAdLoadCallback<PAGMBannerAd> mCallback;
    private final PAGMBannerAdConfiguration mConfiguration;

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        return null;
    }

    @Nullable
    private AppLovinAdSize appLovinBannerSizeFromPangleBannerSize() {
        PAGMBannerSize pAGMBannerSizeMappingSize = PAGMBannerUtils.mappingSize(this.mConfiguration.getServerParameters(), this.mConfiguration.getPagBannerSize(), AppLovinUtils.getBannerSizeCollections());
        if (pAGMBannerSizeMappingSize == null) {
            return null;
        }
        if (pAGMBannerSizeMappingSize.getWidth() == 320 && pAGMBannerSizeMappingSize.getHeight() == 50) {
            return AppLovinAdSize.BANNER;
        }
        if (pAGMBannerSizeMappingSize.getWidth() == 300 && pAGMBannerSizeMappingSize.getHeight() == 250) {
            return AppLovinAdSize.MREC;
        }
        if (pAGMBannerSizeMappingSize.getWidth() == 728 && pAGMBannerSizeMappingSize.getHeight() == 90) {
            return AppLovinAdSize.LEADER;
        }
        return null;
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        this.mAd = appLovinAd;
        this.mCallback.onSuccess(this);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        this.mCallback.onFailure(AppLovinUtils.getAdError(i));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public View getBannerView() {
        this.mAdView.renderAd(this.mAd);
        if (this.isShowed.compareAndSet(false, true)) {
            PAGMUtils.getUiThreadHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ad.AppLovinBannerAd.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGMBannerAdCallback pAGMBannerAdCallback = AppLovinBannerAd.this.pagmBannerAdCallback;
                    if (pAGMBannerAdCallback != null) {
                        pAGMBannerAdCallback.onAdShowed();
                        AppLovinBannerAd.this.pagmBannerAdCallback.onAdReturnRevenue(null);
                    }
                }
            });
        }
        return this.mAdView;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        return AppLovinUtils.extra(this.mAd);
    }

    public void loadAd() {
        final Context context = this.mConfiguration.getContext();
        final String string = this.mConfiguration.getServerParameters().getString("adn_slot_id");
        final AppLovinAdSize appLovinAdSizeAppLovinBannerSizeFromPangleBannerSize = appLovinBannerSizeFromPangleBannerSize();
        if (appLovinAdSizeAppLovinBannerSizeFromPangleBannerSize == null) {
            this.mCallback.onFailure(new PAGMErrorModel(102, "Invalid banner size."));
        } else {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ad.AppLovinBannerAd.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AppLovinUtils.setPAConsent(AppLovinBannerAd.this.mConfiguration.getPAConsent(), AppLovinBannerAd.this.mConfiguration.getContext());
                        AppLovinBannerAd.this.mAdView = new AppLovinAdView(appLovinAdSizeAppLovinBannerSizeFromPangleBannerSize, context);
                        AppLovinBannerAd.this.mAdView.setAdClickListener(new AppLovinAdClickListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ad.AppLovinBannerAd.1.1
                            @Override // com.applovin.sdk.AppLovinAdClickListener
                            public void adClicked(AppLovinAd appLovinAd) {
                                PAGMBannerAdCallback pAGMBannerAdCallback = AppLovinBannerAd.this.pagmBannerAdCallback;
                                if (pAGMBannerAdCallback != null) {
                                    pAGMBannerAdCallback.onAdClicked();
                                }
                            }
                        });
                        AppLovinBannerAd.this.mAdView.setAdDisplayListener(new AppLovinAdDisplayListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.applovin.ad.AppLovinBannerAd.1.2
                            @Override // com.applovin.sdk.AppLovinAdDisplayListener
                            public void adDisplayed(AppLovinAd appLovinAd) {
                                PAGMBannerAdCallback pAGMBannerAdCallback;
                                if (!AppLovinBannerAd.this.isShowed.compareAndSet(false, true) || (pAGMBannerAdCallback = AppLovinBannerAd.this.pagmBannerAdCallback) == null) {
                                    return;
                                }
                                pAGMBannerAdCallback.onAdShowed();
                                AppLovinBannerAd.this.pagmBannerAdCallback.onAdReturnRevenue(null);
                            }

                            @Override // com.applovin.sdk.AppLovinAdDisplayListener
                            public void adHidden(AppLovinAd appLovinAd) {
                                PAGMBannerAdCallback pAGMBannerAdCallback = AppLovinBannerAd.this.pagmBannerAdCallback;
                                if (pAGMBannerAdCallback != null) {
                                    pAGMBannerAdCallback.onAdDismissed();
                                }
                                AppLovinBannerAd.this.mAdView = null;
                            }
                        });
                        if (TextUtils.isEmpty(string)) {
                            AppLovinSdk.getInstance(context).getAdService().loadNextAd(appLovinAdSizeAppLovinBannerSizeFromPangleBannerSize, AppLovinBannerAd.this);
                        } else {
                            AppLovinSdk.getInstance(context).getAdService().loadNextAdForZoneId(string, AppLovinBannerAd.this);
                        }
                        int muteAudioStatus = AppLovinUtils.getMuteAudioStatus(AppLovinBannerAd.this.mConfiguration);
                        if (muteAudioStatus != -1) {
                            AppLovinSdk.getInstance(context).getSettings().setMuted(muteAudioStatus == 1);
                        }
                    } catch (Throwable th) {
                        AppLovinBannerAd.this.mCallback.onFailure(new PAGMErrorModel(106, "Failed to load banner ad from ADN, internal error: " + th.getMessage()));
                        PAGMLog.e("ApplovinBannerAd", th.getMessage());
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public void onDestroy() {
        AppLovinAdView appLovinAdView = this.mAdView;
        if (appLovinAdView != null) {
            appLovinAdView.destroy();
        }
    }

    public AppLovinBannerAd(PAGMBannerAdConfiguration pAGMBannerAdConfiguration, PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMBannerAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }
}
