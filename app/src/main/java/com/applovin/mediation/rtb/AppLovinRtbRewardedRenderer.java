package com.applovin.mediation.rtb;

import android.content.Context;
import androidx.annotation.NonNull;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.mediation.AppLovinExtras;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.IL;
import com.google.ads.mediation.applovin.IL1Iii;
import com.google.ads.mediation.applovin.IiL;
import com.google.ads.mediation.applovin.iILLL1;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class AppLovinRtbRewardedRenderer extends iILLL1 {
    private AppLovinAd appLovinAd;

    @Override // com.google.ads.mediation.applovin.iILLL1, com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(@NonNull AppLovinAd appLovinAd) {
        this.appLovinAd = appLovinAd;
        super.adReceived(appLovinAd);
    }

    public void loadAd() {
        AppLovinSdk appLovinSdkI1I = this.appLovinInitializer.I1I(this.adConfiguration.getContext());
        this.appLovinSdk = appLovinSdkI1I;
        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitialILil = this.appLovinAdFactory.ILil(appLovinSdkI1I);
        this.incentivizedInterstitial = appLovinIncentivizedInterstitialILil;
        appLovinIncentivizedInterstitialILil.setExtraInfo(AppLovinExtras.Keys.KEY_WATERMARK, this.adConfiguration.getWatermark());
        this.appLovinSdk.getAdService().loadNextAdForAdToken(this.adConfiguration.getBidResponse(), this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(@NonNull Context context) {
        this.appLovinSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.adConfiguration.getMediationExtras()));
        this.incentivizedInterstitial.show(this.appLovinAd, context, this, this, this, this);
    }

    public AppLovinRtbRewardedRenderer(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, @NonNull IL il2, @NonNull IL1Iii iL1Iii, @NonNull IiL iiL) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback, il2, iL1Iii, iiL);
    }
}
