package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzequ {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    @Nullable
    private zzeqt zzb;

    public final void zzc(zzeqt zzeqtVar) {
        this.zzb = zzeqtVar;
    }

    @Nullable
    public final zzeqt zzd() {
        return this.zzb;
    }

    public final void zza(boolean z) {
        this.zza.set(true);
    }

    public final boolean zzb() {
        return this.zza.get();
    }
}
