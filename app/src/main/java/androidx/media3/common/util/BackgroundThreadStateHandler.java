package androidx.media3.common.util;

import android.os.Looper;
import p016IiL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@UnstableApi
public final class BackgroundThreadStateHandler<T> {
    private final HandlerWrapper backgroundHandler;
    private T backgroundState;
    private final HandlerWrapper foregroundHandler;
    private T foregroundState;
    private final StateChangeListener<T> onStateChanged;
    private int pendingOperations;

    public interface StateChangeListener<T> {
        void onStateChanged(T t, T t2);
    }

    public static /* synthetic */ void I1I(BackgroundThreadStateHandler backgroundThreadStateHandler, Object obj) {
        int i = backgroundThreadStateHandler.pendingOperations - 1;
        backgroundThreadStateHandler.pendingOperations = i;
        if (i == 0) {
            backgroundThreadStateHandler.updateStateInForeground(obj);
        }
    }

    public static /* synthetic */ void IL1Iii(final BackgroundThreadStateHandler backgroundThreadStateHandler, L11I l11i) {
        final T t = (T) l11i.apply(backgroundThreadStateHandler.backgroundState);
        backgroundThreadStateHandler.backgroundState = t;
        backgroundThreadStateHandler.runInForeground(new Runnable() { // from class: androidx.media3.common.util.I1I
            @Override // java.lang.Runnable
            public final void run() {
                BackgroundThreadStateHandler.I1I(this.f2689ill, t);
            }
        });
    }

    public static /* synthetic */ void ILil(BackgroundThreadStateHandler backgroundThreadStateHandler, Object obj) {
        if (backgroundThreadStateHandler.pendingOperations == 0) {
            backgroundThreadStateHandler.updateStateInForeground(obj);
        }
    }

    private void runInForeground(Runnable runnable) {
        if (this.foregroundHandler.getLooper().getThread().isAlive()) {
            this.foregroundHandler.post(runnable);
        }
    }

    private void updateStateInForeground(T t) {
        T t2 = this.foregroundState;
        this.foregroundState = t;
        if (t2.equals(t)) {
            return;
        }
        this.onStateChanged.onStateChanged(t2, t);
    }

    public void runInBackground(Runnable runnable) {
        if (this.backgroundHandler.getLooper().getThread().isAlive()) {
            this.backgroundHandler.post(runnable);
        }
    }

    public void setStateInBackground(final T t) {
        this.backgroundState = t;
        runInForeground(new Runnable() { // from class: androidx.media3.common.util.ILil
            @Override // java.lang.Runnable
            public final void run() {
                BackgroundThreadStateHandler.ILil(this.f2693ill, t);
            }
        });
    }

    public BackgroundThreadStateHandler(T t, Looper looper, Looper looper2, Clock clock, StateChangeListener<T> stateChangeListener) {
        this.backgroundHandler = clock.createHandler(looper, null);
        this.foregroundHandler = clock.createHandler(looper2, null);
        this.foregroundState = t;
        this.backgroundState = t;
        this.onStateChanged = stateChangeListener;
    }

    public T get() {
        boolean z;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.foregroundHandler.getLooper()) {
            return this.foregroundState;
        }
        if (looperMyLooper == this.backgroundHandler.getLooper()) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkState(z);
        return this.backgroundState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateStateAsync(L11I l11i, final L11I l11i2) {
        boolean z;
        if (Looper.myLooper() == this.foregroundHandler.getLooper()) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkState(z);
        this.pendingOperations++;
        runInBackground(new Runnable() { // from class: androidx.media3.common.util.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                BackgroundThreadStateHandler.IL1Iii(this.f2691ill, l11i2);
            }
        });
        updateStateInForeground(l11i.apply(this.foregroundState));
    }
}
