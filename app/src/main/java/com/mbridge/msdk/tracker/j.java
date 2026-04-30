package com.mbridge.msdk.tracker;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
class j {
    private volatile ThreadPoolExecutor a;

    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MBridgeTrackThread");
        }
    }

    public static final class b implements Runnable {
        private final Runnable a;

        @Override // java.lang.Runnable
        public void run() {
            if (y.b(this.a)) {
                return;
            }
            try {
                this.a.run();
            } catch (Exception unused) {
                boolean z = com.mbridge.msdk.tracker.a.a;
            }
        }

        public b(Runnable runnable) {
            this.a = runnable;
        }
    }

    public void a(Runnable runnable) {
        if (this.a == null) {
            this.a = a();
        }
        if (this.a.isShutdown()) {
            return;
        }
        this.a.execute(new b(runnable));
    }

    private ThreadPoolExecutor a() {
        return new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }
}
