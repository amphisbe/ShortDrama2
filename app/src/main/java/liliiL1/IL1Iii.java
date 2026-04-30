package liliiL1;

import android.os.Handler;
import android.os.Looper;
import com.novelah.net.request.CardOverTurnRequest;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Executor f17166lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Handler f31319IL1Iii = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Map f31320ILil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Map f31318I1I = new ConcurrentHashMap();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int f17165IL = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Timer f31321Ilil = new Timer();

    /* JADX INFO: renamed from: liliiL1.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1098IL1Iii extends TimerTask {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ExecutorService f17167ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ iILLL1 f17168;

        public C1098IL1Iii(ExecutorService executorService, iILLL1 iilll1) {
            this.f17167ill = executorService;
            this.f17168 = iilll1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f17167ill.execute(this.f17168);
        }
    }

    public class ILil extends TimerTask {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ExecutorService f17169ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ iILLL1 f17170;

        public ILil(ExecutorService executorService, iILLL1 iilll1) {
            this.f17169ill = executorService;
            this.f17170 = iilll1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f17169ill.execute(this.f17170);
        }
    }

    /* JADX INFO: renamed from: liliiL1.IL1Iii$I丨L, reason: invalid class name */
    public static final class IL extends LinkedBlockingQueue {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public volatile IiL f17171ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f17172;

        public IL() {
            this.f17172 = Integer.MAX_VALUE;
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public boolean offer(Runnable runnable) {
            if (this.f17172 > size() || this.f17171ill == null || this.f17171ill.getPoolSize() >= this.f17171ill.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }

        public IL(boolean z) {
            this.f17172 = Integer.MAX_VALUE;
            if (z) {
                this.f17172 = 0;
            }
        }
    }

    /* JADX INFO: renamed from: liliiL1.IL1Iii$I丨iL, reason: invalid class name */
    public static final class IiL extends ThreadPoolExecutor implements AutoCloseable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final AtomicInteger f17173ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public IL f17174;

        public static ExecutorService I1I(int i, int i2) {
            if (i == -8) {
                return new IiL(IL1Iii.f17165IL + 1, (IL1Iii.f17165IL * 2) + 1, 30L, TimeUnit.SECONDS, new IL(true), new L11I("cpu", i2));
            }
            if (i == -4) {
                return new IiL((IL1Iii.f17165IL * 2) + 1, (IL1Iii.f17165IL * 2) + 1, 30L, TimeUnit.SECONDS, new IL(), new L11I("io", i2));
            }
            if (i == -2) {
                return new IiL(0, 128, 60L, TimeUnit.SECONDS, new IL(true), new L11I("cached", i2));
            }
            if (i == -1) {
                return new IiL(1, 1, 0L, TimeUnit.MILLISECONDS, new IL(), new L11I(CardOverTurnRequest.SINGLE, i2));
            }
            return new IiL(i, i, 0L, TimeUnit.MILLISECONDS, new IL(), new L11I("fixed(" + i + ")", i2));
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() {
            androidx.core.content.res.ILil.IL1Iii(this);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) {
            this.f17173ill.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        public IiL(int i, int i2, long j, TimeUnit timeUnit, IL il2, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, il2, threadFactory);
            this.f17173ill = new AtomicInteger();
            il2.f17171ill = this;
            this.f17174 = il2;
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (!isShutdown()) {
                this.f17173ill.incrementAndGet();
                try {
                    super.execute(runnable);
                } catch (RejectedExecutionException unused) {
                    this.f17174.offer(runnable);
                } catch (Throwable unused2) {
                    this.f17173ill.decrementAndGet();
                }
            }
        }
    }

    /* JADX INFO: renamed from: liliiL1.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I extends AtomicLong implements ThreadFactory {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public static final AtomicInteger f17175LlIl = new AtomicInteger(1);
        private static final long serialVersionUID = -9209200509960368598L;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final boolean f17176L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f17177ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f17178;

        /* JADX INFO: renamed from: liliiL1.IL1Iii$L丨1丨1丨I$IL1Iii, reason: collision with other inner class name */
        public class C1099IL1Iii extends Thread {
            public C1099IL1Iii(Runnable runnable, String str) {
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

        /* JADX INFO: renamed from: liliiL1.IL1Iii$L丨1丨1丨I$ILil */
        public class ILil implements Thread.UncaughtExceptionHandler {
            public ILil() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                System.out.println(th);
            }
        }

        public L11I(String str, int i) {
            this(str, i, false);
        }

        public L11I(String str, int i, boolean z) {
            this.f17177ill = str + "-pool-" + f17175LlIl.getAndIncrement() + "-thread-";
            this.f17178 = i;
            this.f17176L11 = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            C1099IL1Iii c1099IL1Iii = new C1099IL1Iii(runnable, this.f17177ill + getAndIncrement());
            c1099IL1Iii.setDaemon(this.f17176L11);
            c1099IL1Iii.setUncaughtExceptionHandler(new ILil());
            c1099IL1Iii.setPriority(this.f17178);
            return c1099IL1Iii;
        }
    }

    /* JADX INFO: renamed from: liliiL1.IL1Iii$iI丨LLL1, reason: invalid class name */
    public static abstract class iILLL1 implements Runnable {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public Executor f17180IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public volatile Thread f17181L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Timer f17182LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final AtomicInteger f17183ill = new AtomicInteger(0);

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public volatile boolean f17184;

        /* JADX INFO: renamed from: liliiL1.IL1Iii$iI丨LLL1$I1I */
        public class I1I implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Throwable f17185ill;

            public I1I(Throwable th) {
                this.f17185ill = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                iILLL1.this.mo13203IiL(this.f17185ill);
                iILLL1.this.m13204iILLL1();
            }
        }

        /* JADX INFO: renamed from: liliiL1.IL1Iii$iI丨LLL1$IL1Iii, reason: collision with other inner class name */
        public class RunnableC1100IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Object f17187ill;

            public RunnableC1100IL1Iii(Object obj) {
                this.f17187ill = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                iILLL1.this.mo1904L11I(this.f17187ill);
            }
        }

        /* JADX INFO: renamed from: liliiL1.IL1Iii$iI丨LLL1$ILil */
        public class ILil implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Object f17189ill;

            public ILil(Object obj) {
                this.f17189ill = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                iILLL1.this.mo1904L11I(this.f17189ill);
                iILLL1.this.m13204iILLL1();
            }
        }

        /* JADX INFO: renamed from: liliiL1.IL1Iii$iI丨LLL1$I丨L, reason: invalid class name */
        public class IL implements Runnable {
            public IL() {
            }

            @Override // java.lang.Runnable
            public void run() {
                iILLL1.this.mo13205lLi1LL();
                iILLL1.this.m13204iILLL1();
            }
        }

        public void ILil() {
            I1I(true);
        }

        /* JADX INFO: renamed from: I丨L */
        public abstract Object mo1902IL();

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public abstract void mo13203IiL(Throwable th);

        /* JADX INFO: renamed from: L丨1丨1丨I */
        public abstract void mo1904L11I(Object obj);

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public abstract void mo13205lLi1LL();

        public void I1I(boolean z) {
            synchronized (this.f17183ill) {
                try {
                    if (this.f17183ill.get() > 1) {
                        return;
                    }
                    this.f17183ill.set(4);
                    if (z && this.f17181L11 != null) {
                        this.f17181L11.interrupt();
                    }
                    Ilil().execute(new IL());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final Executor Ilil() {
            Executor executor = this.f17180IIiI;
            return executor == null ? IL1Iii.m13198L11I() : executor;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f17184) {
                if (this.f17181L11 == null) {
                    if (!this.f17183ill.compareAndSet(0, 1)) {
                        return;
                    } else {
                        this.f17181L11 = Thread.currentThread();
                    }
                } else if (this.f17183ill.get() != 1) {
                    return;
                }
            } else if (!this.f17183ill.compareAndSet(0, 1)) {
                return;
            } else {
                this.f17181L11 = Thread.currentThread();
            }
            try {
                Object objMo1902IL = mo1902IL();
                if (this.f17184) {
                    if (this.f17183ill.get() != 1) {
                        return;
                    }
                    Ilil().execute(new RunnableC1100IL1Iii(objMo1902IL));
                } else if (this.f17183ill.compareAndSet(1, 3)) {
                    Ilil().execute(new ILil(objMo1902IL));
                }
            } catch (InterruptedException unused) {
                this.f17183ill.compareAndSet(4, 5);
            } catch (Throwable th) {
                if (this.f17183ill.compareAndSet(1, 2)) {
                    Ilil().execute(new I1I(th));
                }
            }
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void m13206il(boolean z) {
            this.f17184 = z;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m13204iILLL1() {
            IL1Iii.f31318I1I.remove(this);
            Timer timer = this.f17182LlIl;
            if (timer != null) {
                timer.cancel();
                this.f17182LlIl = null;
            }
        }
    }

    public static ExecutorService ILL(int i) {
        return m13197Ll1(i, 5);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m13196IiL(iILLL1 iilll1) {
        m13201lLi1LL(ILL(-4), iilll1);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static ExecutorService m13202il() {
        return ILL(-4);
    }

    public class I1I implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            IL1Iii.m13194ILl(runnable);
        }
    }

    /* JADX INFO: renamed from: liliiL1.IL1Iii$l丨Li1LL, reason: invalid class name */
    public static abstract class lLi1LL extends iILLL1 {
        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: I丨iL */
        public void mo13203IiL(Throwable th) {
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo13205lLi1LL() {
            Objects.toString(Thread.currentThread());
        }
    }

    public static void Ilil(iILLL1 iilll1) {
        if (iilll1 == null) {
            return;
        }
        iilll1.ILil();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m13195IL(ExecutorService executorService) {
        if (executorService instanceof IiL) {
            for (Map.Entry entry : f31318I1I.entrySet()) {
                if (entry.getValue() == executorService) {
                    Ilil((iILLL1) entry.getKey());
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static ExecutorService m13197Ll1(int i, int i2) {
        ExecutorService executorServiceI1I;
        Map map = f31320ILil;
        synchronized (map) {
            try {
                Map map2 = (Map) map.get(Integer.valueOf(i));
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorServiceI1I = IiL.I1I(i, i2);
                    concurrentHashMap.put(Integer.valueOf(i2), executorServiceI1I);
                    map.put(Integer.valueOf(i), concurrentHashMap);
                } else {
                    executorServiceI1I = (ExecutorService) map2.get(Integer.valueOf(i2));
                    if (executorServiceI1I == null) {
                        executorServiceI1I = IiL.I1I(i, i2);
                        map2.put(Integer.valueOf(i2), executorServiceI1I);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorServiceI1I;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Executor m13198L11I() {
        if (f17166lLi1LL == null) {
            f17166lLi1LL = new I1I();
        }
        return f17166lLi1LL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m13199iILLL1(ExecutorService executorService, iILLL1 iilll1, long j, long j2, TimeUnit timeUnit) {
        Map map = f31318I1I;
        synchronized (map) {
            try {
                if (map.get(iilll1) != null) {
                    return;
                }
                map.put(iilll1, executorService);
                if (j2 != 0) {
                    iilll1.m13206il(true);
                    f31321Ilil.scheduleAtFixedRate(new ILil(executorService, iilll1), timeUnit.toMillis(j), timeUnit.toMillis(j2));
                } else if (j == 0) {
                    executorService.execute(iilll1);
                } else {
                    f31321Ilil.schedule(new C1098IL1Iii(executorService, iilll1), timeUnit.toMillis(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m13201lLi1LL(ExecutorService executorService, iILLL1 iilll1) {
        m13199iILLL1(executorService, iilll1, 0L, 0L, null);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m13194ILl(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f31319IL1Iii.post(runnable);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m13200lIiI() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }
}
