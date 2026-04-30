package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class zzept implements zzifh {
    private final zzifq zza;

    private zzept(zzifq zzifqVar) {
        this.zza = zzifqVar;
    }

    public static zzept zzc(zzifq zzifqVar) {
        return new zzept(zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzepr zzb() {
        return new zzepr(((zzcjv) this.zza).zza());
    }
}
