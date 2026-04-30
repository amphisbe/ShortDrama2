package com.bytedance.sdk.component.Ofk;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class id implements ThreadFactory {
    public static final String THREAD_GROUP_NAME_PRE = "csj_g_";
    public static final String THREAD_NAME_PRE = "csj_";
    public static volatile boolean sCrashHappened;
    protected int ax;
    protected final ThreadGroup gb;
    private final AtomicInteger gq;
    protected final String pFY;

    public id(String str) {
        this(5, str);
    }

    public id(int i, String str) {
        this.gq = new AtomicInteger(1);
        this.ax = i;
        this.gb = new ThreadGroup(THREAD_GROUP_NAME_PRE.concat(String.valueOf(str)));
        this.pFY = THREAD_NAME_PRE.concat(String.valueOf(str));
    }

    public Thread gb(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (sCrashHappened) {
            return null;
        }
        Thread threadGb = gb(this.gb, runnable, this.pFY + this.gq.getAndIncrement());
        if (threadGb.isDaemon()) {
            threadGb.setDaemon(false);
        }
        int i = this.ax;
        if (i > 10 || i <= 0) {
            this.ax = 5;
        }
        threadGb.setPriority(this.ax);
        return threadGb;
    }
}
