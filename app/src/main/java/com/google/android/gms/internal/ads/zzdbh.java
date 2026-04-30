package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdbh extends zzdem {
    private boolean zzb;

    public final synchronized void zza() {
        if (this.zzb) {
            return;
        }
        zzs(zzdbg.zza);
        this.zzb = true;
    }

    @VisibleForTesting
    public zzdbh(Set set) {
        super(set);
        this.zzb = false;
    }
}
