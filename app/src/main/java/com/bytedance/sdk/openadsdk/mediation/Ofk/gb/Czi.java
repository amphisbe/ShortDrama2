package com.bytedance.sdk.openadsdk.mediation.Ofk.gb;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Czi extends LQ {
    private static volatile Czi gb;

    public static Czi gb(Context context) {
        if (gb == null) {
            synchronized (Czi.class) {
                try {
                    if (gb == null) {
                        gb = new Czi(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private Czi(Context context) {
        super(context);
    }
}
