package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
final class zzalr {
    private static final zzalr zza = new zzalr();
    private final ConcurrentMap<Class<?>, zzalv<?>> zzc = new ConcurrentHashMap();
    private final zzalu zzb = new zzakq();

    public static zzalr zza() {
        return zza;
    }

    public final <T> zzalv<T> zza(Class<T> cls) {
        zzakb.zza(cls, "messageType");
        zzalv<T> zzalvVarZza = (zzalv) this.zzc.get(cls);
        if (zzalvVarZza == null) {
            zzalvVarZza = this.zzb.zza(cls);
            zzakb.zza(cls, "messageType");
            zzakb.zza(zzalvVarZza, "schema");
            zzalv<T> zzalvVar = (zzalv) this.zzc.putIfAbsent(cls, zzalvVarZza);
            if (zzalvVar != null) {
                return zzalvVar;
            }
        }
        return zzalvVarZza;
    }

    private zzalr() {
    }

    public final <T> zzalv<T> zza(T t) {
        return zza((Class) t.getClass());
    }
}
