package com.inmobi.media;

import android.os.Looper;
import android.util.SparseArray;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.A;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class A {
    public static final A a = new A();
    public static final SparseArray b;
    public static final ThreadPoolExecutor c;

    static {
        String simpleName = A.class.getSimpleName();
        b = new SparseArray();
        LinkedHashMap linkedHashMap = O2.a;
        AdConfig adConfig = (AdConfig) AbstractC2354p5.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(adConfig.getMaxPoolSize(), adConfig.getMaxPoolSize(), 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new K5(simpleName.concat("-AD")));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        c = threadPoolExecutor;
    }

    public static void a(final int i, final G1 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            c(i, task);
            return;
        }
        ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
        Runnable runnable = new Runnable() { // from class: i丨l.IL11L丨
            @Override // java.lang.Runnable
            public final void run() {
                A.b(i, task);
            }
        };
        executorC2340o7.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executorC2340o7.a.post(runnable);
    }

    public static final void b(int i, G1 task) {
        Intrinsics.checkNotNullParameter(task, "$task");
        c(i, task);
    }

    public static void c(int i, G1 g1) {
        try {
            SparseArray sparseArray = b;
            Queue linkedList = (Queue) sparseArray.get(i);
            if (linkedList == null) {
                linkedList = new LinkedList();
                sparseArray.put(i, linkedList);
            }
            linkedList.add(g1);
            G1 g12 = (G1) linkedList.peek();
            if (linkedList.size() != 1 || g12 == null) {
                return;
            }
            try {
                c.execute(g12);
            } catch (OutOfMemoryError unused) {
                g12.c();
            }
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }
}
