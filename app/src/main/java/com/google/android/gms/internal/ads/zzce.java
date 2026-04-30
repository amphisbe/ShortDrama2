package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzce {
    public static final zzce zza = new zzce(0);
    public final long zzb;

    public zzce(@IntRange(from = 0) long j) {
        boolean z;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        zzgmd.zza(z);
        this.zzb = j;
    }
}
