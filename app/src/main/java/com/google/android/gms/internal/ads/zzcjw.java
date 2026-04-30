package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzcjw implements zzifh {
    private final zzcjp zza;

    private zzcjw(zzcjp zzcjpVar) {
        this.zza = zzcjpVar;
    }

    public static zzcjw zzc(zzcjp zzcjpVar) {
        return new zzcjw(zzcjpVar);
    }

    public final WeakReference zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }

    public static WeakReference zzd(zzcjp zzcjpVar) {
        WeakReference weakReferenceZzc = zzcjpVar.zzc();
        zzifp.zzb(weakReferenceZzc);
        return weakReferenceZzc;
    }
}
