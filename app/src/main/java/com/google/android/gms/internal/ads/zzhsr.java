package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhsr implements zzgwm {
    static final zzhdp zza;
    private static final byte[] zzb = new byte[0];
    private static final byte[] zzc = {0};

    static {
        zzhdo zzhdoVarZza = zzhdp.zza();
        zzhdoVarZza.zza(zzhsi.SHA256, zzhor.zza);
        zzhdoVarZza.zza(zzhsi.SHA384, zzhor.zzb);
        zzhdoVarZza.zza(zzhsi.SHA512, zzhor.zzc);
        zza = zzhdoVarZza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }

    public static zzgwm zzb(zzhox zzhoxVar) throws GeneralSecurityException {
        byte[] bArr;
        try {
            return zzhqu.zzd(zzhoxVar);
        } catch (NoSuchProviderException unused) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) ((KeyFactory) zzhrz.zzf.zzb("RSA")).generatePublic(new RSAPublicKeySpec(zzhoxVar.zzd(), zzhoxVar.zzf().zzd()));
            zzhsi zzhsiVar = (zzhsi) zza.zzb(zzhoxVar.zzf().zzf());
            byte[] bArrZzc = zzhoxVar.zze().zzc();
            if (zzhoxVar.zzf().zze().equals(zzhos.zzc)) {
                bArr = zzc;
            } else {
                bArr = zzb;
            }
            return new zzhsq(rSAPublicKey, zzhsiVar, bArrZzc, bArr, null);
        }
    }
}
