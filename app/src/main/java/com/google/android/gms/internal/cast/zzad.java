package com.google.android.gms.internal.cast;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.DefaultClock;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzad {

    @VisibleForTesting
    final long zza;

    @VisibleForTesting
    long zzb;
    private long zzc;
    private final AtomicInteger zzd;
    private final int zze;

    public final void zzc(long j) {
        this.zzc = j;
    }

    public final void zzb() {
        this.zzd.incrementAndGet();
        this.zzb = DefaultClock.getInstance().currentTimeMillis();
    }

    public zzad(zzac zzacVar) {
        this.zze = zzacVar.zza;
        long jCurrentTimeMillis = DefaultClock.getInstance().currentTimeMillis();
        this.zza = jCurrentTimeMillis;
        this.zzb = jCurrentTimeMillis;
        this.zzd = new AtomicInteger(1);
    }

    public final zznw zza() {
        zznv zznvVarZza = zznw.zza();
        zznvVarZza.zzd(this.zze);
        zznvVarZza.zza(this.zzd.get());
        zznvVarZza.zzb((int) (this.zza - this.zzc));
        zznvVarZza.zzc((int) (this.zzb - this.zzc));
        return (zznw) zznvVarZza.zzq();
    }
}
