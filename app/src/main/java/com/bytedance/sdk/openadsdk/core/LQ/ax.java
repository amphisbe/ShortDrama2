package com.bytedance.sdk.openadsdk.core.LQ;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.jK;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax {
    private static boolean gb;

    public static void gb() {
        if (!gb && ZMn.gq().HzY()) {
            pFY.pFY();
            gb = pFY.pFY().ax();
        }
    }

    public static void pFY(String str) {
        if (TextUtils.isEmpty(str) || !ZMn.gq().HzY()) {
            return;
        }
        pFY.pFY().pFY(str);
    }

    public static String ax() {
        if (ZMn.gq().HzY()) {
            return pFY.pFY().jK();
        }
        return "";
    }

    public static String cHk() {
        if (ZMn.gq().HzY()) {
            return pFY.pFY().gq();
        }
        return null;
    }

    public static long gq() {
        if (ZMn.gq().HzY()) {
            return pFY.pFY().cHk();
        }
        return 0L;
    }

    public static int jK() {
        if (ZMn.gq().HzY()) {
            return pFY.pFY().Czi();
        }
        return 6;
    }

    public static void pFY() {
        if (ZMn.gq().HzY()) {
            pFY.pFY().gb();
        }
    }

    public static void gb(String str) {
        if (ZMn.gq().HzY()) {
            pFY.pFY().gb(str);
        }
    }

    public static void gb(bwT bwt, String str) {
        long jOptLong;
        long jOptLong2;
        long jOptLong3;
        Object obj;
        if (ZMn.gq().HzY()) {
            HashMap map = new HashMap();
            map.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            map.put("au_show", str);
            if (bwt != null) {
                String strFx = bwt.fx();
                String strOptString = "-1";
                if (!TextUtils.isEmpty(strFx)) {
                    map.put("request_id", strFx);
                } else {
                    map.put("request_id", "-1");
                }
                try {
                    long j = -1;
                    if (bwt.SSB() != null) {
                        jOptLong = bwt.SSB().optLong(CreativeInfo.c, -1L);
                        jOptLong2 = bwt.SSB().optLong("rit", -1L);
                        jOptLong3 = bwt.SSB().optLong("ad_slot_type", -1L);
                        strOptString = bwt.SSB().optString("ad_type", "-1");
                    } else {
                        jOptLong = -1;
                        jOptLong2 = -1;
                        jOptLong3 = -1;
                    }
                    map.put(CreativeInfo.c, Long.valueOf(jOptLong));
                    map.put("rit", Long.valueOf(jOptLong2));
                    map.put("ad_slot_type", Long.valueOf(jOptLong3));
                    map.put("ad_type", strOptString);
                    Map<String, Object> mapZBj = bwt.ZBj();
                    if (mapZBj != null && (obj = mapZBj.get(TTAdConstant.SDK_BIDDING_TYPE)) != null) {
                        j = Long.parseLong(obj.toString());
                    }
                    map.put(TTAdConstant.SDK_BIDDING_TYPE, Long.valueOf(j));
                    pFY.pFY().gb("AdShow", map);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static Map<String, String> gb(String str, String str2) {
        if (ZMn.gq().HzY()) {
            return pFY.pFY().gb(str, str2 != null ? str2.getBytes() : new byte[0]);
        }
        return new HashMap();
    }

    public static void gb(MotionEvent motionEvent) {
        if (ZMn.gq().HzY()) {
            pFY.pFY().gb(motionEvent);
        }
    }

    public static void gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (ZMn.gq().HzY()) {
                gb();
                if (jK() == 0) {
                    jSONObject.put("sec_did", pFY.pFY().gq());
                    String strGb = jK.gb(jSONObject.toString());
                    Map<String, String> mapGb = pFY.pFY().gb("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", strGb != null ? strGb.getBytes() : new byte[0]);
                    if (mapGb != null && mapGb.size() > 0) {
                        for (String str : mapGb.keySet()) {
                            jSONObject.put(str, mapGb.get(str));
                        }
                        jSONObject.put("url", "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                        jSONObject.put("pangle_m", strGb);
                    } else {
                        jSONObject.put("pglx", "8");
                    }
                    jSONObject.put("ec", pFY.pFY().cHk());
                    return;
                }
                jSONObject.put("pglx", String.valueOf(jK()));
                return;
            }
            jSONObject.put("pglx", "6");
        } catch (Throwable th) {
            CJb.ax("SecSdkHelperUtil", th.getMessage());
            try {
                jSONObject.put("pglx", "7");
            } catch (JSONException unused) {
            }
        }
    }
}
