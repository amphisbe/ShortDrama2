package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.thinkup.core.oo.m0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class rpe {
    private static int cHk = Integer.MAX_VALUE;
    public static boolean gb;
    private static String jK;
    public static boolean pFY;
    private static final CharSequence ax = "amigo";
    private static final CharSequence gq = "funtouch";
    private static final ConcurrentHashMap<String, String> Czi = new ConcurrentHashMap<>();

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
        if (!TextUtils.isEmpty(jK)) {
            return jK;
        }
        String strGb = com.bytedance.sdk.openadsdk.core.id.gb("sdk_local_rom_info", m0.om);
        jK = strGb;
        if (TextUtils.isEmpty(strGb)) {
            String strED = ED();
            jK = strED;
            com.bytedance.sdk.openadsdk.core.id.gb("sdk_local_rom_info", strED);
        }
        return jK;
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
            String str = (String) rpe.Czi.get(this.gb);
            if (str != null) {
                return str;
            }
            System.currentTimeMillis();
            String strAx = rpe.ax(this.gb);
            System.currentTimeMillis();
            if (strAx != null) {
                rpe.Czi.put(this.gb, strAx);
            }
            return strAx;
        }
    }

    public static boolean Czi() {
        String strGq = gq("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strGq) && strGq.toLowerCase().contains(gq);
    }

    public static boolean Is() {
        return !TextUtils.isEmpty(gq("ro.letv.release.version"));
    }

    public static boolean Ofk() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(ax);
    }

    public static String ZMn() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String ax(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        String line = "";
        Process process = null;
        try {
            try {
                try {
                    Process processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                        try {
                            line = bufferedReader.readLine();
                            processExec.exitValue();
                            bufferedReader.close();
                        } catch (IllegalThreadStateException unused) {
                            process = processExec;
                            try {
                                process.destroy();
                            } catch (Throwable unused2) {
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return line;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                com.bytedance.sdk.component.utils.CJb.gb("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                                return line;
                            } finally {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e) {
                                        com.bytedance.sdk.component.utils.CJb.gb("ToolUtils", "Exception while closing InputStream", e);
                                    }
                                }
                            }
                        }
                    } catch (IllegalThreadStateException unused3) {
                        bufferedReader = null;
                    }
                } catch (IllegalThreadStateException unused4) {
                    bufferedReader = null;
                }
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (IOException e2) {
            com.bytedance.sdk.component.utils.CJb.gb("ToolUtils", "Exception while closing InputStream", e2);
        }
        return line;
    }

    public static String cHk() {
        return gq("ro.vivo.os.build.display.id") + "_" + gq("ro.vivo.product.version");
    }

    public static boolean fw() {
        if (cHk == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strCzi = iwK.Czi("kllk");
            if (TextUtils.isEmpty(str) || !str.toLowerCase().contains(strCzi)) {
                cHk = 0;
            } else {
                cHk = 1;
            }
        }
        return cHk == 1;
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
            return "coloros_" + gq(iwK.Czi("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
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

    private static String ED() {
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
        if (!TextUtils.isEmpty(strLQ)) {
            return strLQ;
        }
        return Build.DISPLAY;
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

    /* JADX WARN: Multi-variable type inference failed */
    private static String gq(String str) {
        String str2;
        String str3 = Czi.get(str);
        if (str3 != null) {
            return str3;
        }
        if (!TextUtils.isEmpty("")) {
            str2 = "";
        } else {
            final com.bytedance.sdk.component.Ofk.Czi czi = new com.bytedance.sdk.component.Ofk.Czi(new gb(str), 5, 2);
            UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("_getSystemPropertyTask") { // from class: com.bytedance.sdk.openadsdk.utils.rpe.1
                @Override // java.lang.Runnable
                public void run() {
                    czi.run();
                }
            });
            str2 = (String) czi.get(1L, TimeUnit.SECONDS);
        }
        return str2 == null ? "" : str2;
    }

    public static boolean gb(String str) {
        if (TextUtils.isEmpty(str)) {
            str = pn();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || CJb();
    }
}
