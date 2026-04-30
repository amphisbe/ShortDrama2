package com.google.android.recaptcha.internal;

import androidx.annotation.OpenForTesting;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@OpenForTesting
public final class zzbt {
    private final long zza = System.currentTimeMillis();

    @NotNull
    private final zzgz zzb = zzgz.zzb();

    public final long zzb() {
        return this.zza;
    }

    public final long zza(@NotNull TimeUnit timeUnit) {
        return this.zzb.zza(timeUnit);
    }
}
