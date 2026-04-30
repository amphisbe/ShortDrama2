package com.bytedance.sdk.component.pFY.gb.gb.gb;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class cHk extends com.bytedance.sdk.component.pFY.gb.gq {
    private ExecutorService gb;
    private List<com.bytedance.sdk.component.pFY.gb.pFY> pFY = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.pFY.gb.pFY> ax = new CopyOnWriteArrayList();
    private AtomicInteger gq = new AtomicInteger(64);

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public void gb(int i) {
        this.gq.set(i);
    }

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public List<com.bytedance.sdk.component.pFY.gb.pFY> ax() {
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public int gb() {
        return this.gq.get();
    }

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public List<com.bytedance.sdk.component.pFY.gb.pFY> gq() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public ExecutorService pFY() {
        return this.gb;
    }

    public cHk() {
        if (this.gb == null) {
            this.gb = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.pFY.gb.gb.gb.cHk.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "systemHttp Dispatcher");
                    thread.setDaemon(false);
                    thread.setPriority(10);
                    return thread;
                }
            });
        }
    }
}
