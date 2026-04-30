package lI1I1;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.inmobi.IL;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.IiL;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.Ll1;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ILil extends InterstitialAdEventListener implements MediationInterstitialAd {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public MediationInterstitialAdCallback f16881IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f16882L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ILL f16883LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Ll1 f16884ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public com.google.ads.mediation.inmobi.ILil f16885lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationInterstitialAdConfiguration f16886;

    public abstract void ILil(Ll1 ll1);

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onRewardsUnlocked(InMobiInterstitial inMobiInterstitial, Map map) {
    }

    public void IL1Iii(Context context, long j) {
        this.f16884ill = this.f16885lliiI1.I1I(context, Long.valueOf(j), this);
        IL.m4492L11I();
        IL.IL1Iii(this.f16886.getMediationExtras());
        String watermark = this.f16886.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            this.f16884ill.m4508lLi1LL(new WatermarkData(watermark, 0.3f));
        }
        ILil(this.f16884ill);
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdClicked(InMobiInterstitial inMobiInterstitial, Map map) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16881IIiI;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.reportAdClicked();
        }
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onAdDismissed(InMobiInterstitial inMobiInterstitial) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16881IIiI;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdClosed();
        }
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onAdDisplayFailed(InMobiInterstitial inMobiInterstitial) {
        AdError adErrorIL1Iii = IiL.IL1Iii(106, "InMobi SDK failed to display an interstitial ad.");
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        adErrorIL1Iii.toString();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16881IIiI;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdFailedToShow(adErrorIL1Iii);
        }
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onAdDisplayed(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16881IIiI;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdOpened();
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdFetchSuccessful(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdImpression(InMobiInterstitial inMobiInterstitial) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16881IIiI;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.reportAdImpression();
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdLoadFailed(InMobiInterstitial inMobiInterstitial, InMobiAdRequestStatus inMobiAdRequestStatus) {
        AdError adErrorILil = IiL.ILil(IL.m4494lLi1LL(inMobiAdRequestStatus), inMobiAdRequestStatus.getMessage());
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        adErrorILil.toString();
        MediationAdLoadCallback mediationAdLoadCallback = this.f16882L11;
        if (mediationAdLoadCallback != null) {
            mediationAdLoadCallback.onFailure(adErrorILil);
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdLoadSucceeded(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationAdLoadCallback mediationAdLoadCallback = this.f16882L11;
        if (mediationAdLoadCallback != null) {
            this.f16881IIiI = (MediationInterstitialAdCallback) mediationAdLoadCallback.onSuccess(this);
        }
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onAdWillDisplay(InMobiInterstitial inMobiInterstitial) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
    }

    @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
    public void onUserLeftApplication(InMobiInterstitial inMobiInterstitial) {
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16881IIiI;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdLeftApplication();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        if (this.f16884ill.IL1Iii().booleanValue()) {
            this.f16884ill.m4507iILLL1();
            return;
        }
        AdError adErrorIL1Iii = IiL.IL1Iii(105, "InMobi interstitial ad is not yet ready to be shown.");
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        adErrorIL1Iii.toString();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16881IIiI;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdFailedToShow(adErrorIL1Iii);
        }
    }

    public ILil(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, com.google.ads.mediation.inmobi.ILil iLil) {
        this.f16886 = mediationInterstitialAdConfiguration;
        this.f16882L11 = mediationAdLoadCallback;
        this.f16883LlIl = ill;
        this.f16885lliiI1 = iLil;
    }
}
