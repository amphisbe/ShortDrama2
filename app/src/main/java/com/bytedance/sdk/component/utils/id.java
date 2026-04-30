package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class id {
    private static volatile Handler gb;

    public static Handler pFY() {
        if (gb == null) {
            synchronized (id.class) {
                try {
                    if (gb == null) {
                        gb = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public static Handler gb() {
        return com.bytedance.sdk.component.Ofk.gb.gb.gb().pFY();
    }
}
