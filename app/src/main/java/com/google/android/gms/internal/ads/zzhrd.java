package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhrd implements zzgwm {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};
    private final RSAPublicKey zzc;
    private final String zzd;
    private final PSSParameterSpec zze;
    private final byte[] zzf;
    private final byte[] zzg;
    private final Provider zzh;

    public static String zzc(zzhpd zzhpdVar) {
        if (zzhpdVar == zzhpd.zza) {
            return "SHA256withRSA/PSS";
        }
        if (zzhpdVar == zzhpd.zzb) {
            return "SHA384withRSA/PSS";
        }
        if (zzhpdVar == zzhpd.zzc) {
            return "SHA512withRSA/PSS";
        }
        throw new IllegalArgumentException("Unsupported hash: ".concat(String.valueOf(zzhpdVar)));
    }

    public static PSSParameterSpec zzd(zzhpd zzhpdVar, zzhpd zzhpdVar2, int i) {
        String str;
        MGF1ParameterSpec mGF1ParameterSpec;
        zzhpd zzhpdVar3 = zzhpd.zza;
        if (zzhpdVar == zzhpdVar3) {
            str = "SHA-256";
        } else if (zzhpdVar == zzhpd.zzb) {
            str = "SHA-384";
        } else {
            if (zzhpdVar != zzhpd.zzc) {
                throw new IllegalArgumentException("Unsupported MD hash: ".concat(String.valueOf(zzhpdVar)));
            }
            str = "SHA-512";
        }
        if (zzhpdVar2 == zzhpdVar3) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
        } else if (zzhpdVar2 == zzhpd.zzb) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA384;
        } else {
            if (zzhpdVar2 != zzhpd.zzc) {
                throw new IllegalArgumentException("Unsupported MGF1 hash: ".concat(String.valueOf(zzhpdVar2)));
            }
            mGF1ParameterSpec = MGF1ParameterSpec.SHA512;
        }
        return new PSSParameterSpec(str, "MGF1", mGF1ParameterSpec, i, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzf;
        if (!zzhgi.zze(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        String str = this.zzd;
        Provider provider = this.zzh;
        RSAPublicKey rSAPublicKey = this.zzc;
        Signature signature = Signature.getInstance(str, provider);
        signature.initVerify(rSAPublicKey);
        signature.setParameter(this.zze);
        signature.update(bArr2);
        byte[] bArr4 = this.zzg;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        int length = bArr.length;
        int length2 = bArr3.length;
        if (!signature.verify(bArr, length2, length - length2)) {
            throw new GeneralSecurityException("signature verification failed");
        }
    }

    private zzhrd(RSAPublicKey rSAPublicKey, zzhpd zzhpdVar, zzhpd zzhpdVar2, int i, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (zzhcy.zza(2)) {
            if (zzhpdVar.equals(zzhpdVar2)) {
                zzhsx.zzc(rSAPublicKey.getModulus().bitLength());
                zzhsx.zzd(rSAPublicKey.getPublicExponent());
                this.zzc = rSAPublicKey;
                this.zzd = zzc(zzhpdVar);
                this.zze = zzd(zzhpdVar, zzhpdVar2, i);
                this.zzf = bArr;
                this.zzg = bArr2;
                this.zzh = provider;
                return;
            }
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        throw new GeneralSecurityException("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
    }

    public static Provider zzb() {
        if (zzhgi.zzc() && zzhgi.zzd().intValue() <= 23) {
            return null;
        }
        return zzhdc.zza();
    }

    public static zzgwm zze(zzhpj zzhpjVar) throws GeneralSecurityException {
        byte[] bArr;
        Provider providerZzb = zzb();
        if (providerZzb != null) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA", providerZzb).generatePublic(new RSAPublicKeySpec(zzhpjVar.zzd(), zzhpjVar.zzf().zzd()));
            zzhpf zzhpfVarZzf = zzhpjVar.zzf();
            zzhpd zzhpdVarZzf = zzhpfVarZzf.zzf();
            zzhpd zzhpdVarZzg = zzhpfVarZzf.zzg();
            int iZzh = zzhpfVarZzf.zzh();
            byte[] bArrZzc = zzhpjVar.zze().zzc();
            if (zzhpjVar.zzf().zze().equals(zzhpe.zzc)) {
                bArr = zzb;
            } else {
                bArr = zza;
            }
            return new zzhrd(rSAPublicKey, zzhpdVarZzf, zzhpdVarZzg, iZzh, bArrZzc, bArr, providerZzb);
        }
        throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
    }
}
