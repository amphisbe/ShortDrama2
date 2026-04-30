package com.bytedance.sdk.openadsdk.multipro.gq;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.gb.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import java.util.HashSet;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    public static HashSet<String> gb = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.multipro.gq.gb.1
        {
            add("app_id");
            add("tt_gdpr");
            add("extra_data");
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    public static boolean gb() {
        return ZMn.gb() != null;
    }

    private static cHk pFY() {
        try {
            if (gb()) {
                return com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static synchronized void gb(String str, String str2, Boolean bool) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    pFY.gb(ax(), str, str2, bool);
                    return;
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    Uri uri = Uri.parse(gq() + "boolean/" + str2 + pFY(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", bool);
                    chkPFY.gb(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static String gq() {
        return com.bytedance.sdk.openadsdk.multipro.gq.pFY + "/t_sp/";
    }

    private static Context ax() {
        return ZMn.gb();
    }

    private static String pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "?sp_file_name=".concat(String.valueOf(str));
    }

    public static String pFY(String str, String str2, String str3) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    return gb(ax(), str, str2, str3);
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    String strGb = chkPFY.gb(Uri.parse(gq() + "string/" + str2 + pFY(str)));
                    if (strGb != null && !strGb.equals(AbstractJsonLexerKt.NULL)) {
                        return strGb;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return str3;
    }

    public static void pFY(String str, String str2) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    pFY.pFY(ax(), str, str2);
                    return;
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    chkPFY.gb(Uri.parse(gq() + "long/" + str2 + pFY(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void gb(String str, String str2, String str3) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    pFY.gb(ax(), str, str2, str3);
                    return;
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    Uri uri = Uri.parse(gq() + "string/" + str2 + pFY(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", str3);
                    chkPFY.gb(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void gb(String str, String str2, Integer num) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    pFY.gb(ax(), str, str2, num);
                    return;
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    Uri uri = Uri.parse(gq() + "int/" + str2 + pFY(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", num);
                    chkPFY.gb(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void gb(String str, String str2, Long l) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    pFY.gb(ax(), str, str2, l);
                    return;
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    Uri uri = Uri.parse(gq() + "long/" + str2 + pFY(str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", l);
                    chkPFY.gb(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String gb(Context context, String str, String str2, String str3) {
        String strGb = gb(str, str2);
        if (id.Czi(strGb)) {
            return com.bytedance.sdk.component.pFY.gb(context, strGb).gb(str2, str3);
        }
        SharedPreferences sharedPreferencesGb = pFY.gb(context, strGb);
        return sharedPreferencesGb == null ? str3 : sharedPreferencesGb.getString(str2, str3);
    }

    public static String gb(String str, String str2) {
        return gb.contains(str2) ? "pag_sp_bad_par" : str;
    }

    public static int gb(String str, String str2, int i) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    return gb(ax(), str, str2, i);
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    String strGb = chkPFY.gb(Uri.parse(gq() + "int/" + str2 + pFY(str)));
                    if (strGb != null && !strGb.equals(AbstractJsonLexerKt.NULL)) {
                        return Integer.parseInt(strGb);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return i;
    }

    public static int gb(Context context, String str, String str2, int i) {
        String strGb = gb(str, str2);
        if (id.Czi(strGb)) {
            return com.bytedance.sdk.component.pFY.gb(context, strGb).gb(str2, i);
        }
        SharedPreferences sharedPreferencesGb = pFY.gb(context, strGb);
        return sharedPreferencesGb == null ? i : sharedPreferencesGb.getInt(str2, i);
    }

    public static float gb(Context context, String str, String str2, float f) {
        String strGb = gb(str, str2);
        if (id.Czi(strGb)) {
            return com.bytedance.sdk.component.pFY.gb(context, strGb).gb(str2, f);
        }
        SharedPreferences sharedPreferencesGb = pFY.gb(context, strGb);
        return sharedPreferencesGb == null ? f : sharedPreferencesGb.getFloat(str2, f);
    }

    public static boolean gb(String str, String str2, boolean z) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    return gb(ax(), str, str2, z);
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    String strGb = chkPFY.gb(Uri.parse(gq() + "boolean/" + str2 + pFY(str)));
                    if (strGb != null && !strGb.equals(AbstractJsonLexerKt.NULL)) {
                        return Boolean.parseBoolean(strGb);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    public static boolean gb(Context context, String str, String str2, boolean z) {
        String strGb = gb(str, str2);
        if (id.Czi(strGb)) {
            return com.bytedance.sdk.component.pFY.gb(context, strGb).gb(str2, z);
        }
        SharedPreferences sharedPreferencesGb = pFY.gb(context, strGb);
        return sharedPreferencesGb == null ? z : sharedPreferencesGb.getBoolean(str2, z);
    }

    public static long gb(String str, String str2, long j) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    return gb(ax(), str, str2, j);
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    String strGb = chkPFY.gb(Uri.parse(gq() + "long/" + str2 + pFY(str)));
                    if (strGb != null && !strGb.equals(AbstractJsonLexerKt.NULL)) {
                        return Long.parseLong(strGb);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return j;
    }

    public static long gb(Context context, String str, String str2, long j) {
        String strGb = gb(str, str2);
        if (id.Czi(strGb)) {
            return com.bytedance.sdk.component.pFY.gb(context, strGb).gb(str2, j);
        }
        SharedPreferences sharedPreferencesGb = pFY.gb(context, strGb);
        return sharedPreferencesGb == null ? j : sharedPreferencesGb.getLong(str2, j);
    }

    public static void gb(String str) {
        if (gb()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    pFY.pFY(ax(), str);
                    return;
                }
                cHk chkPFY = pFY();
                if (chkPFY != null) {
                    chkPFY.gb(Uri.parse(gq() + "clean" + pFY(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
