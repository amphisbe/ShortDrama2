package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzbu {
    private final zzch zza;

    public static zzbu zza(zzch zzchVar) throws GeneralSecurityException {
        return new zzbu(zzchVar);
    }

    private final zzvu zzb() {
        try {
            zzch zzchVar = this.zza;
            return zzchVar instanceof zzne ? ((zzne) zzchVar).zzb().zza() : ((zzpf) zzof.zza().zza(this.zza, zzpf.class)).zza();
        } catch (GeneralSecurityException e) {
            throw new zzpp("Parsing parameters failed in getProto(). You probably want to call some Tink register function for " + String.valueOf(this.zza), e);
        }
    }

    public final zzch zza() throws GeneralSecurityException {
        zzch zzchVar = this.zza;
        return zzchVar != null ? zzchVar : zzcp.zza(zzb().zzk());
    }

    private zzbu(zzch zzchVar) {
        this.zza = zzchVar;
    }
}
