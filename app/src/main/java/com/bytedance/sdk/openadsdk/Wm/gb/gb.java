package com.bytedance.sdk.openadsdk.Wm.gb;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.Ofk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    private static Handler gb;
    private static HandlerThread pFY;

    public static Handler gb() {
        try {
            HandlerThread handlerThread = pFY;
            if (handlerThread == null || !handlerThread.isAlive()) {
                synchronized (gb.class) {
                    try {
                        HandlerThread handlerThread2 = pFY;
                        if (handlerThread2 == null || !handlerThread2.isAlive()) {
                            pFY = Ofk.gb("csj_ev");
                            gb = new Handler(pFY.getLooper());
                        }
                    } finally {
                    }
                }
            } else if (gb == null) {
                synchronized (gb.class) {
                    try {
                        if (gb == null) {
                            gb = new Handler(pFY.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return gb;
    }
}
