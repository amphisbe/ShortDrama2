package com.inmobi.media;

import androidx.core.content.res.ILil;
import java.util.concurrent.Callable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Ua extends ThreadPoolExecutor implements AutoCloseable {
    public static final /* synthetic */ int a = 0;

    public Ua(TimeUnit timeUnit, PriorityBlockingQueue priorityBlockingQueue, K5 k5) {
        super(1, 1, 0L, timeUnit, priorityBlockingQueue, k5);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        ILil.IL1Iii(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        return (RunnableFuture) callable;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        return (RunnableFuture) runnable;
    }
}
