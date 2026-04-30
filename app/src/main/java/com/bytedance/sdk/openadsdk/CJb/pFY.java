package com.bytedance.sdk.openadsdk.CJb;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY {
    private int gq;
    private gb jK;
    private Ofk pFY;
    private ScheduledExecutorService gb = null;
    private long ax = 0;

    public interface gb {
    }

    public void gb(long j) {
        this.ax = j;
    }

    public boolean pFY() {
        ScheduledExecutorService scheduledExecutorService = this.gb;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public pFY(Ofk ofk, int i) {
        this.pFY = ofk;
        this.gq = i;
    }

    public void gb(int i) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.gb = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.pFY.1
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                long unused = pFY.this.ax;
                if (System.currentTimeMillis() - pFY.this.ax > pFY.this.gq) {
                    pFY.this.gb.shutdown();
                    if (pFY.this.pFY != null) {
                        pFY.this.pFY.pFY(0, "Automatic detection of stuck");
                    }
                    if (pFY.this.jK != null) {
                        gb unused2 = pFY.this.jK;
                    }
                }
            }
        }, 0L, i, TimeUnit.MILLISECONDS);
    }

    public void gb() {
        ScheduledExecutorService scheduledExecutorService = this.gb;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}
