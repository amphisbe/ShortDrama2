package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzesl {
    public final com.google.common.util.concurrent.lL zza;
    private final long zzb;
    private final Clock zzc;

    public final boolean zza() {
        return this.zzb < this.zzc.elapsedRealtime();
    }

    public zzesl(com.google.common.util.concurrent.lL lLVar, long j, Clock clock) {
        this.zza = lLVar;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j;
    }
}
