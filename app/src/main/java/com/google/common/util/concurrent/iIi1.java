package com.google.common.util.concurrent;

import com.google.common.util.concurrent.IL1Iii;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iIi1 implements lL {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object f7178ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final lL f7177 = new iIi1(null);

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final I11li1 f7176L11 = new I11li1(iIi1.class);

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f7178ill;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public static final class IL1Iii extends IL1Iii.ILL {
        public IL1Iii(Throwable th) {
            setException(th);
        }
    }

    @Override // com.google.common.util.concurrent.lL
    public void addListener(Runnable runnable, Executor executor) {
        p016IiL.LlLI1.m415lIlii(runnable, "Runnable was null.");
        p016IiL.LlLI1.m415lIlii(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f7176L11.IL1Iii().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        p016IiL.LlLI1.m416llL1ii(timeUnit);
        return get();
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f7178ill + "]]";
    }

    public iIi1(Object obj) {
        this.f7178ill = obj;
    }
}
