package Li1iLi;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil implements ThreadFactory {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final ThreadFactory f1703IIiI = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int f1704L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final StrictMode.ThreadPolicy f1705LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final AtomicLong f1706ill = new AtomicLong();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f1707;

    public static /* synthetic */ void IL1Iii(ILil iLil, Runnable runnable) {
        Process.setThreadPriority(iLil.f1704L11);
        StrictMode.ThreadPolicy threadPolicy = iLil.f1705LlIl;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f1703IIiI.newThread(new Runnable() { // from class: Li1iLi.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                ILil.IL1Iii(this.f1698ill, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f1707, Long.valueOf(this.f1706ill.getAndIncrement())));
        return threadNewThread;
    }

    public ILil(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        this.f1707 = str;
        this.f1704L11 = i;
        this.f1705LlIl = threadPolicy;
    }
}
