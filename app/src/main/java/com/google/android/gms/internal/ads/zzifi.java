package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzifi implements zzifh, zzifb {
    private static final zzifi zza = new zzifi(null);
    private final Object zzb;

    private zzifi(Object obj) {
        this.zzb = obj;
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final Object zzb() {
        return this.zzb;
    }

    public static zzifh zza(Object obj) {
        zzifp.zza(obj, "instance cannot be null");
        return new zzifi(obj);
    }

    public static zzifh zzc(Object obj) {
        return obj == null ? zza : new zzifi(obj);
    }
}
