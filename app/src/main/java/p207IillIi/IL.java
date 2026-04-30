package p207IillIi;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.inmobi.AbstractC1884il;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.ILil;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.L11I;
import com.google.ads.mediation.inmobi.Ll1;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: renamed from: 丨IillIi.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL extends lI1I1.IL {

    /* JADX INFO: renamed from: 丨IillIi.I丨L$IL1Iii */
    public class IL1Iii implements ILL.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f33139IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ long f33140ILil;

        public IL1Iii(Context context, long j) {
            this.f33139IL1Iii = context;
            this.f33140ILil = j;
        }

        @Override // com.google.ads.mediation.inmobi.ILL.IL1Iii
        public void onInitializeError(AdError adError) {
            String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            adError.toString();
            if (IL.this.f16888L11 != null) {
                IL.this.f16888L11.onFailure(adError);
            }
        }

        @Override // com.google.ads.mediation.inmobi.ILL.IL1Iii
        public void onInitializeSuccess() {
            IL il2 = IL.this;
            il2.IL1Iii(this.f33139IL1Iii, this.f33140ILil, il2.f16888L11);
        }
    }

    @Override // lI1I1.IL
    public void ILil(Ll1 ll1) {
        L11I l11iIL1Iii = AbstractC1884il.IL1Iii(this.f16892.getContext(), this.f16892.getMediationExtras(), "c_admob");
        ll1.m4506IL(l11iIL1Iii.ILil());
        ll1.Ilil(l11iIL1Iii.IL1Iii());
        ll1.ILil();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15650iILLL1() {
        Context context = this.f16892.getContext();
        Bundle serverParameters = this.f16892.getServerParameters();
        String string = serverParameters.getString("accountid");
        long jM4493iILLL1 = com.google.ads.mediation.inmobi.IL.m4493iILLL1(serverParameters);
        AdError adErrorILL = com.google.ads.mediation.inmobi.IL.ILL(string, jM4493iILLL1);
        if (adErrorILL != null) {
            this.f16888L11.onFailure(adErrorILL);
        } else {
            this.f16889LlIl.ILil(context, string, new IL1Iii(context, jM4493iILLL1));
        }
    }

    public IL(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, ILil iLil) {
        super(mediationRewardedAdConfiguration, mediationAdLoadCallback, ill, iLil);
    }
}
