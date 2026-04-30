package p139il1Li;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: i丨l1Li.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class l1IIi1 implements ThreadFactory {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f16612ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ThreadFactory f16613 = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final AtomicInteger f16611L11 = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f16613.newThread(runnable);
        threadNewThread.setName(this.f16612ill + "-th-" + this.f16611L11.incrementAndGet());
        return threadNewThread;
    }

    public l1IIi1(String str) {
        this.f16612ill = str;
    }
}
