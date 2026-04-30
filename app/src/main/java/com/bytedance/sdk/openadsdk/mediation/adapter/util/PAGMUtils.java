package com.bytedance.sdk.openadsdk.mediation.adapter.util;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.mediation.gb.ax.gq;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class PAGMUtils {
    private static volatile HandlerThread ax;
    private static final Object gb = new Object();
    private static volatile Handler gq;
    private static Handler pFY;

    public static Handler getChildHandler() {
        if (ax == null || !ax.isAlive()) {
            synchronized (PAGMUtils.class) {
                try {
                    if (ax == null || !ax.isAlive()) {
                        HandlerThread handlerThread = new HandlerThread("csj_init_mtg", 10);
                        ax = handlerThread;
                        handlerThread.start();
                        gq = new Handler(ax.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (gq == null) {
            synchronized (PAGMUtils.class) {
                try {
                    if (gq == null) {
                        gq = new Handler(ax.getLooper());
                    }
                } finally {
                }
            }
        }
        return gq;
    }

    public static Handler getUiThreadHandler() {
        Handler handler;
        synchronized (gb) {
            try {
                if (pFY == null) {
                    pFY = new Handler(Looper.getMainLooper());
                }
                handler = pFY;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static ExecutorService getThreadExecutor() {
        return gq.Ofk();
    }

    public static boolean isMainThread() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    public static void runOnUiThread(Runnable runnable) {
        if (isMainThread()) {
            runnable.run();
        } else {
            getUiThreadHandler().post(runnable);
        }
    }
}
