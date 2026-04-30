package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzdmi implements zzifh {
    private final zzdmb zza;

    private zzdmi(zzdmb zzdmbVar) {
        this.zza = zzdmbVar;
    }

    public static zzdmi zzc(zzdmb zzdmbVar) {
        return new zzdmi(zzdmbVar);
    }

    public final zzdlq zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }

    public static zzdlq zzd(zzdmb zzdmbVar) {
        zzdlq zzdlqVarZza = zzdmbVar.zza();
        zzifp.zzb(zzdlqVarZza);
        return zzdlqVarZza;
    }
}
