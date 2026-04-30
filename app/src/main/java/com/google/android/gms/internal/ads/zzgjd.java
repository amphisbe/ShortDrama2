package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzgjd {
    private final zzfzn zza;
    private final zzfxa zzb;

    public zzgjd(zzfxa zzfxaVar, zzfzn zzfznVar) {
        this.zza = zzfznVar;
        this.zzb = zzfxaVar;
    }

    public final zzgjb zza(int i) {
        return new zzgjb(i, this.zzb, this.zza);
    }

    public final void zzb(int i) {
        this.zza.zzb(i - 1, -1L, null, null);
    }

    public final void zzc(int i, String str) {
        this.zza.zzb(i - 1, -1L, null, str);
    }

    public final void zzd(int i, Throwable th) {
        this.zza.zzb(i - 1, -1L, th, null);
    }

    public final com.google.common.util.concurrent.lL zze(int i, com.google.common.util.concurrent.lL lLVar) {
        zzgjb zzgjbVarZza = zza(i);
        zzgjbVarZza.zza();
        zzgui.zzr(lLVar, new zzgjc(this, zzgjbVarZza), zzguz.zza());
        return lLVar;
    }

    public final void zzf(int i, Runnable runnable) {
        try {
            zza(i).zza();
            runnable.run();
        } finally {
        }
    }
}
