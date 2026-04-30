package com.google.common.util.concurrent;

import com.google.common.util.concurrent.IL1Iii;
import com.google.common.util.concurrent.lIiI;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.common.util.concurrent.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class l {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.丨l丨$IL1Iii */
    public static class IL1Iii extends com.google.common.util.concurrent.ILil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ExecutorService f7190ill;

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) {
            return this.f7190ill.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f7190ill.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f7190ill.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f7190ill.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f7190ill.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List shutdownNow() {
            return this.f7190ill.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.f7190ill + "]";
        }

        public IL1Iii(ExecutorService executorService) {
            this.f7190ill = (ExecutorService) p016IiL.LlLI1.m416llL1ii(executorService);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.丨l丨$ILil */
    public static final class ILil extends IL1Iii implements ScheduledExecutorService, llliI, AutoCloseable {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final ScheduledExecutorService f7191;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.丨l丨$ILil$IL1Iii */
        public static final class IL1Iii extends lIiI.IL1Iii implements I11L {

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final ScheduledFuture f7192;

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f7192.compareTo(delayed);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f7192.getDelay(timeUnit);
            }

            public IL1Iii(lL lLVar, ScheduledFuture scheduledFuture) {
                super(lLVar);
                this.f7192 = scheduledFuture;
            }

            @Override // com.google.common.util.concurrent.Ll1, java.util.concurrent.Future
            public boolean cancel(boolean z) {
                boolean zCancel = super.cancel(z);
                if (zCancel) {
                    this.f7192.cancel(z);
                }
                return zCancel;
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.丨l丨$ILil$ILil, reason: collision with other inner class name */
        public static final class RunnableC0426ILil extends IL1Iii.ILL implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final Runnable f7193ill;

            @Override // com.google.common.util.concurrent.IL1Iii
            public String pendingToString() {
                return "task=[" + this.f7193ill + "]";
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f7193ill.run();
                } catch (Throwable th) {
                    setException(th);
                    throw th;
                }
            }

            public RunnableC0426ILil(Runnable runnable) {
                this.f7193ill = (Runnable) p016IiL.LlLI1.m416llL1ii(runnable);
            }
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public I11L schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            L111 l111M6404ILl = L111.m6404ILl(runnable, null);
            return new IL1Iii(l111M6404ILl, this.f7191.schedule(l111M6404ILl, j, timeUnit));
        }

        @Override // com.google.common.util.concurrent.ILil, java.lang.AutoCloseable
        public /* synthetic */ void close() {
            androidx.core.content.res.ILil.IL1Iii(this);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public I11L scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            RunnableC0426ILil runnableC0426ILil = new RunnableC0426ILil(runnable);
            return new IL1Iii(runnableC0426ILil, this.f7191.scheduleWithFixedDelay(runnableC0426ILil, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public I11L scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            RunnableC0426ILil runnableC0426ILil = new RunnableC0426ILil(runnable);
            return new IL1Iii(runnableC0426ILil, this.f7191.scheduleAtFixedRate(runnableC0426ILil, j, j2, timeUnit));
        }

        public ILil(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f7191 = (ScheduledExecutorService) p016IiL.LlLI1.m416llL1ii(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public I11L schedule(Callable callable, long j, TimeUnit timeUnit) {
            L111 l111Lil = L111.Lil(callable);
            return new IL1Iii(l111Lil, this.f7191.schedule(l111Lil, j, timeUnit));
        }
    }

    public static Executor IL1Iii() {
        return EnumC2056il.INSTANCE;
    }

    public static llliI ILil(ExecutorService executorService) {
        return executorService instanceof llliI ? (llliI) executorService : executorService instanceof ScheduledExecutorService ? new ILil((ScheduledExecutorService) executorService) : new IL1Iii(executorService);
    }
}
