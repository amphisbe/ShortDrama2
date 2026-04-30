package androidx.media3.session;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaController;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
class MediaControllerHolder<T extends MediaController> extends com.google.common.util.concurrent.IL1Iii implements MediaController.ConnectionCallback {
    private boolean accepted;

    @Nullable
    private T controller;
    private final Handler handler;

    @Override // androidx.media3.session.MediaController.ConnectionCallback
    public void onAccepted() {
        this.accepted = true;
        maybeSetFutureResult();
    }

    private void maybeSetException() {
        setException(new SecurityException("Session rejected the connection request."));
    }

    private void maybeSetFutureResult() {
        T t = this.controller;
        if (t == null || !this.accepted) {
            return;
        }
        set(t);
    }

    public void setController(final T t) {
        this.controller = t;
        maybeSetFutureResult();
        addListener(new Runnable() { // from class: androidx.media3.session.LL1IL
            @Override // java.lang.Runnable
            public final void run() {
                MediaControllerHolder.Lil(this.f3231ill, t);
            }
        }, new Executor() { // from class: androidx.media3.session.L11丨丨丨1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Util.postOrRun(this.f3202ill.handler, runnable);
            }
        });
    }

    public MediaControllerHolder(Looper looper) {
        this.handler = new Handler(looper);
    }

    public static /* synthetic */ void Lil(MediaControllerHolder mediaControllerHolder, MediaController mediaController) {
        if (mediaControllerHolder.isCancelled()) {
            mediaController.release();
        }
    }

    @Override // androidx.media3.session.MediaController.ConnectionCallback
    public void onRejected() {
        maybeSetException();
    }
}
