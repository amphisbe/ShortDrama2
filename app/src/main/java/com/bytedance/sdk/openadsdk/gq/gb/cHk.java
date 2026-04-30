package com.bytedance.sdk.openadsdk.gq.gb;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class cHk {
    public static AtomicInteger gb = new AtomicInteger(0);
    public static AtomicInteger pFY = new AtomicInteger(0);
    public static AtomicInteger ax = new AtomicInteger(0);
    public static AtomicInteger gq = new AtomicInteger(0);
    public static AtomicInteger jK = new AtomicInteger(0);
    public static AtomicInteger cHk = new AtomicInteger(0);
    public static AtomicInteger Czi = new AtomicInteger(0);
    public static AtomicInteger Ofk = new AtomicInteger(0);
    public static AtomicInteger id = new AtomicInteger(0);

    public static void gb() {
        try {
            long jGb = com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_get_ad", "get_ad_event_time_key", 0L);
            if (jGb > 0 && System.currentTimeMillis() - jGb >= 86400000) {
                pFY();
                com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (jGb <= 0 || jGb > System.currentTimeMillis()) {
                com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            int iOptInt = jSONObjectJsonObjectInit.optInt("load_get_ad_version", 0);
            if (iOptInt >= 5702 && (iOptInt < 5800 || iOptInt >= 5802)) {
                gb.addAndGet(jSONObjectJsonObjectInit.optInt("load_times"));
                pFY.addAndGet(jSONObjectJsonObjectInit.optInt("load_success"));
                ax.addAndGet(jSONObjectJsonObjectInit.optInt("load_fail"));
                gq.addAndGet(jSONObjectJsonObjectInit.optInt("load_success_and_parse_success"));
                jK.addAndGet(jSONObjectJsonObjectInit.optInt("load_success_and_parse_fail"));
                cHk.addAndGet(jSONObjectJsonObjectInit.optInt("load_success_and_no_ad"));
                Czi.addAndGet(jSONObjectJsonObjectInit.optInt("load_fail_by_no_net"));
                Ofk.addAndGet(jSONObjectJsonObjectInit.optInt("load_fail_by_io"));
                id.addAndGet(jSONObjectJsonObjectInit.optInt("load_fail_in_background"));
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static JSONObject gq() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", gb.get());
            jSONObject.put("load_success", pFY.get());
            jSONObject.put("load_fail", ax.get());
            jSONObject.put("load_fail_in_background", id.get());
            jSONObject.put("load_success_and_parse_success", gq.get());
            jSONObject.put("load_success_and_parse_fail", jK.get());
            jSONObject.put("load_success_and_no_ad", cHk.get());
            jSONObject.put("load_fail_by_no_net", Czi.get());
            jSONObject.put("load_fail_by_io", Ofk.get());
            jSONObject.put("load_get_ad_version", BuildConfig.VERSION_CODE);
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static void pFY() {
        try {
            com.bytedance.sdk.openadsdk.kf.ax.gb().gb("pangle_sdk_get_ad_track", com.bytedance.sdk.openadsdk.multipro.gq.gb.pFY("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void ax() {
        try {
            com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("tt_sdk_event_get_ad", "get_ad_event_key", gq().toString());
        } catch (Throwable unused) {
        }
    }

    public static void jK() {
        try {
            if (!DeviceUtils.pFY()) {
                id.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void gb(int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("msg", str);
            com.bytedance.sdk.openadsdk.kf.ax.gb().gb("pangle_sdk_client_load_error", jSONObject);
        } catch (Throwable unused) {
        }
    }
}
