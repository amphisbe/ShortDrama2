package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhip implements zzhik {
    private final Key zza;
    private final Provider zzb;

    @Override // com.google.android.gms.internal.ads.zzhik
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
        }
        Provider provider = this.zzb;
        Key key = this.zza;
        Mac mac = Mac.getInstance("AESCMAC", provider);
        mac.init(key);
        byte[] bArrDoFinal = mac.doFinal(bArr);
        return i == bArrDoFinal.length ? bArrDoFinal : Arrays.copyOf(bArrDoFinal, i);
    }

    private zzhip(byte[] bArr, Provider provider) throws GeneralSecurityException {
        if (zzhcy.zza(1)) {
            this.zza = new SecretKeySpec(bArr, "AES");
            this.zzb = provider;
            return;
        }
        throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
    }

    public static zzhik zzb(zzhii zzhiiVar) throws GeneralSecurityException {
        Provider providerZza = zzhdc.zza();
        if (providerZza != null) {
            Mac.getInstance("AESCMAC", providerZza);
            return new zzhip(zzhiiVar.zzd().zzc(zzgvr.zza()), providerZza);
        }
        throw new GeneralSecurityException("Conscrypt not available");
    }
}
