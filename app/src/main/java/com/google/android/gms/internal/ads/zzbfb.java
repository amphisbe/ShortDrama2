package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Deprecated
public final class zzbfb {
    public static boolean zza(@Nullable zzbfj zzbfjVar, @Nullable zzbfg zzbfgVar, String... strArr) {
        if (zzbfgVar == null) {
            return false;
        }
        zzbfjVar.zzb(zzbfgVar, com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime(), strArr);
        return true;
    }
}
