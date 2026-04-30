package com.google.firebase.firestore.util;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.firestore.util.AsyncQueue;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class AsyncQueue {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ArrayList f27135I1I = new ArrayList();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ArrayList f27137ILil = new ArrayList();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f27136IL1Iii = new ILil();

    public class ILil implements Executor {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Thread f7510L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ScheduledThreadPoolExecutor f7512ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f7513;

        public class IL1Iii extends ScheduledThreadPoolExecutor implements AutoCloseable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ AsyncQueue f7514ill;

            @Override // java.lang.AutoCloseable
            public /* synthetic */ void close() {
                androidx.core.content.res.ILil.IL1Iii(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IL1Iii(int i, ThreadFactory threadFactory, AsyncQueue asyncQueue) {
                super(i, threadFactory);
                this.f7514ill = asyncQueue;
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            public void afterExecute(Runnable runnable, Throwable th) {
                super.afterExecute(runnable, th);
                if (th == null && (runnable instanceof Future)) {
                    Future future = (Future) runnable;
                    try {
                        if (future.isDone()) {
                            future.get();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    } catch (CancellationException unused2) {
                    } catch (ExecutionException e) {
                        th = e.getCause();
                    }
                }
                if (th != null) {
                    AsyncQueue.this.ILil(th);
                }
            }
        }

        /* JADX INFO: renamed from: com.google.firebase.firestore.util.AsyncQueue$ILil$ILil, reason: collision with other inner class name */
        public class RunnableC0459ILil implements Runnable, ThreadFactory {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final CountDownLatch f7517ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public Runnable f7518;

            public RunnableC0459ILil() {
                this.f7517ill = new CountDownLatch(1);
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                p221LIL1li.IL1Iii.I1I(this.f7518 == null, "Only one thread may be created in an AsyncQueue.", new Object[0]);
                this.f7518 = runnable;
                this.f7517ill.countDown();
                return ILil.this.f7510L11;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f7517ill.await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                this.f7518.run();
            }
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(Runnable runnable) {
            if (!this.f7513) {
                this.f7512ill.execute(runnable);
            }
        }

        public ILil() {
            RunnableC0459ILil runnableC0459ILil = new RunnableC0459ILil();
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnableC0459ILil);
            this.f7510L11 = threadNewThread;
            threadNewThread.setName("FirestoreWorker");
            threadNewThread.setDaemon(true);
            threadNewThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: 丨LIL1li.I1I
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    AsyncQueue.this.ILil(th);
                }
            });
            IL1Iii iL1Iii = new IL1Iii(1, runnableC0459ILil, AsyncQueue.this);
            this.f7512ill = iL1Iii;
            iL1Iii.setKeepAliveTime(3L, TimeUnit.SECONDS);
            this.f7513 = false;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m6692IL() {
            this.f7512ill.shutdownNow();
        }
    }

    public enum TimerId {
        ALL,
        LISTEN_STREAM_IDLE,
        LISTEN_STREAM_CONNECTION_BACKOFF,
        WRITE_STREAM_IDLE,
        WRITE_STREAM_CONNECTION_BACKOFF,
        HEALTH_CHECK_TIMEOUT,
        ONLINE_STATE_TIMEOUT,
        GARBAGE_COLLECTION,
        RETRY_TRANSACTION,
        CONNECTIVITY_ATTEMPT_TIMER,
        INDEX_BACKFILL
    }

    public static /* synthetic */ void IL1Iii(Throwable th) {
        if (!(th instanceof OutOfMemoryError)) {
            throw new RuntimeException("Internal error in Cloud Firestore (25.1.1).", th);
        }
        OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Firestore (25.1.1) ran out of memory. Check your queries to make sure they are not loading an excessive amount of data.");
        outOfMemoryError.initCause(th);
        throw outOfMemoryError;
    }

    public void ILil(final Throwable th) {
        this.f27136IL1Iii.m6692IL();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: 丨LIL1li.ILil
            @Override // java.lang.Runnable
            public final void run() {
                AsyncQueue.IL1Iii(th);
            }
        });
    }
}
