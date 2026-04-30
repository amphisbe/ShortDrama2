package com.smartdigimkt.h8;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class h {
    static volatile Executor b;
    static com.smartdigimkt.i8.c a = new d();
    static int c = 4096;

    public static void a(int i) {
        if (i < 2048 || i > 65535) {
            return;
        }
        c = i;
    }

    public static void a(com.smartdigimkt.i8.c cVar) {
        a = cVar;
    }

    private h() {
    }

    public static void a(Executor executor) {
        if (executor != null) {
            b = executor;
        }
    }

    public static Executor a() {
        if (b == null) {
            synchronized (h.class) {
                try {
                    if (b == null) {
                        b = Executors.newCachedThreadPool();
                    }
                } finally {
                }
            }
        }
        return b;
    }
}
