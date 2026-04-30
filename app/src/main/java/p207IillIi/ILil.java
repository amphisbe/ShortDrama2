package p207IillIi;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.inmobi.AbstractC1884il;
import com.google.ads.mediation.inmobi.IL;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.L11I;
import com.google.ads.mediation.inmobi.Ll1;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ILil extends lI1I1.ILil {

    public class IL1Iii implements ILL.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f33136IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ long f33137ILil;

        public IL1Iii(Context context, long j) {
            this.f33136IL1Iii = context;
            this.f33137ILil = j;
        }

        @Override // com.google.ads.mediation.inmobi.ILL.IL1Iii
        public void onInitializeError(AdError adError) {
            String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            adError.toString();
            if (ILil.this.f16882L11 != null) {
                ILil.this.f16882L11.onFailure(adError);
            }
        }

        @Override // com.google.ads.mediation.inmobi.ILL.IL1Iii
        public void onInitializeSuccess() {
            ILil.this.IL1Iii(this.f33136IL1Iii, this.f33137ILil);
        }
    }

    @Override // lI1I1.ILil
    public void ILil(Ll1 ll1) {
        L11I l11iIL1Iii = AbstractC1884il.IL1Iii(this.f16886.getContext(), this.f16886.getMediationExtras(), "c_admob");
        ll1.m4506IL(l11iIL1Iii.ILil());
        ll1.Ilil(l11iIL1Iii.IL1Iii());
        ll1.ILil();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15647lLi1LL() {
        Context context = this.f16886.getContext();
        Bundle serverParameters = this.f16886.getServerParameters();
        String string = serverParameters.getString("accountid");
        long jM4493iILLL1 = IL.m4493iILLL1(serverParameters);
        AdError adErrorILL = IL.ILL(string, jM4493iILLL1);
        if (adErrorILL != null) {
            this.f16882L11.onFailure(adErrorILL);
        } else {
            this.f16883LlIl.ILil(context, string, new IL1Iii(context, jM4493iILLL1));
        }
    }

    public ILil(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, com.google.ads.mediation.inmobi.ILil iLil) {
        super(mediationInterstitialAdConfiguration, mediationAdLoadCallback, ill, iLil);
    }
}
