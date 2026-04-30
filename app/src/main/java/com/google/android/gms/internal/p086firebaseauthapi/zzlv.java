package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzlv implements zzbn {
    private zzlv(zzbn zzbnVar, byte[] bArr) {
    }

    public static zzbn zza(zznc zzncVar) throws GeneralSecurityException {
        byte[] bArrZzb;
        zzpc zzpcVarZza = zzncVar.zza(zzbq.zza());
        zzbn zzbnVar = (zzbn) zzco.zza((zzvq) ((zzajy) zzvq.zza().zza(zzpcVarZza.zzf()).zza(zzpcVarZza.zzd()).zza(zzpcVarZza.zza()).zze()), zzbn.class);
        zzws zzwsVarZzb = zzpcVarZza.zzb();
        int i = zzlu.zza[zzwsVarZzb.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    bArrZzb = zzog.zzb(zzncVar.zza().intValue()).zzb();
                } else {
                    throw new GeneralSecurityException("unknown output prefix type " + String.valueOf(zzwsVarZzb));
                }
            } else {
                bArrZzb = zzog.zza(zzncVar.zza().intValue()).zzb();
            }
        } else {
            bArrZzb = zzog.zza.zzb();
        }
        return new zzlv(zzbnVar, bArrZzb);
    }
}
