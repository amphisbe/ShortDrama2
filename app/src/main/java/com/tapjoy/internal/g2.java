package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class g2 {
    public final long a;
    public final long b;

    public g2(long j) {
        this.a = j;
        this.b = SystemClock.elapsedRealtime();
    }

    static {
        new g2(-1L);
    }

    public g2() {
        this.a = com.thinkup.core.common.om.n.m;
        try {
            this.b = SystemClock.elapsedRealtime() - com.thinkup.core.common.om.n.m;
        } catch (NullPointerException unused) {
            this.b = -1L;
        }
    }
}
