package com.bytedance.sdk.component.jK.gq.gb;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb implements ThreadFactory {
    private final ThreadGroup gb;
    private final AtomicInteger pFY = new AtomicInteger(1);

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.gb, runnable, "tt_img_" + this.pFY.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }

    public gb(String str) {
        this.gb = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }
}
