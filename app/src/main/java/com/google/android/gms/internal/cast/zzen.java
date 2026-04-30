package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class zzen {
    private static final ThreadLocal zza = new zzeh();

    public abstract void zza(zzek zzekVar);

    public static zzen zzb() {
        return (zzen) zza.get();
    }
}
