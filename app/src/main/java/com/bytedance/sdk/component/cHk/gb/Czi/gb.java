package com.bytedance.sdk.component.cHk.gb.Czi;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.cHk.gb.Ofk;
import com.bytedance.sdk.component.cHk.gb.jK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    private static int ax = 3000;
    private static volatile HandlerThread gb;
    private static volatile Handler pFY;

    public static Handler gb() {
        if (gb == null || !gb.isAlive()) {
            synchronized (gb.class) {
                try {
                    if (gb == null || !gb.isAlive()) {
                        ax();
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

    static {
        ax();
    }

    private static void ax() {
        HandlerThread handlerThreadGb;
        jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM != null && (handlerThreadGb = jKVarYM.gb("csj_ad_log", 10)) != null) {
            gb = handlerThreadGb;
            return;
        }
        HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
        gb = handlerThread;
        handlerThread.start();
    }
}
