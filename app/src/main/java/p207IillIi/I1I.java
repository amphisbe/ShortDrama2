package p207IillIi;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.inmobi.AbstractC1884il;
import com.google.ads.mediation.inmobi.IL;
import com.google.ads.mediation.inmobi.ILL;
import com.google.ads.mediation.inmobi.ILil;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.L11I;
import com.google.ads.mediation.inmobi.Lil;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class I1I extends lI1I1.I1I {

    public class IL1Iii implements ILL.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f33130IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ long f33131ILil;

        public IL1Iii(Context context, long j) {
            this.f33130IL1Iii = context;
            this.f33131ILil = j;
        }

        @Override // com.google.ads.mediation.inmobi.ILL.IL1Iii
        public void onInitializeError(AdError adError) {
            String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            adError.toString();
            if (I1I.this.f16874 != null) {
                I1I.this.f16874.onFailure(adError);
            }
        }

        @Override // com.google.ads.mediation.inmobi.ILL.IL1Iii
        public void onInitializeSuccess() {
            I1I.this.IL1Iii(this.f33130IL1Iii, this.f33131ILil);
        }
    }

    @Override // lI1I1.I1I
    public void ILil(Lil lil) {
        L11I l11iIL1Iii = AbstractC1884il.IL1Iii(this.f16872ill.getContext(), this.f16872ill.getMediationExtras(), "c_admob");
        lil.m4496ILl(l11iIL1Iii.ILil());
        lil.Lil(l11iIL1Iii.IL1Iii());
        lil.m4504il();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15644lLi1LL() {
        Context context = this.f16872ill.getContext();
        Bundle serverParameters = this.f16872ill.getServerParameters();
        String string = serverParameters.getString("accountid");
        long jM4493iILLL1 = IL.m4493iILLL1(serverParameters);
        AdError adErrorILL = IL.ILL(string, jM4493iILLL1);
        if (adErrorILL != null) {
            this.f16874.onFailure(adErrorILL);
        } else {
            this.f16869IIiI.ILil(context, string, new IL1Iii(context, jM4493iILLL1));
        }
    }

    public I1I(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, ILL ill, ILil iLil) {
        super(mediationNativeAdConfiguration, mediationAdLoadCallback, ill, iLil);
    }
}
