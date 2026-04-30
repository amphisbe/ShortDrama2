package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.d2.a;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Rct {
    private static String ax;
    private static String gb;
    private static boolean gq;
    private static String pFY;

    public static String gb(Context context) {
        if (!TextUtils.isEmpty(gb)) {
            return gb;
        }
        cHk(context);
        return gb;
    }

    public static String pFY(Context context) {
        if (pFY == null && !gq) {
            synchronized (Rct.class) {
                try {
                    if (!gq) {
                        jK(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    public static String ax(Context context) {
        if (TextUtils.isEmpty(ax) && !gq) {
            synchronized (Rct.class) {
                try {
                    if (!gq) {
                        jK(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ax;
    }

    private static Context gq(Context context) {
        return context == null ? ZMn.gb() : context;
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_WIFI_STATE"})
    private static void jK(Context context) {
        if (gq || gq(context) == null) {
            return;
        }
        pFY = String.valueOf(Build.TIME);
        ax = ax.gb().pFY("uuid", (String) null);
        gq = true;
    }

    private static void cHk(Context context) {
        if (gq(context) != null) {
            String strPFY = ax.gb().pFY("abcd", (String) null);
            if (!TextUtils.isEmpty(strPFY)) {
                try {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
                    int iOptInt = jSONObjectJsonObjectInit.optInt("cypher", -1);
                    String strOptString = jSONObjectJsonObjectInit.optString("message");
                    if (iOptInt == 3) {
                        String strAx = com.bytedance.sdk.component.utils.gb.ax(strOptString);
                        if (!TextUtils.isEmpty(strAx)) {
                            gb = PangleNetworkBridge.jsonObjectInit(strAx).optString("abcd");
                            gb();
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void gb(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(gb)) {
                gb = str;
            }
            gb();
        }
        if (TextUtils.isEmpty(gb)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.LQ.ax.pFY(gb);
        Is.gb(gb);
    }

    public static String pFY() {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = LocaleList.getDefault().get(0);
            } else {
                locale = Locale.getDefault();
            }
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !a.S.equals(language)) {
                return language;
            }
            String string = locale.toString();
            if (locale.toString().length() >= 5) {
                string = string.substring(0, 5);
            }
            if (Locale.SIMPLIFIED_CHINESE.toString().equals(string)) {
                return a.S;
            }
            return "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void gb() {
        if (TextUtils.isEmpty(gb)) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("update_did") { // from class: com.bytedance.sdk.openadsdk.core.Rct.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("time", SystemClock.elapsedRealtime());
                    jSONObject.put("abcd", Rct.gb);
                    ax.gb().gb("abcd", com.bytedance.sdk.component.utils.gb.gb(jSONObject).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }
}
