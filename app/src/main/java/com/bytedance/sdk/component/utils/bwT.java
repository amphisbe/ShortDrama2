package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.smartdigimkt.v0.k;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class bwT {
    private static Resources ax;
    private static boolean cHk;
    private static Context gb;
    private static String gq;
    private static boolean jK;
    private static String pFY;

    public static Drawable ax(Context context, String str) {
        try {
            return pFY(context).getDrawable(gq(context, str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void gb(Context context) {
        gb = context;
    }

    private static String gq(Context context) {
        if (gq == null) {
            gq = context.getPackageName();
        }
        return gq;
    }

    public static int pFY(Context context, String str) {
        return gb(context, str, "string");
    }

    public static int Ofk(Context context, String str) {
        return gb(context, str, "color");
    }

    public static int cHk(Context context, String str) {
        return gb(context, str, "style");
    }

    public static void gb(String str) {
        gq = str;
    }

    public static int id(Context context, String str) {
        return gb(context, str, k.g);
    }

    public static int jK(Context context, String str) {
        return gb(context, str, "id");
    }

    public static Resources pFY(Context context) {
        Resources resources = ax;
        if (resources == null) {
            resources = null;
        }
        Context context2 = gb;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    public static int Czi(Context context, String str) {
        return pFY(context).getColor(Ofk(context, str));
    }

    public static synchronized void ax(Context context) {
        try {
            if (TextUtils.isEmpty(pFY)) {
                return;
            }
            jK = true;
        } catch (Throwable unused) {
        }
    }

    private static int gb(Context context, String str, String str2) {
        int identifier = pFY(context).getIdentifier(str, str2, gq(context));
        if (identifier != 0) {
            return identifier;
        }
        if (!jK) {
            ax(context);
            return pFY(context).getIdentifier(str, str2, gq(context));
        }
        return context.getResources().getIdentifier(str, str2, gq(context));
    }

    public static int gq(Context context, String str) {
        try {
            return gb(context, str, k.d);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String gb(Context context, String str) {
        return pFY(context).getString(pFY(context, str));
    }
}
