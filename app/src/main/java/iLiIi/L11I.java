package iLiIi;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: iLiIi.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class L11I implements ThreadFactory {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f15402ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ThreadFactory f15403 = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final AtomicInteger f15401L11 = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f15403.newThread(runnable);
        threadNewThread.setName(this.f15402ill + "-th-" + this.f15401L11.incrementAndGet());
        return threadNewThread;
    }

    public L11I(String str) {
        this.f15402ill = str;
    }
}
