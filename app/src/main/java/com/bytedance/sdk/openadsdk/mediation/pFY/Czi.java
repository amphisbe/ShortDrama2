package com.bytedance.sdk.openadsdk.mediation.pFY;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Czi {
    private static int ax = -1;
    private static int gb = -1;
    private static int pFY = -1;

    public static void gb(Context context) {
        Context contextGb = context == null ? com.bytedance.sdk.openadsdk.mediation.gq.gb.gb() : context;
        if (contextGb == null) {
            return;
        }
        DisplayMetrics displayMetrics = contextGb.getResources().getDisplayMetrics();
        gb = displayMetrics.densityDpi;
        pFY = displayMetrics.widthPixels;
        ax = displayMetrics.heightPixels;
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i = pFY;
            int i2 = ax;
            if (i > i2) {
                pFY = i2;
                ax = i;
                return;
            }
            return;
        }
        int i3 = pFY;
        int i4 = ax;
        if (i3 < i4) {
            pFY = i4;
            ax = i3;
        }
    }

    static {
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    public static int ax(Context context) {
        gb(context);
        return ax;
    }

    public static int gq(Context context) {
        gb(context);
        return gb;
    }

    public static float jK(Context context) {
        float f = context.getResources().getDisplayMetrics().density;
        float f2 = context.getResources().getDisplayMetrics().widthPixels;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        return (f2 / f) + 0.5f;
    }

    public static int pFY(Context context) {
        gb(context);
        return pFY;
    }

    public static int gb(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
