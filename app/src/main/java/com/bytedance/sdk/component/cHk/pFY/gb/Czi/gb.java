package com.bytedance.sdk.component.cHk.pFY.gb.Czi;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb {
    private static int ax = 3000;
    private static volatile HandlerThread gb;
    private static volatile Handler pFY;

    static {
        HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
        gb = handlerThread;
        handlerThread.start();
    }

    public static Handler gb() {
        if (gb == null || !gb.isAlive()) {
            synchronized (gb.class) {
                try {
                    if (gb == null || !gb.isAlive()) {
                        HandlerThread handlerThread = new HandlerThread("csj_init_handle", -1);
                        gb = handlerThread;
                        handlerThread.start();
                        pFY = new Handler(gb.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (pFY == null) {
            synchronized (gb.class) {
                try {
                    if (pFY == null) {
                        pFY = new Handler(gb.getLooper());
                    }
                } finally {
                }
            }
        }
        return pFY;
    }

    public static int pFY() {
        if (ax <= 0) {
            ax = 3000;
        }
        return ax;
    }
}
