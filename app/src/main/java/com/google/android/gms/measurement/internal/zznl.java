package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.thinkup.core.common.om.n;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zznl {
    private final Clock zza;
    private long zzb;

    public final void zza() {
        this.zzb = 0L;
    }

    public final boolean zza(long j) {
        return this.zzb == 0 || this.zza.elapsedRealtime() - this.zzb >= n.m;
    }

    public final void zzb() {
        this.zzb = this.zza.elapsedRealtime();
    }

    public zznl(Clock clock) {
        Preconditions.checkNotNull(clock);
        this.zza = clock;
    }
}
