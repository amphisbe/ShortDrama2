package com.google.common.util.concurrent;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ILil extends AbstractExecutorService implements llliI, AutoCloseable {
    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.core.content.res.ILil.IL1Iii(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return L111.m6404ILl(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return L111.Lil(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public lL submit(Runnable runnable, Object obj) {
        return (lL) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public lL submit(Runnable runnable) {
        return (lL) super.submit(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public lL submit(Callable callable) {
        return (lL) super.submit(callable);
    }
}
