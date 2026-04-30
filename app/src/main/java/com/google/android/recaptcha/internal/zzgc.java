package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzgc {

    @NotNull
    private static final zzgb zza;

    @NotNull
    private final zzgb zzb;
    private long zzc;

    static {
        long jPow = (long) Math.pow(2.0d, 32.0d);
        zza = new zzgb(11L, 20919936621L ^ jPow, (long) Math.pow(2.0d, 48.0d));
    }

    public final long zza() {
        zzgb zzgbVar = this.zzb;
        long jLongValue = (BigInteger.valueOf(zzgbVar.zzb()).multiply(BigInteger.valueOf(this.zzc)).mod(BigInteger.valueOf(zzgbVar.zza())).longValue() + 11) % this.zzb.zza();
        this.zzc = jLongValue;
        return jLongValue % 255;
    }

    public zzgc(long j, long j2, @NotNull zzgb zzgbVar) {
        this.zzb = zzgbVar;
        this.zzc = Math.abs(j);
    }
}
