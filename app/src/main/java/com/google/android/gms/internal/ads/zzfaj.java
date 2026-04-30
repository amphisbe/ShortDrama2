package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzfaj implements zzifh {
    private final zzfaf zza;

    private zzfaj(zzfaf zzfafVar) {
        this.zza = zzfafVar;
    }

    public static zzfaj zzc(zzfaf zzfafVar) {
        return new zzfaj(zzfafVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Boolean zzb() {
        return Boolean.valueOf(this.zza.zzg());
    }

    public static boolean zzd(zzfaf zzfafVar) {
        return zzfafVar.zzg();
    }
}
