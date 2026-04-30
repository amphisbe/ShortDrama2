package com.smartdigimkt.l7;

import android.os.Handler;
import android.os.HandlerThread;
import com.smartdigimkt.n8.h;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a {
    private static final String j = "TaskBusinessThreads";
    private final ExecutorService a;
    private final ExecutorService b;
    private final ExecutorService c;
    private volatile ExecutorService d;
    private volatile ExecutorService e;
    private final ExecutorService f;
    private final ConcurrentHashMap<String, Handler> g = new ConcurrentHashMap<>();
    private volatile ScheduledExecutorService h;
    private volatile ExecutorService i;

    private void b(String str) {
    }

    private void e() {
    }

    public class b implements RejectedExecutionHandler {
        private b() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Objects.toString(threadPoolExecutor);
            a.this.a.execute(runnable);
        }
    }

    public Handler a(int i) {
        return a(b(i));
    }

    public String b(int i) {
        String str;
        String str2 = "def_t_" + i;
        switch (i) {
            case 1:
                str = "s_p";
                break;
            case 2:
                str = "n_p";
                break;
            case 3:
                str = "h_t_l";
                break;
            case 4:
                str = "i_p";
                break;
            case 5:
                str = "s_p_p_t";
                break;
            case 6:
                str = "n_p_n_r";
                break;
            case 7:
                str = "l_p_s_i";
                break;
            case 8:
                str = "h_a_e";
                break;
            case 9:
                str = "h_a_t";
                break;
            case 10:
                str = "n_p_h_r";
                break;
            case 11:
                str = "h_p_s";
                break;
            case 12:
                str = com.smartdigimkt.o1.b.X3;
                break;
            case 13:
                str = "l_p_o_s_t";
                break;
            case 14:
                str = "h_a_l";
                break;
            case 15:
                str = "h_s_p";
                break;
            case 16:
                str = "s_p_s_r_f_i";
                break;
            case 17:
                str = "s_p_i";
                break;
            case 18:
                str = "h_a_d_u";
                break;
            default:
                return String.format("%s_%s", "sdm", str2);
        }
        str2 = str;
        return String.format("%s_%s", "sdm", str2);
    }

    public ExecutorService c() {
        return this.a;
    }

    public ScheduledExecutorService d() {
        if (this.h == null) {
            synchronized (a.class) {
                try {
                    if (this.h == null) {
                        this.h = new ScheduledThreadPoolExecutor(0, new c(), new b());
                    }
                } finally {
                }
            }
        }
        return this.h;
    }

    public a() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30L, timeUnit, new SynchronousQueue(), new c());
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int i = iAvailableProcessors + 1;
        int i2 = iAvailableProcessors * 2;
        b("create limit thread pool: corePoolSize = " + i + " maxPoolSize = " + i2);
        this.b = new ThreadPoolExecutor(i, i2, 60L, timeUnit, new LinkedBlockingQueue(100), new c(), new b());
        this.c = new ThreadPoolExecutor(5, 5, 60L, timeUnit, new LinkedBlockingQueue(), new c(), new b());
        this.f = new ThreadPoolExecutor(0, 1, 30L, timeUnit, new LinkedBlockingQueue(), new c(), new b());
    }

    public void a(d dVar, int i) {
        String strB = b(i);
        dVar.a(strB);
        if (i != 1) {
            if (i != 13) {
                if (i != 3) {
                    if (i == 4) {
                        this.c.execute(dVar);
                        return;
                    }
                    if (i != 5) {
                        if (i != 7) {
                            if (i != 8) {
                                if (i != 16) {
                                    if (i != 17) {
                                        this.a.execute(dVar);
                                        return;
                                    } else {
                                        this.f.execute(dVar);
                                        return;
                                    }
                                }
                                if (this.e == null) {
                                    synchronized (a.class) {
                                        try {
                                            if (this.e == null) {
                                                b("startRun() >>> init mSaveRequestFailInfoThreadPool");
                                                this.e = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new c());
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                this.e.execute(dVar);
                                return;
                            }
                        }
                    }
                }
                a(dVar, strB);
                return;
            }
            this.b.execute(dVar);
            e();
            return;
        }
        if (this.d == null) {
            synchronized (a.class) {
                try {
                    if (this.d == null) {
                        b("startRun() >>> init mSingleThreadPool");
                        this.d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new c());
                    }
                } finally {
                }
            }
        }
        this.d.execute(dVar);
    }

    public Executor b() {
        if (this.i == null) {
            synchronized (a.class) {
                try {
                    if (this.i == null) {
                        this.i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new c());
                    }
                } finally {
                }
            }
        }
        return this.i;
    }

    private void a(d dVar, String str) {
        Handler handlerA = a(str);
        if (handlerA != null) {
            handlerA.post(dVar);
        }
    }

    private Handler a(String str) {
        return a(str, 5);
    }

    private synchronized Handler a(String str, int i) {
        Handler handler;
        Handler handler2 = this.g.get(str);
        if (handler2 != null) {
            return handler2;
        }
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.setPriority(i);
            handlerThread.start();
            b("create handler thread: curThreadId = " + Thread.currentThread().getId() + " curThreadName = " + Thread.currentThread().getName() + " handlerThread name: " + str);
            handler = new Handler(handlerThread.getLooper());
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.g.put(str, handler);
        } catch (Throwable th2) {
            th = th2;
            handler2 = handler;
            th.getMessage();
            com.smartdigimkt.i7.d.a("create handler thread error", th.getMessage() + ", " + h.a(th.getStackTrace()), com.smartdigimkt.m6.b.p().q());
            handler = handler2;
        }
        return handler;
    }

    public Executor a() {
        return this.b;
    }
}
