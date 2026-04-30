package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzul {
    private static final AtomicLong zza = new AtomicLong();

    public zzul(long j, zzgf zzgfVar, Uri uri, Map map, long j2, long j3, long j4) {
    }

    public zzul(long j, zzgf zzgfVar, long j2) {
        Uri uri = zzgfVar.zza;
    }

    public static long zza() {
        return zza.getAndIncrement();
    }
}
