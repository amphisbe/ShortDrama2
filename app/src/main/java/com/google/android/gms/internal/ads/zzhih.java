package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhih implements zzgwi {
    private zzhih(zzgwi zzgwiVar, zzhlt zzhltVar, byte[] bArr) {
    }

    public static zzgwi zza(zzhei zzheiVar) throws GeneralSecurityException {
        byte[] bArrZzc;
        zzhfw zzhfwVarZzc = zzheiVar.zzc(zzgvr.zza());
        zzgwi zzgwiVar = (zzgwi) zzhdw.zza().zzc(zzhfwVarZzc.zzg(), zzgwi.class).zza(zzhfwVarZzc.zzb());
        zzhlt zzhltVarZzd = zzhfwVarZzc.zzd();
        int iOrdinal = zzhltVarZzd.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new GeneralSecurityException("unknown output prefix type");
                    }
                    bArrZzc = zzhfc.zza(zzheiVar.zzb().intValue()).zzc();
                } else {
                    bArrZzc = zzhfc.zza.zzc();
                }
            } else {
                bArrZzc = zzhfc.zza(zzheiVar.zzb().intValue()).zzc();
            }
        } else {
            bArrZzc = zzhfc.zzb(zzheiVar.zzb().intValue()).zzc();
        }
        return new zzhih(zzgwiVar, zzhltVarZzd, bArrZzc);
    }
}
