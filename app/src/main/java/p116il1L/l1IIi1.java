package p116il1L;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import lILi1lLl.iILLL1;

/* JADX INFO: renamed from: il1L丨.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class l1IIi1 {

    /* JADX INFO: renamed from: il1L丨.l1IIi1丨$IL1Iii */
    public class IL1Iii implements ThreadFactory {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f15725ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ AtomicLong f15726;

        /* JADX INFO: renamed from: il1L丨.l1IIi1丨$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1059IL1Iii extends IL {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Runnable f15727ill;

            public C1059IL1Iii(Runnable runnable) {
                this.f15727ill = runnable;
            }

            @Override // p116il1L.IL
            public void IL1Iii() {
                this.f15727ill.run();
            }
        }

        public IL1Iii(String str, AtomicLong atomicLong) {
            this.f15725ill = str;
            this.f15726 = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C1059IL1Iii(runnable));
            threadNewThread.setName(this.f15725ill + this.f15726.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: renamed from: il1L丨.l1IIi1丨$ILil */
    public class ILil extends IL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ long f15729L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ TimeUnit f15730LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f15731ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ ExecutorService f15732;

        public ILil(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
            this.f15731ill = str;
            this.f15732 = executorService;
            this.f15729L11 = j;
            this.f15730LlIl = timeUnit;
        }

        @Override // p116il1L.IL
        public void IL1Iii() {
            try {
                iILLL1.m12885lLi1LL().ILil("Executing shutdown hook for " + this.f15731ill);
                this.f15732.shutdown();
                if (!this.f15732.awaitTermination(this.f15729L11, this.f15730LlIl)) {
                    iILLL1.m12885lLi1LL().ILil(this.f15731ill + " did not shut down in the allocated time. Requesting immediate shutdown.");
                    this.f15732.shutdownNow();
                }
            } catch (InterruptedException unused) {
                iILLL1.m12885lLi1LL().ILil(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f15731ill));
                this.f15732.shutdownNow();
            }
        }
    }

    public static void IL1Iii(String str, ExecutorService executorService) {
        ILil(str, executorService, 2L, TimeUnit.SECONDS);
    }

    public static ExecutorService Ilil(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ThreadFactory m10599IL(String str) {
        return new IL1Iii(str, new AtomicLong(1L));
    }

    public static ExecutorService I1I(String str) {
        ExecutorService executorServiceIlil = Ilil(m10599IL(str), new ThreadPoolExecutor.DiscardPolicy());
        IL1Iii(str, executorServiceIlil);
        return executorServiceIlil;
    }

    public static void ILil(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new ILil(str, executorService, j, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }
}
