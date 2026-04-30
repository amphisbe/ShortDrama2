package com.bytedance.sdk.openadsdk.gq;

import android.app.ActivityManager;
import android.os.Build;
import com.bytedance.sdk.component.utils.CJb;
import java.lang.reflect.Method;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Ofk {
    private static Method ax;
    private static Method gb;
    private static Method gq;
    private static boolean jK;
    private static Class<?> pFY;

    public static JSONObject gb() {
        Method method;
        List list;
        Method method2;
        Method method3;
        int i = Build.VERSION.SDK_INT;
        JSONObject jSONObject = null;
        if (i >= 35 && ax()) {
            pFY();
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.ZMn.gb().getSystemService(ActivityManager.class);
                    if (activityManager != null && (method = gb) != null && (list = (List) method.invoke(activityManager, 1)) != null && !list.isEmpty()) {
                        Object obj = list.get(0);
                        if (i >= 36 && obj != null && (method3 = ax) != null) {
                            jSONObject2.put("start_component", ((Integer) method3.invoke(obj, null)).intValue());
                        }
                        if (obj != null && (method2 = gq) != null) {
                            jSONObject2.put("start_reason", ((Integer) method2.invoke(obj, null)).intValue());
                        }
                    }
                    return jSONObject2;
                } catch (Throwable th) {
                    th = th;
                    jSONObject = jSONObject2;
                    CJb.ax(th.getMessage(), new Object[0]);
                    return jSONObject;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return jSONObject;
    }

    private static void pFY() {
        int i;
        if (jK || (i = Build.VERSION.SDK_INT) < 35) {
            return;
        }
        try {
            if (ax()) {
                gb = ActivityManager.class.getMethod("getHistoricalProcessStartReasons", Integer.TYPE);
                Class<?> cls = Class.forName("android.app.ApplicationStartInfo");
                pFY = cls;
                gq = cls.getMethod("getReason", null);
                if (i >= 36) {
                    ax = pFY.getMethod("getStartComponent", null);
                }
                jK = true;
            }
        } catch (Throwable th) {
            CJb.ax(th.getMessage(), new Object[0]);
        }
    }

    private static boolean ax() {
        return com.bytedance.sdk.openadsdk.eo.gb.gb("s_i_e", 0) == 1;
    }

    static {
        pFY();
    }
}
