package com.bytedance.sdk.component.Ofk;

import android.os.Looper;
import android.text.TextUtils;
import androidx.core.content.res.ILil;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
class gb extends ThreadPoolExecutor implements AutoCloseable {
    private String gb;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Ofk.gb$gb, reason: collision with other inner class name */
    public static class C0208gb {
        private RejectedExecutionHandler Ofk;
        private String gb = "io";
        private int pFY = 1;
        private long ax = 30;
        private TimeUnit gq = TimeUnit.SECONDS;
        private int jK = Integer.MAX_VALUE;
        private BlockingQueue<Runnable> cHk = null;
        private ThreadFactory Czi = null;
        private int id = 5;

        public C0208gb gb(String str) {
            this.gb = str;
            return this;
        }

        public C0208gb gb(int i) {
            this.pFY = i;
            return this;
        }

        public C0208gb pFY(int i) {
            this.id = i;
            return this;
        }

        public C0208gb gb(long j) {
            this.ax = j;
            return this;
        }

        public C0208gb gb(TimeUnit timeUnit) {
            this.gq = timeUnit;
            return this;
        }

        public C0208gb gb(BlockingQueue<Runnable> blockingQueue) {
            this.cHk = blockingQueue;
            return this;
        }

        public C0208gb gb(ThreadFactory threadFactory) {
            this.Czi = threadFactory;
            return this;
        }

        public C0208gb gb(RejectedExecutionHandler rejectedExecutionHandler) {
            this.Ofk = rejectedExecutionHandler;
            return this;
        }

        public gb gb() {
            if (this.Czi == null) {
                this.Czi = jK.gb().createThreadFactory(this.id, this.gb);
            }
            if (this.Ofk == null) {
                this.Ofk = cHk.Ofk();
            }
            if (this.cHk == null) {
                this.cHk = new LinkedBlockingQueue();
            }
            return new gb(this.gb, this.pFY, this.jK, this.ax, this.gq, this.cHk, this.Czi, this.Ofk);
        }
    }

    public gb(String str, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.gb = str;
    }

    private void gb(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e) {
            gb(runnable, e);
        } catch (Throwable th) {
            gb(runnable, th);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        BlockingQueue<Runnable> queue;
        super.afterExecute(runnable, th);
        if (!cHk.Czi() || TextUtils.isEmpty(this.gb) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.gb;
        str.getClass();
        switch (str) {
            case "io":
                gb(queue, 2);
                break;
            case "log":
                gb(queue, 4);
                break;
            case "aidl":
                gb(queue, 2);
                break;
        }
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        ILil.IL1Iii(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        BlockingQueue<Runnable> queue;
        if (runnable instanceof Ofk) {
            gb(new pFY((Ofk) runnable, this));
        } else {
            gb(new pFY(new Ofk("unknown") { // from class: com.bytedance.sdk.component.Ofk.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (!cHk.Czi() || TextUtils.isEmpty(this.gb) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.gb;
        str.getClass();
        switch (str) {
            case "io":
                gb(queue, cHk.gb + 2, getCorePoolSize() * 2);
                break;
            case "log":
                gb(queue, 8, 8);
                break;
            case "aidl":
                gb(queue, 5, 5);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("io".equals(this.gb) || "aidl".equals(this.gb)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return ("io".equals(this.gb) || "aidl".equals(this.gb)) ? Collections.EMPTY_LIST : super.shutdownNow();
    }

    private void gb(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        gb(runnable, (Throwable) outOfMemoryError);
    }

    private void gb(Runnable runnable, Throwable th) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                runnable.run();
            } catch (Throwable unused) {
            }
        }
    }

    private void gb(BlockingQueue<Runnable> blockingQueue, int i) {
        if (getCorePoolSize() == i || blockingQueue == null || blockingQueue.size() > 0) {
            return;
        }
        try {
            setCorePoolSize(i);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void gb(BlockingQueue<Runnable> blockingQueue, int i, int i2) {
        if (getCorePoolSize() == i || blockingQueue == null || blockingQueue.size() < i2) {
            return;
        }
        try {
            setCorePoolSize(i);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public String gb() {
        return this.gb;
    }
}
