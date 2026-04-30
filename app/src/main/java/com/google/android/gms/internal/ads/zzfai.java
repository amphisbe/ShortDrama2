package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzfai implements zzifh {
    private final zzfaf zza;

    private zzfai(zzfaf zzfafVar) {
        this.zza = zzfafVar;
    }

    public static zzfai zzc(zzfaf zzfafVar) {
        return new zzfai(zzfafVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Boolean zzb() {
        return Boolean.valueOf(this.zza.zzh());
    }

    public static boolean zzd(zzfaf zzfafVar) {
        return zzfafVar.zzh();
    }
}
