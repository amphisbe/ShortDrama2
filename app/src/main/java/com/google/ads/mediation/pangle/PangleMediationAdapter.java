package com.google.ads.mediation.pangle;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.applovin.mediation.adapters.bytedance.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.google.ads.mediation.pangle.IL1Iii;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p103iLiLI.I1I;
import p103iLiLI.IL;
import p103iLiLI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PangleMediationAdapter extends RtbAdapter {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static int f4965I1L11L = -1;
    public static final String TAG = "PangleMediationAdapter";

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public p103iLiLI.ILil f4966IIiI;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public IL f25205LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public p103iLiLI.IL1Iii f4968LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public iILLL1 f4969iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public I1I f4971lliiI1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final com.google.ads.mediation.pangle.IL1Iii f4970ill = com.google.ads.mediation.pangle.IL1Iii.IL1Iii();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final p089iI1L1Ll.IL f4972 = new p089iI1L1Ll.IL();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final p089iI1L1Ll.ILil f4967L11 = new p089iI1L1Ll.ILil();

    public class IL1Iii implements BiddingTokenCallback {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ SignalCallbacks f25206IL1Iii;

        public IL1Iii(SignalCallbacks signalCallbacks) {
            this.f25206IL1Iii = signalCallbacks;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
        public void onBiddingTokenCollected(String str) {
            this.f25206IL1Iii.onSuccess(str);
        }
    }

    public class ILil implements IL1Iii.InterfaceC0360IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ InitializationCompleteCallback f25208IL1Iii;

        public ILil(InitializationCompleteCallback initializationCompleteCallback) {
            this.f25208IL1Iii = initializationCompleteCallback;
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeError(AdError adError) {
            String str = PangleMediationAdapter.TAG;
            adError.toString();
            this.f25208IL1Iii.onInitializationFailed(adError.getMessage());
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeSuccess() {
            this.f25208IL1Iii.onInitializationSucceeded();
        }
    }

    public static void IL1Iii(int i, p089iI1L1Ll.IL il2) {
        if (i == 1 || i == 0 || i == -1) {
            if (il2.m10077IL() && !p089iI1L1Ll.IL1Iii.m10070IL()) {
                il2.m10083il(i);
            }
            f4965I1L11L = i;
        }
    }

    public static void ILil(int i, p089iI1L1Ll.IL il2) {
        if (i == 1 || i == 0) {
            il2.ILL(i);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        String strILil = this.f4972.ILil();
        String[] strArrSplit = strILil.split("\\.");
        if (strArrSplit.length < 3) {
            String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", strILil);
            return new VersionInfo(0, 0, 0);
        }
        int i = Integer.parseInt(strArrSplit[0]);
        int i2 = Integer.parseInt(strArrSplit[1]);
        int i3 = Integer.parseInt(strArrSplit[2]);
        if (strArrSplit.length >= 4) {
            i3 = (i3 * 100) + Integer.parseInt(strArrSplit[3]);
        }
        return new VersionInfo(i, i2, i3);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        return getVersionInfo(BuildConfig.VERSION_NAME);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull Context context, @NonNull InitializationCompleteCallback initializationCompleteCallback, @NonNull List<MediationConfiguration> list) {
        if (p089iI1L1Ll.IL1Iii.m10070IL()) {
            initializationCompleteCallback.onInitializationFailed("MobileAds.getRequestConfiguration() indicates the user is a child. Pangle SDK V71 or higher does not support child users.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            String string = it.next().getServerParameters().getString("appid");
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        int size = hashSet.size();
        if (size <= 0) {
            AdError adErrorIL1Iii = p089iI1L1Ll.IL1Iii.IL1Iii(101, "Missing or invalid App ID.");
            adErrorIL1Iii.toString();
            initializationCompleteCallback.onInitializationFailed(adErrorIL1Iii.toString());
        } else {
            String str = (String) hashSet.iterator().next();
            if (size > 1) {
                String.format("Found multiple app IDs in %s. Using %s to initialize Pangle SDK.", hashSet, str);
            }
            this.f4970ill.ILil(context, str, new ILil(initializationCompleteCallback));
        }
    }

    public static int getGDPRConsent() {
        return f4965I1L11L;
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i) {
        IL1Iii(i, new p089iI1L1Ll.IL());
    }

    public static void setPAConsent(@PAGConstant.PAGPAConsentType int i) {
        ILil(i, new p089iI1L1Ll.IL());
    }

    public VersionInfo getVersionInfo(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < 4) {
            String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", str);
            return new VersionInfo(0, 0, 0);
        }
        int i = Integer.parseInt(strArrSplit[0]);
        int i2 = Integer.parseInt(strArrSplit[1]);
        int i3 = (Integer.parseInt(strArrSplit[2]) * 100) + Integer.parseInt(strArrSplit[3]);
        if (strArrSplit.length >= 5) {
            i3 = (i3 * 100) + Integer.parseInt(strArrSplit[4]);
        }
        return new VersionInfo(i, i2, i3);
    }

    public static int getPAConsent() {
        return PAGConfig.getPAConsent();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NonNull RtbSignalData rtbSignalData, @NonNull SignalCallbacks signalCallbacks) {
        if (p089iI1L1Ll.IL1Iii.m10070IL()) {
            signalCallbacks.onFailure(p089iI1L1Ll.IL1Iii.ILil());
            return;
        }
        Bundle networkExtras = rtbSignalData.getNetworkExtras();
        if (networkExtras != null && networkExtras.containsKey("user_data")) {
            this.f4972.m10079Ll1(networkExtras.getString("user_data", ""));
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setAdxId("207");
        this.f4972.IL1Iii(rtbSignalData.getContext(), pAGBiddingRequest, new IL1Iii(signalCallbacks));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        if (p089iI1L1Ll.IL1Iii.m10070IL()) {
            mediationAdLoadCallback.onFailure(p089iI1L1Ll.IL1Iii.ILil());
            return;
        }
        p103iLiLI.IL1Iii iL1IiiM10074iILLL1 = this.f4967L11.m10074iILLL1(mediationAppOpenAdConfiguration, mediationAdLoadCallback, this.f4970ill, this.f4972);
        this.f4968LlIl = iL1IiiM10074iILLL1;
        iL1IiiM10074iILLL1.m10271IiL();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        if (p089iI1L1Ll.IL1Iii.m10070IL()) {
            mediationAdLoadCallback.onFailure(p089iI1L1Ll.IL1Iii.ILil());
            return;
        }
        p103iLiLI.ILil iLilM10072IiL = this.f4967L11.m10072IiL(mediationBannerAdConfiguration, mediationAdLoadCallback, this.f4970ill, this.f4972);
        this.f4966IIiI = iLilM10072IiL;
        iLilM10072IiL.m10274iILLL1();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        if (p089iI1L1Ll.IL1Iii.m10070IL()) {
            mediationAdLoadCallback.onFailure(p089iI1L1Ll.IL1Iii.ILil());
            return;
        }
        I1I i1iM10073L11I = this.f4967L11.m10073L11I(mediationInterstitialAdConfiguration, mediationAdLoadCallback, this.f4970ill, this.f4972);
        this.f4971lliiI1 = i1iM10073L11I;
        i1iM10073L11I.m10267IiL();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        if (p089iI1L1Ll.IL1Iii.m10070IL()) {
            mediationAdLoadCallback.onFailure(p089iI1L1Ll.IL1Iii.ILil());
            return;
        }
        IL ilM10076il = this.f4967L11.m10076il(mediationNativeAdConfiguration, mediationAdLoadCallback, this.f4970ill, this.f4972);
        this.f25205LLL = ilM10076il;
        ilM10076il.m10280il();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        if (p089iI1L1Ll.IL1Iii.m10070IL()) {
            mediationAdLoadCallback.onFailure(p089iI1L1Ll.IL1Iii.ILil());
            return;
        }
        iILLL1 iilll1ILL = this.f4967L11.ILL(mediationRewardedAdConfiguration, mediationAdLoadCallback, this.f4970ill, this.f4972);
        this.f4969iI1iI = iilll1ILL;
        iilll1ILL.m10284IiL();
    }
}
