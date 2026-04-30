package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzfag implements zzifh {
    private final zzfaf zza;

    private zzfag(zzfaf zzfafVar) {
        this.zza = zzfafVar;
    }

    public static zzfag zzc(zzfaf zzfafVar) {
        return new zzfag(zzfafVar);
    }

    public final String zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }

    public static String zzd(zzfaf zzfafVar) {
        String strZza = zzfafVar.zza();
        zzifp.zzb(strZza);
        return strZza;
    }
}
