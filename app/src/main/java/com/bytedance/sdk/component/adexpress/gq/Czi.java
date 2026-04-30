package com.bytedance.sdk.component.adexpress.gq;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.bwT;
import com.smartdigimkt.d2.a;
import com.smartdigimkt.o1.b;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Czi {
    public static float ax(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().pFY();
        }
        return f * gq(context);
    }

    public static int gb(float f, float f2, float f3, float f4) {
        return (((int) ((f * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16) | (((int) ((f3 * 255.0f) + 0.5f)) << 8) | ((int) ((f4 * 255.0f) + 0.5f));
    }

    public static int pFY(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().pFY();
        }
        float fGq = gq(context);
        if (fGq <= 0.0f) {
            fGq = 1.0f;
        }
        return (int) ((f / fGq) + 0.5f);
    }

    public static float gb(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().pFY();
        }
        return (f * gq(context)) + 0.5f;
    }

    public static String ax(Context context) {
        String language;
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = bwT.pFY(context).getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            language = locale.getLanguage();
            try {
                if (locale.getCountry().equals(a.a0)) {
                    language = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            language = "";
        }
        return gb(language);
    }

    private static float gq(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static int pFY(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().pFY();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int gb(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().pFY();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    private static String gb(String str) {
        str.getClass();
        switch (str) {
            case "ar":
                return b.w;
            case "ja":
                return "japan";
            case "ko":
                return "korea";
            case "ms":
                return "my";
            case "zh":
                return "cn";
            default:
                return str;
        }
    }
}
