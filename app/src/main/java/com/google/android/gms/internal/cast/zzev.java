package com.google.android.gms.internal.cast;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class zzev implements Serializable {
    public static zzev zzb() {
        return zzer.zza;
    }

    public abstract Object zza(Object obj);

    public static zzev zzc(Object obj) {
        return obj == null ? zzer.zza : new zzfa(obj);
    }
}
