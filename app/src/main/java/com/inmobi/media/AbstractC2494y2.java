package com.inmobi.media;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2494y2 {
    public static final Ua a;

    static {
        int i = Ua.a;
        K5 threadFactory = new K5("ClickManagerExecutor", true);
        Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
        Ua ua = new Ua(TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), threadFactory);
        Intrinsics.checkNotNull(ua, "null cannot be cast to non-null type com.inmobi.commons.sdk.PriorityExecutor");
        a = ua;
    }

    public static void a(Runnable runnable, Ta ta) {
        try {
            Ua ua = a;
            ua.getClass();
            Intrinsics.checkNotNull(ta);
            ua.execute(new E2(runnable, ta));
        } catch (RejectedExecutionException unused) {
        }
    }
}
