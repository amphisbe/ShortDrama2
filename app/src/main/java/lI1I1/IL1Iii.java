package lI1I1;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.ads.mediation.inmobi.IL;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.IiL;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.lLi1LL;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL1Iii extends BannerAdEventListener implements MediationBannerAd {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public com.google.ads.mediation.inmobi.I1I f16875IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ILL f16876L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public MediationBannerAdCallback f16877LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MediationBannerAdConfiguration f16878ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public com.google.ads.mediation.inmobi.ILil f16879lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationAdLoadCallback f16880;

    public abstract void ILil(lLi1LL lli1ll);

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onRewardsUnlocked(InMobiBanner inMobiBanner, Map map) {
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public View getView() {
        return this.f16875IIiI.ILil();
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdClicked(InMobiBanner inMobiBanner, Map map) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f16877LlIl;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onAdDismissed(InMobiBanner inMobiBanner) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f16877LlIl;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdClosed();
        }
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onAdDisplayed(InMobiBanner inMobiBanner) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f16877LlIl;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdImpression(InMobiBanner inMobiBanner) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f16877LlIl;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdLoadFailed(InMobiBanner inMobiBanner, InMobiAdRequestStatus inMobiAdRequestStatus) {
        AdError adErrorILil = IiL.ILil(IL.m4494lLi1LL(inMobiAdRequestStatus), inMobiAdRequestStatus.getMessage());
        String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
        adErrorILil.toString();
        this.f16880.onFailure(adErrorILil);
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    public void onAdLoadSucceeded(InMobiBanner inMobiBanner, AdMetaInfo adMetaInfo) {
        this.f16877LlIl = (MediationBannerAdCallback) this.f16880.onSuccess(this);
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onUserLeftApplication(InMobiBanner inMobiBanner) {
        this.f16877LlIl.onAdLeftApplication();
    }

    public IL1Iii(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, com.google.ads.mediation.inmobi.ILil iLil) {
        this.f16878ill = mediationBannerAdConfiguration;
        this.f16880 = mediationAdLoadCallback;
        this.f16876L11 = ill;
        this.f16879lliiI1 = iLil;
    }

    public void IL1Iii(Context context, long j, AdSize adSize) {
        IL.m4492L11I();
        IL.IL1Iii(this.f16878ill.getMediationExtras());
        lLi1LL lli1llILil = this.f16879lliiI1.ILil(context, Long.valueOf(j));
        lli1llILil.Ilil(Boolean.FALSE);
        lli1llILil.m4511IL(InMobiBanner.AnimationType.ANIMATION_OFF);
        lli1llILil.m4513L11I(this);
        String watermark = this.f16878ill.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            lli1llILil.m4516il(new WatermarkData(watermark, 0.3f));
        }
        com.google.ads.mediation.inmobi.I1I i1iIL1Iii = this.f16879lliiI1.IL1Iii(context);
        this.f16875IIiI = i1iIL1Iii;
        i1iIL1Iii.I1I(new FrameLayout.LayoutParams(adSize.getWidthInPixels(context), adSize.getHeightInPixels(context)));
        lli1llILil.m4512IiL(new LinearLayout.LayoutParams(adSize.getWidthInPixels(context), adSize.getHeightInPixels(context)));
        this.f16875IIiI.IL1Iii(lli1llILil);
        ILil(lli1llILil);
    }
}
