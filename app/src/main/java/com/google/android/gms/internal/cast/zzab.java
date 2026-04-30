package com.google.android.gms.internal.cast;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzab {
    final int zza;

    @VisibleForTesting
    final long zzb = DefaultClock.getInstance().currentTimeMillis();
    private long zzc;

    public final void zzb(long j) {
        this.zzc = j;
    }

    public zzab(zzaa zzaaVar) {
        this.zza = zzaaVar.zza;
    }

    public final zzny zza() {
        zznx zznxVarZza = zzny.zza();
        zznxVarZza.zza((int) (this.zzb - this.zzc));
        int i = this.zza;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    i2 = 1;
                } else {
                    i2 = 4;
                }
            } else {
                i2 = 3;
            }
        }
        zznxVarZza.zzb(i2);
        return (zzny) zznxVarZza.zzq();
    }
}
