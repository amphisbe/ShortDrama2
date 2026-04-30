package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class Loader implements LoaderErrorThrower {
    private static final int ACTION_TYPE_DONT_RETRY = 2;
    private static final int ACTION_TYPE_DONT_RETRY_FATAL = 3;
    private static final int ACTION_TYPE_RETRY = 0;
    private static final int ACTION_TYPE_RETRY_AND_RESET_ERROR_COUNT = 1;
    public static final LoadErrorAction DONT_RETRY;
    public static final LoadErrorAction DONT_RETRY_FATAL;
    public static final LoadErrorAction RETRY = createRetryAction(false, -9223372036854775807L);
    public static final LoadErrorAction RETRY_RESET_ERROR_COUNT = createRetryAction(true, -9223372036854775807L);
    private static final String THREAD_NAME_PREFIX = "ExoPlayer:Loader:";

    @Nullable
    private ILil currentTask;
    private final ExecutorService downloadExecutorService;

    @Nullable
    private IOException fatalError;

    public interface Callback<T extends Loadable> {
        void onLoadCanceled(T t, long j, long j2, boolean z);

        void onLoadCompleted(T t, long j, long j2);

        LoadErrorAction onLoadError(T t, long j, long j2, IOException iOException, int i);
    }

    public static final class I1I implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ReleaseCallback f6147ill;

        @Override // java.lang.Runnable
        public void run() {
            this.f6147ill.onLoaderReleased();
        }

        public I1I(ReleaseCallback releaseCallback) {
            this.f6147ill = releaseCallback;
        }
    }

    public final class ILil extends Handler implements Runnable {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public volatile boolean f6148I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public IOException f6149IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final long f6151L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public Thread f26300LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Callback f6152LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public boolean f6153iI1iI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f6154ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public int f6155lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Loadable f6156;

        public final void ILil() {
            this.f6149IIiI = null;
            Loader.this.downloadExecutorService.execute((Runnable) Assertions.checkNotNull(Loader.this.currentTask));
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = this.f6153iI1iI;
                    this.f26300LLL = Thread.currentThread();
                }
                if (!z) {
                    String simpleName = this.f6156.getClass().getSimpleName();
                    TraceUtil.beginSection(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.f6156.load();
                        TraceUtil.endSection();
                    } catch (Throwable th) {
                        TraceUtil.endSection();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f26300LLL = null;
                    Thread.interrupted();
                }
                if (this.f6148I1L11L) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e) {
                if (this.f6148I1L11L) {
                    return;
                }
                obtainMessage(2, e).sendToTarget();
            } catch (Exception e2) {
                if (this.f6148I1L11L) {
                    return;
                }
                Log.e("LoadTask", "Unexpected exception loading stream", e2);
                obtainMessage(2, new UnexpectedLoaderException(e2)).sendToTarget();
            } catch (OutOfMemoryError e3) {
                if (this.f6148I1L11L) {
                    return;
                }
                Log.e("LoadTask", "OutOfMemory error loading stream", e3);
                obtainMessage(2, new UnexpectedLoaderException(e3)).sendToTarget();
            } catch (Error e4) {
                if (!this.f6148I1L11L) {
                    Log.e("LoadTask", "Unexpected error loading stream", e4);
                    obtainMessage(3, e4).sendToTarget();
                }
                throw e4;
            }
        }

        public ILil(Looper looper, Loadable loadable, Callback callback, int i, long j) {
            super(looper);
            this.f6156 = loadable;
            this.f6152LlIl = callback;
            this.f6154ill = i;
            this.f6151L11 = j;
        }

        public final void I1I() {
            Loader.this.currentTask = null;
        }

        public void IL1Iii(boolean z) {
            this.f6148I1L11L = z;
            this.f6149IIiI = null;
            if (hasMessages(0)) {
                this.f6153iI1iI = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f6153iI1iI = true;
                        this.f6156.cancelLoad();
                        Thread thread = this.f26300LLL;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z) {
                I1I();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((Callback) Assertions.checkNotNull(this.f6152LlIl)).onLoadCanceled(this.f6156, jElapsedRealtime, jElapsedRealtime - this.f6151L11, true);
                this.f6152LlIl = null;
            }
        }

        public void Ilil(int i) throws IOException {
            IOException iOException = this.f6149IIiI;
            if (iOException != null && this.f6155lliiI1 > i) {
                throw iOException;
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final long m5449IL() {
            return Math.min((this.f6155lliiI1 - 1) * 1000, 5000);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f6148I1L11L) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                ILil();
                return;
            }
            if (i == 3) {
                throw ((Error) message.obj);
            }
            I1I();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.f6151L11;
            Callback callback = (Callback) Assertions.checkNotNull(this.f6152LlIl);
            if (this.f6153iI1iI) {
                callback.onLoadCanceled(this.f6156, jElapsedRealtime, j, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 1) {
                try {
                    callback.onLoadCompleted(this.f6156, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    Log.e("LoadTask", "Unexpected exception handling load completed", e);
                    Loader.this.fatalError = new UnexpectedLoaderException(e);
                    return;
                }
            }
            if (i2 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f6149IIiI = iOException;
            int i3 = this.f6155lliiI1 + 1;
            this.f6155lliiI1 = i3;
            LoadErrorAction loadErrorActionOnLoadError = callback.onLoadError(this.f6156, jElapsedRealtime, j, iOException, i3);
            if (loadErrorActionOnLoadError.type == 3) {
                Loader.this.fatalError = this.f6149IIiI;
            } else if (loadErrorActionOnLoadError.type != 2) {
                if (loadErrorActionOnLoadError.type == 1) {
                    this.f6155lliiI1 = 1;
                }
                m5450lLi1LL(loadErrorActionOnLoadError.retryDelayMillis != -9223372036854775807L ? loadErrorActionOnLoadError.retryDelayMillis : m5449IL());
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m5450lLi1LL(long j) {
            Assertions.checkState(Loader.this.currentTask == null);
            Loader.this.currentTask = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                ILil();
            }
        }
    }

    public static final class LoadErrorAction {
        private final long retryDelayMillis;
        private final int type;

        private LoadErrorAction(int i, long j) {
            this.type = i;
            this.retryDelayMillis = j;
        }

        public boolean isRetry() {
            int i = this.type;
            return i == 0 || i == 1;
        }
    }

    public interface Loadable {
        void cancelLoad();

        void load() throws IOException;
    }

    public interface ReleaseCallback {
        void onLoaderReleased();
    }

    static {
        long j = -9223372036854775807L;
        DONT_RETRY = new LoadErrorAction(2, j);
        DONT_RETRY_FATAL = new LoadErrorAction(3, j);
    }

    public void clearFatalError() {
        this.fatalError = null;
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    public void maybeThrowError() throws IOException {
        maybeThrowError(Integer.MIN_VALUE);
    }

    public void release() {
        release(null);
    }

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            StringBuilder sb = new StringBuilder(simpleName.length() + 13 + String.valueOf(message).length());
            sb.append("Unexpected ");
            sb.append(simpleName);
            sb.append(": ");
            sb.append(message);
            super(sb.toString(), th);
        }
    }

    public static LoadErrorAction createRetryAction(boolean z, long j) {
        return new LoadErrorAction(z ? 1 : 0, j);
    }

    public void cancelLoading() {
        ((ILil) Assertions.checkStateNotNull(this.currentTask)).IL1Iii(false);
    }

    public boolean hasFatalError() {
        return this.fatalError != null;
    }

    public boolean isLoading() {
        return this.currentTask != null;
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    public void maybeThrowError(int i) throws IOException {
        IOException iOException = this.fatalError;
        if (iOException != null) {
            throw iOException;
        }
        ILil iLil = this.currentTask;
        if (iLil != null) {
            if (i == Integer.MIN_VALUE) {
                i = iLil.f6154ill;
            }
            iLil.Ilil(i);
        }
    }

    public void release(@Nullable ReleaseCallback releaseCallback) {
        ILil iLil = this.currentTask;
        if (iLil != null) {
            iLil.IL1Iii(true);
        }
        if (releaseCallback != null) {
            this.downloadExecutorService.execute(new I1I(releaseCallback));
        }
        this.downloadExecutorService.shutdown();
    }

    public Loader(String str) {
        String str2;
        String strValueOf = String.valueOf(str);
        if (strValueOf.length() != 0) {
            str2 = THREAD_NAME_PREFIX.concat(strValueOf);
        } else {
            str2 = new String(THREAD_NAME_PREFIX);
        }
        this.downloadExecutorService = Util.newSingleThreadExecutor(str2);
    }

    public <T extends Loadable> long startLoading(T t, Callback<T> callback, int i) {
        Looper looper = (Looper) Assertions.checkStateNotNull(Looper.myLooper());
        this.fatalError = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new ILil(looper, t, callback, i, jElapsedRealtime).m5450lLi1LL(0L);
        return jElapsedRealtime;
    }
}
