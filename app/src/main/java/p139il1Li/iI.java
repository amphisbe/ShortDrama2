package p139il1Li;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class iI extends FutureTask {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final AtomicBoolean f16606ill;

    @Override // java.util.concurrent.FutureTask
    public final void done() {
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get() {
        try {
            return super.get();
        } catch (InterruptedException unused) {
            L111.IL1Iii("future.get() Interrupted on Thread ").append(Thread.currentThread().getName());
            Thread.currentThread().interrupt();
            return null;
        }
    }

    public iI(Callable callable) {
        super(callable);
        this.f16606ill = new AtomicBoolean(false);
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        try {
            return super.get(j, timeUnit);
        } catch (InterruptedException unused) {
            L111.IL1Iii("future.get() Interrupted on Thread ").append(Thread.currentThread().getName());
            Thread.currentThread().interrupt();
            return null;
        }
    }
}
