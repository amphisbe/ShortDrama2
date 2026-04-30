package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhst implements zzgwl {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};

    @Override // com.google.android.gms.internal.ads.zzgwl
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }

    public static zzgwl zzb(zzhph zzhphVar) throws GeneralSecurityException {
        byte[] bArr;
        try {
            return zzhrc.zzb(zzhphVar);
        } catch (NoSuchProviderException unused) {
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) ((KeyFactory) zzhrz.zzf.zzb("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(zzhphVar.zze().zzd(), zzhphVar.zzd().zzd(), zzhphVar.zzh().zzb(zzgvr.zza()), zzhphVar.zzf().zzb(zzgvr.zza()), zzhphVar.zzg().zzb(zzgvr.zza()), zzhphVar.zzi().zzb(zzgvr.zza()), zzhphVar.zzj().zzb(zzgvr.zza()), zzhphVar.zzk().zzb(zzgvr.zza())));
            zzhpf zzhpfVarZzd = zzhphVar.zzd();
            zzhdp zzhdpVar = zzhsv.zza;
            zzhsi zzhsiVar = (zzhsi) zzhdpVar.zzb(zzhpfVarZzd.zzf());
            zzhsi zzhsiVar2 = (zzhsi) zzhdpVar.zzb(zzhpfVarZzd.zzg());
            int iZzh = zzhpfVarZzd.zzh();
            byte[] bArrZzc = zzhphVar.zze().zze().zzc();
            if (zzhphVar.zzd().zze().equals(zzhpe.zzc)) {
                bArr = zzb;
            } else {
                bArr = zza;
            }
            return new zzhss(rSAPrivateCrtKey, zzhsiVar, zzhsiVar2, iZzh, bArrZzc, bArr, null);
        }
    }
}
