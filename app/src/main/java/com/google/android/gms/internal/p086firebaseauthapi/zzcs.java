package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzvq;
import com.google.android.gms.internal.p086firebaseauthapi.zzwa;
import com.google.android.gms.internal.p086firebaseauthapi.zzwd;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzcs {
    static {
        Charset.forName("UTF-8");
    }

    public static zzwd zza(zzwa zzwaVar) {
        zzwd.zza zzaVarZza = zzwd.zza().zza(zzwaVar.zzb());
        for (zzwa.zzb zzbVar : zzwaVar.zze()) {
            zzaVarZza.zza((zzwd.zzb) ((zzajy) zzwd.zzb.zza().zza(zzbVar.zzb().zzf()).zza(zzbVar.zzc()).zza(zzbVar.zzf()).zza(zzbVar.zza()).zze()));
        }
        return (zzwd) ((zzajy) zzaVarZza.zze());
    }

    public static void zzb(zzwa zzwaVar) throws GeneralSecurityException {
        int iZzb = zzwaVar.zzb();
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        for (zzwa.zzb zzbVar : zzwaVar.zze()) {
            if (zzbVar.zzc() == zzvv.ENABLED) {
                if (zzbVar.e_()) {
                    if (zzbVar.zzf() != zzws.UNKNOWN_PREFIX) {
                        if (zzbVar.zzc() != zzvv.UNKNOWN_STATUS) {
                            if (zzbVar.zza() == iZzb) {
                                if (!z) {
                                    z = true;
                                } else {
                                    throw new GeneralSecurityException("keyset contains multiple primary keys");
                                }
                            }
                            if (zzbVar.zzb().zzb() != zzvq.zzb.ASYMMETRIC_PUBLIC) {
                                z2 = false;
                            }
                            i++;
                        } else {
                            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(zzbVar.zza())));
                        }
                    } else {
                        throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(zzbVar.zza())));
                    }
                } else {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(zzbVar.zza())));
                }
            }
        }
        if (i != 0) {
            if (!z && !z2) {
                throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
            }
            return;
        }
        throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
    }
}
