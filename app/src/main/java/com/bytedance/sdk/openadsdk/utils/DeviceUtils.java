package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import androidx.mediarouter.media.MediaRouteProviderProtocol;
import androidx.mediarouter.media.SystemMediaRouteProvider;
import com.bytedance.sdk.openadsdk.core.settings.Rct;
import com.bytedance.sdk.openadsdk.utils.Czi;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.smartdigimkt.b0.a;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class DeviceUtils {
    private static int Db = 0;
    private static int Ofk = 0;
    private static int YM = 0;
    public static String gb = "";
    private static int id;
    private static int kf;
    private static int pn;
    private static volatile long pFY = System.currentTimeMillis();
    private static volatile boolean ax = false;
    private static volatile boolean gq = false;
    private static volatile boolean jK = false;
    private static volatile boolean cHk = true;
    private static long Czi = 0;
    private static String LQ = "";
    private static int Is = 0;
    private static final AtomicBoolean Rct = new AtomicBoolean(false);
    private static AtomicBoolean ZMn = new AtomicBoolean(false);

    public static class AudioInfoReceiver extends BroadcastReceiver {
        static final CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.Rct.Ofk> gb = new CopyOnWriteArrayList<>();

        /* JADX INFO: Access modifiers changed from: private */
        public static void pFY(Context context) {
            if (DeviceUtils.gq || context == null) {
                return;
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(SystemMediaRouteProvider.LegacyImpl.VolumeChangeReceiver.VOLUME_CHANGED_ACTION);
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                context.registerReceiver(new AudioInfoReceiver(), intentFilter, null, com.bytedance.sdk.component.utils.id.gb());
                boolean unused = DeviceUtils.gq = true;
            } catch (Throwable unused2) {
            }
        }

        public static void gb(com.bytedance.sdk.openadsdk.Rct.Ofk ofk) {
            if (ofk != null) {
                CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.Rct.Ofk> copyOnWriteArrayList = gb;
                if (copyOnWriteArrayList.contains(ofk)) {
                    return;
                }
                copyOnWriteArrayList.add(ofk);
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            try {
                if (!SystemMediaRouteProvider.LegacyImpl.VolumeChangeReceiver.VOLUME_CHANGED_ACTION.equals(intent.getAction())) {
                    if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                        int unused = DeviceUtils.kf = intent.getIntExtra("state", 0);
                    }
                } else if (intent.getIntExtra(SystemMediaRouteProvider.LegacyImpl.VolumeChangeReceiver.EXTRA_VOLUME_STREAM_TYPE, -1) == 3) {
                    int unused2 = DeviceUtils.Db = intent.getIntExtra(SystemMediaRouteProvider.LegacyImpl.VolumeChangeReceiver.EXTRA_VOLUME_STREAM_VALUE, 0);
                    if (!gb.isEmpty()) {
                        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.AudioInfoReceiver.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Iterator<com.bytedance.sdk.openadsdk.Rct.Ofk> it = AudioInfoReceiver.gb.iterator();
                                while (it.hasNext()) {
                                    it.next().pFY(DeviceUtils.Db);
                                }
                            }
                        });
                    }
                    if (DeviceUtils.id != 0) {
                        int unused3 = DeviceUtils.pn = (int) ((((double) DeviceUtils.Db) / ((double) DeviceUtils.id)) * 100.0d);
                    }
                }
            } catch (Exception unused4) {
            }
        }

        public static void pFY(com.bytedance.sdk.openadsdk.Rct.Ofk ofk) {
            if (ofk == null) {
                return;
            }
            gb.remove(ofk);
        }
    }

    public static class ax extends com.bytedance.sdk.component.Ofk.Ofk {
        public ax() {
            super("gaid_task");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v4, types: [com.bytedance.sdk.openadsdk.core.ax] */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [int] */
        /* JADX WARN: Type inference failed for: r4v3 */
        @Override // java.lang.Runnable
        public void run() {
            ?? r4;
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.core.ZMn.gb());
                if (advertisingIdInfo != null) {
                    boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                    if (zIsLimitAdTrackingEnabled) {
                        com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(1);
                    }
                    DeviceUtils.pFY(advertisingIdInfo, zIsLimitAdTrackingEnabled);
                    r4 = zIsLimitAdTrackingEnabled;
                } else {
                    r4 = -1;
                }
                if (r4 != -1) {
                    com.bytedance.sdk.openadsdk.core.ax.gb().gb("limit_ad_track", r4);
                }
            } catch (IOException e) {
                com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(2);
                com.bytedance.sdk.component.utils.CJb.gb("TTAD.DeviceUtils", "getLmtTask error : signaling connection to Google Play Services failed.", e);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(2);
                com.bytedance.sdk.component.utils.CJb.ax("TTAD.DeviceUtils", th.getMessage());
            }
        }
    }

    public static class gb extends BroadcastReceiver {
        /* JADX INFO: Access modifiers changed from: private */
        public static void pFY(Context context) {
            int i = Build.VERSION.SDK_INT;
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                intentFilter.addAction("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
                if (i >= 33) {
                    context.registerReceiver(new gb(), intentFilter, 2);
                } else {
                    context.registerReceiver(new gb(), intentFilter);
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || context == null) {
                return;
            }
            if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                DeviceUtils.eo(context);
            } else if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals(intent.getAction())) {
                int unused = DeviceUtils.YM = intent.getIntExtra("state", 0) == 1 ? 1 : 0;
            }
        }

        private gb() {
        }
    }

    public static JSONObject Czi(Context context) {
        return gb(context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int ED(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            String str = Build.MANUFACTURER;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("HUAWEI")) {
                return ((PowerManager) context.getSystemService("power")).isPowerSaveMode() ? 1 : 0;
            }
            return bwT(context);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void Is() {
        com.bytedance.sdk.openadsdk.core.settings.Db.gb(new Rct.gb() { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.Rct.gb
            public void gb() {
                com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(true);
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.Rct.gb
            public void pFY() {
                com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(true);
            }
        });
        Context contextGb = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        if (contextGb != null) {
            com.bytedance.sdk.openadsdk.core.ax.gb().gb("cpu_count", LQ.gb());
            com.bytedance.sdk.openadsdk.core.ax.gb().gb("cpu_max_frequency", LQ.gb(LQ.gb()));
            com.bytedance.sdk.openadsdk.core.ax.gb().gb("cpu_min_frequency", LQ.pFY(LQ.gb()));
            String strIs = iwK.Is();
            if (strIs != null) {
                com.bytedance.sdk.openadsdk.core.ax.gb().gb("total_memory", strIs);
            }
            com.bytedance.sdk.openadsdk.core.ax.gb().gb("total_internal_storage", iwK.Rct());
            com.bytedance.sdk.openadsdk.core.ax.gb().gb("free_internal_storage", com.bytedance.sdk.component.utils.ZMn.gb());
            com.bytedance.sdk.openadsdk.core.ax.gb().gb("total_sdcard_storage", iwK.kf());
            com.bytedance.sdk.openadsdk.core.ax.gb().gb("is_root", iwK.ZMn() ? 1 : 0);
            if (TextUtils.isEmpty(LQ())) {
                try {
                    Class.forName("com.unity3d.player.UnityPlayer");
                    gb = "unity";
                } catch (ClassNotFoundException unused) {
                    gb = "native";
                }
                com.bytedance.sdk.openadsdk.core.ax.gb().gb("framework_name", gb);
            }
            Rct();
            CJb(contextGb);
            YM = ED(contextGb);
            Ofk.gb(contextGb);
        }
    }

    public static int LQ(Context context) {
        return Ofk;
    }

    public static int Ofk(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", -1);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.DeviceUtils", th.getMessage());
            return -1;
        }
    }

    public static void Rct() {
        try {
            int ringerMode = ((AudioManager) com.bytedance.sdk.openadsdk.core.ZMn.gb().getSystemService("audio")).getRingerMode();
            if (ringerMode == 2) {
                Ofk = 1;
            } else if (ringerMode == 1) {
                Ofk = 2;
            } else {
                Ofk = 0;
            }
        } catch (Throwable unused) {
        }
    }

    private static int YM(Context context) {
        int i;
        try {
            i = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } catch (Throwable unused) {
        }
        if (i == 32) {
            return 1;
        }
        return i == 16 ? 0 : -1;
    }

    public static int cHk(Context context) {
        if (!Rct.get()) {
            kf(context);
        }
        return Is;
    }

    public static int id(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String jK(Context context) {
        if (!Rct.get()) {
            kf(context);
        }
        return LQ;
    }

    public static class pFY extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = DeviceUtils.cHk = true;
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                boolean unused2 = DeviceUtils.cHk = false;
            } else if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                long unused3 = DeviceUtils.pFY = System.currentTimeMillis();
            }
        }
    }

    private static int BPf(Context context) {
        return YM;
    }

    private static void CJb(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            id = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            Db = streamVolume;
            pn = (int) ((((double) streamVolume) / ((double) id)) * 100.0d);
        } catch (Throwable unused) {
        }
    }

    public static int Czi() {
        return Db;
    }

    public static String LQ() {
        if (TextUtils.isEmpty(gb)) {
            gb = com.bytedance.sdk.openadsdk.core.ax.gb().pFY("framework_name", "");
        }
        return gb;
    }

    private static int ZMn(Context context) {
        return kf;
    }

    public static boolean ax(Context context) {
        return (context.getResources().getConfiguration().uiMode & 15) == 4;
    }

    private static int bwT(Context context) {
        try {
            String str = Build.MANUFACTURER;
            return str.equalsIgnoreCase("XIAOMI") ? Settings.System.getInt(context.getContentResolver(), "POWER_SAVE_MODE_OPEN") == 1 ? 1 : 0 : (str.equalsIgnoreCase("HUAWEI") && Settings.System.getInt(context.getContentResolver(), "SmartModeStatus") == 4) ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void eo(Context context) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("DeviceUtils_get_low_power_mode") { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.2
            @Override // java.lang.Runnable
            public void run() {
                int unused = DeviceUtils.YM = DeviceUtils.ED(applicationContext);
            }
        });
    }

    public static int gq(Context context) {
        if (ax(context)) {
            return 3;
        }
        return pFY(context) ? 2 : 1;
    }

    public static int id() {
        return id;
    }

    private static void kf(Context context) {
        if (context == null || !Rct.compareAndSet(false, true)) {
            return;
        }
        try {
            if (com.bytedance.sdk.openadsdk.eo.gb.gb("gp_v_enable", 0) == 1) {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 0);
                LQ = packageInfo.versionName;
                Is = packageInfo.versionCode;
            }
        } catch (Throwable unused) {
        }
    }

    public static int Ofk() {
        return pn;
    }

    private static void Wm(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/POWER_SAVE_MODE_OPEN"), false, new ContentObserver(null) { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.3
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
                DeviceUtils.eo(applicationContext);
            }
        });
    }

    public static int ax() {
        return com.bytedance.sdk.openadsdk.core.ax.gb().pFY("limit_ad_track", -1);
    }

    private static float fw(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static boolean pFY() {
        if (SystemClock.elapsedRealtime() - Czi >= 20000) {
            Czi = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) com.bytedance.sdk.openadsdk.core.ZMn.gb().getSystemService("power");
                if (powerManager != null) {
                    cHk = powerManager.isInteractive();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax("TTAD.DeviceUtils", th.getMessage());
            }
        }
        return cHk;
    }

    public static int cHk() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.bytedance.sdk.openadsdk.core.ZMn.gb().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        return accessibilityManager.isEnabled() ? 1 : 0;
    }

    public static String gq() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    public static float jK() {
        int i = -1;
        try {
            Context contextGb = com.bytedance.sdk.openadsdk.core.ZMn.gb();
            if (contextGb != null) {
                i = Settings.System.getInt(contextGb.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.DeviceUtils", th.getMessage());
        }
        if (i < 0) {
            return -1.0f;
        }
        return Math.round((i / 255.0f) * 10.0f) / 10.0f;
    }

    public static void gb(Context context) {
        if (ax) {
            return;
        }
        try {
            pFY pfy = new pFY();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            context.getApplicationContext().registerReceiver(pfy, intentFilter);
            ax = true;
        } catch (Throwable unused) {
        }
    }

    public static void Rct(Context context) {
        Context applicationContext;
        if (jK || context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        try {
            if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
                gb.pFY(applicationContext);
            } else {
                Wm(applicationContext);
            }
            jK = true;
        } catch (Throwable unused) {
        }
    }

    public static boolean pFY(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    private static void pFY(JSONObject jSONObject) throws JSONException {
        jSONObject.put("model", Build.MODEL);
        com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(AdvertisingIdClient.Info info, boolean z) {
        if (z || !com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().ax()) {
            return;
        }
        String id2 = info.getId();
        String strPFY = com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY();
        if (!TextUtils.isEmpty(id2)) {
            com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(id2);
            com.bytedance.sdk.openadsdk.core.LQ.ax.gb(id2);
        }
        if (strPFY.equals(id2)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.Rct.gb();
    }

    public static long gb() {
        return pFY;
    }

    private static void gb(JSONObject jSONObject) throws JSONException {
        pFY(jSONObject);
    }

    public static JSONObject gb(Context context, boolean z) {
        String strLQ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sys_adb_status", Ofk(context));
            gb(jSONObject);
            jSONObject.put("type", gq(context));
            jSONObject.put("os", 1);
            jSONObject.put(a.h1, Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("conn_type", iwK.Ofk(context));
            jSONObject.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.gq.ax());
            jSONObject.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.gq.pFY());
            jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.gq.gq());
            jSONObject.put("screen_scale", Lb.cHk(context));
            jSONObject.put("density", Lb.Ofk(context));
            jSONObject.put("screen_width", Lb.ax(context));
            jSONObject.put("screen_height", Lb.jK(context));
            jSONObject.put("sec_did", com.bytedance.sdk.openadsdk.core.LQ.ax.cHk());
            com.bytedance.sdk.openadsdk.core.settings.cHk chkGq = com.bytedance.sdk.openadsdk.core.ZMn.gq();
            if (chkGq.lK("boot")) {
                jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                jSONObject.put("power_on_time", String.valueOf(SystemClock.elapsedRealtime()));
            }
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.Rct.ax(context));
            jSONObject.put("rom_version", rpe.gb());
            jSONObject.put("sys_compiling_time", com.bytedance.sdk.openadsdk.core.Rct.pFY(context));
            jSONObject.put("timezone", iwK.lK());
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.Rct.pFY());
            jSONObject.put("carrier_name", OR.gb());
            if (z) {
                strLQ = iwK.gb(context);
            } else {
                strLQ = iwK.LQ();
            }
            jSONObject.put("total_mem", String.valueOf(Long.parseLong(strLQ) * 1024));
            jSONObject.put("locale_language", gq());
            jSONObject.put("screen_bright", Math.ceil(jK() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", 1 ^ (pFY() ? 1 : 0));
            jSONObject.put("cpu_num", LQ.pFY());
            jSONObject.put("cpu_max_freq", LQ.ax());
            jSONObject.put("cpu_min_freq", LQ.gq());
            Czi.gb gbVarGb = Czi.gb();
            jSONObject.put("battery_remaining_pct", (int) gbVarGb.pFY);
            jSONObject.put("is_charging", gbVarGb.gb);
            jSONObject.put("total_space", String.valueOf(iwK.pFY(context)));
            jSONObject.put("free_space_in", String.valueOf(iwK.Db()));
            jSONObject.put("sdcard_size", String.valueOf(iwK.pn()));
            jSONObject.put("rooted", iwK.YM());
            jSONObject.put("enable_assisted_clicking", cHk());
            jSONObject.put("force_language", com.bytedance.sdk.component.utils.bwT.gb(context, "tt_choose_language"));
            jSONObject.put("airplane", id(context));
            jSONObject.put("darkmode", YM(context));
            jSONObject.put("headset", ZMn(context));
            jSONObject.put("ringmute", LQ(context));
            jSONObject.put("screenscale", fw(context));
            jSONObject.put(MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, Ofk());
            jSONObject.put("low_power_mode", BPf(context));
            jSONObject.put("enable_draw_feed", iwK.pst());
            if (z) {
                Ofk.gb(jSONObject, context);
                jSONObject.put("gp_v_name", jK(context));
                jSONObject.put("gp_v_code", cHk(context));
            }
            if (chkGq.lK("mnc")) {
                jSONObject.put("mnc", OR.ax());
            }
            if (chkGq.lK("mcc")) {
                jSONObject.put("mcc", OR.pFY());
            }
            jSONObject.put("act", com.bytedance.sdk.openadsdk.core.act.gb.pFY(context));
            jSONObject.put("act_event", com.bytedance.sdk.openadsdk.core.act.gb.gb());
            String strAx = com.bytedance.sdk.openadsdk.core.LQ.ax.ax();
            com.bytedance.sdk.openadsdk.core.LQ.ax.gq();
            if (!TextUtils.isEmpty(strAx)) {
                jSONObject.put("sof_chara", strAx);
            }
            String strPFY = com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
            if (!strPFY.isEmpty()) {
                jSONObject.put("ipv6", strPFY);
            }
            jSONObject.put("is_multi", com.bytedance.sdk.openadsdk.multipro.pFY.ax());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void Is(Context context) {
        AudioInfoReceiver.pFY(context);
    }
}
