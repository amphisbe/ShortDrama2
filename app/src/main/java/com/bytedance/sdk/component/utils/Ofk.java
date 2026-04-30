package com.bytedance.sdk.component.utils;

import android.os.HandlerThread;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ofk {
    private static HandlerThread gb;

    public static void gb(HandlerThread handlerThread) {
        gb = handlerThread;
    }

    public static HandlerThread gb(String str) {
        return gb(str, 0);
    }

    public static HandlerThread gb(String str, int i) {
        if (com.bytedance.sdk.component.Ofk.id.sCrashHappened) {
            return gb;
        }
        try {
            HandlerThread handlerThread = new HandlerThread(str, i) { // from class: com.bytedance.sdk.component.utils.Ofk.1
                boolean gb = false;

                @Override // java.lang.Thread
                public synchronized void start() {
                    if (this.gb) {
                        return;
                    }
                    this.gb = true;
                    super.start();
                }
            };
            handlerThread.start();
            return handlerThread;
        } catch (Throwable th) {
            CJb.gb("HandlerThreadUtils", "new handlerThread error", th);
            return gb;
        }
    }
}
