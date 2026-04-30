package com.google.ads.mediation.mintegral;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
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
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lLIL1.ILil;
import lLIL1.lLi1LL;
import p202ILI.I1I;
import p202ILI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class MintegralMediationAdapter extends RtbAdapter {
    public static final String TAG = "MintegralMediationAdapter";

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static MBridgeSDK f25196iIilII1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public IL f4953I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public lLIL1.IL1Iii f4954IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public p202ILI.IL1Iii f4955ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public lLi1LL f4956L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public I1I f25197LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public lLIL1.IL f4957LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public p202ILI.lLi1LL f4958iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILil f4959ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public p202ILI.ILil f4960lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ExecutorService f4961li11 = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public lLIL1.I1I f4962;

    public class IL1Iii implements SDKInitStatusListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f25199IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ InitializationCompleteCallback f25200ILil;

        public IL1Iii(Context context, InitializationCompleteCallback initializationCompleteCallback) {
            this.f25199IL1Iii = context;
            this.f25200ILil = initializationCompleteCallback;
        }

        @Override // com.mbridge.msdk.out.SDKInitStatusListener
        public void onInitFail(String str) {
            AdError adErrorILil = p111iil1.IL1Iii.ILil(105, str);
            this.f25200ILil.onInitializationFailed(adErrorILil.getMessage());
            String str2 = MintegralMediationAdapter.TAG;
            adErrorILil.toString();
        }

        @Override // com.mbridge.msdk.out.SDKInitStatusListener
        public void onInitSuccess() {
            p111iil1.I1I.IL1Iii(this.f25199IL1Iii, MintegralMediationAdapter.f25196iIilII1);
            this.f25200ILil.onInitializationSucceeded();
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        String strI1I = p111iil1.I1I.I1I();
        String[] strArrSplit = strI1I.split("\\.");
        if (strArrSplit.length >= 4) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), (Integer.parseInt(strArrSplit[2]) * 100) + Integer.parseInt(strArrSplit[3]));
        }
        String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", strI1I);
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull final Context context, @NonNull final InitializationCompleteCallback initializationCompleteCallback, @NonNull List<MediationConfiguration> list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            Bundle serverParameters = it.next().getServerParameters();
            String string = serverParameters.getString("app_id");
            String string2 = serverParameters.getString("app_key");
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
            if (!TextUtils.isEmpty(string2)) {
                hashSet2.add(string2);
            }
        }
        int size = hashSet.size();
        int size2 = hashSet2.size();
        if (size <= 0 || size2 <= 0) {
            AdError adErrorIL1Iii = p111iil1.IL1Iii.IL1Iii(101, "Missing or invalid App ID or App Key configured for this ad source instance in the AdMob or Ad Manager UI");
            adErrorIL1Iii.toString();
            initializationCompleteCallback.onInitializationFailed(adErrorIL1Iii.toString());
            return;
        }
        String str = (String) hashSet.iterator().next();
        String str2 = (String) hashSet2.iterator().next();
        if (size > 1) {
            String.format("Found multiple app IDs in %s. Using %s to initialize Mintegral SDK.", hashSet, str);
        }
        if (size2 > 1) {
            String.format("Found multiple App Keys in %s. Using %s to initialize Mintegral SDK.", hashSet2, str2);
        }
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        f25196iIilII1 = mBridgeSDK;
        final Map<String, String> mBConfigurationMap = mBridgeSDK.getMBConfigurationMap(str, str2);
        try {
            Aa aa = new Aa();
            Method declaredMethod = Aa.class.getDeclaredMethod("b", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(aa, "Y+H6DFttYrPQYcIBiQKwJQKQYrN=");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f4961li11.submit(new Runnable() { // from class: iil1丨.ILil
            @Override // java.lang.Runnable
            public final void run() {
                MintegralMediationAdapter.IL1Iii(this.f15671ill, mBConfigurationMap, context, initializationCompleteCallback);
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        lLIL1.IL1Iii iL1Iii = new lLIL1.IL1Iii(mediationAppOpenAdConfiguration, mediationAdLoadCallback);
        this.f4954IIiI = iL1Iii;
        iL1Iii.IL1Iii();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        ILil iLil = new ILil(mediationBannerAdConfiguration, mediationAdLoadCallback);
        this.f4959ill = iLil;
        iLil.ILil();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        lLIL1.I1I i1i = new lLIL1.I1I(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
        this.f4962 = i1i;
        i1i.IL1Iii();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        lLIL1.IL il2 = new lLIL1.IL(mediationNativeAdConfiguration, mediationAdLoadCallback);
        this.f4957LlIl = il2;
        il2.I1I();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        lLi1LL lli1ll = new lLi1LL(mediationRewardedAdConfiguration, mediationAdLoadCallback);
        this.f4956L11 = lli1ll;
        lli1ll.IL1Iii();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        p202ILI.IL1Iii iL1Iii = new p202ILI.IL1Iii(mediationAppOpenAdConfiguration, mediationAdLoadCallback);
        this.f4955ILLIi = iL1Iii;
        iL1Iii.IL1Iii();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        p202ILI.ILil iLil = new p202ILI.ILil(mediationBannerAdConfiguration, mediationAdLoadCallback);
        this.f4960lliiI1 = iLil;
        iLil.ILil();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        I1I i1i = new I1I(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
        this.f25197LLL = i1i;
        i1i.IL1Iii();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        IL il2 = new IL(mediationNativeAdConfiguration, mediationAdLoadCallback);
        this.f4953I1L11L = il2;
        il2.I1I();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        p202ILI.lLi1LL lli1ll = new p202ILI.lLi1LL(mediationRewardedAdConfiguration, mediationAdLoadCallback);
        this.f4958iI1iI = lli1ll;
        lli1ll.IL1Iii();
    }

    public static /* synthetic */ void IL1Iii(MintegralMediationAdapter mintegralMediationAdapter, Map map, Context context, InitializationCompleteCallback initializationCompleteCallback) {
        mintegralMediationAdapter.getClass();
        f25196iIilII1.init((Map<String, String>) map, context, mintegralMediationAdapter.new IL1Iii(context, initializationCompleteCallback));
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NonNull RtbSignalData rtbSignalData, @NonNull SignalCallbacks signalCallbacks) {
        signalCallbacks.onSuccess(BidManager.getBuyerUid(rtbSignalData.getContext()));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        String strM10517IL = p111iil1.I1I.m10517IL();
        String[] strArrSplit = strM10517IL.split("_");
        if (strArrSplit.length > 1) {
            String[] strArrSplit2 = strArrSplit[1].split("\\.");
            if (strArrSplit2.length >= 3) {
                return new VersionInfo(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1]), Integer.parseInt(strArrSplit2[2]));
            }
        }
        String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", strM10517IL);
        return new VersionInfo(0, 0, 0);
    }
}
