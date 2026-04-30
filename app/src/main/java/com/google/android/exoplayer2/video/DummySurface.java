package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@RequiresApi(17)
public final class DummySurface extends Surface {
    private static final String TAG = "DummySurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final ILil thread;
    private boolean threadReleased;

    public static class ILil extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public DummySurface f6170IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Error f6171L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public RuntimeException f6172LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public EGLSurfaceTexture f6173ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Handler f6174;

        public ILil() {
            super("ExoPlayer:DummySurface");
        }

        public void I1I() {
            Assertions.checkNotNull(this.f6174);
            this.f6174.sendEmptyMessage(2);
        }

        public final void ILil(int i) {
            Assertions.checkNotNull(this.f6173ill);
            this.f6173ill.init(i);
            this.f6170IIiI = new DummySurface(this, this.f6173ill.getSurfaceTexture(), i != 0);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m5453IL() {
            Assertions.checkNotNull(this.f6173ill);
            this.f6173ill.release();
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
                        m5453IL();
                    } finally {
                        try {
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    ILil(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    Log.e(DummySurface.TAG, "Failed to initialize dummy surface", e);
                    this.f6171L11 = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    Log.e(DummySurface.TAG, "Failed to initialize dummy surface", e2);
                    this.f6172LlIl = e2;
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

        public DummySurface IL1Iii(int i) {
            boolean z;
            start();
            this.f6174 = new Handler(getLooper(), this);
            this.f6173ill = new EGLSurfaceTexture(this.f6174);
            synchronized (this) {
                z = false;
                this.f6174.obtainMessage(1, i, 0).sendToTarget();
                while (this.f6170IIiI == null && this.f6172LlIl == null && this.f6171L11 == null) {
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
            RuntimeException runtimeException = this.f6172LlIl;
            if (runtimeException == null) {
                Error error = this.f6171L11;
                if (error == null) {
                    return (DummySurface) Assertions.checkNotNull(this.f6170IIiI);
                }
                throw error;
            }
            throw runtimeException;
        }
    }

    public static DummySurface newInstanceV17(Context context, boolean z) {
        Assertions.checkState(!z || isSecureSupported(context));
        return new ILil().IL1Iii(z ? secureMode : 0);
    }

    private DummySurface(ILil iLil, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.thread = iLil;
        this.secure = z;
    }

    public static synchronized boolean isSecureSupported(Context context) {
        try {
            if (!secureModeInitialized) {
                secureMode = getSecureMode(context);
                secureModeInitialized = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return secureMode != 0;
    }

    private static int getSecureMode(Context context) {
        if (GlUtil.isProtectedContentExtensionSupported(context)) {
            if (GlUtil.isSurfacelessContextExtensionSupported()) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.thread) {
            try {
                if (!this.threadReleased) {
                    this.thread.I1I();
                    this.threadReleased = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
