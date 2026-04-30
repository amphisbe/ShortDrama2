package L1li1;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Lil implements Executor {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Executor f1097ill;

    public static class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Runnable f1098ill;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1098ill.run();
            } catch (Exception e) {
                p260llI11I.IL1Iii.m16945IL("Executor", "Background execution failure.", e);
            }
        }

        public IL1Iii(Runnable runnable) {
            this.f1098ill = runnable;
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f1097ill.execute(new IL1Iii(runnable));
    }

    public Lil(Executor executor) {
        this.f1097ill = executor;
    }
}
