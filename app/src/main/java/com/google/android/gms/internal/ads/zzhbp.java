package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzhbp {
    public static final /* synthetic */ int zza = 0;
    private static final zzhsz zzb;
    private static final zzhfi zzc;
    private static final zzhff zzd;
    private static final zzhec zze;
    private static final zzhdz zzf;

    static {
        zzhsz zzhszVarZza = zzhgi.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        zzb = zzhszVarZza;
        zzc = zzhfi.zzd(zzhbo.zza, zzgyp.class, zzhfx.class);
        zzd = zzhff.zzd(zzhbl.zza, zzhszVarZza, zzhfx.class);
        zze = zzhec.zzd(zzhbm.zza, zzgyi.class, zzhfw.class);
        zzf = zzhdz.zzd(zzhbn.zza, zzhszVarZza, zzhfw.class);
    }

    public static void zza(zzhfb zzhfbVar) throws GeneralSecurityException {
        zzhfbVar.zzd(zzc);
        zzhfbVar.zze(zzd);
        zzhfbVar.zzb(zze);
        zzhfbVar.zzc(zzf);
    }

    private static zzhlt zzf(zzgyo zzgyoVar) throws GeneralSecurityException {
        if (zzgyo.zza.equals(zzgyoVar)) {
            return zzhlt.TINK;
        }
        if (zzgyo.zzb.equals(zzgyoVar)) {
            return zzhlt.CRUNCHY;
        }
        if (zzgyo.zzc.equals(zzgyoVar)) {
            return zzhlt.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzgyoVar)));
    }

    public static /* synthetic */ zzhfx zzb(zzgyp zzgypVar) {
        zzhkz zzhkzVarZze = zzhla.zze();
        zzhkzVarZze.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        zzhjs zzhjsVarZzd = zzhjt.zzd();
        zzhjsVarZzd.zza(zzgypVar.zzc());
        zzhkzVarZze.zzb(((zzhjt) zzhjsVarZzd.zzbu()).zzaM());
        zzhkzVarZze.zzc(zzf(zzgypVar.zzd()));
        return zzhfx.zza((zzhla) zzhkzVarZze.zzbu());
    }

    public static /* synthetic */ zzgyp zzc(zzhfx zzhfxVar) throws GeneralSecurityException {
        if (zzhfxVar.zzc().zza().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            try {
                zzhjt zzhjtVarZzc = zzhjt.zzc(zzhfxVar.zzc().zzb(), zzhvy.zza());
                if (zzhjtVarZzc.zzb() == 0) {
                    zzgyn zzgynVarZzb = zzgyp.zzb();
                    zzgynVarZzb.zza(zzhjtVarZzc.zza());
                    zzgynVarZzb.zzb(zzg(zzhfxVar.zzc().zzc()));
                    return zzgynVarZzb.zzc();
                }
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            } catch (zzhxd e) {
                throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(zzhfxVar.zzc().zza())));
    }

    public static /* synthetic */ zzhfw zzd(zzgyi zzgyiVar, zzgwn zzgwnVar) {
        zzhjq zzhjqVarZzd = zzhjr.zzd();
        byte[] bArrZzc = zzgyiVar.zze().zzc(zzgwnVar);
        zzhjqVarZzd.zza(zzhvi.zzr(bArrZzc, 0, bArrZzc.length));
        return zzhfw.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((zzhjr) zzhjqVarZzd.zzbu()).zzaM(), zzhkw.SYMMETRIC, zzf(zzgyiVar.zzf().zzd()), zzgyiVar.zzb());
    }

    public static /* synthetic */ zzgyi zze(zzhfw zzhfwVar, zzgwn zzgwnVar) throws GeneralSecurityException {
        if (zzhfwVar.zzg().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            try {
                zzhjr zzhjrVarZzc = zzhjr.zzc(zzhfwVar.zzb(), zzhvy.zza());
                if (zzhjrVarZzc.zza() == 0) {
                    zzgyn zzgynVarZzb = zzgyp.zzb();
                    zzgynVarZzb.zza(zzhjrVarZzc.zzb().zzc());
                    zzgynVarZzb.zzb(zzg(zzhfwVar.zzd()));
                    zzgyp zzgypVarZzc = zzgynVarZzb.zzc();
                    zzgyh zzgyhVarZzd = zzgyi.zzd();
                    zzgyhVarZzd.zza(zzgypVarZzc);
                    zzgyhVarZzd.zzb(zzhtb.zza(zzhjrVarZzc.zzb().zzv(), zzgwnVar));
                    zzgyhVarZzd.zzc(zzhfwVar.zze());
                    return zzgyhVarZzd.zzd();
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (zzhxd unused) {
                throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
    }

    private static zzgyo zzg(zzhlt zzhltVar) throws GeneralSecurityException {
        int iOrdinal = zzhltVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        int iZza = zzhltVar.zza();
                        StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 34);
                        sb.append("Unable to parse OutputPrefixType: ");
                        sb.append(iZza);
                        throw new GeneralSecurityException(sb.toString());
                    }
                } else {
                    return zzgyo.zzc;
                }
            }
            return zzgyo.zzb;
        }
        return zzgyo.zza;
    }
}
