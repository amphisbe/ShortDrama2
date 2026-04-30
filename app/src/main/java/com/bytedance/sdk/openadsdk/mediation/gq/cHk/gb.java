package com.bytedance.sdk.openadsdk.mediation.gq.cHk;

import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    private static volatile gb gb;
    private long ax;
    private final Queue<Long> gq = new LinkedList();
    private long pFY;

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public boolean pFY() {
        synchronized (gb.class) {
            try {
                if (this.pFY > 0 && this.ax > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.gq.size() >= this.pFY) {
                        while (this.gq.size() > this.pFY) {
                            this.gq.poll();
                        }
                        if (Math.abs(jCurrentTimeMillis - this.gq.peek().longValue()) <= this.ax) {
                            return true;
                        }
                        this.gq.poll();
                        this.gq.offer(Long.valueOf(jCurrentTimeMillis));
                    } else {
                        this.gq.offer(Long.valueOf(jCurrentTimeMillis));
                    }
                    return false;
                }
                return false;
            } finally {
            }
        }
    }

    private gb() {
    }

    public void gb(long j, long j2) {
        synchronized (gb.class) {
            try {
                if (this.pFY != j || this.ax != j2) {
                    this.pFY = j;
                    this.ax = j2;
                    this.gq.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
