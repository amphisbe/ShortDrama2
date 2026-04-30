package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzfnw implements zzifh {
    private final zzifq zza;
    private final zzifq zzb;

    private zzfnw(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar;
        this.zzb = zzifqVar2;
    }

    public static zzfnw zzc(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzfnw(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfnv zzb() {
        return new zzfnv((zzdvi) this.zza.zzb(), ((zzcjv) this.zzb).zza());
    }
}
