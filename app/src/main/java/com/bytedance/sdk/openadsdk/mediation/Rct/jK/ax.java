package com.bytedance.sdk.openadsdk.mediation.Rct.jK;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.mediation.Is.CJb;
import com.bytedance.sdk.openadsdk.mediation.Is.LQ;
import com.bytedance.sdk.openadsdk.mediation.Is.OR;
import com.bytedance.sdk.openadsdk.mediation.Is.Rct;
import com.bytedance.sdk.openadsdk.mediation.Is.bwT;
import com.bytedance.sdk.openadsdk.mediation.Is.fw;
import com.bytedance.sdk.openadsdk.mediation.gb.ax.jK;
import com.bytedance.sdk.openadsdk.mediation.gq.gb.Is;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.smartdigimkt.o1.b;
import com.smartdigimkt.w7.a;
import com.thinkup.core.api.TUCustomRuleKeys;
import java.io.IOException;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ax implements jK.gb {
    private static volatile ax pFY;
    private final AtomicInteger ax = new AtomicInteger(0);
    private final AtomicBoolean gq = new AtomicBoolean(false);
    private final AtomicBoolean jK = new AtomicBoolean(false);
    private final AtomicBoolean cHk = new AtomicBoolean(false);
    private Boolean Czi = null;
    private final AtomicBoolean id = new AtomicBoolean(false);
    private final Ofk LQ = new Ofk("pagm_try_config") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.1
        @Override // java.lang.Runnable
        public void run() {
            ax.this.jK.set(false);
            if (ax.this.gq.get()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY("SdkSettingsHelper", "config is loading, no need to initiate a request ...");
                ax.this.ax();
                return;
            }
            try {
                ax.this.pFY();
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(ax.this.new gb(null, 1));
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb("SdkSettingsHelper", "load config error: ", th);
            }
            ax.this.ax();
        }
    };
    private int Is = -1;
    private final Context gb = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
    private final com.bytedance.sdk.openadsdk.mediation.gb.ax.jK Ofk = new com.bytedance.sdk.openadsdk.mediation.gb.ax.jK(Looper.getMainLooper(), this);

    public class gb extends Ofk {
        private int ax;
        private final com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY pFY;

        public gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY pfy, int i) {
            super("pagm_config");
            this.pFY = pfy;
            this.ax = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!CJb.gb(ax.this.gb)) {
                try {
                    jK.gb().gq().gb(false);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            ax.this.gq.set(true);
            boolean zJK = jK.gb().gq().ZMn().jK("is_config_from_assert");
            boolean zBwT = jK.gb().gq().bwT();
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(zBwT);
            ax.this.gb(zBwT, this.pFY, this.ax, zJK);
        }
    }

    public static JSONObject cHk() {
        Map<String, String> mapGb;
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.ax axVarLQ = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().LQ();
        if (axVarLQ != null && (mapGb = axVarLQ.gb()) != null) {
            try {
                for (String str : mapGb.keySet()) {
                    jSONObject.put(str, mapGb.get(str));
                }
                return jSONObject;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static JSONObject gq() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(a.q0, com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ZMn());
            jSONObject.put("pa_consent", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb());
            jSONObject.put("gdpr", Ofk());
            jSONObject.put("new_gdpr", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().fw());
            jSONObject.put(a.r0, com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().BPf());
            jSONObject.put("personalized_ad", com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().jK());
            jSONObject.put("lmt", com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().cHk());
            jSONObject.put("tcf_gdpr", com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().Czi());
            jSONObject.put("tcstring", com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().Ofk());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private boolean id() {
        Boolean bool = this.Czi;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.Czi = Boolean.TRUE;
            Class.forName("com.bytedance.sdk.openadsdk.mtestsuite.api.PAGMTestSuite");
            return true;
        } catch (Throwable unused) {
            Boolean bool2 = Boolean.FALSE;
            this.Czi = bool2;
            return bool2.booleanValue();
        }
    }

    public static JSONObject jK() {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.ax axVarLQ = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().LQ();
        if (axVarLQ != null) {
            try {
                jSONObject.put("user_id", axVarLQ.pFY());
                jSONObject.put("channel", axVarLQ.ax());
                jSONObject.put("sub_channel", axVarLQ.gq());
                jSONObject.put(TUCustomRuleKeys.AGE, axVarLQ.jK());
                jSONObject.put(TUCustomRuleKeys.GENDER, axVarLQ.cHk());
                jSONObject.put("user_value_group", axVarLQ.Czi());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public void ax() {
        if (this.jK.compareAndSet(false, true)) {
            long j = jK.gb().gq().ax;
            Handler handlerGb = com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb();
            Ofk ofk = this.LQ;
            if (j <= 30000) {
                j = 600000;
            }
            handlerGb.postDelayed(ofk, j);
        }
    }

    public ax pFY() {
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("SdkSettingsHelper", "setting resetRetryCount...");
        this.ax.set(0);
        this.id.set(false);
        com.bytedance.sdk.openadsdk.mediation.gb.ax.jK jKVar = this.Ofk;
        if (jKVar != null) {
            jKVar.removeCallbacksAndMessages(null);
        }
        return this;
    }

    private ax() {
    }

    private boolean Czi() {
        long jPFY = jK.gb().gq().ZMn().pFY("max_expire_time", 0L);
        if (this.cHk.get() && System.currentTimeMillis() > jPFY) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY("SdkSettingsHelper", "setting cache expires, initiate a request again ...");
            this.cHk.set(false);
            pFY();
        }
        if (System.currentTimeMillis() <= jPFY) {
            return false;
        }
        return true;
    }

    private static int Ofk() {
        int iFw = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().fw();
        if (iFw == 1) {
            return 0;
        }
        if (iFw == 0) {
            return 1;
        }
        return iFw;
    }

    public static ax gb() {
        if (pFY == null) {
            synchronized (ax.class) {
                try {
                    if (pFY == null) {
                        pFY = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    public void pFY(int i) {
        fw.gb(this.gb);
        try {
            if (!Czi()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY("SdkSettingsHelper", "setting cache has not expired, no need to initiate a request ...");
            } else if (this.gq.get()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY("SdkSettingsHelper", "setting is loading, no need to initiate a request ...");
            } else {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new gb(null, i));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    public void gb(int i) {
        try {
            if (this.gq.get()) {
                this.Is = i;
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY("SdkSettingsHelper", "setting is loading, no need to initiate a request ...");
            } else {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new gb(null, i));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    private JSONObject pFY(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_new_mediation", true);
            jSONObject2.put("if_test", id() ? 2 : 0);
            jSONObject2.put("ts", System.currentTimeMillis());
            jSONObject2.put("media_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("app_id", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK());
            jSONObject2.put("package_name", OR.gb());
            jSONObject2.put("app_version", OR.ax());
            jSONObject2.put("muid", jK.gb().gq().Ofk());
            jSONObject2.put("user", gq());
            jSONObject2.put("avg_ecpm", Is.pFY());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("gaid", com.bytedance.sdk.openadsdk.mediation.Is.ax.gb().pFY());
            jSONObject3.put("applog_did", fw.gb(this.gb));
            jSONObject3.put("publisher_did", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().ED());
            jSONObject3.put("conn_type", CJb.ax(this.gb));
            jSONObject3.put("os", 1);
            jSONObject3.put(com.smartdigimkt.b0.a.h1, String.valueOf(Build.VERSION.RELEASE));
            jSONObject3.put("vendor", Build.MANUFACTURER);
            jSONObject3.put("device_model", Build.MODEL);
            jSONObject3.put("mcc", bwT.pFY());
            jSONObject3.put("mnc", bwT.ax());
            try {
                jSONObject3.put("time_zone", TimeZone.getDefault().getDisplayName(false, 0));
            } catch (Throwable unused) {
            }
            jSONObject3.put("locale_language", LQ.cHk());
            StringBuilder sb = new StringBuilder();
            sb.append(LQ.gq());
            jSONObject3.put("total_space", sb.toString());
            jSONObject3.put("carrier_name", bwT.gb());
            int i = Build.VERSION.SDK_INT;
            jSONObject3.put("device_name", Settings.Global.getString(this.gb.getContentResolver(), "device_name"));
            jSONObject3.put(b.v0, "");
            jSONObject3.put("boot", new Formatter().format("%.6f", Double.valueOf((System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000.0d)).toString());
            jSONObject3.put("device_city", "");
            jSONObject3.put("city", OR.jK());
            jSONObject3.put(com.smartdigimkt.b0.a.H1, jK.gb().gq().pFY());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(LQ.ax());
            jSONObject3.put("total_mem", sb2.toString());
            jSONObject3.put("device_type", Build.MODEL);
            jSONObject3.put("language", Locale.getDefault().getLanguage());
            jSONObject3.put("android_os_version_int", i);
            jSONObject2.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("init_time", com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb());
            jSONObject2.put("app", jSONObject4);
            jSONObject2.put("grouping_params", jK());
            JSONObject jSONObjectCHk = cHk();
            if (jSONObjectCHk != null) {
                jSONObject2.put("user_defined_grouping_params", jSONObjectCHk);
            }
            if (!com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().eo()) {
                jSONObject2.put(DownloadModel.ETAG, jK.gb().gq().ED());
            }
            jSONObject2.put("adn_version_list", com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().pFY());
        } catch (Exception unused2) {
        }
        return jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY pfy, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, int i) throws Throwable {
        long j;
        gb(pfy, gbVar);
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("SdkSettingsHelper", "setting Configuration pull failed, try to pull again... mLoadingSuccess:" + this.cHk.get() + " mRetryCount:" + (this.ax.get() + 1));
        this.gq.set(false);
        if (this.cHk.get()) {
            this.id.set(false);
            this.Ofk.removeCallbacksAndMessages(null);
            return;
        }
        if (this.ax.get() > 3) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("SdkSettingsHelper", "setting at most tried four times to pick up ...");
            return;
        }
        this.id.set(true);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.arg1 = this.ax.get();
        messageObtain.arg2 = i;
        int i2 = this.ax.get();
        if (i2 < 3) {
            long j2 = 1;
            for (int i3 = 0; i3 <= i2; i3++) {
                j2 *= 3;
            }
            j = j2 * 1000;
        } else {
            j = 120000;
        }
        this.ax.incrementAndGet();
        this.Ofk.removeCallbacksAndMessages(null);
        this.Ofk.sendMessageDelayed(messageObtain, j);
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY("SdkSettingsHelper", "setting number of retries:" + (i2 + 1) + "  retry interval：" + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> gb(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                map2.put(str.toLowerCase(), map.get(str));
            }
        }
        return map2;
    }

    private void gb(final com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY pfy, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.2
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public void gb(final com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY pfy) {
        if (this.Is == 2) {
            this.Is = -1;
            gb(2);
        }
        if (pfy != null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.3
                @Override // java.lang.Runnable
                public void run() {
                    pfy.gb(null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final boolean z, final com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY pfy, final int i, final boolean z2) {
        final int[] iArr = {0};
        final int[] iArr2 = new int[1];
        final long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        final JSONObject jSONObject = (JSONObject) map.get("event_label_value_root");
        JSONObject jSONObject2 = (JSONObject) map.get("config_req_label_value_root");
        com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK jKVarPFY = com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().pFY().pFY();
        final String strGb = com.bytedance.sdk.openadsdk.mediation.gq.ax.gb();
        jKVarPFY.gb(strGb);
        String strPFY = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().pFY();
        if (!TextUtils.isEmpty(strPFY)) {
            jKVarPFY.gb("X-Tt-Env", strPFY);
            jKVarPFY.gb("x-use-ppe", "1");
        }
        jKVarPFY.gb("User-Agent", com.bytedance.sdk.openadsdk.mediation.ax.pFY.gb);
        jKVarPFY.pFY(com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(pFY(jSONObject2)).toString());
        jKVarPFY.gb(new com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.4
            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
            public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy2, final com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax axVar) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_config_response") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.4.1
                    /* JADX WARN: Can't wrap try/catch for region: R(11:(10:65|6|(1:8)(1:11)|12|(1:14)|15|(1:19)|20|(1:22)|23)|(6:25|72|26|(1:28)(1:29)|30|31)(1:(1:50)(12:37|68|38|(2:40|41)(1:44)|70|45|46|47|57|(1:59)(1:60)|61|62))|10|74|52|53|47|57|(0)(0)|61|62) */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x022f  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x0231  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void run() {
                        /*
                            Method dump skipped, instruction units count: 579
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.AnonymousClass4.AnonymousClass1.run():void");
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
            public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy2, final IOException iOException) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_config_response") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.ax.4.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("SdkSettingsHelper", "---- network error, the server has no response, you will try to pull the configuration again later ----, setting request failed ..." + iOException.getMessage());
                        try {
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            ax.this.gb(pfy, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(-2, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(-2)), i);
                            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("SdkSettingsHelper", "----------- network error, re-pull configuration failure ----, >>>>> RetryloadSettingData");
                            Rct.gb(strGb);
                        } catch (Throwable unused) {
                        }
                        ax.this.gq.set(false);
                        AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                        int[] iArr3 = iArr;
                        iArr3[0] = 0;
                        iArr2[0] = -2;
                        int i2 = iArr3[0];
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        AnonymousClass4 anonymousClass43 = AnonymousClass4.this;
                        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(i2, -2, jCurrentTimeMillis2 - jCurrentTimeMillis, z, i == 0, jSONObject, -1L, 0, z2);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.optBoolean("remote_log_enabled")) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.ax.jK.gb
    public void gb(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        if (i == 3) {
            this.id.set(false);
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("SdkSettingsHelper", "setting Initiate an attempt to pull configuration requests... mLoadingSuccess:" + this.cHk.get() + "tryCount:" + (i + 1));
        try {
            if (this.cHk.get()) {
                return;
            }
            pFY(i2);
        } catch (Throwable unused) {
        }
    }
}
