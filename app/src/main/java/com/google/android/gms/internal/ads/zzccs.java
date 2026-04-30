package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzccs implements Runnable {
    final /* synthetic */ zzccv zza;

    @Override // java.lang.Runnable
    public final void run() {
        zzccv zzccvVar = this.zza;
        if (zzccvVar.zzt() != null) {
            if (!zzccvVar.zzu()) {
                zzccvVar.zzt().zzk();
                zzccvVar.zzv(true);
            }
            zzccvVar.zzt().zzc();
        }
    }

    public zzccs(zzccv zzccvVar) {
        Objects.requireNonNull(zzccvVar);
        this.zza = zzccvVar;
    }
}
