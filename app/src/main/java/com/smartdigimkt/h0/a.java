package com.smartdigimkt.h0;

import android.net.TrafficStats;
import android.os.SystemClock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a {
    private static long a;
    private static long b;
    private static long c;

    public static class b {
        private static a a = new a();

        private b() {
        }
    }

    public synchronized void a() {
        try {
            if (a != 0 && c != 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - a;
                if (jElapsedRealtime != 0) {
                    try {
                        if (TrafficStats.getTotalRxBytes() != -1) {
                            long totalRxBytes = ((TrafficStats.getTotalRxBytes() - c) * 1000) / jElapsedRealtime;
                            if (totalRxBytes == 0) {
                                b = 1L;
                            } else {
                                b = totalRxBytes;
                            }
                        } else {
                            b = 0L;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d() {
        c = 0L;
        a = 0L;
    }

    public synchronized void e() {
        if (a == 0) {
            a = SystemClock.elapsedRealtime();
            c = TrafficStats.getTotalRxBytes();
        }
    }

    private a() {
    }

    public long b() {
        return b;
    }

    public static a c() {
        return b.a;
    }
}
