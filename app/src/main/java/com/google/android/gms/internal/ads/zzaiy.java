package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaiy {
    public final zzajf zza;
    public final zzaji zzb;
    public final zzaem zzc;

    @Nullable
    public final zzaen zzd;
    public int zze;

    @Nullable
    public zzv zzf;

    public zzaiy(zzajf zzajfVar, zzaji zzajiVar, zzaem zzaemVar) {
        zzaen zzaenVar;
        this.zza = zzajfVar;
        this.zzb = zzajiVar;
        this.zzc = zzaemVar;
        if ("audio/true-hd".equals(zzajfVar.zzg.zzo)) {
            zzaenVar = new zzaen();
        } else {
            zzaenVar = null;
        }
        this.zzd = zzaenVar;
    }
}
