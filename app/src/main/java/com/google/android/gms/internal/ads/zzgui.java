package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzgui extends zzguk {
    public static com.google.common.util.concurrent.lL zze(Runnable runnable, Executor executor) {
        zzgvh zzgvhVarZze = zzgvh.zze(runnable, null);
        executor.execute(zzgvhVarZze);
        return zzgvhVarZze;
    }

    public static com.google.common.util.concurrent.lL zza(Object obj) {
        return obj == null ? zzgum.zza : new zzgum(obj);
    }

    public static com.google.common.util.concurrent.lL zzb() {
        return zzgum.zza;
    }

    public static com.google.common.util.concurrent.lL zzd(Callable callable, Executor executor) {
        zzgvh zzgvhVar = new zzgvh(callable);
        executor.execute(zzgvhVar);
        return zzgvhVar;
    }

    public static com.google.common.util.concurrent.lL zzf(zzgtp zzgtpVar, Executor executor) {
        zzgvh zzgvhVar = new zzgvh(zzgtpVar);
        executor.execute(zzgvhVar);
        return zzgvhVar;
    }

    public static com.google.common.util.concurrent.lL zzg(com.google.common.util.concurrent.lL lLVar, Class cls, zzglu zzgluVar, Executor executor) {
        int i = zzgta.zzd;
        zzgsz zzgszVar = new zzgsz(lLVar, cls, zzgluVar);
        lLVar.addListener(zzgszVar, zzguz.zzd(executor, zzgszVar));
        return zzgszVar;
    }

    public static com.google.common.util.concurrent.lL zzh(com.google.common.util.concurrent.lL lLVar, Class cls, zzgtq zzgtqVar, Executor executor) {
        int i = zzgta.zzd;
        zzgsy zzgsyVar = new zzgsy(lLVar, cls, zzgtqVar);
        lLVar.addListener(zzgsyVar, zzguz.zzd(executor, zzgsyVar));
        return zzgsyVar;
    }

    public static com.google.common.util.concurrent.lL zzj(com.google.common.util.concurrent.lL lLVar, zzgtq zzgtqVar, Executor executor) {
        int i = zzgth.zzc;
        zzgtf zzgtfVar = new zzgtf(lLVar, zzgtqVar);
        lLVar.addListener(zzgtfVar, zzguz.zzd(executor, zzgtfVar));
        return zzgtfVar;
    }

    public static com.google.common.util.concurrent.lL zzk(com.google.common.util.concurrent.lL lLVar, zzglu zzgluVar, Executor executor) {
        int i = zzgth.zzc;
        zzgtg zzgtgVar = new zzgtg(lLVar, zzgluVar);
        lLVar.addListener(zzgtgVar, zzguz.zzd(executor, zzgtgVar));
        return zzgtgVar;
    }

    @SafeVarargs
    public static com.google.common.util.concurrent.lL zzl(com.google.common.util.concurrent.lL... lLVarArr) {
        return new zzgtr(zzgpe.zzr(lLVarArr), true);
    }

    public static com.google.common.util.concurrent.lL zzm(Iterable iterable) {
        return new zzgtr(zzgpe.zzp(iterable), true);
    }

    public static zzguh zzn(Iterable iterable) {
        return new zzguh(false, zzgpe.zzp(iterable), null);
    }

    @SafeVarargs
    public static zzguh zzo(com.google.common.util.concurrent.lL... lLVarArr) {
        return new zzguh(true, zzgpe.zzr(lLVarArr), null);
    }

    public static zzguh zzp(Iterable iterable) {
        return new zzguh(true, zzgpe.zzp(iterable), null);
    }

    @SafeVarargs
    public static com.google.common.util.concurrent.lL zzq(com.google.common.util.concurrent.lL... lLVarArr) {
        return new zzgtr(zzgpe.zzr(lLVarArr), false);
    }

    public static com.google.common.util.concurrent.lL zzc(Throwable th) {
        th.getClass();
        return new zzgul(th);
    }

    public static com.google.common.util.concurrent.lL zzi(com.google.common.util.concurrent.lL lLVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (lLVar.isDone()) {
            return lLVar;
        }
        return zzgve.zze(lLVar, j, timeUnit, scheduledExecutorService);
    }

    public static void zzr(com.google.common.util.concurrent.lL lLVar, zzguf zzgufVar, Executor executor) {
        zzgufVar.getClass();
        lLVar.addListener(new zzgug(lLVar, zzgufVar), executor);
    }

    public static Object zzs(Future future) throws ExecutionException {
        if (future.isDone()) {
            return zzgvj.zza(future);
        }
        throw new IllegalStateException(zzgmu.zzd("Future was expected to be done: %s", future));
    }

    public static Object zzt(Future future) {
        try {
            return zzgvj.zza(future);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error) {
                throw new zzgty((Error) e.getCause());
            }
            throw new zzgvi(e.getCause());
        }
    }
}
