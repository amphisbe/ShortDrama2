package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.IL;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I implements MediationBannerAd, AppLovinAdLoadListener, AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdViewEventListener {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final String f4920ILLIi = "I1I";

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public MediationBannerAdCallback f4921I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final IL f4922IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Context f4923L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final MediationBannerAdConfiguration f25157LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f4924LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final MediationAdLoadCallback f4925iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILil f4926ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final com.google.ads.mediation.applovin.IL1Iii f4927lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public AppLovinSdk f4928;

    public class IL1Iii implements IL.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ AdSize f25158I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Bundle f25159IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AppLovinAdSize f25160ILil;

        public IL1Iii(Bundle bundle, AppLovinAdSize appLovinAdSize, AdSize adSize) {
            this.f25159IL1Iii = bundle;
            this.f25160ILil = appLovinAdSize;
            this.f25158I1I = adSize;
        }

        @Override // com.google.ads.mediation.applovin.IL.ILil
        public void onInitializeSuccess() {
            I1I i1i = I1I.this;
            i1i.f4928 = i1i.f4922IIiI.I1I(I1I.this.f4923L11);
            I1I.this.f4924LlIl = AppLovinUtils.retrieveZoneId(this.f25159IL1Iii);
            String unused = I1I.f4920ILLIi;
            Objects.toString(this.f25160ILil);
            String unused2 = I1I.this.f4924LlIl;
            I1I i1i2 = I1I.this;
            i1i2.f4926ill = i1i2.f4927lliiI1.IL1Iii(I1I.this.f4928, this.f25160ILil, this.f25158I1I, I1I.this.f4923L11);
            I1I.this.f4926ill.Ilil(I1I.this);
            I1I.this.f4926ill.m4485IL(I1I.this);
            I1I.this.f4926ill.m4486lLi1LL(I1I.this);
            if (TextUtils.isEmpty(I1I.this.f4924LlIl)) {
                I1I.this.f4928.getAdService().loadNextAd(this.f25160ILil, I1I.this);
            } else {
                I1I.this.f4928.getAdService().loadNextAdForZoneId(I1I.this.f4924LlIl, I1I.this);
            }
        }
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd appLovinAd) {
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static I1I m4479Ll1(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, IL il2, com.google.ads.mediation.applovin.IL1Iii iL1Iii) {
        return new I1I(mediationBannerAdConfiguration, mediationAdLoadCallback, il2, iL1Iii);
    }

    public void ILL() {
        this.f4923L11 = this.f25157LLL.getContext();
        Bundle serverParameters = this.f25157LLL.getServerParameters();
        AdSize adSize = this.f25157LLL.getAdSize();
        String string = serverParameters.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.ERROR_DOMAIN);
            adError.getMessage();
            this.f4925iI1iI.onFailure(adError);
            return;
        }
        AppLovinAdSize appLovinAdSizeAppLovinAdSizeFromAdMobAdSize = AppLovinUtils.appLovinAdSizeFromAdMobAdSize(this.f4923L11, adSize);
        if (appLovinAdSizeAppLovinAdSizeFromAdMobAdSize != null) {
            this.f4922IIiI.ILil(this.f4923L11, string, new IL1Iii(serverParameters, appLovinAdSizeAppLovinAdSizeFromAdMobAdSize, adSize));
            return;
        }
        AdError adError2 = new AdError(101, "Failed to request banner with unsupported size.", AppLovinMediationAdapter.ERROR_DOMAIN);
        adError2.getMessage();
        this.f4925iI1iI.onFailure(adError2);
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd appLovinAd) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f4921I1L11L;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adClosedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f4921I1L11L;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdClosed();
        }
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(AppLovinAd appLovinAd) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f4921I1L11L;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adLeftApplication(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f4921I1L11L;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdLeftApplication();
        }
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adOpenedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f4921I1L11L;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        this.f4926ill.I1I(appLovinAd);
        this.f4921I1L11L = (MediationBannerAdCallback) this.f4925iI1iI.onSuccess(this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public View getView() {
        return this.f4926ill.IL1Iii();
    }

    public I1I(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, IL il2, com.google.ads.mediation.applovin.IL1Iii iL1Iii) {
        this.f25157LLL = mediationBannerAdConfiguration;
        this.f4925iI1iI = mediationAdLoadCallback;
        this.f4922IIiI = il2;
        this.f4927lliiI1 = iL1Iii;
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adFailedToDisplay(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        Objects.toString(appLovinAdViewDisplayErrorCode);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        this.f4925iI1iI.onFailure(AppLovinUtils.getAdError(i));
    }
}
