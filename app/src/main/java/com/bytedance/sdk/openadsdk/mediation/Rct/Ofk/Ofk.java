package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ofk {
    private pFY ax;
    private volatile boolean cHk;
    private com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is gq;
    private Runnable jK;
    private Is pFY;
    private int Czi = 0;
    private final AtomicBoolean Ofk = new AtomicBoolean(false);
    private final long gb = SystemClock.elapsedRealtime();

    public Ofk gb(com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is) {
        this.gq = is;
        return this;
    }

    public int Czi() {
        return this.Czi;
    }

    public boolean Ofk() {
        return this.Ofk.compareAndSet(false, true);
    }

    public pFY ax() {
        return this.ax;
    }

    public long cHk() {
        return this.gb;
    }

    public Ofk gb(int i) {
        this.Czi = i;
        return this;
    }

    public Is gq() {
        return this.pFY;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is jK() {
        return this.gq;
    }

    public boolean pFY() {
        return this.cHk;
    }

    public Ofk(Is is, pFY pfy) {
        this.pFY = is;
        this.ax = pfy;
    }

    public void gb(Runnable runnable) {
        this.jK = runnable;
    }

    public Runnable gb() {
        return this.jK;
    }

    public void gb(boolean z) {
        this.cHk = z;
    }
}
