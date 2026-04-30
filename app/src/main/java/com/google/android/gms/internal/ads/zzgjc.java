package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgjc implements zzguf {
    final /* synthetic */ zzgjb zza;

    public zzgjc(zzgjd zzgjdVar, zzgjb zzgjbVar) {
        this.zza = zzgjbVar;
        Objects.requireNonNull(zzgjdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final void zza(Throwable th) {
        zzgjb zzgjbVar = this.zza;
        zzgjbVar.zzb(th);
        zzgjbVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final void zzb(Object obj) {
        this.zza.zzc();
    }
}
