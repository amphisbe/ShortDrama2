package li;

import com.google.ads.mediation.inmobi.AbstractC1884il;
import com.google.ads.mediation.inmobi.IL;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.L11I;
import com.google.ads.mediation.inmobi.Ll1;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import lI1I1.ILil;

/* JADX INFO: renamed from: li.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lIiI extends ILil {
    public void I1I() {
        IL1Iii(this.f16886.getContext(), IL.m4493iILLL1(this.f16886.getServerParameters()));
    }

    @Override // lI1I1.ILil
    public void ILil(Ll1 ll1) {
        L11I l11iIL1Iii = AbstractC1884il.IL1Iii(this.f16886.getContext(), this.f16886.getMediationExtras(), "c_google");
        ll1.m4506IL(l11iIL1Iii.ILil());
        ll1.Ilil(l11iIL1Iii.IL1Iii());
        ll1.I1I(this.f16886.getBidResponse().getBytes());
    }

    public lIiI(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, com.google.ads.mediation.inmobi.ILil iLil) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback, ill, iLil);
    }
}
