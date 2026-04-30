package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzut {
    private static final zzus zza;
    private static final zzus zzb;

    static {
        zzus zzusVar = null;
        try {
            zzusVar = (zzus) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zza = zzusVar;
        zzb = new zzus();
    }

    public static zzus zza() {
        return zza;
    }

    public static zzus zzb() {
        return zzb;
    }
}
