package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhhz implements zzhgs {
    public static zzhgs zza(zzhgk zzhgkVar, Provider provider) throws GeneralSecurityException {
        return new zzhhz(zzhgkVar, provider);
    }

    private zzhhz(zzhgk zzhgkVar, Provider provider) throws GeneralSecurityException {
        if (zzhcy.zza(1)) {
            try {
                Mac.getInstance("AESCMAC", provider);
                zzhgkVar.zze().zzc();
                zzhgkVar.zzf();
                new SecretKeySpec(zzhgkVar.zzd().zzc(zzgvr.zza()), "AES");
                return;
            } catch (NoSuchAlgorithmException e) {
                throw new GeneralSecurityException("AES-CMAC not available.", e);
            }
        }
        throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
    }
}
