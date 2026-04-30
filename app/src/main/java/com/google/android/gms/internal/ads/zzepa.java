package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
final class zzepa implements zzepi {
    final /* synthetic */ zzepb zza;

    @Override // com.google.android.gms.internal.ads.zzepi
    public final void zza() {
        zzepb zzepbVar = this.zza;
        synchronized (zzepbVar) {
            zzepbVar.zzM(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzepi
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzepb zzepbVar = this.zza;
        zzdhw zzdhwVar = (zzdhw) obj;
        synchronized (zzepbVar) {
            zzepbVar.zzM(zzdhwVar);
            zzepbVar.zzL().zzj();
        }
    }

    public zzepa(zzepb zzepbVar) {
        Objects.requireNonNull(zzepbVar);
        this.zza = zzepbVar;
    }
}
