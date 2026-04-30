package com.smartdigimkt.y3;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.media3.exoplayer.dash.DashMediaSource;
import com.smartdigimkt.p4.f0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class j {
    private static final int A = 2;
    private static final int B = 3;
    private static final long C = 5000000;
    private static final long D = 5000000;
    private static final long E = 200;
    private static final int F = 10;
    private static final int G = 30000;
    private static final int H = 500000;
    private static final int z = 1;
    private final a a;
    private final long[] b;
    private AudioTrack c;
    private int d;
    private int e;
    private i f;
    private int g;
    private boolean h;
    private long i;
    private long j;
    private long k;
    private Method l;
    private long m;
    private boolean n;
    private boolean o;
    private long p;
    private long q;
    private long r;
    private long s;
    private int t;
    private int u;
    private long v;
    private long w;
    private long x;
    private long y;

    public interface a {
        void a(int i, long j);

        void a(long j);

        void a(long j, long j2, long j3, long j4);

        void b(long j, long j2, long j3, long j4);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public void a(AudioTrack audioTrack, int i, int i2, int i3) {
        this.c = audioTrack;
        this.d = i2;
        this.e = i3;
        this.f = new i(audioTrack);
        this.g = audioTrack.getSampleRate();
        this.h = a(i);
        boolean zG = f0.g(i);
        this.o = zG;
        this.i = zG ? a(i3 / i2) : -9223372036854775807L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.m = 0L;
    }

    public int b(long j) {
        return this.e - ((int) (j - (b() * ((long) this.d))));
    }

    public void c(long j) {
        this.x = b();
        this.v = SystemClock.elapsedRealtime() * 1000;
        this.y = j;
    }

    public boolean d() {
        return this.c.getPlayState() == 3;
    }

    public boolean e(long j) {
        return this.w != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.w >= E;
    }

    public boolean f(long j) {
        a aVar;
        int playState = this.c.getPlayState();
        if (this.h) {
            if (playState == 2) {
                this.n = false;
                return false;
            }
            if (playState == 1 && b() == 0) {
                return false;
            }
        }
        boolean z2 = this.n;
        boolean zD = d(j);
        this.n = zD;
        if (z2 && !zD && playState != 1 && (aVar = this.a) != null) {
            aVar.a(this.e, com.smartdigimkt.w3.b.b(this.i));
        }
        return true;
    }

    public void g() {
        h();
        this.c = null;
        this.f = null;
    }

    private void h() {
        this.j = 0L;
        this.u = 0;
        this.t = 0;
        this.k = 0L;
    }

    public boolean d(long j) {
        return j > b() || a();
    }

    public void i() {
        this.f.g();
    }

    public j(a aVar) {
        this.a = (a) com.smartdigimkt.p4.a.a(aVar);
        if (f0.a >= 18) {
            try {
                this.l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.b = new long[10];
    }

    private long b() {
        if (this.v != -9223372036854775807L) {
            return Math.min(this.y, this.x + ((((SystemClock.elapsedRealtime() * 1000) - this.v) * ((long) this.g)) / 1000000));
        }
        int playState = this.c.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) this.c.getPlaybackHeadPosition()) & 4294967295L;
        if (this.h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.s = this.q;
            }
            playbackHeadPosition += this.s;
        }
        if (f0.a <= 28) {
            if (playbackHeadPosition == 0 && this.q > 0 && playState == 3) {
                if (this.w == -9223372036854775807L) {
                    this.w = SystemClock.elapsedRealtime();
                }
                return this.q;
            }
            this.w = -9223372036854775807L;
        }
        if (this.q > playbackHeadPosition) {
            this.r++;
        }
        this.q = playbackHeadPosition;
        return playbackHeadPosition + (this.r << 32);
    }

    private void e() {
        long jC = c();
        if (jC == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.k >= 30000) {
            long[] jArr = this.b;
            int i = this.t;
            jArr[i] = jC - jNanoTime;
            this.t = (i + 1) % 10;
            int i2 = this.u;
            if (i2 < 10) {
                this.u = i2 + 1;
            }
            this.k = jNanoTime;
            this.j = 0L;
            int i3 = 0;
            while (true) {
                int i4 = this.u;
                if (i3 >= i4) {
                    break;
                }
                this.j += this.b[i3] / ((long) i4);
                i3++;
            }
        }
        if (this.h) {
            return;
        }
        a(jNanoTime, jC);
        g(jNanoTime);
    }

    private long c() {
        return a(b());
    }

    private void g(long j) {
        Method method;
        if (!this.o || (method = this.l) == null || j - this.p < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) method.invoke(this.c, null)).intValue()) * 1000) - this.i;
            this.m = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.m = jMax;
            if (jMax > DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                this.a.a(jMax);
                this.m = 0L;
            }
        } catch (Exception unused) {
            this.l = null;
        }
        this.p = j;
    }

    public boolean f() {
        h();
        if (this.v != -9223372036854775807L) {
            return false;
        }
        this.f.g();
        return true;
    }

    public long a(boolean z2) {
        long jC;
        if (this.c.getPlayState() == 3) {
            e();
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (this.f.d()) {
            long jA = a(this.f.b());
            return !this.f.e() ? jA : jA + (jNanoTime - this.f.c());
        }
        if (this.u == 0) {
            jC = c();
        } else {
            jC = jNanoTime + this.j;
        }
        return !z2 ? jC - this.m : jC;
    }

    private void a(long j, long j2) {
        if (this.f.a(j)) {
            long jC = this.f.c();
            long jB = this.f.b();
            if (Math.abs(jC - j) > DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                this.a.b(jB, jC, j, j2);
                this.f.f();
            } else if (Math.abs(a(jB) - j2) > DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                this.a.a(jB, jC, j, j2);
                this.f.f();
            } else {
                this.f.a();
            }
        }
    }

    private long a(long j) {
        return (j * 1000000) / ((long) this.g);
    }

    private boolean a() {
        return this.h && this.c.getPlayState() == 2 && b() == 0;
    }

    private static boolean a(int i) {
        if (f0.a < 23) {
            return i == 5 || i == 6;
        }
        return false;
    }
}
