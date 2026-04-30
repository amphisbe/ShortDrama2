package p089iI1L1Ll;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.ads.mediation.pangle.IL1Iii;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import p103iLiLI.I1I;
import p103iLiLI.IL;
import p103iLiLI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil {
    public PAGBannerRequest I1I(PAGBannerSize pAGBannerSize) {
        return new PAGBannerRequest(pAGBannerSize);
    }

    public PAGConfig.Builder IL1Iii() {
        return new PAGConfig.Builder();
    }

    public iILLL1 ILL(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, IL1Iii iL1Iii, IL il2) {
        return new iILLL1(mediationRewardedAdConfiguration, mediationAdLoadCallback, iL1Iii, il2, this);
    }

    public PAGAppOpenRequest ILil() {
        return new PAGAppOpenRequest();
    }

    public PAGNativeRequest Ilil() {
        return new PAGNativeRequest();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public PAGInterstitialRequest m10071IL() {
        return new PAGInterstitialRequest();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public p103iLiLI.ILil m10072IiL(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, IL1Iii iL1Iii, IL il2) {
        return new p103iLiLI.ILil(mediationBannerAdConfiguration, mediationAdLoadCallback, iL1Iii, il2, this);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public I1I m10073L11I(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, IL1Iii iL1Iii, IL il2) {
        return new I1I(mediationInterstitialAdConfiguration, mediationAdLoadCallback, iL1Iii, il2, this);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public p103iLiLI.IL1Iii m10074iILLL1(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, IL1Iii iL1Iii, IL il2) {
        return new p103iLiLI.IL1Iii(mediationAppOpenAdConfiguration, mediationAdLoadCallback, iL1Iii, il2, this);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public PAGRewardedRequest m10075lLi1LL() {
        return new PAGRewardedRequest();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL m10076il(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, IL1Iii iL1Iii, IL il2) {
        return new IL(mediationNativeAdConfiguration, mediationAdLoadCallback, iL1Iii, il2, this);
    }
}
