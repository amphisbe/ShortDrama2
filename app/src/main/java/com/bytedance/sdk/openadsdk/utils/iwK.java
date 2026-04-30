package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iwK {
    private static final byte[] Db;
    private static final HashSet<String> Is;
    private static final byte[] Rct;
    public static Integer gb;
    private static String kf;
    private static String pn;
    private static final ExecutorService pFY = Executors.newSingleThreadExecutor();
    private static volatile boolean ax = false;
    private static final AtomicInteger gq = new AtomicInteger(0);
    private static volatile String jK = "";
    private static final ReentrantLock cHk = new ReentrantLock();
    private static String Czi = null;
    private static String Ofk = null;
    private static String id = null;
    private static final HashSet<String> LQ = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.iwK$2, reason: invalid class name */
    public static class AnonymousClass2 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(iwK.jK)) {
                    com.bytedance.sdk.component.id.cHk chk = new com.bytedance.sdk.component.id.cHk(com.bytedance.sdk.openadsdk.core.ZMn.gb());
                    chk.setWebViewClient(new cHk.gb());
                    String unused = iwK.jK = chk.getUserAgentString();
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "", e);
            } catch (NoClassDefFoundError e2) {
                com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "", e2);
            }
        }
    }

    public static class ax {
        private static final int gb;

        static {
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod start status = 0");
            int i = 2;
            try {
                int i2 = RecyclerView.ViewHolder.f24513IL1Iii;
                if (RecyclerView.ViewHolder.class.getDeclaredMethod("getBindingAdapterPosition", null) != null) {
                    i = 0;
                }
            } catch (ClassNotFoundException unused) {
                i = 1;
            } catch (NoSuchMethodException unused2) {
            }
            gb = i;
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "init hasBindingAdapterPositionMethod end status = ".concat(String.valueOf(i)));
        }
    }

    public static class gb implements Callable<String> {
        private final int gb;

        private synchronized String ax() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.iwK.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = iwK.vA();
                    String str = strArr[0];
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", e.getMessage());
            }
            return strArr[0];
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public synchronized String call() throws Exception {
            String strPFY;
            try {
                strPFY = "unKnow";
                int i = this.gb;
                if (i == 1) {
                    strPFY = ax();
                } else if (i == 2) {
                    strPFY = pFY();
                }
            } catch (Throwable th) {
                throw th;
            }
            return strPFY;
        }

        private String pFY() {
            String property;
            Throwable th;
            try {
                property = System.getProperty("http.agent");
                if (property != null) {
                    try {
                        if (!"unKnow".equals(property)) {
                            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                                com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_ua_data", "android_system_ua", property);
                                return property;
                            }
                            com.bytedance.sdk.openadsdk.core.ax.gb().gb("android_system_ua", property);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        com.bytedance.sdk.component.utils.CJb.ax("getUA", "e:" + th.getMessage());
                        return property;
                    }
                }
                return property;
            } catch (Throwable th3) {
                property = "unKnow";
                th = th3;
            }
        }

        public gb(int i) {
            this.gb = i;
        }
    }

    public static int Czi(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 4) {
            return 1;
        }
        if (i == 5) {
            return 4;
        }
        if (i != 6) {
            return i;
        }
        return 5;
    }

    public static String LQ() {
        return com.bytedance.sdk.openadsdk.core.ax.gb().pFY("total_memory", "0");
    }

    public static synchronized String Ofk() {
        try {
            if (TextUtils.isEmpty(id) && com.bytedance.sdk.openadsdk.core.ZMn.gb() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.ZMn.gb().getPackageManager().getPackageInfo(cHk(), 0);
                    Ofk = String.valueOf(packageInfo.versionCode);
                    id = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "ToolUtils getVersionName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return id;
    }

    public static long Rct() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static boolean ZMn() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String ax(int i) {
        return i != 1 ? i != 2 ? (i == 3 || i == 4) ? "open_ad" : i != 7 ? i != 8 ? "embeded_ad" : "fullscreen_interstitial_ad" : "rewarded_video" : "interaction" : "banner_ad";
    }

    public static boolean cHk(int i) {
        return i == 6;
    }

    public static void gb(@NonNull com.bytedance.sdk.openadsdk.core.model.bwT bwt, @NonNull View view) {
    }

    public static boolean gq(int i) {
        return i == 4;
    }

    public static String id() {
        try {
            ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.ZMn.gb().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            if (j > 0) {
                return String.valueOf(j / 1024);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean jK(int i) {
        return i == 5;
    }

    public static boolean pFY(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                com.bytedance.sdk.component.utils.pFY.gb(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static class pFY {
        public final ComponentName gb;
        public final int pFY;

        public pFY(ComponentName componentName, int i) {
            this.gb = componentName;
            this.pFY = i;
        }
    }

    public static synchronized String Czi() {
        try {
            if (TextUtils.isEmpty(Ofk) && com.bytedance.sdk.openadsdk.core.ZMn.gb() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.ZMn.gb().getPackageManager().getPackageInfo(cHk(), 0);
                    Ofk = String.valueOf(packageInfo.versionCode);
                    id = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "ToolUtils getVersionCode throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return Ofk;
    }

    public static String ED() {
        return "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/renderer/package_tx.json";
    }

    public static String Is() {
        return ax("MemTotal");
    }

    public static void LQ(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        com.bytedance.sdk.component.utils.CJb.ax("You should use method '" + str + "' on the asynchronous thread,it may cause anr, please check.", new Object[0]);
    }

    public static String OR() {
        String str = kf;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(Db);
        kf = str2;
        return str2;
    }

    private static boolean UF() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static synchronized String cHk() {
        Context contextGb;
        try {
            if (TextUtils.isEmpty(Czi) && (contextGb = com.bytedance.sdk.openadsdk.core.ZMn.gb()) != null) {
                try {
                    Czi = contextGb.getPackageName();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "ToolUtils getPackageName throws exception :", th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return Czi;
    }

    public static String eo() {
        return String.format("https://%s", "log.byteoversea.com/service/2/app_log_test/");
    }

    public static boolean gq(Context context) {
        return false;
    }

    public static String ixo() {
        String str = pn;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = new String(Rct);
        pn = str2;
        return str2;
    }

    public static String jK() {
        return lw.gb();
    }

    public static boolean rpe() {
        return gq.get() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String vA() {
        try {
            WebView webView = new WebView(com.bytedance.sdk.openadsdk.core.ZMn.gb());
            webView.setWebViewClient(new cHk.gb());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_ua_data", "webview_ua", userAgentString);
                    return userAgentString;
                }
                com.bytedance.sdk.openadsdk.core.ax.gb().gb("webview_ua", userAgentString);
            }
            return userAgentString;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        Is = hashSet;
        hashSet.addAll(Arrays.asList("America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"));
        gb = null;
        Rct = new byte[]{108, 111, 97, 100, 105, 110, 103};
        Db = new byte[]{97, 114, 98, 105, 116, 114, 97, 103, 101};
    }

    public static String BPf() {
        String strLm = com.bytedance.sdk.openadsdk.core.ZMn.gq().lm();
        if (TextUtils.isEmpty(strLm)) {
            String strGb = eo.gb();
            if (!TextUtils.isEmpty(strGb)) {
                return d.u + strGb + "/service/2/dual_events/";
            }
            return strLm;
        }
        return strLm;
    }

    public static String CJb() {
        String strHSF = com.bytedance.sdk.openadsdk.core.settings.Db.HSF();
        if (!TextUtils.isEmpty(strHSF)) {
            return strHSF;
        }
        String strOR = com.bytedance.sdk.openadsdk.core.ZMn.gq().OR();
        if (TextUtils.isEmpty(strOR)) {
            return eo.gb();
        }
        return strOR;
    }

    public static long Db() {
        return com.bytedance.sdk.openadsdk.core.ax.gb().pFY("free_internal_storage", 0L).longValue();
    }

    public static int Wm() {
        try {
            String id2 = TimeZone.getDefault().getID();
            if (LQ.contains(id2)) {
                return 2;
            }
            if (id2 != null && id2.startsWith("Asia/")) {
                return 2;
            }
            if (id2 != null && id2.startsWith("Europe/")) {
                return 4;
            }
            if (id2 != null && id2.startsWith("America/")) {
                if (!Is.contains(id2)) {
                    return 5;
                }
                return 3;
            }
            return 3;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", th.toString());
            return 0;
        }
    }

    public static int YM() {
        return com.bytedance.sdk.openadsdk.core.ax.gb().pFY("is_root", -1);
    }

    public static String bwT() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    public static String fw() {
        String strIxo = com.bytedance.sdk.openadsdk.core.ZMn.gq().ixo();
        if (TextUtils.isEmpty(strIxo)) {
            return eo.gb();
        }
        return strIxo;
    }

    public static Intent gb(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static String gq() {
        if (!TextUtils.isEmpty(jK)) {
            return jK;
        }
        com.bytedance.sdk.openadsdk.multipro.ax.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb());
        String strGb = com.bytedance.sdk.openadsdk.core.id.gb("sdk_local_web_ua", 86400000L);
        jK = strGb;
        if (TextUtils.isEmpty(strGb)) {
            ReentrantLock reentrantLock = cHk;
            try {
                if (reentrantLock.tryLock()) {
                    try {
                        if (TextUtils.isEmpty(jK)) {
                            jK = WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.ZMn.gb());
                        }
                        com.bytedance.sdk.openadsdk.core.id.gb("sdk_local_web_ua", jK);
                        reentrantLock.unlock();
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "", e);
                    } catch (NoClassDefFoundError e2) {
                        com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "", e2);
                    }
                }
            } finally {
                cHk.unlock();
            }
        }
        return jK;
    }

    public static String jK(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.bytedance.sdk.openadsdk.core.ZMn.gq().pst();
        }
        if (TextUtils.isEmpty(str)) {
            return "https://api16-access-ttp.tiktokpangle.us/service/2/app_log/";
        }
        return !str.startsWith("http") ? d.u.concat(str) : str;
    }

    public static long kf() {
        try {
            if (UF()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            }
            return 0L;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", th.getMessage());
            return 0L;
        }
    }

    public static String lK() {
        int i = -lw();
        if (i >= 0) {
            return "Etc/GMT+".concat(String.valueOf(i));
        }
        return "Etc/GMT".concat(String.valueOf(i));
    }

    public static int lw() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static long pn() {
        return com.bytedance.sdk.openadsdk.core.ax.gb().pFY("total_sdcard_storage", 0L).longValue();
    }

    public static int pst() {
        return ax.gb;
    }

    public static int LQ(Context context) {
        List<ResolveInfo> listQueryIntentActivities;
        Integer num = gb;
        if (num != null) {
            return num.intValue();
        }
        if (context == null || (listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com")), 0)) == null) {
            return 0;
        }
        int size = listQueryIntentActivities.size();
        gb = Integer.valueOf(size);
        return size;
    }

    private static String Rct(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("aid", "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", Czi()).toString();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", e.getMessage());
            return str;
        }
    }

    public static void ax() {
        com.bytedance.sdk.openadsdk.kf.ax.gb("recycle_version_not_valid", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.utils.iwK.1
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("method_exist", iwK.pst());
                return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("recycle_version_not_valid").pFY(jSONObject.toString());
            }
        });
    }

    public static boolean cHk(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean id(String str) {
        if (com.bytedance.sdk.openadsdk.core.pn.jK()) {
            return true;
        }
        com.bytedance.sdk.component.utils.CJb.ax("You must use method '" + str + "' after initialization, please check.", new Object[0]);
        return false;
    }

    public static String pFY(int i) {
        if (i == 1) {
            return "embeded_ad_landingpage";
        }
        if (i == 2) {
            return "banner_ad_landingpage";
        }
        if (i == 3) {
            return "interaction_landingpage";
        }
        if (i == 4) {
            return "splash_ad_landingpage";
        }
        if (i == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i != 7) {
            return "unknow";
        }
        return "rewarded_video_landingpage";
    }

    public static String ax(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String line;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", th.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } finally {
                        }
                    }
                } while (!line.contains(str));
                if (line == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused4) {
                    }
                    return null;
                }
                String str2 = line.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused5) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused6) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static boolean jK(Context context) {
        if (context == null) {
            return false;
        }
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    @NonNull
    public static pFY gb(Context context, Intent intent) {
        return new pFY(null, 0);
    }

    public static void id(Context context) {
        try {
            AtomicInteger atomicInteger = gq;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            boolean zIsEnabled = accessibilityManager.isEnabled();
            boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (zIsEnabled && zIsTouchExplorationEnabled) {
                atomicInteger.set(1);
                com.bytedance.sdk.openadsdk.kf.ax.gb().ax();
            } else {
                atomicInteger.set(2);
            }
        } catch (Exception unused) {
            gq.set(2);
        }
    }

    public static void Ofk(final String str) {
        com.bytedance.sdk.openadsdk.kf.ax.gb();
        com.bytedance.sdk.openadsdk.kf.ax.gb("reportMultiLog", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.utils.iwK.3
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                if (!iwK.ax && com.bytedance.sdk.openadsdk.core.ZMn.gq().td()) {
                    boolean unused = iwK.ax = true;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error", str);
                    return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("reportMultiLog").pFY(jSONObject.toString());
                }
                return null;
            }
        });
    }

    public static int cHk(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", th.getMessage());
            return -1;
        }
    }

    public static boolean gb() {
        return (com.bytedance.sdk.openadsdk.core.kf.gb() == null || com.bytedance.sdk.openadsdk.core.kf.gb().gq()) ? false : true;
    }

    public static String Czi(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    public static int Ofk(Context context) {
        return Czi(com.bytedance.sdk.component.utils.lK.gb(context, 0L));
    }

    public static String gb(int i) {
        if (i == 1) {
            return "embeded_ad";
        }
        if (i == 2) {
            return "banner_ad";
        }
        if (i == 3) {
            return "interaction";
        }
        if (i == 4) {
            return "open_ad";
        }
        if (i == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i != 7) {
            return null;
        }
        return "rewarded_video";
    }

    public static boolean Ofk(int i) {
        if (i <= 0) {
            return false;
        }
        return i >= 100 || new Random(System.currentTimeMillis()).nextInt(100) + 1 <= i;
    }

    public static int pFY(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (bwt == null) {
            return -1;
        }
        int iAzh = bwt.azh();
        int i = 1;
        if (iAzh == 1) {
            return 2;
        }
        if (iAzh == 3) {
            return 4;
        }
        if (iAzh != 5) {
            i = 7;
            if (iAzh != 7) {
                return iAzh != 8 ? -1 : 5;
            }
        }
        return i;
    }

    public static String pFY() {
        String str = "unKnow";
        com.bytedance.sdk.openadsdk.multipro.ax.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb());
        try {
            String strPFY = com.bytedance.sdk.openadsdk.multipro.pFY.ax() ? com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("sp_multi_ua_data", "android_system_ua", "unKnow") : com.bytedance.sdk.openadsdk.core.ax.gb().pFY("android_system_ua", "unKnow");
            if (strPFY != null && !"unKnow".equals(strPFY)) {
                return strPFY;
            }
            FutureTask futureTask = new FutureTask(new gb(2));
            pFY.execute(futureTask);
            str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
        }
        com.bytedance.sdk.component.utils.CJb.ax("getUA", " getAndroidSystemUA userAgent".concat(String.valueOf(str)));
        return str;
    }

    public static long Czi(Context context) {
        int i = -1;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                i = context.getApplicationInfo().minSdkVersion;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", th.getMessage());
        }
        return i;
    }

    public static String gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (bwt == null) {
            return null;
        }
        try {
            return ax(bwt.azh());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String gq(String str) {
        return gb(str, false, false);
    }

    public static int gb(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return 2;
            case "rewarded_video":
                return 7;
            case "open_ad":
            case "cache_splash_ad":
                return 4;
            case "fullscreen_interstitial_ad":
                return 5;
            case "interaction":
                return 3;
            default:
                return 1;
        }
    }

    public static boolean gq(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        return bwt != null && bwt.Kq() == 3 && bwt.HSF() && (bwt.AHb() == 4 || bwt.AHb() == 5);
    }

    public static String gb(Context context) {
        String strPFY = com.bytedance.sdk.openadsdk.core.ax.gb().pFY("total_memory", (String) null);
        if (strPFY != null && pFY(strPFY) > 0) {
            return strPFY;
        }
        String strAx = ax("MemTotal");
        if (pFY(strAx) <= 0) {
            strAx = id();
        }
        com.bytedance.sdk.openadsdk.core.ax.gb().gb("total_memory", strAx);
        return strAx;
    }

    public static String ax(@NonNull Context context) {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = context.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", e.toString());
            return "";
        }
    }

    public static long pFY(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String gb(@NonNull String str, boolean z, boolean z2) {
        String strFw;
        if (str != null && !str.startsWith("/")) {
            str = "/".concat(str);
        }
        if (z2) {
            strFw = CJb();
        } else {
            strFw = fw();
        }
        if (TextUtils.isEmpty(strFw)) {
            strFw = "api16-access-ttp.tiktokpangle.us";
        }
        String strGb = d.u + strFw + str;
        if (vA.gb() && !z) {
            strGb = vA.gb(strGb);
        }
        return z ? Rct(strGb) : strGb;
    }

    public static long pFY(Context context) {
        return com.bytedance.sdk.openadsdk.core.ax.gb().pFY("total_internal_storage", 0L).longValue();
    }

    public static boolean ax(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (bwt == null) {
            return true;
        }
        int iPFY = com.bytedance.sdk.openadsdk.core.ZMn.gq().pFY(bwt.ItR());
        int iAx = com.bytedance.sdk.component.utils.fw.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb());
        if (iPFY == 1) {
            return gq(iAx);
        }
        if (iPFY == 2) {
            return jK(iAx) || gq(iAx) || cHk(iAx);
        }
        if (iPFY != 3) {
            return iPFY != 5 || gq(iAx) || cHk(iAx);
        }
        return false;
    }

    public static JSONObject gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, long j, com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
        if (bwt == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("creative_id", bwt.yP());
            jSONObject.put("buffers_time", j);
            com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = bwt.hZZ();
            if (pfyHZZ != null) {
                jSONObject.put("video_size", pfyHZZ.jK());
                jSONObject.put("video_resolution", pfyHZZ.id());
            }
            gb(jSONObject, gbVar);
            return jSONObject;
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.ToolUtils", "getVideoAction json error", e);
            return jSONObject;
        }
    }

    private static void gb(JSONObject jSONObject, com.bykv.vk.openvk.gb.gb.gb.gb gbVar) {
        if (jSONObject.has("video_resolution") || gbVar == null) {
            return;
        }
        try {
            jSONObject.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(gbVar.gq()), Integer.valueOf(gbVar.jK())));
        } catch (Throwable unused) {
        }
    }

    public static void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str) {
        if (bwt != null) {
            try {
                String strZC = bwt.zC();
                if (TextUtils.isEmpty(strZC) && bwt.FB() != null && bwt.FB().ax() == 1 && !TextUtils.isEmpty(bwt.FB().pFY())) {
                    strZC = bwt.FB().pFY();
                }
                String str2 = strZC;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.UF.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), str2, bwt, gb(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    public static void gb(String str, String str2, Context context) {
        int i;
        if (TextUtils.isEmpty(str2) || !jK(context)) {
            return;
        }
        int length = str2.length();
        int i2 = 1;
        if (length % 3572 == 0) {
            i = length / 3572;
        } else {
            i = (length / 3572) + 1;
        }
        int i3 = 3572;
        int i4 = 0;
        while (i2 <= i) {
            if (i3 < length) {
                str2.substring(i4, i3);
                i2++;
                i4 = i3;
                i3 += 3572;
            } else {
                str2.substring(i4);
                return;
            }
        }
    }

    public static void gb(StringBuilder sb, String str, String str2) {
        int iIndexOf;
        if (sb == null || TextUtils.isEmpty(str) || (iIndexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(iIndexOf, str.length() + iIndexOf, str2);
    }

    public static com.bytedance.sdk.openadsdk.common.gq gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, com.bytedance.sdk.component.id.cHk chk, Context context, String str) {
        int iAHb = bwt.AHb();
        if (!bwt.HSF()) {
            return null;
        }
        if (iAHb != 1 && iAHb != 3) {
            return null;
        }
        chk.gb(true, (View) new com.bytedance.sdk.openadsdk.common.ax(context));
        return new com.bytedance.sdk.openadsdk.common.gq(bwt, chk, str, false);
    }

    public static void gb(JSONObject jSONObject) {
        int iIntValue;
        try {
            Pair<String, Long> pairGq = com.bytedance.sdk.openadsdk.core.id.gq("oem_store");
            int i = -1;
            if (pairGq != null && ((iIntValue = Integer.valueOf((String) pairGq.first).intValue()) != -2 || System.currentTimeMillis() - ((Long) pairGq.second).longValue() < com.bytedance.sdk.openadsdk.eo.gb.gb("oem_store_state_time", 259200000))) {
                i = iIntValue;
            }
            jSONObject.put("oem_store", i);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", th.getMessage());
        }
    }

    public static void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, com.bytedance.sdk.component.id.cHk chk) {
        gb(bwt, chk, false);
    }

    public static void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, com.bytedance.sdk.component.id.cHk chk, boolean z) {
        com.bytedance.sdk.component.id.cHk chk2;
        com.bytedance.sdk.openadsdk.core.model.Ofk ofkCJb;
        List<Integer> list;
        if (bwt == null || chk == null) {
            return;
        }
        int iAHb = bwt.AHb();
        if (!bwt.HSF() || (!(iAHb == 2 || iAHb == 3 || iAHb == 5) || (ofkCJb = bwt.CJb()) == null)) {
            chk2 = chk;
        } else {
            List<Integer> listJK = ofkCJb.jK();
            ArrayList arrayList = new ArrayList();
            if (z) {
                for (int i = 0; i < listJK.size(); i++) {
                    arrayList.add(Integer.valueOf(listJK.get(i).intValue() - 1));
                }
                list = arrayList;
            } else {
                list = listJK;
            }
            chk2 = chk;
            chk2.gb(true, ofkCJb.ax(), ofkCJb.gq(), list, ofkCJb.cHk(), ofkCJb.pFY());
        }
        int iHW = bwt.HW();
        long jDJV = bwt.dJV();
        if ((iHW == 1 || iHW == 2) && jDJV > 0) {
            chk2.gb(iHW, jDJV);
        }
    }

    public static int gb(WebView webView) {
        if (webView == null) {
            return -1;
        }
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
            int size = webBackForwardListCopyBackForwardList.getSize();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(i);
                if (itemAtIndex != null) {
                    String url = itemAtIndex.getUrl();
                    if (!arrayList.contains(url)) {
                        arrayList.add(url);
                    }
                }
            }
            return arrayList.indexOf(webView.getUrl()) + 1;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.ToolUtils", th.toString());
            return -1;
        }
    }

    public static JSONObject gb(AdSlot adSlot) {
        JSONObject jSONObject = new JSONObject();
        if (adSlot != null) {
            try {
                jSONObject.put("is_sb", !TextUtils.isEmpty(adSlot.getBidAdm()));
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
