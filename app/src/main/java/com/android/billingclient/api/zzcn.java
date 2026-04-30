package com.android.billingclient.api;

import L1li1.lL;
import android.content.Context;
import com.google.android.gms.internal.play_billing.zzji;
import p123iliiL.I1I;
import p123iliiL.IL;
import p123iliiL.IiL;
import p123iliiL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
final class zzcn {
    private boolean zza;
    private L11I zzb;

    public final void zza(zzji zzjiVar) {
        if (this.zza) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.zzb.ILil(IL.m10709iILLL1(zzjiVar));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingLogger", "logging failed.");
        }
    }

    public zzcn(Context context) {
        try {
            lL.m1675lLi1LL(context);
            this.zzb = lL.I1I().m1676iILLL1(IIi1II.IL1Iii.f171iILLL1).IL1Iii("PLAY_BILLING_LIBRARY", zzji.class, I1I.ILil("proto"), new IiL() { // from class: com.android.billingclient.api.zzcm
                @Override // p123iliiL.IiL
                public final Object apply(Object obj) {
                    return ((zzji) obj).zzM();
                }
            });
        } catch (Throwable unused) {
            this.zza = true;
        }
    }
}
