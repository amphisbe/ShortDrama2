package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhpz implements zzgwl {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};

    @Override // com.google.android.gms.internal.ads.zzgwl
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }

    private zzhpz(ECPrivateKey eCPrivateKey, zzhsi zzhsiVar, zzhrs zzhrsVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (zzhcy.zza(2)) {
            zzhsw.zza(zzhsiVar);
            return;
        }
        throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
    }

    public static zzgwl zzb(zzhnd zzhndVar) throws GeneralSecurityException {
        KeyFactory keyFactory;
        byte[] bArr;
        Provider providerZza = zzhdc.zza();
        zzhsi zzhsiVar = (zzhsi) zzhqa.zza.zzb(zzhndVar.zzd().zze());
        zzhrs zzhrsVar = (zzhrs) zzhqa.zzb.zzb(zzhndVar.zzd().zzc());
        ECPrivateKeySpec eCPrivateKeySpec = new ECPrivateKeySpec(zzhndVar.zzf().zzb(zzgvr.zza()), zzhrt.zzb((zzhrr) zzhqa.zzc.zzb(zzhndVar.zzd().zzd())));
        if (providerZza != null) {
            keyFactory = KeyFactory.getInstance("EC", providerZza);
        } else {
            keyFactory = (KeyFactory) zzhrz.zzf.zzb("EC");
        }
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyFactory.generatePrivate(eCPrivateKeySpec);
        byte[] bArrZzc = zzhndVar.zze().zze().zzc();
        if (zzhndVar.zzd().zzf().equals(zzhna.zzc)) {
            bArr = zzb;
        } else {
            bArr = zza;
        }
        return new zzhpz(eCPrivateKey, zzhsiVar, zzhrsVar, bArrZzc, bArr, providerZza);
    }
}
