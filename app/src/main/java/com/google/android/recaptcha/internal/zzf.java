package com.google.android.recaptcha.internal;

import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzf {
    @NotNull
    public static final zzbj zza(@NotNull Exception exc, @NotNull zzbj zzbjVar) {
        return exc instanceof TimeoutCancellationException ? new zzbj(zzbh.zzb, zzbg.zzb, null) : exc instanceof zzbj ? (zzbj) exc : zzbjVar;
    }
}
