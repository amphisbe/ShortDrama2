package com.google.android.recaptcha.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzby extends Exception {

    @Nullable
    private final Throwable zza;

    @NotNull
    private final zzrh zzb;

    @NotNull
    private final int zzc;

    @NotNull
    private final int zzd;

    @Override // java.lang.Throwable
    @Nullable
    public final Throwable getCause() {
        return this.zza;
    }

    @NotNull
    public final zzrh zza() {
        return this.zzb;
    }

    @NotNull
    public final int zzb() {
        return this.zzd;
    }

    public zzby(@NotNull int i, @NotNull int i2, @Nullable Throwable th) {
        this.zzc = i;
        this.zzd = i2;
        this.zza = th;
        zzrh zzrhVarZzf = zzri.zzf();
        zzrhVarZzf.zzp(i2);
        zzrhVarZzf.zzq(i);
        this.zzb = zzrhVarZzf;
    }
}
