package com.tiktok.appevents.edp;

import com.tiktok.TikTokBusinessSdk;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class TTEDPEventTrack {
    public static long LAST_CLICK_TS;
    private static boolean hasSendLaunch;
    public static volatile boolean isSending;
    public static volatile boolean pageShowIsSending;
    private static TTAppLaunchEvent ttAppLaunchEvent;

    public static boolean checkUpload() {
        return new Random().nextDouble() <= EDPConfig.report_frequency_control;
    }

    public static void trackAppLaunch(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, str);
            jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_SOURCE_URL, str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("meta", jSONObject);
            if (TikTokBusinessSdk.isInitialized()) {
                TikTokBusinessSdk.getAppEventLogger().trackEdp(TTEDPEventConstants.EDP_EVENT_NAME_APP_LAUNCH, jSONObject2, null);
            } else {
                if (ttAppLaunchEvent != null || hasSendLaunch) {
                    return;
                }
                ttAppLaunchEvent = new TTAppLaunchEvent(jSONObject, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public static void trackFirstAppLaunch() {
        try {
            if (ttAppLaunchEvent != null) {
                hasSendLaunch = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("meta", ttAppLaunchEvent.getProp());
                TikTokBusinessSdk.getAppEventLogger().trackEdp(TTEDPEventConstants.EDP_EVENT_NAME_APP_LAUNCH, jSONObject, null);
                ttAppLaunchEvent = null;
            }
        } catch (Exception unused) {
        }
    }

    public static void trackPageShow(String str, int i, boolean z, JSONObject jSONObject, int i2) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CURRENT_PAGE_NAME, str);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, i);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_FROM_BACKGROUND, z);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAGE_COMPONENTS, jSONObject);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAGE_DEEP_COUNT, i2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("meta", jSONObject2);
            TikTokBusinessSdk.getAppEventLogger().trackEdp(TTEDPEventConstants.EDP_EVENT_NAME_PAGE_SHOW, jSONObject3, null);
            pageShowIsSending = false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void trackPayShow(int i, JSONArray jSONArray) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_SKU_INFO, jSONArray);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("meta", jSONObject);
            TikTokBusinessSdk.getAppEventLogger().trackEdp(TTEDPEventConstants.EDP_EVENT_NAME_PAY_SHOW, jSONObject2, null);
        } catch (Throwable unused) {
        }
    }

    public static void trackUnityEvent(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("meta", jSONObject);
            jSONObject2.put("api_platform", jSONObject.remove("api_platform"));
            TikTokBusinessSdk.getAppEventLogger().trackEdp(str, jSONObject2, null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void trackWebviewRequest(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("meta", jSONObject);
            TikTokBusinessSdk.getAppEventLogger().trackEdp(TTEDPEventConstants.EDP_EVENT_NAME_WEBVIEW_REQUEST, jSONObject2, null);
        } catch (Throwable unused) {
        }
    }

    public static void trackClick(String str, float f, float f2, int i, int i2, String str2, String str3, JSONObject jSONObject, int i3, long j) {
        try {
            LAST_CLICK_TS = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLICK_POSITON_X, f);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLICK_POSITON_Y, f2);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLICK_SIZE_W, i);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLICK_SIZE_H, i2);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLICK_BUTTON_TEXT, str2);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CURRENT_PAGE_NAME, str3);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAGE_COMPONENTS, jSONObject);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAGE_DEEP_COUNT, i3);
            jSONObject2.put("click_duration", j);
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLASS_NAME, str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("meta", jSONObject2);
            TikTokBusinessSdk.getAppEventLogger().trackEdp("click", jSONObject3, null);
            isSending = false;
        } catch (Throwable unused) {
        }
    }
}
