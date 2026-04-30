package com.bytedance.sdk.openadsdk.mediation.Is;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.smartdigimkt.b0.a;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LQ {
    public static int ax(Context context) {
        if (pFY(context)) {
            return 3;
        }
        return gb(context) ? 2 : 1;
    }

    public static boolean gb(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static JSONObject gq(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uuid", fw.ax(context));
            jSONObject.put("ssid", fw.jK(context));
            jSONObject.put("imsi", fw.gq(context));
            StringBuilder sb = new StringBuilder();
            sb.append(SystemClock.elapsedRealtime());
            jSONObject.put("power_on_time", sb.toString());
            jSONObject.put("rom_version", eo.gb());
            jSONObject.put("sys_compiling_time", fw.pFY(context));
            jSONObject.put("type", ax(context));
            jSONObject.put("os", 1);
            jSONObject.put(a.h1, Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("conn_type", CJb.pFY(context));
            jSONObject.put("screen_width", com.bytedance.sdk.openadsdk.mediation.pFY.Czi.pFY(context));
            jSONObject.put("screen_height", com.bytedance.sdk.openadsdk.mediation.pFY.Czi.ax(context));
            jSONObject.put("gaid", ax.gb().pFY());
            jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static boolean pFY(Context context) {
        return (context.getResources().getConfiguration().uiMode & 15) == 4;
    }

    private static String Ofk() {
        StringBuilder sb = new StringBuilder();
        try {
            if (eo.jK()) {
                sb.append("MIUI-");
            } else if (eo.pFY()) {
                sb.append("FLYME-");
            } else {
                String strPn = eo.pn();
                if (eo.gb(strPn)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strPn)) {
                    sb.append(strPn);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public static String gb() {
        String strConcat;
        try {
            strConcat = System.getProperty("http.agent");
        } catch (Exception unused) {
            strConcat = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (strConcat == null) {
            return "";
        }
        int iLastIndexOf = strConcat.lastIndexOf(";");
        if (iLastIndexOf != -1 && strConcat.length() > iLastIndexOf) {
            int i = iLastIndexOf + 1;
            String strSubstring = strConcat.substring(0, i);
            strConcat = strSubstring.concat(" " + Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry() + ";").concat(strConcat.substring(i));
        }
        int length = strConcat.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strConcat.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static JSONObject jK() {
        JSONObject jSONObject = new JSONObject();
        Context contextGb = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
        try {
            jSONObject.put("device_id", fw.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()));
            jSONObject.put("user_unique_id", fw.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()) != null ? fw.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()) : UUID.randomUUID().toString());
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("os", "Android");
            jSONObject.put(a.h1, Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("resolution", com.bytedance.sdk.openadsdk.mediation.pFY.Czi.ax(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()) + "x" + com.bytedance.sdk.openadsdk.mediation.pFY.Czi.pFY(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()));
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("timezone", Czi());
            jSONObject.put("access", com.bytedance.sdk.openadsdk.mediation.Ofk.gq.ax(contextGb));
            jSONObject.put("aid", "428708");
            jSONObject.put("display_name", gq.pFY());
            jSONObject.put("app_version", gq.gb());
            jSONObject.put("package", OR.gb());
            jSONObject.put("region", Locale.getDefault().getCountry());
            jSONObject.put("tz_name", Calendar.getInstance().getTimeZone().getID());
            jSONObject.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
            jSONObject.put("rom", Ofk());
            String str = Build.MANUFACTURER;
            jSONObject.put("device_manufacturer", str);
            ArrayList<String> arrayListGb = jK.gb(contextGb, "MD5");
            if (arrayListGb != null && !arrayListGb.isEmpty()) {
                jSONObject.put("sig_hash", str);
            }
            jSONObject.put("display_density", gb(com.bytedance.sdk.openadsdk.mediation.pFY.Czi.gq(contextGb)));
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("density_dpi", com.bytedance.sdk.openadsdk.mediation.pFY.Czi.gq(contextGb));
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("version_code", OR.pFY());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("gaid", ax.gb().pFY());
            jSONObject2.put("applog_did", fw.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()));
            jSONObject2.put("publisher_did", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ED());
            jSONObject.put("custom", jSONObject2);
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY.gb("getUploadEventV3Header", "exception: " + e.toString());
            return jSONObject;
        }
    }

    public static boolean pFY() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    private static int Czi() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static long ax() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            long j = Long.parseLong(bufferedReader.readLine().split("\\s+")[1]);
            bufferedReader.close();
            return j * 1024;
        } catch (IOException unused) {
            return -1L;
        }
    }

    public static String cHk() {
        String languageTag = Locale.getDefault().toLanguageTag();
        if (!TextUtils.isEmpty(languageTag)) {
            return languageTag;
        }
        return "";
    }

    private static String gb(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i == 480) {
            return "xxhdpi";
        }
        if (i != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }

    public static long gq() {
        if (!pFY()) {
            return -1L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
    }
}
