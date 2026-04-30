package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzef extends zzek {
    final /* synthetic */ zzeg zza;

    public zzef(zzeg zzegVar) {
        this.zza = zzegVar;
    }

    @Override // com.google.android.gms.internal.cast.zzek
    public final void zza(long j) {
        this.zza.zzc++;
        zzeg zzegVar = this.zza;
        if (zzegVar.zza(zzegVar.zza) || this.zza.zza.isStarted()) {
            return;
        }
        zzeg zzegVar2 = this.zza;
        if (zzeg.zze(zzegVar2)) {
            return;
        }
        zzegVar2.zza.start();
    }
}
