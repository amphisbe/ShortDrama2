package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.spec.PKCS8EncodedKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhqi implements zzgwl {
    private static final byte[] zza = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 112, 4, 34, 4, 32};

    private zzhqi(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) throws GeneralSecurityException {
        if (!zzhcy.zza(1)) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException(String.format("Given private key's length is not %s", 32));
        }
        KeyFactory.getInstance("Ed25519", provider).generatePrivate(new PKCS8EncodedKeySpec(zzhrm.zza(zza, bArr)));
    }

    @Override // com.google.android.gms.internal.ads.zzgwl
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }

    public static zzgwl zzb(zzhnm zzhnmVar) throws GeneralSecurityException {
        byte[] bArr;
        Provider providerZza = zzhdc.zza();
        if (providerZza != null) {
            byte[] bArrZzc = zzhnmVar.zzf().zzc(zzgvr.zza());
            byte[] bArrZzc2 = zzhnmVar.zze().zze().zzc();
            if (zzhnmVar.zzd().zzc().equals(zzhnk.zzc)) {
                bArr = new byte[]{0};
            } else {
                bArr = new byte[0];
            }
            return new zzhqi(bArrZzc, bArrZzc2, bArr, providerZza);
        }
        throw new NoSuchProviderException("Ed25519SignJce requires the Conscrypt provider.");
    }
}
