package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhql implements zzgwm {
    private final zzgwm zza;
    private final byte[] zzb;
    private final byte[] zzc;

    private zzhql(zzgwm zzgwmVar, byte[] bArr, byte[] bArr2) {
        this.zza = zzgwmVar;
        this.zzb = bArr;
        this.zzc = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        if (length == 0 && this.zzc.length == 0) {
            this.zza.zza(bArr, bArr2);
        } else {
            if (!zzhgi.zze(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            byte[] bArr4 = this.zzc;
            if (bArr4.length != 0) {
                bArr2 = zzhrm.zza(bArr2, bArr4);
            }
            this.zza.zza(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }

    public static zzgwm zzb(zzhei zzheiVar) throws GeneralSecurityException {
        zzhfw zzhfwVarZzc = zzheiVar.zzc(zzgvr.zza());
        return new zzhql((zzgwm) zzhdw.zza().zzc(zzhfwVarZzc.zzg(), zzgwm.class).zza(zzhfwVarZzc.zzb()), zzc(zzhfwVarZzc), zzd(zzhfwVarZzc));
    }

    public static byte[] zzc(zzhfw zzhfwVar) throws GeneralSecurityException {
        int iOrdinal = zzhfwVar.zzd().ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new GeneralSecurityException("unknown output prefix type");
                    }
                } else {
                    return zzhfc.zza.zzc();
                }
            }
            return zzhfc.zza(zzhfwVar.zze().intValue()).zzc();
        }
        return zzhfc.zzb(zzhfwVar.zze().intValue()).zzc();
    }

    public static byte[] zzd(zzhfw zzhfwVar) {
        if (zzhfwVar.zzd().equals(zzhlt.LEGACY)) {
            return new byte[]{0};
        }
        return new byte[0];
    }
}
