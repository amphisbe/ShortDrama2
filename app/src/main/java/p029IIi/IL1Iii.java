package p029IIi;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.share.internal.ShareConstants;
import com.tapjoy.TJAdUnitConstants;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IL1Iii implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static volatile int f727L11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final long f728 = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExecutorService f729ill;

    public static final class I1I implements ThreadFactory {

        /* JADX INFO: renamed from: I丨Ii.IL1Iii$I1I$IL1Iii, reason: collision with other inner class name */
        public class C0023IL1Iii extends Thread {
            public C0023IL1Iii(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        public I1I() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0023IL1Iii(runnable);
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f21900I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final boolean f21901IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f21902ILil;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public long f732iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public String f733lLi1LL;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ThreadFactory f731IL = new I1I();

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public lLi1LL f21903Ilil = lLi1LL.f741IL;

        public ILil I1I(int i) {
            this.f21902ILil = i;
            this.f21900I1I = i;
            return this;
        }

        public IL1Iii IL1Iii() {
            if (TextUtils.isEmpty(this.f733lLi1LL)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f733lLi1LL);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f21902ILil, this.f21900I1I, this.f732iILLL1, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new IL(this.f731IL, this.f733lLi1LL, this.f21903Ilil, this.f21901IL1Iii));
            if (this.f732iILLL1 != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new IL1Iii(threadPoolExecutor);
        }

        public ILil ILil(String str) {
            this.f733lLi1LL = str;
            return this;
        }

        public ILil(boolean z) {
            this.f21901IL1Iii = z;
        }
    }

    /* JADX INFO: renamed from: I丨Ii.IL1Iii$I丨L, reason: invalid class name */
    public static final class IL implements ThreadFactory {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final AtomicInteger f734IIiI = new AtomicInteger();

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final lLi1LL f735L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final boolean f736LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ThreadFactory f737ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final String f738;

        /* JADX INFO: renamed from: I丨Ii.IL1Iii$I丨L$IL1Iii, reason: collision with other inner class name */
        public class RunnableC0025IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Runnable f739ill;

            public RunnableC0025IL1Iii(Runnable runnable) {
                this.f739ill = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (IL.this.f736LlIl) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f739ill.run();
                } catch (Throwable th) {
                    IL.this.f735L11.IL1Iii(th);
                }
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f737ill.newThread(new RunnableC0025IL1Iii(runnable));
            threadNewThread.setName("glide-" + this.f738 + "-thread-" + this.f734IIiI.getAndIncrement());
            return threadNewThread;
        }

        public IL(ThreadFactory threadFactory, String str, lLi1LL lli1ll, boolean z) {
            this.f737ill = threadFactory;
            this.f738 = str;
            this.f735L11 = lli1ll;
            this.f736LlIl = z;
        }
    }

    /* JADX INFO: renamed from: I丨Ii.IL1Iii$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final lLi1LL f21904I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final lLi1LL f21905IL1Iii = new C0026IL1Iii();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final lLi1LL f21906ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final lLi1LL f741IL;

        /* JADX INFO: renamed from: I丨Ii.IL1Iii$l丨Li1LL$I1I */
        public class I1I implements lLi1LL {
            @Override // p029IIi.IL1Iii.lLi1LL
            public void IL1Iii(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        /* JADX INFO: renamed from: I丨Ii.IL1Iii$l丨Li1LL$IL1Iii, reason: collision with other inner class name */
        public class C0026IL1Iii implements lLi1LL {
            @Override // p029IIi.IL1Iii.lLi1LL
            public void IL1Iii(Throwable th) {
            }
        }

        /* JADX INFO: renamed from: I丨Ii.IL1Iii$l丨Li1LL$ILil */
        public class ILil implements lLi1LL {
            @Override // p029IIi.IL1Iii.lLi1LL
            public void IL1Iii(Throwable th) {
                if (th != null) {
                    Log.isLoggable("GlideExecutor", 6);
                }
            }
        }

        void IL1Iii(Throwable th);

        static {
            ILil iLil = new ILil();
            f21906ILil = iLil;
            f21904I1I = new I1I();
            f741IL = iLil;
        }
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.core.content.res.ILil.IL1Iii(this);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f729ill.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f729ill.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f729ill.submit(runnable);
    }

    public static int I1I() {
        if (f727L11 == 0) {
            f727L11 = Math.min(4, p029IIi.ILil.IL1Iii());
        }
        return f727L11;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static ILil m1153IiL() {
        return new ILil(false).I1I(I1I()).ILil(ShareConstants.FEED_SOURCE_PARAM);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static IL1Iii m1154Ll1() {
        return new IL1Iii(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f728, TimeUnit.MILLISECONDS, new SynchronousQueue(), new IL(new I1I(), "source-unlimited", lLi1LL.f741IL, false)));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ILil m1156lLi1LL() {
        return new ILil(true).I1I(1).ILil("disk-cache");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f729ill.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f729ill.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.f729ill.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.f729ill.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f729ill.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f729ill.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f729ill.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f729ill.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f729ill.submit(runnable, obj);
    }

    public String toString() {
        return this.f729ill.toString();
    }

    public IL1Iii(ExecutorService executorService) {
        this.f729ill = executorService;
    }

    public static IL1Iii ILL() {
        return m1153IiL().IL1Iii();
    }

    public static int ILil() {
        if (I1I() >= 4) {
            return 2;
        }
        return 1;
    }

    public static IL1Iii Ilil() {
        return m1152IL().IL1Iii();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILil m1152IL() {
        return new ILil(true).I1I(ILil()).ILil(TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static IL1Iii m1155iILLL1() {
        return m1156lLi1LL().IL1Iii();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f729ill.submit(callable);
    }
}
