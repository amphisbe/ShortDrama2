package li;

import com.google.ads.mediation.inmobi.AbstractC1884il;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.ILil;
import com.google.ads.mediation.inmobi.L11I;
import com.google.ads.mediation.inmobi.Ll1;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import lI1I1.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Lil extends IL {
    public void I1I() {
        IL1Iii(this.f16892.getContext(), com.google.ads.mediation.inmobi.IL.m4493iILLL1(this.f16892.getServerParameters()), this.f16888L11);
    }

    @Override // lI1I1.IL
    public void ILil(Ll1 ll1) {
        L11I l11iIL1Iii = AbstractC1884il.IL1Iii(this.f16892.getContext(), this.f16892.getMediationExtras(), "c_google");
        ll1.m4506IL(l11iIL1Iii.ILil());
        ll1.Ilil(l11iIL1Iii.IL1Iii());
        ll1.I1I(this.f16892.getBidResponse().getBytes());
    }

    public Lil(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, ILil iLil) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback, ill, iLil);
    }
}
