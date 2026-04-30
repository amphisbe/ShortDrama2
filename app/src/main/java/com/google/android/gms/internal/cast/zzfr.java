package com.google.android.gms.internal.cast;

import com.safedk.android.analytics.brandsafety.m;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzfr {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    public zzfr(Object obj, Object obj2, Object obj3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = obj3;
    }

    public final IllegalArgumentException zza() {
        Object obj = this.zzc;
        Object obj2 = this.zzb;
        Object obj3 = this.zza;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + m.ae + String.valueOf(obj2) + " and " + String.valueOf(obj3) + m.ae + String.valueOf(obj));
    }
}
