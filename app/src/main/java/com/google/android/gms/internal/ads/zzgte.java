package com.google.android.gms.internal.ads;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class zzgte extends AbstractExecutorService implements zzgus, AutoCloseable {
    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.core.content.res.ILil.IL1Iii(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return zzgvh.zze(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgus
    public final /* synthetic */ Future submit(Runnable runnable) {
        return (com.google.common.util.concurrent.lL) super.submit(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return new zzgvh(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgus
    public final /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return (com.google.common.util.concurrent.lL) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgus
    public final /* synthetic */ Future submit(Callable callable) {
        return (com.google.common.util.concurrent.lL) super.submit(callable);
    }

    @Override // com.google.android.gms.internal.ads.zzgus
    public final com.google.common.util.concurrent.lL zza(Runnable runnable) {
        return (com.google.common.util.concurrent.lL) super.submit(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzgus
    public final com.google.common.util.concurrent.lL zzb(Runnable runnable, Object obj) {
        return (com.google.common.util.concurrent.lL) super.submit(runnable, obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgus
    public final com.google.common.util.concurrent.lL zzc(Callable callable) {
        return (com.google.common.util.concurrent.lL) super.submit(callable);
    }
}
