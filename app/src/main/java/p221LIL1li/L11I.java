package p221LIL1li;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: 丨LIL1li.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class L11I implements Executor {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Executor f19650ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Semaphore f19651;

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        if (!this.f19651.tryAcquire()) {
            runnable.run();
            return;
        }
        try {
            this.f19650ill.execute(new Runnable() { // from class: 丨LIL1li.I丨iL
                @Override // java.lang.Runnable
                public final void run() {
                    L11I.IL1Iii(this.f19648ill, runnable);
                }
            });
        } catch (RejectedExecutionException unused) {
            runnable.run();
        }
    }

    public L11I(int i, Executor executor) {
        this.f19651 = new Semaphore(i);
        this.f19650ill = executor;
    }

    public static /* synthetic */ void IL1Iii(L11I l11i, Runnable runnable) {
        l11i.getClass();
        runnable.run();
        l11i.f19651.release();
    }
}
