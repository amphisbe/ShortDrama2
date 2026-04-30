package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdkr implements zzifh {
    private final zzdkm zza;

    private zzdkr(zzdkm zzdkmVar) {
        this.zza = zzdkmVar;
    }

    public static zzdkr zzc(zzdkm zzdkmVar) {
        return new zzdkr(zzdkmVar);
    }

    public final zzdqt zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }

    public static zzdqt zzd(zzdkm zzdkmVar) {
        zzdqt zzdqtVarZzd = zzdkmVar.zzd();
        zzifp.zzb(zzdqtVarZzd);
        return zzdqtVarZzd;
    }
}
