package com.bytedance.sdk.component.Ofk.ax;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.content.res.ILil;
import com.smartdigimkt.q0.b;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class cHk extends ThreadPoolExecutor implements AutoCloseable {
    private int ax;
    private final String gb;
    private int gq;
    private boolean jK;
    private int pFY;

    public static class gb {
        private String gb = b.O;
        private int pFY = 4;
        private int ax = 100;
        private int gq = 0;
        private long jK = 30000;
        private boolean cHk = false;
        private TimeUnit Czi = TimeUnit.MILLISECONDS;
        private boolean Ofk = false;
        private BlockingQueue<Runnable> id = new PriorityBlockingQueue();
        private ThreadFactory LQ = null;

        public gb gq(int i) {
            return this;
        }

        public gb jK(int i) {
            return this;
        }

        public gb ax(int i) {
            this.gq = i;
            return this;
        }

        public gb gb(String str) {
            this.gb = str;
            return this;
        }

        public gb pFY(int i) {
            this.ax = i;
            return this;
        }

        public gb gb(int i) {
            this.pFY = i;
            return this;
        }

        public gb pFY(boolean z) {
            this.Ofk = z;
            return this;
        }

        public gb gb(long j) {
            this.jK = j;
            return this;
        }

        public gb gb(boolean z) {
            this.cHk = z;
            return this;
        }

        public cHk gb() {
            if (this.LQ == null) {
                this.LQ = new gq(this.gb);
            }
            if (this.pFY < 0) {
                this.pFY = 8;
            }
            if (this.pFY == 0) {
                this.id = new SynchronousQueue();
            }
            if (this.id == null) {
                this.id = new LinkedBlockingQueue();
            }
            if (this.ax > 100) {
                this.ax = 100;
            }
            int i = this.ax;
            int i2 = this.pFY;
            if (i < i2) {
                this.ax = i2;
            }
            return new cHk(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        ILil.IL1Iii(this);
    }

    public void gb(gb gbVar) {
        try {
            if (gbVar.pFY >= 0 && this.pFY != gbVar.pFY) {
                int i = gbVar.pFY;
                this.pFY = i;
                setCorePoolSize(i);
            }
            this.ax = gbVar.ax;
            this.gq = gbVar.gq;
            allowCoreThreadTimeOut(gbVar.cHk);
            this.jK = gbVar.Ofk;
        } catch (Throwable th) {
            th.getMessage();
        }
        String unused = gbVar.gb;
        int unused2 = gbVar.pFY;
        int unused3 = gbVar.ax;
        long unused4 = gbVar.jK;
        int unused5 = gbVar.gq;
        boolean unused6 = gbVar.Ofk;
        BlockingQueue unused7 = gbVar.id;
    }

    private cHk(gb gbVar) {
        super(gbVar.pFY, Integer.MAX_VALUE, gbVar.jK, gbVar.Czi, (BlockingQueue<Runnable>) gbVar.id, gbVar.LQ);
        this.jK = false;
        String unused = gbVar.gb;
        int unused2 = gbVar.pFY;
        int unused3 = gbVar.ax;
        long unused4 = gbVar.jK;
        int unused5 = gbVar.gq;
        boolean unused6 = gbVar.Ofk;
        BlockingQueue unused7 = gbVar.id;
        this.gb = gbVar.gb;
        this.pFY = gbVar.pFY;
        this.ax = gbVar.ax;
        this.gq = gbVar.gq;
        allowCoreThreadTimeOut(gbVar.cHk);
        this.jK = gbVar.Ofk;
    }

    private void ax() {
        try {
            if (this.pFY != 0 && getCorePoolSize() > this.pFY && getQueue().size() == 0) {
                setCorePoolSize(this.pFY);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void pFY() {
        try {
            if (this.pFY != 0 && getCorePoolSize() < this.ax) {
                int size = getQueue().size();
                if (getActiveCount() < this.pFY || size < this.gq) {
                    return;
                }
                setCorePoolSize(this.ax);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        boolean z = runnable instanceof pFY;
        if (z) {
            ((pFY) runnable).ax(SystemClock.elapsedRealtime());
        }
        super.afterExecute(runnable, th);
        if (z) {
            pFY pfy = (pFY) runnable;
            pfy.pFY();
            pfy.gb();
            pfy.ax();
            pfy.gq();
            pfy.jK();
        }
        ax();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof pFY) {
            ((pFY) runnable).pFY(SystemClock.elapsedRealtime());
        }
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bytedance.sdk.component.Ofk.ax.gb gbVarGb;
        if (!(runnable instanceof pFY)) {
            runnable = new pFY("unknown", runnable) { // from class: com.bytedance.sdk.component.Ofk.ax.cHk.2
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnableCHk = cHk();
                    if (runnableCHk != null) {
                        runnableCHk.run();
                    }
                }
            };
        }
        if (!b.O.equals(this.gb)) {
            String name = Thread.currentThread().getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(gq.gb(this.gb)) && (gbVarGb = ax.gb()) != null) {
                gbVarGb.gb(this, (pFY) runnable);
            }
        }
        ((pFY) runnable).gb(SystemClock.elapsedRealtime());
        try {
            super.execute(runnable);
            pFY();
        } catch (Throwable th) {
            gb(runnable, th);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.gb)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return "aidl".equals(this.gb) ? Collections.EMPTY_LIST : super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        int iGb;
        String strPFY;
        runnable.getClass();
        final RunnableFuture runnableFutureNewTaskFor = newTaskFor(runnable, null);
        if (runnable instanceof pFY) {
            pFY pfy = (pFY) runnable;
            iGb = pfy.gb();
            strPFY = pfy.pFY();
        } else {
            iGb = 6;
            strPFY = "";
        }
        if (iGb == 0 || TextUtils.isEmpty(strPFY)) {
            new RuntimeException();
        }
        execute(new pFY(iGb, strPFY) { // from class: com.bytedance.sdk.component.Ofk.ax.cHk.1
            @Override // java.lang.Runnable
            public void run() {
                runnableFutureNewTaskFor.run();
            }
        });
        return runnableFutureNewTaskFor;
    }

    private void gb(Runnable runnable, Throwable th) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Handler handlerPFY = ax.pFY();
                if (handlerPFY != null) {
                    handlerPFY.post(runnable);
                    return;
                }
                return;
            }
            runnable.run();
        } catch (Throwable unused) {
        }
    }

    public boolean gb() {
        return this.jK;
    }
}
