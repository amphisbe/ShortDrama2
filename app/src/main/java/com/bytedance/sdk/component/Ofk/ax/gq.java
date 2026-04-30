package com.bytedance.sdk.component.Ofk.ax;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq implements ThreadFactory {
    public static volatile boolean ax;
    protected final ThreadGroup gb;
    private final AtomicInteger gq = new AtomicInteger(1);
    protected final String pFY;

    public Thread gb(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    public static String gb(String str) {
        return "pag_".concat(String.valueOf(str));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (ax) {
            return null;
        }
        Thread threadGb = gb(this.gb, runnable, this.pFY + "_" + this.gq.getAndIncrement());
        if (threadGb.isDaemon()) {
            threadGb.setDaemon(false);
        }
        return threadGb;
    }

    public gq(String str) {
        this.gb = new ThreadGroup("pag_g_".concat(String.valueOf(str)));
        this.pFY = gb(str);
    }
}
