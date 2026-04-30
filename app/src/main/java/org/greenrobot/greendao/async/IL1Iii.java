package org.greenrobot.greendao.async;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.greenrobot.greendao.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1Iii implements Runnable, Handler.Callback {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static ExecutorService f18890IIiI = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public volatile boolean f18894;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final BlockingQueue f18893ill = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public volatile int f18891L11 = 50;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public volatile int f18892LlIl = 50;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f18893ill.poll(1L, TimeUnit.SECONDS));
            synchronized (this) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f18893ill.poll());
            }
        } catch (InterruptedException e) {
            IL.m15325IL(Thread.currentThread().getName() + " was interruppted", e);
        } finally {
            this.f18894 = false;
        }
    }
}
