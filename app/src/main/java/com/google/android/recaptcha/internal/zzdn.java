package com.google.android.recaptcha.internal;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdn {
    @NotNull
    public static final zzoy zza(@NotNull zzbt zzbtVar, @NotNull zzbt zzbtVar2) {
        zzox zzoxVarZzf = zzoy.zzf();
        zzoxVarZzf.zzp(zznr.zzb(zzbtVar.zzb()));
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        zzoxVarZzf.zzq(zznp.zza(zzbtVar.zza(timeUnit)));
        zzoxVarZzf.zzd(zznr.zzb(zzbtVar2.zzb()));
        zzoxVarZzf.zze(zznp.zza(zzbtVar2.zza(timeUnit)));
        return (zzoy) zzoxVarZzf.zzj();
    }
}
