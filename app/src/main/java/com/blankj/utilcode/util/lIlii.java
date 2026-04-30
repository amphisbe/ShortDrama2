package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import com.novelah.net.request.CardOverTurnRequest;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.blankj.utilcode.util.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class lIlii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Handler f24840IL1Iii = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Map f24841ILil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Map f24839I1I = new ConcurrentHashMap();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int f4445IL = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Timer f24842Ilil = new Timer();

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lI丨lii$I1I */
    public static final class I1I extends AtomicLong implements ThreadFactory {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public static final AtomicInteger f4446LlIl = new AtomicInteger(1);
        private static final long serialVersionUID = -9209200509960368598L;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final boolean f4447L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f4448ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f4449;

        /* JADX INFO: renamed from: com.blankj.utilcode.util.lI丨lii$I1I$IL1Iii */
        public class IL1Iii extends Thread {
            public IL1Iii(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            }
        }

        /* JADX INFO: renamed from: com.blankj.utilcode.util.lI丨lii$I1I$ILil */
        public class ILil implements Thread.UncaughtExceptionHandler {
            public ILil() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                System.out.println(th);
            }
        }

        public I1I(String str, int i) {
            this(str, i, false);
        }

        public I1I(String str, int i, boolean z) {
            this.f4448ill = str + "-pool-" + f4446LlIl.getAndIncrement() + "-thread-";
            this.f4449 = i;
            this.f4447L11 = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'r' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            IL1Iii iL1Iii = new IL1Iii(runnable, this.f4448ill + getAndIncrement());
            iL1Iii.setDaemon(this.f4447L11);
            iL1Iii.setUncaughtExceptionHandler(new ILil());
            iL1Iii.setPriority(this.f4449);
            return iL1Iii;
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lI丨lii$IL1Iii */
    public static final class IL1Iii extends LinkedBlockingQueue {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public volatile ILil f4451ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f4452;

        public IL1Iii() {
            this.f4452 = Integer.MAX_VALUE;
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public boolean offer(Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'runnable' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (this.f4452 > size() || this.f4451ill == null || this.f4451ill.getPoolSize() >= this.f4451ill.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }

        public IL1Iii(boolean z) {
            this.f4452 = Integer.MAX_VALUE;
            if (z) {
                this.f4452 = 0;
            }
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lI丨lii$ILil */
    public static final class ILil extends ThreadPoolExecutor implements AutoCloseable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final AtomicInteger f4453ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public IL1Iii f4454;

        public static ExecutorService I1I(int i, int i2) {
            if (i == -8) {
                return new ILil(lIlii.f4445IL + 1, (lIlii.f4445IL * 2) + 1, 30L, TimeUnit.SECONDS, new IL1Iii(true), new I1I("cpu", i2));
            }
            if (i == -4) {
                return new ILil((lIlii.f4445IL * 2) + 1, (lIlii.f4445IL * 2) + 1, 30L, TimeUnit.SECONDS, new IL1Iii(), new I1I("io", i2));
            }
            if (i == -2) {
                return new ILil(0, 128, 60L, TimeUnit.SECONDS, new IL1Iii(true), new I1I("cached", i2));
            }
            if (i == -1) {
                return new ILil(1, 1, 0L, TimeUnit.MILLISECONDS, new IL1Iii(), new I1I(CardOverTurnRequest.SINGLE, i2));
            }
            return new ILil(i, i, 0L, TimeUnit.MILLISECONDS, new IL1Iii(), new I1I("fixed(" + i + ")", i2));
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() {
            androidx.core.content.res.ILil.IL1Iii(this);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) {
            this.f4453ill.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (isShutdown()) {
                return;
            }
            this.f4453ill.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                this.f4454.offer(runnable);
            } catch (Throwable unused2) {
                this.f4453ill.decrementAndGet();
            }
        }

        public ILil(int i, int i2, long j, TimeUnit timeUnit, IL1Iii iL1Iii, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, iL1Iii, threadFactory);
            this.f4453ill = new AtomicInteger();
            iL1Iii.f4451ill = this;
            this.f4454 = iL1Iii;
        }
    }

    public static ExecutorService I1I(int i) {
        return m4159IL(i, 5);
    }

    public static ExecutorService ILil() {
        return I1I(-2);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ExecutorService m4159IL(int i, int i2) {
        ExecutorService executorServiceI1I;
        Map map = f24841ILil;
        synchronized (map) {
            try {
                Map map2 = (Map) map.get(Integer.valueOf(i));
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorServiceI1I = ILil.I1I(i, i2);
                    concurrentHashMap.put(Integer.valueOf(i2), executorServiceI1I);
                    map.put(Integer.valueOf(i), concurrentHashMap);
                } else {
                    executorServiceI1I = (ExecutorService) map2.get(Integer.valueOf(i2));
                    if (executorServiceI1I == null) {
                        executorServiceI1I = ILil.I1I(i, i2);
                        map2.put(Integer.valueOf(i2), executorServiceI1I);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorServiceI1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m4160lLi1LL(Runnable runnable, long j) {
        f24840IL1Iii.postDelayed(runnable, j);
    }

    public static void Ilil(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f24840IL1Iii.post(runnable);
        }
    }
}
