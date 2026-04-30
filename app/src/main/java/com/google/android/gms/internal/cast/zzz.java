package com.google.android.gms.internal.cast;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzz {

    @VisibleForTesting
    final long zza = DefaultClock.getInstance().currentTimeMillis();

    @Nullable
    private final Integer zzb;

    @Nullable
    private final Boolean zzc;
    private long zzd;
    private final int zze;

    public final void zzb(long j) {
        this.zzd = j;
    }

    public final int zzc() {
        return this.zze;
    }

    public zzz(zzy zzyVar) {
        this.zze = zzyVar.zzc;
        this.zzb = zzyVar.zza;
        this.zzc = zzyVar.zzb;
    }

    public final zzns zza() {
        zznr zznrVarZza = zzns.zza();
        zznrVarZza.zzd(this.zze);
        zznrVarZza.zzc((int) (this.zza - this.zzd));
        Integer num = this.zzb;
        if (num != null) {
            zznrVarZza.zzb(num.intValue());
        }
        Boolean bool = this.zzc;
        if (bool != null) {
            zznrVarZza.zza(bool.booleanValue());
        }
        return (zzns) zznrVarZza.zzq();
    }
}
