package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.interfaces.RSAPrivateCrtKey;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzhss implements zzgwl {
    @Override // com.google.android.gms.internal.ads.zzgwl
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }

    public /* synthetic */ zzhss(RSAPrivateCrtKey rSAPrivateCrtKey, zzhsi zzhsiVar, zzhsi zzhsiVar2, int i, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!zzhcz.zza()) {
            zzhsx.zzb(zzhsiVar);
            if (zzhsiVar.equals(zzhsiVar2)) {
                zzhsx.zzc(rSAPrivateCrtKey.getModulus().bitLength());
                zzhsx.zzd(rSAPrivateCrtKey.getPublicExponent());
                return;
            }
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
    }
}
