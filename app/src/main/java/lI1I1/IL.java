package lI1I1;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.IiL;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.Ll1;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import java.util.Map;

/* JADX INFO: renamed from: lI1I1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL extends InterstitialAdEventListener implements MediationRewardedAd {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public MediationRewardedAdCallback f16887IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f16888L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ILL f16889LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Ll1 f16890ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public com.google.ads.mediation.inmobi.ILil f16891lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationRewardedAdConfiguration f16892;

    public abstract void ILil(Ll1 ll1);

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onRequestPayloadCreated(byte[] bArr) {
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onRequestPayloadCreationFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
    }

    public void IL1Iii(Context context, long j, MediationAdLoadCallback mediationAdLoadCallback) {
        this.f16890ill = this.f16891lliiI1.I1I(context, Long.valueOf(j), this);
        com.google.ads.mediation.inmobi.IL.m4492L11I();
        com.google.ads.mediation.inmobi.IL.IL1Iii(this.f16892.getMediationExtras());
        String watermark = this.f16892.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            this.f16890ill.m4508lLi1LL(new WatermarkData(watermark, 0.3f));
        }
        ILil(this.f16890ill);
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdClicked(InMobiInterstitial inMobiInterstitial, Map map) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f16887IIiI;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.reportAdClicked();
        }
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onAdDismissed(InMobiInterstitial inMobiInterstitial) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f16887IIiI;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdClosed();
        }
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onAdDisplayFailed(InMobiInterstitial inMobiInterstitial) {
        AdError adErrorIL1Iii = IiL.IL1Iii(106, "InMobi rewarded ad failed to show.");
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        adErrorIL1Iii.toString();
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f16887IIiI;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adErrorIL1Iii);
        }
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onAdDisplayed(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f16887IIiI;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdOpened();
            this.f16887IIiI.onVideoStart();
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdFetchSuccessful(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdImpression(InMobiInterstitial inMobiInterstitial) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f16887IIiI;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.reportAdImpression();
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdLoadFailed(InMobiInterstitial inMobiInterstitial, InMobiAdRequestStatus inMobiAdRequestStatus) {
        AdError adErrorILil = IiL.ILil(com.google.ads.mediation.inmobi.IL.m4494lLi1LL(inMobiAdRequestStatus), inMobiAdRequestStatus.getMessage());
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        adErrorILil.toString();
        MediationAdLoadCallback mediationAdLoadCallback = this.f16888L11;
        if (mediationAdLoadCallback != null) {
            mediationAdLoadCallback.onFailure(adErrorILil);
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdLoadSucceeded(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationAdLoadCallback mediationAdLoadCallback = this.f16888L11;
        if (mediationAdLoadCallback != null) {
            this.f16887IIiI = (MediationRewardedAdCallback) mediationAdLoadCallback.onSuccess(this);
        }
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onAdWillDisplay(InMobiInterstitial inMobiInterstitial) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onRewardsUnlocked(InMobiInterstitial inMobiInterstitial, Map map) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f16887IIiI;
        if (mediationRewardedAdCallback != null) {
            String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            mediationRewardedAdCallback.onVideoComplete();
            this.f16887IIiI.onUserEarnedReward();
        }
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onUserLeftApplication(InMobiInterstitial inMobiInterstitial) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        if (this.f16890ill.IL1Iii().booleanValue()) {
            this.f16890ill.m4507iILLL1();
            return;
        }
        AdError adErrorIL1Iii = IiL.IL1Iii(105, "InMobi rewarded ad is not yet ready to be shown.");
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        adErrorIL1Iii.toString();
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f16887IIiI;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adErrorIL1Iii);
        }
    }

    public IL(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, com.google.ads.mediation.inmobi.ILil iLil) {
        this.f16892 = mediationRewardedAdConfiguration;
        this.f16888L11 = mediationAdLoadCallback;
        this.f16889LlIl = ill;
        this.f16891lliiI1 = iLil;
    }
}
