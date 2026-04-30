package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zznc extends zzbp {
    private final zzpc zza;

    public final zzpc zza(zzcn zzcnVar) throws GeneralSecurityException {
        zza(this.zza, zzcnVar);
        return this.zza;
    }

    public zznc(zzpc zzpcVar, zzcn zzcnVar) throws GeneralSecurityException {
        zza(zzpcVar, zzcnVar);
        this.zza = zzpcVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzbp
    public final Integer zza() {
        return this.zza.zze();
    }

    private static void zza(zzpc zzpcVar, zzcn zzcnVar) throws GeneralSecurityException {
        int i = zznf.zza[zzpcVar.zza().ordinal()];
        if (i == 1 || i == 2) {
            zzcn.zza(zzcnVar);
        }
    }
}
