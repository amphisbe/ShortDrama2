package li;

import android.content.Context;
import com.google.ads.mediation.inmobi.AbstractC1884il;
import com.google.ads.mediation.inmobi.IL;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.ILil;
import com.google.ads.mediation.inmobi.L11I;
import com.google.ads.mediation.inmobi.lLi1LL;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import lI1I1.IL1Iii;

/* JADX INFO: renamed from: li.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Ll1 extends IL1Iii {
    public void I1I() {
        Context context = this.f16878ill.getContext();
        AdSize adSizeILil = IL.ILil(context, this.f16878ill.getAdSize());
        if (adSizeILil == null) {
            adSizeILil = this.f16878ill.getAdSize();
        }
        IL1Iii(context, IL.m4493iILLL1(this.f16878ill.getServerParameters()), adSizeILil);
    }

    @Override // lI1I1.IL1Iii
    public void ILil(lLi1LL lli1ll) {
        L11I l11iIL1Iii = AbstractC1884il.IL1Iii(this.f16878ill.getContext(), this.f16878ill.getMediationExtras(), "c_google");
        lli1ll.m4515lLi1LL(l11iIL1Iii.ILil());
        lli1ll.m4514iILLL1(l11iIL1Iii.IL1Iii());
        lli1ll.I1I(this.f16878ill.getBidResponse().getBytes());
    }

    public Ll1(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, ILil iLil) {
        super(mediationBannerAdConfiguration, mediationAdLoadCallback, ill, iLil);
    }
}
