package com.bytedance.sdk.openadsdk.mediation.gb;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbConfiguration;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    private static final gb Czi = new gb();
    public static String ax = "tt_msdk_water_sub_ad_type";
    public static String cHk = "tt_msdk_client_req_id";
    public static String gb = "tt_msdk_adslot_info";
    public static String gq = "tt_msdk_water_fall_ab_test";
    public static String jK = "tt_msdk_theme_status";
    public static String pFY = "tt_msdk_water_orgin_type";
    private Map<String, PAGMAdapter> Ofk = new ConcurrentHashMap();
    private Map<String, PAGMAdapter> id = new ConcurrentHashMap();

    private PAGMAdapter ax(String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarPFY = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pFY(str);
        String strGb = "";
        boolean z = false;
        if (gbVarPFY != null) {
            try {
                String strPFY = gbVarPFY.ax().pFY();
                if (!TextUtils.isEmpty(strPFY)) {
                    Class.forName(strPFY);
                    z = true;
                    strGb = strPFY;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        if (!z) {
            strGb = pFY.gb(str);
        }
        return (PAGMAdapter) Class.forName(strGb).newInstance();
    }

    public static gb gb() {
        return Czi;
    }

    public synchronized PAGMAdapter pFY(String str) {
        PAGMAdapter pAGMAdapter;
        PAGMAdapter pAGMAdapterAx;
        try {
            pAGMAdapterAx = (!this.id.containsKey(str) || this.id.get(str) == null) ? null : this.id.get(str);
            if (pAGMAdapterAx == null) {
                try {
                    pAGMAdapterAx = ax(str);
                    if (pAGMAdapterAx != null) {
                        this.id.put(str, pAGMAdapterAx);
                    }
                } catch (Throwable th) {
                    pAGMAdapter = pAGMAdapterAx;
                    th = th;
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "Get adapter fail, errorMsg: " + th.getMessage());
                    cHk.gb(str, (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, (com.bytedance.sdk.openadsdk.mediation.pFY.ax) null, (kf) null, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(49013, "Get adapter fail, errorMsg: " + th.getMessage()));
                    pAGMAdapterAx = pAGMAdapter;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            pAGMAdapter = null;
        }
        return pAGMAdapterAx;
    }

    public synchronized PAGMAdapter gb(String str) {
        PAGMAdapter pAGMAdapterAx;
        pAGMAdapterAx = null;
        try {
            if (this.Ofk.containsKey(str) && this.Ofk.get(str) != null) {
                pAGMAdapterAx = this.Ofk.get(str);
            }
            if (pAGMAdapterAx == null && (pAGMAdapterAx = ax(str)) != null) {
                this.Ofk.put(str, pAGMAdapterAx);
            }
        } finally {
        }
        return pAGMAdapterAx;
    }

    public JSONObject ax() {
        JSONObject jSONObject = new JSONObject();
        for (String str : pFY.gb()) {
            PAGMAdapter pAGMAdapterGb = gb().gb(str);
            if (pAGMAdapterGb != null) {
                try {
                    jSONObject.put(str, pAGMAdapterGb.getAdapterVersion());
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }

    public void gb(Context context, kf kfVar, Map<String, Object> map, PAGMRtbCallback pAGMRtbCallback) {
        try {
            int iCJb = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb();
            if (iCJb >= -1 && iCJb <= 1) {
                PAGMAdapter pAGMAdapterGb = gb(kfVar.pn());
                if (pAGMAdapterGb != null) {
                    pAGMAdapterGb.getBiddingToken(gb(context, pAGMAdapterGb, kfVar, map), pAGMRtbCallback);
                    return;
                } else {
                    pAGMRtbCallback.onFailure(new PAGMErrorModel(70003, "get adn adapter fail"));
                    return;
                }
            }
            pAGMRtbCallback.onFailure(new PAGMErrorModel(10004, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(10004)));
        } catch (Throwable th) {
            pAGMRtbCallback.onFailure(new PAGMErrorModel(70003, "get bidding token crash: " + th.getMessage()));
        }
    }

    public JSONObject pFY() {
        JSONObject jSONObject = new JSONObject();
        for (String str : pFY.gb()) {
            PAGMAdapter pAGMAdapterGb = gb().gb(str);
            if (pAGMAdapterGb != null) {
                try {
                    jSONObject.put(str, pAGMAdapterGb.getSDKVersionInfo());
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMAdapterManager", th.getMessage());
                }
            }
        }
        return jSONObject;
    }

    private PAGMRtbConfiguration gb(Context context, @NonNull PAGMAdapter pAGMAdapter, kf kfVar, Map<String, Object> map) {
        return new PAGMRtbConfiguration(context, gb(kfVar, map), gb(pAGMAdapter, map));
    }

    private Bundle gb(kf kfVar, Map<String, Object> map) {
        Bundle bundleGb = gb(kfVar.nU());
        bundleGb.putString("adn_slot_id", kfVar.YM());
        bundleGb.putInt("ad_type", kfVar.Rct());
        return bundleGb;
    }

    public static int gb(Map<String, Object> map) {
        if (map != null && map.containsKey("key_mute_status")) {
            Object obj = map.get("key_mute_status");
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return -1;
    }

    public static Bundle gb(@NonNull PAGMAdapter pAGMAdapter, Map<String, Object> map) {
        Bundle bundle;
        try {
            if (map != null) {
                String str = (String) map.get(PAGMConst.KEY_SCENARIO);
                Bundle bundle2 = (Bundle) map.get("publisher_bundle");
                if (bundle2 == null || (bundle = bundle2.getBundle(pAGMAdapter.getClass().getName())) == null) {
                    bundle = new Bundle();
                }
                bundle.putString(PAGMConst.KEY_SCENARIO, str);
                return bundle;
            }
            return new Bundle();
        } catch (Throwable unused) {
            return new Bundle();
        }
    }

    public static Bundle gb(int i, String str, JSONObject jSONObject, Map<String, Object> map) throws JSONException {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().gb(str);
        JSONObject jSONObjectJsonObjectInit = null;
        JSONObject jSONObjectGb = (axVarGb == null || i != 1) ? null : axVarGb.gb();
        if (jSONObjectGb != null) {
            try {
                jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(jSONObjectGb.toString());
            } catch (JSONException unused) {
            }
            if (jSONObject != null && jSONObjectJsonObjectInit != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        jSONObjectJsonObjectInit.put(next, jSONObject.opt(next));
                    } catch (JSONException unused2) {
                    }
                }
            }
            jSONObject = jSONObjectJsonObjectInit;
        }
        Bundle bundleGb = gb(jSONObject);
        if (map != null) {
            bundleGb.putString(PAGMConst.KEY_MEDIATION_LINK_ID, String.valueOf(map.get(PAGMConst.KEY_MEDIATION_LINK_ID)));
            bundleGb.putString(PAGMConst.KEY_MEDIATION_REQ_ID, String.valueOf(map.get(PAGMConst.KEY_MEDIATION_REQ_ID)));
            bundleGb.putString(PAGMConst.KEY_MEDIATION_PRIME_RIT, String.valueOf(map.get(PAGMConst.KEY_MEDIATION_PRIME_RIT)));
            try {
                bundleGb.putInt("sub_ad_type", ((Integer) map.get("tt_ad_sub_type")).intValue());
                bundleGb.putLong(PAGMConst.KEY_MEDIATION_WATERFALL_ID, ((Long) map.get(PAGMConst.KEY_MEDIATION_WATERFALL_ID)).longValue());
            } catch (Throwable unused3) {
            }
            bundleGb.putString(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION, String.valueOf(map.get(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION)));
            Object obj = map.get(PAGMConst.KEY_MEDIATION_BIDDING_PARAMS);
            if (obj instanceof String) {
                bundleGb.putString(PAGMConst.KEY_MEDIATION_BIDDING_PARAMS, String.valueOf(obj));
            }
            try {
                Object obj2 = map.get("key_mediation_rit_req_type");
                if (obj2 instanceof Integer) {
                    bundleGb.putInt(PAGMConst.KEY_MEDIATION_REQ_TYPE, ((Integer) obj2).intValue());
                }
            } catch (Exception unused4) {
            }
        }
        bundleGb.putString("adn_name", str);
        return bundleGb;
    }

    public static Bundle gb(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle.putString(next, jSONObject.getString(next));
                }
            } catch (Throwable unused) {
            }
        }
        return bundle;
    }

    @NonNull
    public JSONArray gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, Context context, kf kfVar) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONArray.put(jSONObject);
        if (axVar != null && context != null && kfVar != null) {
            try {
                PAGMAdapter pAGMAdapterGb = gb(kfVar.pn());
                if (pAGMAdapterGb != null) {
                    PAGMBannerSize pAGMBannerSizeMappingSize = PAGMBannerUtils.mappingSize(gb(1, kfVar.pn(), kfVar.nU(), (Map<String, Object>) null), new PAGMBannerSize(axVar.fw(), axVar.BPf()), pAGMAdapterGb.supportBannerSizeCollection(context));
                    if (pAGMBannerSizeMappingSize != null) {
                        jSONObject.put("width", pAGMBannerSizeMappingSize.getWidth());
                        jSONObject.put("height", pAGMBannerSizeMappingSize.getHeight());
                        return jSONArray;
                    }
                    jSONObject.put("width", -1);
                    jSONObject.put("height", -1);
                }
            } catch (Throwable unused) {
            }
        }
        return jSONArray;
    }
}
