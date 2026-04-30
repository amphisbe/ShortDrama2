package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
final class zzbzj implements zzguf {
    final /* synthetic */ com.google.common.util.concurrent.lL zza;

    public zzbzj(zzbzo zzbzoVar, com.google.common.util.concurrent.lL lLVar) {
        this.zza = lLVar;
        Objects.requireNonNull(zzbzoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzbzo.zzc.remove(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzguf
    public final void zza(Throwable th) {
        zzbzo.zzc.remove(this.zza);
    }
}
