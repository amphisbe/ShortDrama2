package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzth {
    private static final zztf zza = new zztg();
    private static final zztf zzb;

    public static zztf zzb() {
        return zza;
    }

    static {
        zztf zztfVar = null;
        try {
            zztfVar = (zztf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zzb = zztfVar;
    }

    public static zztf zza() {
        zztf zztfVar = zzb;
        if (zztfVar != null) {
            return zztfVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
