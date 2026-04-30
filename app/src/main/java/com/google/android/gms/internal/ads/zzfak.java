package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzfak implements zzifh {
    private final zzfaf zza;

    private zzfak(zzfaf zzfafVar) {
        this.zza = zzfafVar;
    }

    public static zzfak zzc(zzfaf zzfafVar) {
        return new zzfak(zzfafVar);
    }

    public final String zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }

    public static String zzd(zzfaf zzfafVar) {
        String strZze = zzfafVar.zze();
        zzifp.zzb(strZze);
        return strZze;
    }
}
