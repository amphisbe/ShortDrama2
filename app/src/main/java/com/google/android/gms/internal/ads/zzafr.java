package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
abstract class zzafr {
    protected final zzaem zza;

    public zzafr(zzaem zzaemVar) {
        this.zza = zzaemVar;
    }

    public abstract boolean zza(zzeg zzegVar) throws zzat;

    public abstract boolean zzb(zzeg zzegVar, long j) throws zzat;

    public final boolean zzf(zzeg zzegVar, long j) throws zzat {
        if (zza(zzegVar) && zzb(zzegVar, j)) {
            return true;
        }
        return false;
    }
}
