package com.bykv.vk.openvk.gb.gb.gb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.pFY.gb.Is;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax {
    private static String ax = null;
    private static int cHk = 1;
    public static boolean gb;
    private static boolean gq;
    private static Is jK;
    private static Context pFY;

    public static Context gb() {
        return pFY;
    }

    public static boolean ax() {
        return gq;
    }

    public static int cHk() {
        return cHk;
    }

    public static void gb(Context context, String str) {
        pFY = context;
        ax = str;
    }

    public static Is gq() {
        if (jK == null) {
            Is.gb gbVar = new Is.gb("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jK = gbVar.gb(10000L, timeUnit).pFY(10000L, timeUnit).ax(10000L, timeUnit).gb();
        }
        return jK;
    }

    public static boolean jK() {
        return gb;
    }

    public static String pFY() {
        if (TextUtils.isEmpty(ax)) {
            try {
                File file = new File(gb().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                ax = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return ax;
    }

    public static void gb(boolean z) {
        gq = z;
    }

    public static void gb(Is is) {
        jK = is;
    }

    public static void gb(int i) {
        cHk = i;
    }
}
