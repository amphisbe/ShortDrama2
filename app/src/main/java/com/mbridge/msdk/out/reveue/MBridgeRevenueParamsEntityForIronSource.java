package com.mbridge.msdk.out.reveue;

import android.text.TextUtils;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class MBridgeRevenueParamsEntityForIronSource extends MBridgeRevenueParamsEntity {
    public void setIronSourceImpressionDataString(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            setMediationUnitId(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String str3 = "{" + str2 + "}";
        try {
            setSourceData(str3, str3);
            JSONObject jSONObjectJsonObjectInit = MintegralNetworkBridge.jsonObjectInit(str3);
            setNetworkName(jSONObjectJsonObjectInit.optString("adNetwork", ""));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("instanceName", jSONObjectJsonObjectInit.optString("instanceName", ""));
            jSONObject.put("instanceId", jSONObjectJsonObjectInit.optString("instanceId", ""));
            setNetworkInfo(jSONObject);
            setAdType(jSONObjectJsonObjectInit.optString(OutOfContextTestingActivity.AD_UNIT_KEY, ""));
            setRevenue(jSONObjectJsonObjectInit.optString("revenue", ""));
            setPrecision(jSONObjectJsonObjectInit.optString("precision", ""));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public MBridgeRevenueParamsEntityForIronSource(String str, String str2) {
        super(str, str2);
        setMediationName("IronSource");
    }

    @Override // com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity
    public void setDspInfo(String str, String str2) {
        super.setDspInfo(str, str2);
    }
}
