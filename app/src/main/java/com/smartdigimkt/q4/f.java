package com.smartdigimkt.q4;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.smartdigimkt.p4.f0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class f {
    private static final long m = 500;
    private static final long n = 20000000;
    private static final long o = 80;
    private static final int p = 6;
    private final WindowManager a;
    private final b b;
    private final a c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;
    private boolean i;
    private long j;
    private long k;
    private long l;

    public final class a implements DisplayManager.DisplayListener {
        private final DisplayManager a;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        public a(DisplayManager displayManager) {
            this.a = displayManager;
        }

        public void a() {
            this.a.registerDisplayListener(this, null);
        }

        public void b() {
            this.a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                f.this.c();
            }
        }
    }

    public static final class b implements Choreographer.FrameCallback, Handler.Callback {
        private static final int g0 = 0;
        private static final int h0 = 1;
        private static final int i0 = 2;
        private static final b j0 = new b();
        public volatile long X = -9223372036854775807L;
        private final Handler Y;
        private final HandlerThread Z;
        private Choreographer e0;
        private int f0;

        private void b() {
            Choreographer choreographer = this.e0;
            if (choreographer != null) {
                int i = this.f0 + 1;
                this.f0 = i;
                if (i == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        public static b d() {
            return j0;
        }

        private void f() {
            Choreographer choreographer = this.e0;
            if (choreographer != null) {
                int i = this.f0 - 1;
                this.f0 = i;
                if (i == 0) {
                    choreographer.removeFrameCallback(this);
                    this.X = -9223372036854775807L;
                }
            }
        }

        public void a() {
            this.Y.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            if (this.e0 != null) {
                this.X = j;
                this.e0.postFrameCallbackDelayed(this, 500L);
            }
        }

        public void e() {
            this.Y.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                try {
                    c();
                } catch (Throwable unused) {
                }
                return true;
            }
            if (i == 1) {
                b();
                return true;
            }
            if (i != 2) {
                return false;
            }
            f();
            return true;
        }

        private b() {
            HandlerThread handlerThread = new HandlerThread("ChoreographerOwner:Handler");
            this.Z = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper(), this);
            this.Y = handler;
            handler.sendEmptyMessage(0);
        }

        private void c() {
            this.e0 = Choreographer.getInstance();
        }
    }

    public f() {
        this(null);
    }

    public void b() {
        this.i = false;
        if (this.a != null) {
            this.b.a();
            a aVar = this.c;
            if (aVar != null) {
                aVar.a();
            }
            c();
        }
    }

    public f(@Nullable Context context) {
        if (context != null) {
            context = context.getApplicationContext();
            this.a = (WindowManager) context.getSystemService("window");
        } else {
            this.a = null;
        }
        if (this.a != null) {
            this.c = f0.a >= 17 ? a(context) : null;
            this.b = b.d();
        } else {
            this.c = null;
            this.b = null;
        }
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            Display defaultDisplay = this.a.getDefaultDisplay();
            if (defaultDisplay != null) {
                long refreshRate = (long) (1.0E9d / ((double) defaultDisplay.getRefreshRate()));
                this.d = refreshRate;
                this.e = (refreshRate * o) / 100;
            }
        } catch (Throwable unused) {
        }
    }

    public void a() {
        if (this.a != null) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.b();
            }
            this.b.e();
        }
    }

    public long a(long j, long j2) {
        long j3;
        long j4;
        long j5 = 1000 * j;
        if (this.i) {
            if (j != this.f) {
                this.l++;
                this.g = this.h;
            }
            long j6 = this.l;
            if (j6 >= 6) {
                j4 = this.g + ((j5 - this.k) / j6);
                if (b(j4, j2)) {
                    this.i = false;
                } else {
                    j3 = (this.j + j4) - this.k;
                }
            } else if (b(j5, j2)) {
                this.i = false;
            }
            j3 = j2;
            j4 = j5;
        } else {
            j3 = j2;
            j4 = j5;
        }
        if (!this.i) {
            this.k = j5;
            this.j = j2;
            this.l = 0L;
            this.i = true;
        }
        this.f = j;
        this.h = j4;
        b bVar = this.b;
        if (bVar != null && this.d != -9223372036854775807L) {
            long j7 = bVar.X;
            if (j7 != -9223372036854775807L) {
                return a(j3, j7, this.d) - this.e;
            }
        }
        return j3;
    }

    private boolean b(long j, long j2) {
        return Math.abs((j2 - this.j) - (j - this.k)) > n;
    }

    private a a(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new a(displayManager);
    }

    private static long a(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            long j6 = j3 + j5;
            j4 = j5;
            j5 = j6;
        }
        return j5 - j < j - j4 ? j5 : j4;
    }
}
