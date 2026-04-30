package lLIL1;

import android.content.Context;
import com.google.ads.mediation.mintegral.MintegralFactory;
import com.google.ads.mediation.mintegral.MintegralNewInterstitialAdWrapper;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class I1I extends iIlL1.I1I {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public MintegralNewInterstitialAdWrapper f16943LlIl;

    public void IL1Iii() {
        String string = this.f15242ill.getServerParameters().getString("ad_unit_id");
        String string2 = this.f15242ill.getServerParameters().getString("placement_id");
        AdError adErrorM10519lLi1LL = p111iil1.I1I.m10519lLi1LL(string, string2);
        if (adErrorM10519lLi1LL != null) {
            this.f15243.onFailure(adErrorM10519lLi1LL);
            return;
        }
        MintegralNewInterstitialAdWrapper mintegralNewInterstitialAdWrapperCreateInterstitialHandler = MintegralFactory.createInterstitialHandler();
        this.f16943LlIl = mintegralNewInterstitialAdWrapperCreateInterstitialHandler;
        mintegralNewInterstitialAdWrapperCreateInterstitialHandler.createAd(this.f15242ill.getContext(), string2, string);
        this.f16943LlIl.setInterstitialVideoListener(this);
        this.f16943LlIl.load();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        this.f16943LlIl.playVideoMute(p111iil1.I1I.Ilil(this.f15242ill.getMediationExtras()) ? 1 : 2);
        this.f16943LlIl.show();
    }

    public I1I(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
    }
}
