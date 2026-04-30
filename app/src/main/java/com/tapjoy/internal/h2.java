package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class h2 {
    public static volatile long a;
    public static volatile long b;
    public static volatile long c;
    public static final /* synthetic */ int d = 0;

    static {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (h2.class) {
            a = jCurrentTimeMillis;
            b = jElapsedRealtime;
            c = a - b;
        }
    }
}
