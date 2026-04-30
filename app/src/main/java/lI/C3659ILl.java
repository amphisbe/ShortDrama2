package li;

import com.google.ads.mediation.inmobi.AbstractC1884il;
import com.google.ads.mediation.inmobi.IL;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.ILil;
import com.google.ads.mediation.inmobi.L11I;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import lI1I1.I1I;

/* JADX INFO: renamed from: li.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class C3659ILl extends I1I {
    public void I1I() {
        IL1Iii(this.f16872ill.getContext(), IL.m4493iILLL1(this.f16872ill.getServerParameters()));
    }

    @Override // lI1I1.I1I
    public void ILil(com.google.ads.mediation.inmobi.Lil lil) {
        L11I l11iIL1Iii = AbstractC1884il.IL1Iii(this.f16872ill.getContext(), this.f16872ill.getMediationExtras(), "c_google");
        lil.m4496ILl(l11iIL1Iii.ILil());
        lil.Lil(l11iIL1Iii.IL1Iii());
        lil.ILL(this.f16872ill.getBidResponse().getBytes());
    }

    public C3659ILl(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, ILil iLil) {
        super(mediationNativeAdConfiguration, mediationAdLoadCallback, ill, iLil);
    }
}
