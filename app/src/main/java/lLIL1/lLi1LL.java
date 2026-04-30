package lLIL1;

import android.content.Context;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import iIlL1.iILLL1;

/* JADX INFO: renamed from: lLIL1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lLi1LL extends iILLL1 {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public MBRewardVideoHandler f16945LlIl;

    public void IL1Iii() {
        String string = this.f15258ill.getServerParameters().getString("ad_unit_id");
        String string2 = this.f15258ill.getServerParameters().getString("placement_id");
        AdError adErrorM10519lLi1LL = p111iil1.I1I.m10519lLi1LL(string, string2);
        if (adErrorM10519lLi1LL != null) {
            this.f15259.onFailure(adErrorM10519lLi1LL);
            return;
        }
        MBRewardVideoHandler mBRewardVideoHandler = new MBRewardVideoHandler(this.f15258ill.getContext(), string2, string);
        this.f16945LlIl = mBRewardVideoHandler;
        mBRewardVideoHandler.setRewardVideoListener(this);
        this.f16945LlIl.load();
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        this.f16945LlIl.playVideoMute(p111iil1.I1I.Ilil(this.f15258ill.getMediationExtras()) ? 1 : 2);
        this.f16945LlIl.show();
    }

    public lLi1LL(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback);
    }
}
