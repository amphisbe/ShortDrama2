package p207IillIi;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.inmobi.AbstractC1884il;
import com.google.ads.mediation.inmobi.IL;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.ILil;
import com.google.ads.mediation.inmobi.IiL;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.L11I;
import com.google.ads.mediation.inmobi.lLi1LL;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IL1Iii extends lI1I1.IL1Iii {

    /* JADX INFO: renamed from: 丨IillIi.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1132IL1Iii implements ILL.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ AdSize f33132I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f33133IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ long f33134ILil;

        public C1132IL1Iii(Context context, long j, AdSize adSize) {
            this.f33133IL1Iii = context;
            this.f33134ILil = j;
            this.f33132I1I = adSize;
        }

        @Override // com.google.ads.mediation.inmobi.ILL.IL1Iii
        public void onInitializeError(AdError adError) {
            String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            adError.toString();
            IL1Iii.this.f16880.onFailure(adError);
        }

        @Override // com.google.ads.mediation.inmobi.ILL.IL1Iii
        public void onInitializeSuccess() {
            IL1Iii.this.IL1Iii(this.f33133IL1Iii, this.f33134ILil, this.f33132I1I);
        }
    }

    @Override // lI1I1.IL1Iii
    public void ILil(lLi1LL lli1ll) {
        L11I l11iIL1Iii = AbstractC1884il.IL1Iii(this.f16878ill.getContext(), this.f16878ill.getMediationExtras(), "c_admob");
        lli1ll.m4515lLi1LL(l11iIL1Iii.ILil());
        lli1ll.m4514iILLL1(l11iIL1Iii.IL1Iii());
        lli1ll.ILil();
    }

    public void Ilil() {
        Context context = this.f16878ill.getContext();
        AdSize adSizeILil = IL.ILil(context, this.f16878ill.getAdSize());
        if (adSizeILil == null) {
            AdError adErrorIL1Iii = IiL.IL1Iii(102, String.format("The requested banner size: %s is not supported by InMobi SDK.", this.f16878ill.getAdSize()));
            String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            adErrorIL1Iii.toString();
            this.f16880.onFailure(adErrorIL1Iii);
            return;
        }
        Bundle serverParameters = this.f16878ill.getServerParameters();
        String string = serverParameters.getString("accountid");
        long jM4493iILLL1 = IL.m4493iILLL1(serverParameters);
        AdError adErrorILL = IL.ILL(string, jM4493iILLL1);
        if (adErrorILL != null) {
            this.f16880.onFailure(adErrorILL);
        } else {
            this.f16876L11.ILil(context, string, new C1132IL1Iii(context, jM4493iILLL1, adSizeILil));
        }
    }

    public IL1Iii(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, ILil iLil) {
        super(mediationBannerAdConfiguration, mediationAdLoadCallback, ill, iLil);
    }
}
