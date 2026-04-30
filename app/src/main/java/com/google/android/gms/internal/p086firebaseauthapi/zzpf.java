package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzpf implements zzpj {
    private final zzzc zza;
    private final zzvu zzb;

    public static zzpf zza(zzvu zzvuVar) throws GeneralSecurityException {
        return new zzpf(zzvuVar, zzpr.zza(zzvuVar.zzf()));
    }

    public static zzpf zzb(zzvu zzvuVar) {
        return new zzpf(zzvuVar, zzpr.zzb(zzvuVar.zzf()));
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpj
    public final zzzc zzc() {
        return this.zza;
    }

    private zzpf(zzvu zzvuVar, zzzc zzzcVar) {
        this.zzb = zzvuVar;
        this.zza = zzzcVar;
    }

    public final zzvu zza() {
        return this.zzb;
    }
}
