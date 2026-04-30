package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzcu extends zzcw {
    public static zzcz zza(Object obj) {
        return new zzcx(obj);
    }

    public static void zzc(zzcz zzczVar, zzcs zzcsVar, Executor executor) {
        zzczVar.zzb(new zzct(zzczVar, zzcsVar), executor);
    }

    public static zzcz zzb(zzcz zzczVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (zzczVar.isDone()) {
            return zzczVar;
        }
        return zzde.zzs(zzczVar, 28500L, timeUnit, scheduledExecutorService);
    }
}
