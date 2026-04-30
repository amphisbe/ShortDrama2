package com.bytedance.sdk.openadsdk.multipro.gq;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.pFY;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq {
    private static boolean gb() {
        return ZMn.gb() == null;
    }

    private static String pFY(String str) {
        return TextUtils.isEmpty(str) ? "tt_sp" : str;
    }

    public static void gb(String str, String str2, Boolean bool) {
        if (gb()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb.gb(pFY(str), str2, bool);
        } else {
            gb(pFY(str), str2, bool);
        }
    }

    public static String pFY(String str, String str2, String str3) {
        if (gb()) {
            return str3;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            return gb.pFY(pFY(str), str2, str3);
        }
        return gb.gb(ZMn.gb(), pFY(str), str2, str3);
    }

    public static void gb(String str, String str2, Long l) {
        if (gb()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb.gb(pFY(str), str2, l);
        } else {
            gb(pFY(str), str2, l);
        }
    }

    public static void gb(String str, String str2, String str3) {
        if (gb()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb.gb(pFY(str), str2, str3);
        } else {
            gb(pFY(str), str2, str3);
        }
    }

    public static void gb(String str, String str2, Integer num) {
        if (gb()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb.gb(pFY(str), str2, num);
        } else {
            gb(pFY(str), str2, num);
        }
    }

    public static int gb(String str, String str2, int i) {
        if (gb()) {
            return i;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            return gb.gb(pFY(str), str2, i);
        }
        return gb.gb(ZMn.gb(), pFY(str), str2, i);
    }

    public static boolean gb(String str, String str2, boolean z) {
        if (gb()) {
            return z;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            return gb.gb(pFY(str), str2, z);
        }
        return gb.gb(ZMn.gb(), pFY(str), str2, z);
    }

    public static long gb(String str, String str2, long j) {
        if (gb()) {
            return j;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            return gb.gb(pFY(str), str2, j);
        }
        return gb.gb(ZMn.gb(), pFY(str), str2, j);
    }

    public static void gb(String str, String str2) {
        if (gb()) {
            return;
        }
        try {
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                gb.pFY(pFY(str), str2);
            } else {
                pFY.pFY(ZMn.gb(), pFY(str), str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void gb(String str) {
        if (gb()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb.gb(pFY(str));
        } else {
            pFY.pFY(ZMn.gb(), pFY(str));
        }
    }

    private static <T> void gb(String str, String str2, T t) {
        String strGb = gb.gb(str, str2);
        if (id.Czi(strGb)) {
            pFY.ax axVarPFY = com.bytedance.sdk.component.pFY.gb(ZMn.gb(), pFY(strGb)).pFY();
            pFY.gb(axVarPFY, str2, (Object) t);
            axVarPFY.apply();
        } else {
            SharedPreferences sharedPreferencesGb = pFY.gb(ZMn.gb(), pFY(strGb));
            if (sharedPreferencesGb == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesGb.edit();
            pFY.gb(editorEdit, str2, t);
            editorEdit.apply();
        }
    }
}
