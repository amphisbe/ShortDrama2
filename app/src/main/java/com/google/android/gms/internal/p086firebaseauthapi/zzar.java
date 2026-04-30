package com.google.android.gms.internal.p086firebaseauthapi;

import com.safedk.android.analytics.brandsafety.m;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
final class zzar {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    public final IllegalArgumentException zza() {
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(this.zza) + m.ae + String.valueOf(this.zzb) + " and " + String.valueOf(this.zza) + m.ae + String.valueOf(this.zzc));
    }

    public zzar(Object obj, Object obj2, Object obj3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = obj3;
    }
}
