package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzbpz implements zzcce {
    final /* synthetic */ zzbqa zza;

    @Override // com.google.android.gms.internal.ads.zzcce
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        final zzbow zzbowVar = (zzbow) obj;
        zzcbv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbpy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzbow zzbowVar2 = zzbowVar;
                zzbowVar2.zzn("/result", zzblw.zzo);
                zzbowVar2.zzj();
            }
        });
    }

    public zzbpz(zzbqa zzbqaVar) {
        Objects.requireNonNull(zzbqaVar);
        this.zza = zzbqaVar;
    }
}
