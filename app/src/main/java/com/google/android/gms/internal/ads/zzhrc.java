package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhrc implements zzgwl {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};

    @Override // com.google.android.gms.internal.ads.zzgwl
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }

    private zzhrc(RSAPrivateCrtKey rSAPrivateCrtKey, zzhpd zzhpdVar, zzhpd zzhpdVar2, int i, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (zzhcy.zza(2)) {
            zzhsx.zzc(rSAPrivateCrtKey.getModulus().bitLength());
            zzhsx.zzd(rSAPrivateCrtKey.getPublicExponent());
            zzhrd.zzc(zzhpdVar);
            zzhrd.zzd(zzhpdVar, zzhpdVar2, i);
            return;
        }
        throw new GeneralSecurityException("Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
    }

    public static zzgwl zzb(zzhph zzhphVar) throws GeneralSecurityException {
        byte[] bArr;
        Provider providerZzb = zzhrd.zzb();
        if (providerZzb != null) {
            KeyFactory keyFactory = KeyFactory.getInstance("RSA", providerZzb);
            zzhpf zzhpfVarZzd = zzhphVar.zzd();
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(zzhphVar.zze().zzd(), zzhpfVarZzd.zzd(), zzhphVar.zzh().zzb(zzgvr.zza()), zzhphVar.zzf().zzb(zzgvr.zza()), zzhphVar.zzg().zzb(zzgvr.zza()), zzhphVar.zzi().zzb(zzgvr.zza()), zzhphVar.zzj().zzb(zzgvr.zza()), zzhphVar.zzk().zzb(zzgvr.zza())));
            zzhpd zzhpdVarZzf = zzhpfVarZzd.zzf();
            zzhpd zzhpdVarZzg = zzhpfVarZzd.zzg();
            int iZzh = zzhpfVarZzd.zzh();
            byte[] bArrZzc = zzhphVar.zze().zze().zzc();
            if (zzhpfVarZzd.zze().equals(zzhpe.zzc)) {
                bArr = zzb;
            } else {
                bArr = zza;
            }
            return new zzhrc(rSAPrivateCrtKey, zzhpdVarZzf, zzhpdVarZzg, iZzh, bArrZzc, bArr, providerZzb);
        }
        throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
    }
}
