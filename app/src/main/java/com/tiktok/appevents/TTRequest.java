package com.tiktok.appevents;

import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import com.smartdigimkt.o0.b;
import com.smartdigimkt.w7.a;
import com.tiktok.BuildConfig;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTIdentifierFactory;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.util.HttpRequestUtil;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import com.tiktok.util.TimeUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.greenrobot.osgi.framework.AdminPermission;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
class TTRequest {
    public static String LIBRARY_NAME = null;
    private static final int MAX_EVENT_SIZE = 50;
    private static final String TAG = "com.tiktok.appevents.TTRequest";
    private static final Map<String, String> getHeadParamMap;
    private static final Map<String, String> headParamMap;
    private static final TTLogger logger = new TTLogger(TTRequest.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());
    private static int toBeSentRequests = 0;
    private static int failedRequests = 0;
    private static int successfulRequests = 0;
    private static final TreeSet<Long> allRequestIds = new TreeSet<>();
    private static final List<TTAppEvent> successfullySentRequests = new ArrayList();

    public static synchronized List<TTAppEvent> reportAppEvent(JSONObject jSONObject, List<TTAppEvent> list, boolean z) {
        String strDoPost;
        try {
            TTUtil.checkThread(TAG);
            if (list != null && list.size() != 0) {
                toBeSentRequests = list.size();
                Iterator<TTAppEvent> it = list.iterator();
                while (it.hasNext()) {
                    allRequestIds.add(it.next().getUniqueId());
                }
                failedRequests = 0;
                successfulRequests = 0;
                notifyChange();
                String str = d.u + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/batch";
                ArrayList arrayList = new ArrayList();
                int size = 0;
                for (List list2 : averageAssign(list, 50)) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        JSONObject jSONObjectTransferJson = transferJson((TTAppEvent) it2.next());
                        if (jSONObjectTransferJson != null) {
                            arrayList2.add(jSONObjectTransferJson);
                        }
                    }
                    try {
                        jSONObject.put("batch", new JSONArray((Collection) arrayList2));
                        strDoPost = HttpRequestUtil.doPost(str, headParamMap, jSONObject.toString());
                    } catch (Throwable th) {
                        if (!z) {
                            arrayList.addAll(list2);
                        }
                        TTCrashHandler.handleCrash(TAG, th, 2);
                    }
                    if (z) {
                        return null;
                    }
                    if (strDoPost == null) {
                        arrayList.addAll(list2);
                        failedRequests += list2.size();
                    } else {
                        try {
                            int i = new JSONObject(strDoPost).getInt("code");
                            if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue() || i == TTConst.ApiErrorCodes.API_ERROR.code.intValue() || i == TTConst.ApiErrorCodes.PARTIAL_SUCCESS.code.intValue()) {
                                size += list2.size();
                                failedRequests += list2.size();
                            } else if (i != 0) {
                                arrayList.addAll(list2);
                                failedRequests += list2.size();
                            } else {
                                successfulRequests += list2.size();
                                successfullySentRequests.addAll(list2);
                            }
                        } catch (JSONException e) {
                            failedRequests += list2.size();
                            arrayList.addAll(list2);
                            TTCrashHandler.handleCrash(TAG, e, 2);
                        }
                        logger.debug(TTUtil.ppStr(strDoPost), new Object[0]);
                    }
                    notifyChange();
                }
                TTLogger tTLogger = logger;
                tTLogger.debug("Flushed %d events successfully", Integer.valueOf(successfulRequests));
                if (arrayList.size() != 0) {
                    tTLogger.debug("Failed to flush %d events, will save them to disk", Integer.valueOf(arrayList.size()));
                }
                if (size != 0) {
                    tTLogger.debug("Failed to flush " + size + " events, will discard them", new Object[0]);
                    TTAppEventLogger.totalDumped = TTAppEventLogger.totalDumped + size;
                    TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
                    if (diskStatusListener != null) {
                        diskStatusListener.onDumped(TTAppEventLogger.totalDumped);
                    }
                }
                tTLogger.debug("Failed to flush %d events in total", Integer.valueOf(failedRequests));
                toBeSentRequests = 0;
                failedRequests = 0;
                successfulRequests = 0;
                notifyChange();
                return arrayList;
            }
            return new ArrayList();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static JSONObject transferJson(TTAppEvent tTAppEvent) {
        if (tTAppEvent == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", tTAppEvent.getType());
            if (tTAppEvent.getEventName() != null) {
                jSONObject.put("event", tTAppEvent.getEventName());
            }
            if (!TextUtils.isEmpty(tTAppEvent.getEventId())) {
                jSONObject.put("event_id", tTAppEvent.getEventId());
            }
            jSONObject.put("timestamp", TimeUtil.getISO8601Timestamp(tTAppEvent.getTimeStamp()));
            if (TikTokBusinessSdk.isInSdkLDUMode().booleanValue()) {
                jSONObject.put("limited_data_use", true);
            }
            JSONObject jSONObject2 = new JSONObject(tTAppEvent.getPropertiesJson());
            if (jSONObject2.length() != 0) {
                jSONObject.put("properties", jSONObject2);
            }
            jSONObject.put(AdminPermission.CONTEXT, TTRequestBuilder.getContextForApi(tTAppEvent));
            if (SystemInfoUtil.getInstallReferrer() != null) {
                jSONObject.put("gp_referrer_install_ts", SystemInfoUtil.getInstallReferrer().getGpReferrerInstallTs());
                jSONObject.put("gp_referrer_click_ts", SystemInfoUtil.getInstallReferrer().getGpReferrerClickTs());
            }
            if (tTAppEvent.getScreenShot() != null) {
                jSONObject.put("screenshot", tTAppEvent.getScreenShot());
            }
            return jSONObject;
        } catch (JSONException e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
            return null;
        }
    }

    static {
        HashMap map = new HashMap();
        headParamMap = map;
        getHeadParamMap = new HashMap();
        LIBRARY_NAME = "tiktok-business-android-sdk";
        map.put("Content-Type", "application/json");
        map.put(RtspHeaders.CONNECTION, b.c);
        try {
            Class.forName("com.unity3d.player.UnityPlayer");
            LIBRARY_NAME = "tiktok-business-unity-android-sdk";
        } catch (Throwable unused) {
        }
        String str = String.format("tiktok-business-android-sdk/%s/%s", BuildConfig.VERSION_NAME, TikTokBusinessSdk.getApiAvailableVersion());
        headParamMap.put("User-Agent", str);
        Map<String, String> map2 = getHeadParamMap;
        map2.put(RtspHeaders.CONNECTION, b.c);
        map2.put("User-Agent", str);
        map2.put("Content-Type", "application/json");
    }

    public static <T> List<List<T>> averageAssign(List<T> list, int i) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i2 = size % i == 0 ? size / i : (size / i) + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * i;
            arrayList.add(new ArrayList(list.subList(i4, Math.min(size, i4 + i))));
        }
        return arrayList;
    }

    public static JSONObject getBusinessSDKConfig() {
        JSONObject jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logger.info("Try to fetch global configs", new Object[0]);
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", TikTokBusinessSdk.getAppId());
            jSONObject3.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
            jSONObject3.put("version", SystemInfoUtil.getAppVersionName());
            jSONObject2.put("app", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("platform", "Android");
            TTIdentifierFactory.AdIdInfo googleAdIdInfo = TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null;
            if (googleAdIdInfo != null) {
                jSONObject4.put("gaid", googleAdIdInfo.getAdId());
            }
            jSONObject4.put("version", SystemInfoUtil.getAndroidVersion());
            jSONObject2.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, jSONObject4);
            if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue()) {
                jSONObject2.put(a.y0, "true");
            }
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("name", "tiktok/" + LIBRARY_NAME);
            jSONObject5.put("version", SystemInfoUtil.getSDKVersion());
            jSONObject5.put("smart_sdk_client_flag", TikTokBusinessSdk.isEdpEnable());
            jSONObject2.put("library", jSONObject5);
        } catch (Exception e) {
            logger.error(e, e.getMessage(), new Object[0]);
        }
        TTLogger tTLogger = logger;
        tTLogger.debug("https://analytics.us.tiktok.com/api/v1/app_sdk/config", new Object[0]);
        if (TextUtils.isEmpty(TikTokBusinessSdk.getTTAppId()) || TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
            try {
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("config_api", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("success", false).put("log_id", ""), null);
            } catch (Exception unused) {
            }
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.optBoolean(EDPConfig.ConfigConst.ENABLE_SDK, false);
            return jSONObject6;
        }
        String strDoPost = HttpRequestUtil.doPost("https://analytics.us.tiktok.com/api/v1/app_sdk/config", getHeadParamMap, jSONObject2.toString(), false);
        tTLogger.debug(strDoPost, new Object[0]);
        if (strDoPost != null) {
            try {
                JSONObject jSONObject7 = new JSONObject(strDoPost);
                jSONObject = ((Integer) jSONObject7.get("code")).intValue() == 0 ? (JSONObject) jSONObject7.get("data") : null;
            } catch (Exception e2) {
                e = e2;
                jSONObject = null;
            }
            try {
                tTLogger.info("Global config fetched: " + TTUtil.ppStr(jSONObject), new Object[0]);
            } catch (Exception e3) {
                e = e3;
                TTCrashHandler.handleCrash(TAG, e, 2);
            }
        } else {
            jSONObject = null;
        }
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("config_api", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("success", jSONObject != null).put("log_id", HttpRequestUtil.getLogIDFromApi(strDoPost)), null);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    public static synchronized List<TTAppEvent> getSuccessfullySentRequests() {
        return successfullySentRequests;
    }

    private static void notifyChange() {
        TikTokBusinessSdk.NetworkListener networkListener = TikTokBusinessSdk.networkListener;
        if (networkListener != null) {
            networkListener.onNetworkChange(toBeSentRequests, successfulRequests, failedRequests, allRequestIds.size() + TTAppEventsQueue.size(), successfullySentRequests.size());
        }
    }

    public static String reportMonitorEvent(JSONObject jSONObject) {
        return HttpRequestUtil.doPost(d.u + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/monitor", headParamMap, jSONObject.toString());
    }

    public static String fetchDeferredDeeplinkWithCompletion() {
        return HttpRequestUtil.doPost(d.u + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/ddl", headParamMap, TTRequestBuilder.ddlJson().toString(), false);
    }
}
