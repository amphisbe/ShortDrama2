package com.google.android.gms.internal.p086firebaseauthapi;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class zzaku<K, V> {
    public static <K, V> int zza(zzakx<K, V> zzakxVar, K k, V v) {
        return zzajr.zza(zzakxVar.zza, 1, k) + zzajr.zza(zzakxVar.zzc, 2, v);
    }

    public static <K, V> void zza(zzajg zzajgVar, zzakx<K, V> zzakxVar, K k, V v) throws IOException {
        zzajr.zza(zzajgVar, zzakxVar.zza, 1, k);
        zzajr.zza(zzajgVar, zzakxVar.zzc, 2, v);
    }
}
