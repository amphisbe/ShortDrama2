package com.mbridge.msdk.out.reveue;

import android.text.TextUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class MBridgeRevenueParamsEntityForTradPlus extends MBridgeRevenueParamsEntity {
    public void setTradPlusAdInfo(String str) {
        String strReplace;
        if (!TextUtils.isEmpty(str)) {
            try {
                String strReplace2 = str.replace("\"", "\\\"").replace("----------------------\n", "{\"").replaceAll("(?<!\"):(?!\")", "\":\"").replace(IOUtils.LINE_SEPARATOR_UNIX, "\",\"");
                if (strReplace2.endsWith("\"")) {
                    strReplace = (strReplace2 + "}").replace(",\"}", "}");
                } else {
                    strReplace = strReplace2 + "\"}";
                }
                JSONObject jSONObjectJsonObjectInit = MintegralNetworkBridge.jsonObjectInit(strReplace);
                setAdType(jSONObjectJsonObjectInit.optInt("placementAdType") + "");
                setMediationUnitId(jSONObjectJsonObjectInit.optString("tpAdUnitId"));
                setNetworkName(jSONObjectJsonObjectInit.optString("adSourceName"));
                setBidType(Boolean.valueOf(jSONObjectJsonObjectInit.optBoolean("isBiddingNetwork", false)));
                setRevenue(jSONObjectJsonObjectInit.optString("ecpm", ""));
                setPrecision(jSONObjectJsonObjectInit.optString("ecpmPrecision", ""));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("instanceName", jSONObjectJsonObjectInit.optString("adSourceName", ""));
                jSONObject.put("instanceId", jSONObjectJsonObjectInit.optString("adSourceId", ""));
                setNetworkInfo(jSONObject);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        setSourceData(str, str);
    }

    public MBridgeRevenueParamsEntityForTradPlus(String str, String str2) {
        super(str, str2);
        setMediationName("TradPlus");
    }

    @Override // com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity
    public void setDspInfo(String str, String str2) {
        super.setDspInfo(str, str2);
    }
}
