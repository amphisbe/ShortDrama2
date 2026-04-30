package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
abstract class zzya {
    public final int zza;
    public final zzbg zzb;
    public final int zzc;
    public final zzv zzd;

    public abstract int zza();

    public abstract boolean zzc(zzya zzyaVar);

    public zzya(int i, zzbg zzbgVar, int i2) {
        this.zza = i;
        this.zzb = zzbgVar;
        this.zzc = i2;
        this.zzd = zzbgVar.zza(i2);
    }
}
