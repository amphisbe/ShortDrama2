package com.bytedance.adsdk.ugeno.Czi;

import android.content.Context;
import android.content.res.Resources;
import com.smartdigimkt.v0.k;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class gq {
    private static Context ax;
    private static String gb;
    private static Resources pFY;

    public static void gb(String str) {
        gb = str;
    }

    private static String gb(Context context) {
        if (gb == null) {
            gb = context.getPackageName();
        }
        return gb;
    }

    public static int pFY(Context context, String str) {
        return gb(context, str, k.d);
    }

    private static int gb(Context context, String str, String str2) {
        if (pFY == null) {
            pFY = context.getResources();
        }
        return pFY.getIdentifier(str, str2, gb(context));
    }

    public static int gb(Context context, String str) {
        return gb(context, str, "raw");
    }
}
