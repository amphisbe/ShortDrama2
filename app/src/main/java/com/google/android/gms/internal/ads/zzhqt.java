package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhqt implements zzgwl {
    private static final byte[] zzb = new byte[0];
    private static final byte[] zzc = {0};
    private static final byte[] zzd = {1, 2, 3};
    Provider zza;
    private final RSAPrivateCrtKey zze;
    private final String zzf;
    private final byte[] zzg;
    private final byte[] zzh;
    private final zzgwm zzi;

    @Override // com.google.android.gms.internal.ads.zzgwl
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        Provider provider = this.zza;
        Signature signature = provider != null ? Signature.getInstance(this.zzf, provider) : (Signature) zzhrz.zzc.zzb(this.zzf);
        signature.initSign(this.zze);
        signature.update(bArr);
        byte[] bArr2 = this.zzh;
        if (bArr2.length > 0) {
            signature.update(bArr2);
        }
        byte[] bArrSign = signature.sign();
        byte[] bArr3 = this.zzg;
        if (bArr3.length > 0) {
            bArrSign = zzhrm.zza(bArr3, bArrSign);
        }
        try {
            this.zzi.zza(bArrSign, bArr);
            return bArrSign;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("RSA signature computation error", e);
        }
    }

    private zzhqt(RSAPrivateCrtKey rSAPrivateCrtKey, zzhor zzhorVar, byte[] bArr, byte[] bArr2, zzgwm zzgwmVar, Provider provider) throws GeneralSecurityException {
        if (zzhcy.zza(2)) {
            if (zzhorVar != zzhor.zza && zzhorVar != zzhor.zzb && zzhorVar != zzhor.zzc) {
                throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(zzhorVar)));
            }
            zzhsx.zzc(rSAPrivateCrtKey.getModulus().bitLength());
            zzhsx.zzd(rSAPrivateCrtKey.getPublicExponent());
            this.zze = rSAPrivateCrtKey;
            this.zzf = zzhqu.zzc(zzhorVar);
            this.zzg = bArr;
            this.zzh = bArr2;
            this.zzi = zzgwmVar;
            this.zza = provider;
            return;
        }
        throw new GeneralSecurityException("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
    }

    public static zzgwl zzb(zzhov zzhovVar) throws GeneralSecurityException {
        KeyFactory keyFactory;
        zzgwm zzgwmVarZzb;
        byte[] bArr;
        Provider providerZzb = zzhqu.zzb();
        if (providerZzb != null) {
            keyFactory = KeyFactory.getInstance("RSA", providerZzb);
        } else {
            keyFactory = (KeyFactory) zzhrz.zzf.zzb("RSA");
        }
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(zzhovVar.zze().zzd(), zzhovVar.zzd().zzd(), zzhovVar.zzh().zzb(zzgvr.zza()), zzhovVar.zzf().zzb(zzgvr.zza()), zzhovVar.zzg().zzb(zzgvr.zza()), zzhovVar.zzi().zzb(zzgvr.zza()), zzhovVar.zzj().zzb(zzgvr.zza()), zzhovVar.zzk().zzb(zzgvr.zza())));
        if (providerZzb != null) {
            zzgwmVarZzb = zzhqu.zze(zzhovVar.zze(), providerZzb);
        } else {
            zzgwmVarZzb = zzhsr.zzb(zzhovVar.zze());
        }
        zzgwm zzgwmVar = zzgwmVarZzb;
        zzhor zzhorVarZzf = zzhovVar.zzd().zzf();
        byte[] bArrZzc = zzhovVar.zze().zze().zzc();
        if (zzhovVar.zzd().zze().equals(zzhos.zzc)) {
            bArr = zzc;
        } else {
            bArr = zzb;
        }
        zzhqt zzhqtVar = new zzhqt(rSAPrivateCrtKey, zzhorVarZzf, bArrZzc, bArr, zzgwmVar, providerZzb);
        zzhqtVar.zza(zzd);
        return zzhqtVar;
    }
}
