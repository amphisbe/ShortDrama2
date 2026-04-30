package com.google.android.recaptcha.internal;

import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzem {

    @NotNull
    private final zzel zza;

    @NotNull
    private final HashMap zzb;

    @NotNull
    private final zzed zzc;

    @NotNull
    private final zzcb zzd;

    @NotNull
    public final zzel zza() {
        return this.zza;
    }

    @NotNull
    public final zzcb zzc() {
        return this.zzd;
    }

    @NotNull
    public final zzed zzd() {
        return this.zzc;
    }

    public final void zzb() {
        this.zza.zzc();
        this.zza.zzd(173, this.zzb);
    }

    public final void zze(@NotNull int i, @NotNull Object obj) {
        this.zzb.put(Integer.valueOf(i - 2), obj);
    }

    public zzem(@NotNull zzed zzedVar, @NotNull zzcb zzcbVar, @NotNull zzbu zzbuVar) {
        this.zzc = zzedVar;
        this.zzd = zzcbVar;
        zzel zzelVar = new zzel();
        this.zza = zzelVar;
        HashMap map = new HashMap();
        this.zzb = map;
        zzelVar.zzd(173, map);
    }
}
