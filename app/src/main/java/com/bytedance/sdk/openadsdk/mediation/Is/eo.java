package com.bytedance.sdk.openadsdk.mediation.Is;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class eo {
    private static final CharSequence ax = "sony";
    private static final CharSequence gq = "amigo";
    private static final CharSequence jK = "funtouch";
    private static final ExecutorService cHk = com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb("romutils", 2, new RejectedExecutionHandler() { // from class: com.bytedance.sdk.openadsdk.mediation.Is.eo.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    });
    public static boolean gb = false;
    public static boolean pFY = false;

    public static boolean CJb() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String ax() {
        return gq("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static String gb() {
        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().ax()) {
            return com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().LQ();
        }
        if (kf()) {
            return YM();
        }
        if (jK()) {
            return Rct();
        }
        if (pFY()) {
            return ZMn();
        }
        if (fw()) {
            return BPf();
        }
        String strDb = Db();
        if (!TextUtils.isEmpty(strDb)) {
            return strDb;
        }
        if (Czi()) {
            return cHk();
        }
        if (Ofk()) {
            return id();
        }
        if (gq()) {
            return ax();
        }
        String strLQ = LQ();
        return !TextUtils.isEmpty(strLQ) ? strLQ : Build.DISPLAY;
    }

    public static boolean gq() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static class gb implements Callable<String> {
        private final String gb;

        public gb(String str) {
            this.gb = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strAx = eo.ax(this.gb);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("RomUtils", "property:" + strAx + ",getSystemProperty use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(strAx)) {
                try {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax("RomUtils", "SP-getPropertyFromSP:".concat(String.valueOf(strAx)));
                    ED.gb("pagm_rom_info", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).gb("rom_property_info", strAx);
                } catch (Throwable unused) {
                }
            }
            return strAx;
        }
    }

    public static boolean Czi() {
        String strGq = gq("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strGq) && strGq.toLowerCase().contains(jK);
    }

    public static boolean Is() {
        return !TextUtils.isEmpty(gq("ro.letv.release.version"));
    }

    public static boolean Ofk() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(gq);
    }

    public static String ZMn() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String ax(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        Process processExec;
        String line = "";
        try {
            processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
            bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
        } catch (Throwable th2) {
            bufferedReader = null;
            th = th2;
        }
        try {
            line = bufferedReader.readLine();
            processExec.destroy();
            try {
                bufferedReader.close();
                return line;
            } catch (IOException e) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK("ToolUtils", "Exception while closing InputStream", e);
                return line;
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                return line;
            } finally {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK("ToolUtils", "Exception while closing InputStream", e2);
                    }
                }
            }
        }
    }

    public static String cHk() {
        return gq("ro.vivo.os.build.display.id") + "_" + gq("ro.vivo.product.version");
    }

    private static String eo() {
        try {
            String strPFY = ED.gb("pagm_rom_info", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).pFY("rom_property_info", "");
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("RomUtils", "get Property From SP...=".concat(String.valueOf(strPFY)));
            return strPFY;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean fw() {
        String str = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains("oppo");
    }

    public static String id() {
        return Build.DISPLAY + "_" + gq("ro.gn.sv.version");
    }

    public static boolean jK() {
        if (!pFY) {
            try {
                Class.forName("miui.os.Build");
                gb = true;
                pFY = true;
                return true;
            } catch (Exception unused) {
                pFY = true;
            }
        }
        return gb;
    }

    public static boolean kf() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean pFY() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static String pn() {
        return gq("ro.build.version.emui");
    }

    public static String BPf() {
        if (fw()) {
            return "coloros_" + gq("ro.build.version.opporom") + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String Db() {
        String strPn = pn();
        if (strPn != null && strPn.toLowerCase().contains("emotionui")) {
            return strPn + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String LQ() {
        if (Is()) {
            return "eui_" + gq("ro.letv.release.version") + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String Rct() {
        if (jK()) {
            return "miui_" + gq("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
        }
        return "";
    }

    public static String YM() {
        if (kf()) {
            try {
                return "smartisan_".concat(String.valueOf(gq("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    private static String gq(String str) {
        String strEo;
        try {
            strEo = eo();
            try {
                if (TextUtils.isEmpty(strEo)) {
                    FutureTask futureTask = new FutureTask(new gb(str));
                    cHk.execute(futureTask);
                    strEo = (String) futureTask.get(1L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strEo = "";
        }
        return strEo == null ? "" : strEo;
    }

    public static boolean gb(String str) {
        if (TextUtils.isEmpty(str)) {
            str = pn();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || CJb();
    }
}
