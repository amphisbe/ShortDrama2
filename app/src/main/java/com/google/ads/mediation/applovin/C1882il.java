package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.IL;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.ads.mediation.applovin.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C1882il extends lLi1LL implements MediationInterstitialAd {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final HashMap f4936IIiI = new HashMap();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Bundle f4937L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f4938LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public AppLovinSdk f4939ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Context f4940;

    /* JADX INFO: renamed from: com.google.ads.mediation.applovin.丨il$IL1Iii */
    public class IL1Iii implements IL.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Bundle f25170IL1Iii;

        public IL1Iii(Bundle bundle) {
            this.f25170IL1Iii = bundle;
        }

        @Override // com.google.ads.mediation.applovin.IL.ILil
        public void onInitializeSuccess() {
            C1882il.this.zoneId = AppLovinUtils.retrieveZoneId(this.f25170IL1Iii);
            HashMap map = C1882il.f4936IIiI;
            if (map.containsKey(C1882il.this.zoneId) && ((WeakReference) map.get(C1882il.this.zoneId)).get() != null) {
                AdError adError = new AdError(105, " Cannot load multiple interstitial ads with the same Zone ID. Let the first ad finish loading before attempting to load another. ", AppLovinMediationAdapter.ERROR_DOMAIN);
                String str = lLi1LL.ERROR_MSG_MULTIPLE_INTERSTITIAL_AD;
                adError.getMessage();
                C1882il.this.interstitialAdLoadCallback.onFailure(adError);
                return;
            }
            map.put(C1882il.this.zoneId, new WeakReference(C1882il.this));
            C1882il c1882il = C1882il.this;
            c1882il.f4939ill = c1882il.appLovinInitializer.I1I(c1882il.f4940);
            C1882il c1882il2 = C1882il.this;
            c1882il2.f4937L11 = c1882il2.f4937L11;
            String str2 = lLi1LL.ERROR_MSG_MULTIPLE_INTERSTITIAL_AD;
            String str3 = C1882il.this.zoneId;
            if (TextUtils.isEmpty(C1882il.this.zoneId)) {
                C1882il.this.f4939ill.getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, C1882il.this);
                return;
            }
            AppLovinAdService adService = C1882il.this.f4939ill.getAdService();
            C1882il c1882il3 = C1882il.this;
            adService.loadNextAdForZoneId(c1882il3.zoneId, c1882il3);
        }
    }

    @Override // com.google.ads.mediation.applovin.lLi1LL, com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        if (this.f4938LlIl) {
            m4488lLi1LL();
        }
        super.adReceived(appLovinAd);
    }

    public void loadAd() {
        this.f4940 = this.interstitialAdConfiguration.getContext();
        Bundle serverParameters = this.interstitialAdConfiguration.getServerParameters();
        String string = serverParameters.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN);
            adError.getMessage();
            this.interstitialAdLoadCallback.onFailure(adError);
        } else {
            if (AppLovinUtils.isMultiAdsEnabled()) {
                this.f4938LlIl = true;
            }
            this.appLovinInitializer.ILil(this.f4940, string, new IL1Iii(serverParameters));
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m4488lLi1LL() {
        if (TextUtils.isEmpty(this.zoneId)) {
            return;
        }
        HashMap map = f4936IIiI;
        if (map.containsKey(this.zoneId) && equals(((WeakReference) map.get(this.zoneId)).get())) {
            map.remove(this.zoneId);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        this.f4939ill.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.f4937L11));
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogM4484IL = this.appLovinAdFactory.m4484IL(this.f4939ill, context);
        appLovinInterstitialAdDialogM4484IL.setAdDisplayListener(this);
        appLovinInterstitialAdDialogM4484IL.setAdClickListener(this);
        appLovinInterstitialAdDialogM4484IL.setAdVideoPlaybackListener(this);
        if (this.appLovinInterstitialAd != null) {
            appLovinInterstitialAdDialogM4484IL.showAndRender(this.appLovinInterstitialAd);
        } else if (TextUtils.isEmpty(this.zoneId)) {
            appLovinInterstitialAdDialogM4484IL.show();
        }
    }

    public C1882il(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, IL il2, com.google.ads.mediation.applovin.IL1Iii iL1Iii) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback, il2, iL1Iii);
        this.f4938LlIl = false;
    }

    @Override // com.google.ads.mediation.applovin.lLi1LL, com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd appLovinAd) {
        m4488lLi1LL();
        super.adHidden(appLovinAd);
    }

    @Override // com.google.ads.mediation.applovin.lLi1LL, com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        m4488lLi1LL();
        super.failedToReceiveAd(i);
    }
}
