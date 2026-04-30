package com.google.android.gms.internal.play_billing;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zze {
    static final zze zza;
    static final zze zzb;

    @Nullable
    final Throwable zzc;

    public zze(boolean z, @Nullable Throwable th) {
        this.zzc = th;
    }

    static {
        if (zzo.zza) {
            zzb = null;
            zza = null;
        } else {
            zzb = new zze(false, null);
            zza = new zze(true, null);
        }
    }
}
