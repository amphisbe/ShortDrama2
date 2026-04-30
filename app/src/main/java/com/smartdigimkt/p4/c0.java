package com.smartdigimkt.p4;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class c0 {
    public static final long d = Long.MAX_VALUE;
    private static final long e = 8589934592L;
    private long a;
    private long b;
    private volatile long c = -9223372036854775807L;

    public long a() {
        return this.a;
    }

    public long b() {
        if (this.c != -9223372036854775807L) {
            return this.c + this.b;
        }
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            return j;
        }
        return -9223372036854775807L;
    }

    public long c() {
        if (this.a == Long.MAX_VALUE) {
            return 0L;
        }
        if (this.c == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.b;
    }

    public synchronized void d(long j) {
        a.b(this.c == -9223372036854775807L);
        this.a = j;
    }

    public synchronized void e() throws InterruptedException {
        while (this.c == -9223372036854775807L) {
            wait();
        }
    }

    public long a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.c != -9223372036854775807L) {
            this.c = j;
        } else {
            long j2 = this.a;
            if (j2 != Long.MAX_VALUE) {
                this.b = j2 - j;
            }
            synchronized (this) {
                this.c = j;
                notifyAll();
            }
        }
        return j + this.b;
    }

    public c0(long j) {
        d(j);
    }

    public static long c(long j) {
        return (j * 1000000) / 90000;
    }

    public static long e(long j) {
        return (j * 90000) / 1000000;
    }

    public void d() {
        this.c = -9223372036854775807L;
    }

    public long b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.c != -9223372036854775807L) {
            long jE = e(this.c);
            long j2 = (4294967296L + jE) / e;
            long j3 = ((j2 - 1) * e) + j;
            j += j2 * e;
            if (Math.abs(j3 - jE) < Math.abs(j - jE)) {
                j = j3;
            }
        }
        return a(c(j));
    }
}
