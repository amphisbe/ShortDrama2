package com.google.android.gms.cast.framework.media.internal;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class zze extends zzj {
    final /* synthetic */ zzf zza;

    public /* synthetic */ zze(zzf zzfVar, zzd zzdVar) {
        this.zza = zzfVar;
    }

    @Override // com.google.android.gms.cast.framework.media.internal.zzk
    public final void zzb(long j, long j2) {
        this.zza.publishProgress(Long.valueOf(j), Long.valueOf(j2));
    }
}
