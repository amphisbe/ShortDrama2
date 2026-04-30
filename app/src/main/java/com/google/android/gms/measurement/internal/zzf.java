package com.google.android.gms.measurement.internal;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzf {
    private final zzjh zza;

    public static zzf zza(String str) {
        return new zzf((TextUtils.isEmpty(str) || str.length() > 1) ? zzjh.UNINITIALIZED : zzje.zza(str.charAt(0)));
    }

    public final String zzb() {
        return String.valueOf(zzje.zza(this.zza));
    }

    public zzf(zzjh zzjhVar) {
        this.zza = zzjhVar;
    }

    public final zzjh zza() {
        return this.zza;
    }
}
