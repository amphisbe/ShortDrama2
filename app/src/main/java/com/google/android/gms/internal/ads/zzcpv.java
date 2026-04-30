package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
final class zzcpv implements zzblx {
    final /* synthetic */ zzcpw zza;

    @Override // com.google.android.gms.internal.ads.zzblx
    public final void zza(Object obj, Map map) {
        zzcpw zzcpwVar = this.zza;
        if (zzcpwVar.zze(map)) {
            zzcpwVar.zzf().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcpu
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zza.zzg().zzm();
                }
            });
        }
    }

    public zzcpv(zzcpw zzcpwVar) {
        Objects.requireNonNull(zzcpwVar);
        this.zza = zzcpwVar;
    }
}
