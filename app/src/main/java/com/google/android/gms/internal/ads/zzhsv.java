package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhsv implements zzgwm {
    static final zzhdp zza;
    private static final byte[] zzb;
    private static final byte[] zzc;

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }

    static {
        zzhdo zzhdoVarZza = zzhdp.zza();
        zzhdoVarZza.zza(zzhsi.SHA256, zzhpd.zza);
        zzhdoVarZza.zza(zzhsi.SHA384, zzhpd.zzb);
        zzhdoVarZza.zza(zzhsi.SHA512, zzhpd.zzc);
        zza = zzhdoVarZza.zzb();
        zzb = new byte[0];
        zzc = new byte[]{0};
    }

    public static zzgwm zzb(zzhpj zzhpjVar) throws GeneralSecurityException {
        byte[] bArr;
        try {
            return zzhrd.zze(zzhpjVar);
        } catch (NoSuchProviderException unused) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) ((KeyFactory) zzhrz.zzf.zzb("RSA")).generatePublic(new RSAPublicKeySpec(zzhpjVar.zzd(), zzhpjVar.zzf().zzd()));
            zzhpf zzhpfVarZzf = zzhpjVar.zzf();
            zzhdp zzhdpVar = zza;
            zzhsi zzhsiVar = (zzhsi) zzhdpVar.zzb(zzhpfVarZzf.zzf());
            zzhsi zzhsiVar2 = (zzhsi) zzhdpVar.zzb(zzhpfVarZzf.zzg());
            int iZzh = zzhpfVarZzf.zzh();
            byte[] bArrZzc = zzhpjVar.zze().zzc();
            if (zzhpjVar.zzf().zze().equals(zzhpe.zzc)) {
                bArr = zzc;
            } else {
                bArr = zzb;
            }
            return new zzhsu(rSAPublicKey, zzhsiVar, zzhsiVar2, iZzh, bArrZzc, bArr, null);
        }
    }
}
