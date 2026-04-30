package p103iLiLI;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.google.ads.mediation.pangle.IL1Iii;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import p089iI1L1Ll.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class I1I implements MediationInterstitialAd {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final p089iI1L1Ll.ILil f15414IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final com.google.ads.mediation.pangle.IL1Iii f15415L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public PAGInterstitialAd f30110LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final IL f15416LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MediationInterstitialAdConfiguration f15417ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public MediationInterstitialAdCallback f15418lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f15419;

    public class IL1Iii implements IL1Iii.InterfaceC0360IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f30112IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f30113ILil;

        /* JADX INFO: renamed from: iLiLI丨.I1I$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1046IL1Iii implements PAGInterstitialAdLoadListener {
            public C1046IL1Iii() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
                I1I i1i = I1I.this;
                i1i.f15418lliiI1 = (MediationInterstitialAdCallback) i1i.f15419.onSuccess(I1I.this);
                I1I.this.f30110LLL = pAGInterstitialAd;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.cHk
            public void onError(int i, String str) {
                AdError adErrorI1I = p089iI1L1Ll.IL1Iii.I1I(i, str);
                String str2 = PangleMediationAdapter.TAG;
                adErrorI1I.toString();
                I1I.this.f15419.onFailure(adErrorI1I);
            }
        }

        public IL1Iii(String str, String str2) {
            this.f30112IL1Iii = str;
            this.f30113ILil = str2;
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeError(AdError adError) {
            String str = PangleMediationAdapter.TAG;
            adError.toString();
            I1I.this.f15419.onFailure(adError);
        }

        @Override // com.google.ads.mediation.pangle.IL1Iii.InterfaceC0360IL1Iii
        public void onInitializeSuccess() {
            PAGInterstitialRequest pAGInterstitialRequestM10071IL = I1I.this.f15414IIiI.m10071IL();
            pAGInterstitialRequestM10071IL.setAdString(this.f30112IL1Iii);
            p089iI1L1Ll.I1I.IL1Iii(pAGInterstitialRequestM10071IL, this.f30112IL1Iii, I1I.this.f15417ill);
            I1I.this.f15416LlIl.m10081iILLL1(this.f30113ILil, pAGInterstitialRequestM10071IL, new C1046IL1Iii());
        }
    }

    public class ILil implements PAGInterstitialAdInteractionListener {
        public ILil() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (I1I.this.f15418lliiI1 != null) {
                I1I.this.f15418lliiI1.reportAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (I1I.this.f15418lliiI1 != null) {
                I1I.this.f15418lliiI1.onAdClosed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (I1I.this.f15418lliiI1 != null) {
                I1I.this.f15418lliiI1.onAdOpened();
                I1I.this.f15418lliiI1.reportAdImpression();
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m10267IiL() {
        Bundle serverParameters = this.f15417ill.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorIL1Iii = p089iI1L1Ll.IL1Iii.IL1Iii(101, "Failed to load interstitial ad from Pangle. Missing or invalid Placement ID.");
            String str = PangleMediationAdapter.TAG;
            adErrorIL1Iii.toString();
            this.f15419.onFailure(adErrorIL1Iii);
            return;
        }
        String bidResponse = this.f15417ill.getBidResponse();
        this.f15415L11.ILil(this.f15417ill.getContext(), serverParameters.getString("appid"), new IL1Iii(bidResponse, string));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        this.f30110LLL.setAdInteractionListener(new ILil());
        if (context instanceof Activity) {
            this.f30110LLL.show((Activity) context);
        } else {
            this.f30110LLL.show(null);
        }
    }

    public I1I(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, com.google.ads.mediation.pangle.IL1Iii iL1Iii, IL il2, p089iI1L1Ll.ILil iLil) {
        this.f15417ill = mediationInterstitialAdConfiguration;
        this.f15419 = mediationAdLoadCallback;
        this.f15415L11 = iL1Iii;
        this.f15416LlIl = il2;
        this.f15414IIiI = iLil;
    }
}
