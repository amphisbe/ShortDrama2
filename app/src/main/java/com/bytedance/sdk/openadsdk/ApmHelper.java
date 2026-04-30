package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.CustomRequestHeader;
import com.apm.insight.MonitorCrash;
import com.apm.insight.Npth;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.Rct;
import com.bytedance.sdk.openadsdk.core.Wm;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.rpe;
import com.bytedance.sdk.openadsdk.core.settings.cHk;
import com.bytedance.sdk.openadsdk.multipro.gq.gq;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.x.g;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ApmHelper {
    private static String ax;
    private static gb cHk;
    private static volatile boolean gb;
    private static boolean gq;
    private static pFY jK;
    private static final AtomicBoolean pFY = new AtomicBoolean(false);

    public interface pFY {
        void gb(String str, String str2, Throwable th);
    }

    public static class gb {
        public final Throwable ax;
        public final String gb;
        public final String pFY;

        public gb(String str, String str2, Throwable th) {
            this.gb = str;
            this.pFY = str2;
            this.ax = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> Ofk() {
        HashMap map = new HashMap();
        bwT bwtPFY = com.bytedance.sdk.openadsdk.utils.pFY.pFY();
        if (bwtPFY != null) {
            map.put("adType", String.valueOf(bwtPFY.qX()));
            map.put("aid", String.valueOf(bwtPFY.Lu()));
            map.put("cid", bwtPFY.yP());
            map.put("reqId", bwtPFY.fx());
            map.put("rit", bwtPFY.oD("-1"));
            int iKiD = bwtPFY.KiD();
            if (bwtPFY.sF() != 2) {
                iKiD = -1;
            }
            map.put("render_type", String.valueOf(iKiD));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ax(String str, String str2) {
        pFY(str, str2);
    }

    @NonNull
    public static Pair<String, String> generateRequestHeader() {
        String string = "";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY());
            jSONObject.put("ipv6", gq.pFY("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, ""));
            jSONObject.put("region", ZMn.gq().vA());
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectEncryptType4WithNoWrapBase64 = PangleEncryptManager.encryptType4WithNoWrapBase64(jSONObject, new Wm(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        String str = "0";
        if (jSONObjectEncryptType4WithNoWrapBase64 != null) {
            int iOptInt = jSONObjectEncryptType4WithNoWrapBase64.optInt("cypher");
            if (iOptInt == 4) {
                string = jSONObjectEncryptType4WithNoWrapBase64.optString("message");
                str = "4";
            } else if (iOptInt == 3) {
                string = jSONObjectEncryptType4WithNoWrapBase64.optString("message");
                str = "3";
            } else {
                string = jSONObject.toString();
            }
        }
        return new Pair<>(str, string);
    }

    public static void initApm(final Context context, final InitConfig initConfig) {
        if (pFY.compareAndSet(false, true) && !gb) {
            UF.gb(new Ofk("init-apm") { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!ApmHelper.gb) {
                        cHk chkGq = ZMn.gq();
                        boolean unused = ApmHelper.gq = chkGq.Dy();
                        String strFw = iwK.fw();
                        if (ApmHelper.gq && !TextUtils.isEmpty(strFw)) {
                            if (com.bytedance.sdk.openadsdk.core.Ofk.gb.gb(context)) {
                                try {
                                    Class.forName(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.class.getName());
                                    rpe.gb = "10000002";
                                } catch (Throwable unused2) {
                                }
                            }
                            String unused3 = ApmHelper.ax = initConfig.getAppId();
                            String[] strArr = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.com.bytedance.overseas.sdk", "com.pgl.ssdk", "com.bykv.vk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
                            String strGb = Rct.gb(context);
                            try {
                                Npth.setCrashWaitTime(com.bytedance.sdk.openadsdk.eo.gb.gb("apm_crash_wait_time", 10000));
                                Npth.enableLoopMonitor(false);
                                Npth.enableAnrInfo(false);
                                Npth.enableNativeDump(false);
                                Npth.enableActivityDump(false);
                                Npth.enableMessageDump(false);
                                MonitorCrash.setCustomRequestHeaderCallback(new CustomRequestHeader() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.1
                                    @Override // com.apm.insight.CustomRequestHeader
                                    public void addRequestHeader(HttpURLConnection httpURLConnection) {
                                        Pair<String, String> pairGenerateRequestHeader = ApmHelper.generateRequestHeader();
                                        httpURLConnection.setRequestProperty("cypher", (String) pairGenerateRequestHeader.first);
                                        httpURLConnection.setRequestProperty("transfer-param", (String) pairGenerateRequestHeader.second);
                                        httpURLConnection.setRequestProperty("x-pangle-target-idc", ZMn.gq().eE());
                                    }
                                });
                                final MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(context, rpe.gb, 7562L, BuildConfig.VERSION_NAME, strArr);
                                monitorCrashInitSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.2
                                    @Override // com.apm.insight.AttachUserData
                                    @Nullable
                                    public Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                                        Map<? extends String, ? extends String> mapOfk = ApmHelper.Ofk();
                                        if (mapOfk.containsKey("render_type")) {
                                            monitorCrashInitSDK.addTags("render_type", mapOfk.get("render_type"));
                                            return mapOfk;
                                        }
                                        monitorCrashInitSDK.addTags("render_type", "-2");
                                        return mapOfk;
                                    }
                                });
                                if (chkGq.sNp()) {
                                    monitorCrashInitSDK.config().setSoList(new String[]{"libnms.so", "libtobEmbedPagEncrypt.so", "tt_ugen_layout.so"});
                                }
                                monitorCrashInitSDK.config().setDeviceId(strGb);
                                monitorCrashInitSDK.setReportUrl(strFw);
                                monitorCrashInitSDK.addTags("host_appid", ApmHelper.ax);
                                monitorCrashInitSDK.addTags("sdk_version", BuildConfig.VERSION_NAME);
                                pFY unused4 = ApmHelper.jK = new pFY() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.3
                                    @Override // com.bytedance.sdk.openadsdk.ApmHelper.pFY
                                    public void gb(String str, String str2, Throwable th) {
                                        monitorCrashInitSDK.reportCustomErr(str, str2, th);
                                    }
                                };
                                boolean unused5 = ApmHelper.gb = true;
                                ApmHelper.ax(strGb, strFw);
                                gb gbVar = ApmHelper.cHk;
                                gb unused6 = ApmHelper.cHk = null;
                                if (gbVar != null) {
                                    ApmHelper.jK.gb(gbVar.gb, gbVar.pFY, gbVar.ax);
                                }
                            } catch (Throwable unused7) {
                                boolean unused8 = ApmHelper.gb = false;
                            }
                        }
                    }
                    ApmHelper.pFY.set(false);
                }
            });
        }
    }

    public static boolean isIsInit() {
        return gb;
    }

    public static void reportCustomError(String str, String str2, Throwable th) {
        pFY pfy = jK;
        if (pfy != null) {
            pfy.gb(str, str2, th);
        } else {
            cHk = new gb(str, str2, th);
        }
    }

    public static void reportPvFromBackGround() {
        if (gq) {
            pFY(Rct.gb(ZMn.gb()), iwK.fw());
        }
    }

    private static void pFY(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ZMn.ax().gb(pFY(str), d.u + str2 + "/monitor/collect/c/session?version_code=7562&device_platform=android&aid=" + rpe.gb);
    }

    private static JSONObject pFY(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject3.put("host_app_id", ax);
            jSONObject2.putOpt("custom", jSONObject3);
            jSONObject2.put("os", "Android");
            jSONObject2.put(a.h1, Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put("aid", rpe.gb);
            jSONObject2.put("update_version_code", BuildConfig.VERSION_CODE);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt("apm_id", "20000001");
            jSONObject.putOpt(g.B, jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            CJb.ax("ApmHelper", e.getMessage());
            return jSONObject;
        }
    }
}
