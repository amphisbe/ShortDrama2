package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
final class zzepd implements zzepi {
    final /* synthetic */ zzepe zza;

    @Override // com.google.android.gms.internal.ads.zzepi
    public final void zza() {
        synchronized (this.zza) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzepi
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcto zzctoVar = (zzcto) obj;
        zzepe zzepeVar = this.zza;
        synchronized (zzepeVar) {
            zzepeVar.zze(zzctoVar.zzn());
            zzctoVar.zzj();
        }
    }

    public zzepd(zzepe zzepeVar) {
        Objects.requireNonNull(zzepeVar);
        this.zza = zzepeVar;
    }
}
