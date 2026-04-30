package com.google.android.recaptcha.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzbi {
    @NotNull
    public static final zzbj zza(@NotNull zzrc zzrcVar) {
        zzbj zzbjVar = (zzbj) zzbj.zzb.get(zzrcVar);
        if (zzbjVar == null) {
            return new zzbj(zzbh.zza, zzbg.zzar, null);
        }
        return zzbjVar;
    }
}
