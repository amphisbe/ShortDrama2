package com.bytedance.sdk.openadsdk.mediation.Ofk;

import android.content.Context;
import android.net.ConnectivityManager;
import com.bytedance.sdk.openadsdk.mediation.Is.CJb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq {
    private static boolean ax = false;
    private static int gb = -1;
    private static long pFY;

    public static int gb(Context context) {
        if (gb != -1 && System.currentTimeMillis() - pFY <= 60000) {
            return gb;
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        gb = CJb.pFY(context, connectivityManager);
        ax = CJb.gb(context, connectivityManager);
        pFY = System.currentTimeMillis();
        return gb;
    }

    public static String ax(Context context) {
        return CJb.pFY(gb(context));
    }

    public static boolean gq(Context context) {
        gb(context);
        return ax;
    }

    public static int pFY(Context context) {
        return CJb.gb(gb(context));
    }
}
