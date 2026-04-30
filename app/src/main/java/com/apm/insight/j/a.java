package com.apm.insight.j;

import android.os.Handler;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class a implements Runnable {
    private Handler a;
    private final long b = 0;
    private final long c;

    public final void a() {
        this.a.post(this);
    }

    public final void a(long j) {
        if (j > 0) {
            this.a.postDelayed(this, j);
        } else {
            this.a.post(this);
        }
    }

    public final long b() {
        return this.c;
    }

    public a(Handler handler, long j) {
        this.a = handler;
        this.c = j;
    }
}
