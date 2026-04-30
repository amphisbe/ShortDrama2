package com.bytedance.sdk.openadsdk.mediation.Is;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Czi {
    private static Handler gb;
    private static HandlerThread pFY;

    public static class gb implements Runnable {
        private Runnable gb;

        @Override // java.lang.Runnable
        public void run() {
            if (this.gb != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("IOThread task run start");
                this.gb.run();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("IOThread task run end");
                if (jCurrentTimeMillis2 - jCurrentTimeMillis >= 200) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax("IOThread task spent exceed 200 millis");
                }
            }
        }

        public gb(Runnable runnable) {
            this.gb = runnable;
        }
    }

    private static void gb() {
        if (pFY == null) {
            HandlerThread handlerThread = new HandlerThread("IOThread");
            pFY = handlerThread;
            handlerThread.start();
        }
        if (gb == null) {
            gb = new Handler(pFY.getLooper());
        }
    }

    public static void gb(Runnable runnable) {
        Handler handler = gb;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public static void gb(Runnable runnable, long j) {
        gb();
        gb.postDelayed(new gb(runnable), j);
    }
}
