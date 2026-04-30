package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.google.ads.mediation.applovin.IL;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILL extends iILLL1 implements MediationRewardedAd {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final HashMap f4930L11 = new HashMap();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f4931ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f4932;

    public class IL1Iii implements IL.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Bundle f25162IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Context f25163ILil;

        public IL1Iii(Bundle bundle, Context context) {
            this.f25162IL1Iii = bundle;
            this.f25163ILil = context;
        }

        @Override // com.google.ads.mediation.applovin.IL.ILil
        public void onInitializeSuccess() {
            ILL.this.f4931ill = AppLovinUtils.retrieveZoneId(this.f25162IL1Iii);
            ILL ill = ILL.this;
            ill.appLovinSdk = ill.appLovinInitializer.I1I(this.f25163ILil);
            String.format("Requesting rewarded video for zone '%s'", ILL.this.f4931ill);
            String str = iILLL1.TAG;
            HashMap map = ILL.f4930L11;
            if (map.containsKey(ILL.this.f4931ill)) {
                AdError adError = new AdError(105, "Cannot load multiple rewarded ads with the same Zone ID. Let the first ad finish loading before attempting to load another.", AppLovinMediationAdapter.ERROR_DOMAIN);
                adError.toString();
                ILL.this.adLoadCallback.onFailure(adError);
                return;
            }
            map.put(ILL.this.f4931ill, new WeakReference(ILL.this));
            if (Objects.equals(ILL.this.f4931ill, "")) {
                ILL ill2 = ILL.this;
                ill2.incentivizedInterstitial = ill2.appLovinAdFactory.ILil(ill2.appLovinSdk);
            } else {
                ILL ill3 = ILL.this;
                ill3.incentivizedInterstitial = ill3.appLovinAdFactory.I1I(ill3.f4931ill, ILL.this.appLovinSdk);
            }
            ILL ill4 = ILL.this;
            ill4.incentivizedInterstitial.preload(ill4);
        }
    }

    @Override // com.google.ads.mediation.applovin.iILLL1, com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd appLovinAd) {
        f4930L11.remove(this.f4931ill);
        super.adHidden(appLovinAd);
    }

    @Override // com.google.ads.mediation.applovin.iILLL1, com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        if (this.f4932) {
            f4930L11.remove(this.f4931ill);
        }
        super.adReceived(appLovinAd);
    }

    @Override // com.google.ads.mediation.applovin.iILLL1, com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        f4930L11.remove(this.f4931ill);
        super.failedToReceiveAd(i);
    }

    public void loadAd() {
        Context context = this.adConfiguration.getContext();
        Bundle serverParameters = this.adConfiguration.getServerParameters();
        String string = serverParameters.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN);
            adError.toString();
            this.adLoadCallback.onFailure(adError);
        } else {
            if (AppLovinUtils.isMultiAdsEnabled()) {
                this.f4932 = true;
            }
            this.appLovinInitializer.ILil(context, string, new IL1Iii(serverParameters, context));
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        this.appLovinSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.adConfiguration.getMediationExtras()));
        String str = this.f4931ill;
        if (str != null) {
            String.format("Showing rewarded video for zone '%s'", str);
        }
        if (this.incentivizedInterstitial.isAdReadyToDisplay()) {
            this.incentivizedInterstitial.show(context, this, this, this, this);
            return;
        }
        AdError adError = new AdError(106, "Ad not ready to show.", AppLovinMediationAdapter.ERROR_DOMAIN);
        adError.toString();
        this.rewardedAdCallback.onAdFailedToShow(adError);
    }

    public ILL(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, IL il2, com.google.ads.mediation.applovin.IL1Iii iL1Iii, IiL iiL) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback, il2, iL1Iii, iiL);
        this.f4932 = false;
    }
}
