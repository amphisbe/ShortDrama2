package com.bytedance.sdk.openadsdk.mediation.gb.ax;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq {
    private static HandlerThread Czi = null;
    private static final ExecutorService Db;
    private static final int Is;
    private static Handler LQ = null;
    private static Handler Ofk = null;
    private static final int Rct;
    private static boolean ax = false;
    private static Handler cHk = null;
    static final /* synthetic */ boolean gb = true;
    private static Handler gq;
    private static HandlerThread id;
    private static HandlerThread jK;
    private static volatile pFY kf;
    private static final Object pFY = new Object();
    private static volatile pFY pn;

    public static boolean ax() {
        return Is() && jK.getLooper() == Looper.myLooper();
    }

    public static Handler gb() {
        HandlerThread handlerThread = jK;
        if (handlerThread == null || !handlerThread.isAlive()) {
            synchronized (gq.class) {
                HandlerThread handlerThread2 = new HandlerThread("pagm_t_main", -19);
                jK = handlerThread2;
                handlerThread2.start();
                cHk = new Handler(jK.getLooper());
            }
        } else if (cHk == null) {
            synchronized (gq.class) {
                try {
                    if (cHk == null) {
                        cHk = new Handler(jK.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cHk;
    }

    public static Looper pFY() {
        Looper looper;
        HandlerThread handlerThread = jK;
        if (handlerThread != null && handlerThread.isAlive()) {
            return jK.getLooper();
        }
        synchronized (gq.class) {
            HandlerThread handlerThread2 = new HandlerThread("pagm_t_main", -19);
            jK = handlerThread2;
            handlerThread2.start();
            looper = jK.getLooper();
        }
        return looper;
    }

    static {
        gb();
        Rct();
        Db();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        Is = iAvailableProcessors;
        Rct = Math.min(iAvailableProcessors, 4);
        Db = pn();
    }

    private static void Db() {
        HandlerThread handlerThread = new HandlerThread("pagm_t_log", -19);
        id = handlerThread;
        handlerThread.start();
    }

    private static boolean Is() {
        HandlerThread handlerThread = jK;
        return (handlerThread == null || !handlerThread.isAlive() || cHk == null) ? false : true;
    }

    public static Executor LQ() {
        if (kf != null) {
            return kf;
        }
        synchronized (gq.class) {
            try {
                if (kf == null) {
                    kf = new pFY(8, 8, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), gb("pagm_t_log_save:"), new ThreadPoolExecutor.DiscardPolicy());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kf;
    }

    public static ExecutorService Ofk() {
        return Db;
    }

    private static void Rct() {
        HandlerThread handlerThread = new HandlerThread("pagm_t_token", -19);
        Czi = handlerThread;
        handlerThread.start();
    }

    public static Handler cHk() {
        Handler handler;
        synchronized (pFY) {
            try {
                if (gq == null) {
                    if (ax) {
                        throw new RuntimeException("Did not yet override the UI thread");
                    }
                    gq = new Handler(Looper.getMainLooper());
                }
                handler = gq;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static Handler gq() {
        HandlerThread handlerThread = Czi;
        if (handlerThread == null || !handlerThread.isAlive()) {
            synchronized (gq.class) {
                try {
                    HandlerThread handlerThread2 = Czi;
                    if (handlerThread2 == null || !handlerThread2.isAlive()) {
                        HandlerThread handlerThread3 = new HandlerThread("pagm_t_token", -19);
                        Czi = handlerThread3;
                        handlerThread3.start();
                        Ofk = new Handler(Czi.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (Ofk == null) {
            synchronized (gq.class) {
                try {
                    if (Ofk == null) {
                        Ofk = new Handler(Czi.getLooper());
                    }
                } finally {
                }
            }
        }
        return Ofk;
    }

    public static Executor id() {
        if (pn != null) {
            return pn;
        }
        synchronized (gq.class) {
            try {
                if (pn == null) {
                    pn = new pFY(16, 16, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), gb("pagm_t_log_upload:"), new ThreadPoolExecutor.DiscardPolicy());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pn;
    }

    public static Handler jK() {
        HandlerThread handlerThread = id;
        if (handlerThread == null || !handlerThread.isAlive()) {
            synchronized (gq.class) {
                try {
                    HandlerThread handlerThread2 = id;
                    if (handlerThread2 == null || !handlerThread2.isAlive()) {
                        HandlerThread handlerThread3 = new HandlerThread("pagm_t_token", -19);
                        id = handlerThread3;
                        handlerThread3.start();
                        LQ = new Handler(id.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (LQ == null) {
            synchronized (gq.class) {
                try {
                    if (LQ == null) {
                        LQ = new Handler(id.getLooper());
                    }
                } finally {
                }
            }
        }
        return LQ;
    }

    private static ExecutorService pn() {
        int i = Rct;
        pFY pfy = new pFY(i, i, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), gb("pagm_t_executor:"), new ThreadPoolExecutor.DiscardOldestPolicy());
        try {
            pfy.allowCoreThreadTimeOut(true);
        } catch (Exception | NoSuchMethodError unused) {
        }
        return pfy;
    }

    public static boolean Czi() {
        if (cHk().getLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static void ax(Runnable runnable) {
        gb(Db, runnable);
    }

    public static void pFY(Runnable runnable) {
        if (Czi()) {
            runnable.run();
        } else {
            cHk().post(runnable);
        }
    }

    public static void gb(Runnable runnable) {
        if (Is()) {
            if (ax()) {
                runnable.run();
                return;
            } else {
                cHk.post(runnable);
                return;
            }
        }
        gb().post(runnable);
    }

    public static void gb(Runnable runnable, long j) {
        if (Is()) {
            cHk.postDelayed(runnable, j);
        } else {
            gb().postDelayed(runnable, j);
        }
    }

    public static ThreadFactory gb(final String str) {
        return new ThreadFactory() { // from class: com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.1
            private final AtomicInteger pFY = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, str + " # " + this.pFY.getAndIncrement());
            }
        };
    }

    public static ExecutorService gb(String str, int i, RejectedExecutionHandler rejectedExecutionHandler) {
        return new pFY(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(i), gb("pagm_t_single_".concat(String.valueOf(str))), rejectedExecutionHandler);
    }

    private static boolean gb(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
