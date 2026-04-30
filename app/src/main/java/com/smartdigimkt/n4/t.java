package com.smartdigimkt.n4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.smartdigimkt.p4.d0;
import com.smartdigimkt.p4.f0;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class t implements u {
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    private final ExecutorService a;
    private b<? extends c> b;
    private IOException c;

    public interface a<T extends c> {
        int a(T t, long j, long j2, IOException iOException);

        void a(T t, long j, long j2);

        void a(T t, long j, long j2, boolean z);
    }

    public final class b<T extends c> extends Handler implements Runnable {
        private static final String l0 = "LoadTask";
        private static final int m0 = 0;
        private static final int n0 = 1;
        private static final int o0 = 2;
        private static final int p0 = 3;
        private static final int q0 = 4;
        public final int X;
        private final T Y;
        private final long Z;

        @Nullable
        private a<T> e0;
        private IOException f0;
        private int g0;
        private volatile Thread h0;
        private volatile boolean i0;
        private volatile boolean j0;

        private void b() {
            this.f0 = null;
            t.this.a.execute(t.this.b);
        }

        public void a(int i) throws IOException {
            IOException iOException = this.f0;
            if (iOException != null && this.g0 > i) {
                throw iOException;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.h0 = Thread.currentThread();
                if (!this.i0) {
                    d0.a("load:" + this.Y.getClass().getSimpleName());
                    try {
                        this.Y.a();
                        d0.a();
                    } catch (Throwable th) {
                        d0.a();
                        throw th;
                    }
                }
                if (this.j0) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e) {
                if (this.j0) {
                    return;
                }
                obtainMessage(3, e).sendToTarget();
            } catch (Error e2) {
                if (!this.j0) {
                    obtainMessage(4, e2).sendToTarget();
                }
                throw e2;
            } catch (InterruptedException unused) {
                com.smartdigimkt.p4.a.b(this.i0);
                if (this.j0) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (Exception e3) {
                if (this.j0) {
                    return;
                }
                obtainMessage(3, new g(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                if (this.j0) {
                    return;
                }
                obtainMessage(3, new g(e4)).sendToTarget();
            }
        }

        public b(Looper looper, T t, a<T> aVar, int i, long j) {
            super(looper);
            this.Y = t;
            this.e0 = aVar;
            this.X = i;
            this.Z = j;
        }

        private void c() {
            t.this.b = null;
        }

        private long d() {
            return Math.min((this.g0 - 1) * 1000, 5000);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.j0) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                b();
                return;
            }
            if (i == 4) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.Z;
            if (this.i0) {
                this.e0.a((c) this.Y, jElapsedRealtime, j, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 1) {
                this.e0.a((c) this.Y, jElapsedRealtime, j, false);
                return;
            }
            if (i2 == 2) {
                try {
                    this.e0.a(this.Y, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    t.this.c = new g(e);
                    return;
                }
            }
            if (i2 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f0 = iOException;
            int iA = this.e0.a(this.Y, jElapsedRealtime, j, iOException);
            if (iA == 3) {
                t.this.c = this.f0;
            } else if (iA != 2) {
                this.g0 = iA != 1 ? 1 + this.g0 : 1;
                a(d());
            }
        }

        public void a(long j) {
            com.smartdigimkt.p4.a.b(t.this.b == null);
            t.this.b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                b();
            }
        }

        public void a(boolean z) {
            this.j0 = z;
            this.f0 = null;
            if (hasMessages(0)) {
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                this.i0 = true;
                this.Y.b();
                if (this.h0 != null) {
                    this.h0.interrupt();
                }
            }
            if (z) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.e0.a((c) this.Y, jElapsedRealtime, jElapsedRealtime - this.Z, true);
                this.e0 = null;
            }
        }
    }

    public interface c {
        void a() throws InterruptedException, IOException;

        void b();
    }

    public interface d {
        void d();
    }

    public static final class e implements Runnable {
        private final d X;

        @Override // java.lang.Runnable
        public void run() {
            this.X.d();
        }

        public e(d dVar) {
            this.X = dVar;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    public static final class g extends IOException {
        public g(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public void d() {
        a((d) null);
    }

    public void b() {
        this.b.a(false);
    }

    public boolean c() {
        return this.b != null;
    }

    public t(String str) {
        this.a = f0.g(str);
    }

    public <T extends c> long a(T t, a<T> aVar, int i) {
        Looper looperMyLooper = Looper.myLooper();
        com.smartdigimkt.p4.a.b(looperMyLooper != null);
        this.c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new b(looperMyLooper, t, aVar, i, jElapsedRealtime).a(0L);
        return jElapsedRealtime;
    }

    public void a(@Nullable d dVar) {
        b<? extends c> bVar = this.b;
        if (bVar != null) {
            bVar.a(true);
        }
        if (dVar != null) {
            this.a.execute(new e(dVar));
        }
        this.a.shutdown();
    }

    @Override // com.smartdigimkt.n4.u
    public void a() throws IOException {
        a(Integer.MIN_VALUE);
    }

    @Override // com.smartdigimkt.n4.u
    public void a(int i) throws IOException {
        IOException iOException = this.c;
        if (iOException == null) {
            b<? extends c> bVar = this.b;
            if (bVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = bVar.X;
                }
                bVar.a(i);
                return;
            }
            return;
        }
        throw iOException;
    }
}
