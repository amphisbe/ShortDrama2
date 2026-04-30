package com.smartdigimkt.q4;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.smartdigimkt.p4.f0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class c extends Surface {
    private static final String d = "DummySurface";
    private static final String e = "EGL_EXT_protected_content";
    private static final String f = "EGL_KHR_surfaceless_context";
    private static int g;
    private static boolean h;
    public final boolean a;
    private final b b;
    private boolean c;

    public static class b extends HandlerThread implements Handler.Callback {
        private static final int g0 = 1;
        private static final int h0 = 2;

        @Nullable
        private com.smartdigimkt.p4.g X;

        @Nullable
        private Handler Y;

        @Nullable
        private Error Z;

        @Nullable
        private RuntimeException e0;

        @Nullable
        private c f0;

        public void b() {
            com.smartdigimkt.p4.a.a(this.Y);
            this.Y.sendEmptyMessage(2);
        }

        public b() {
            super("dummySurface");
        }

        private void c() {
            com.smartdigimkt.p4.a.a(this.X);
            this.X.d();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i != 1) {
                    if (i != 2) {
                        return true;
                    }
                    try {
                        c();
                    } catch (Throwable unused) {
                    }
                    quit();
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    this.Z = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    this.e0 = e2;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }

        private void b(int i) {
            com.smartdigimkt.p4.a.a(this.X);
            this.X.a(i);
            this.f0 = new c(this, this.X.c(), i != 0);
        }

        public c a(int i) {
            boolean z;
            start();
            this.Y = new Handler(getLooper(), this);
            this.X = new com.smartdigimkt.p4.g(this.Y);
            synchronized (this) {
                z = false;
                this.Y.obtainMessage(1, i, 0).sendToTarget();
                while (this.f0 == null && this.e0 == null && this.Z == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.e0;
            if (runtimeException == null) {
                Error error = this.Z;
                if (error == null) {
                    return (c) com.smartdigimkt.p4.a.a(this.f0);
                }
                throw error;
            }
            throw runtimeException;
        }
    }

    public static c a(Context context, boolean z) {
        a();
        com.smartdigimkt.p4.a.b(!z || b(context));
        return new b().a(z ? g : 0);
    }

    private c(b bVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = bVar;
        this.a = z;
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!h) {
                g = f0.a < 24 ? 0 : a(context);
                h = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return g != 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.b) {
            try {
                if (!this.c) {
                    this.b.b();
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void a() {
        if (f0.a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
    }

    private static int a(Context context) {
        String strEglQueryString;
        int i = f0.a;
        if (i < 26 && ("samsung".equals(f0.c) || "XT1650".equals(f0.d))) {
            return 0;
        }
        if ((i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains(e)) {
            return strEglQueryString.contains(f) ? 1 : 2;
        }
        return 0;
    }
}
