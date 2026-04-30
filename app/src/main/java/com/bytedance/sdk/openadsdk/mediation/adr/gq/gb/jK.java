package com.bytedance.sdk.openadsdk.mediation.adr.gq.gb;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.JSON;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.safedk.android.analytics.brandsafety.m;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
class jK extends gb {
    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public String gb() {
        return "admob";
    }

    private void ax(String str) {
        JSONArray jsonArray;
        try {
            JSONObject jSONObjectBuild = JSON.build(str);
            String string = JSON.getString(jSONObjectBuild, "ad_type");
            String string2 = JSON.getString(jSONObjectBuild, "backend_query_id");
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                return;
            }
            try {
                if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gq(gb()) && (jsonArray = JSON.getJsonArray(jSONObjectBuild, "ad_networks")) != null && jsonArray.length() > 0) {
                    boolean z = false;
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = JSON.getJsonObject(JSON.getJSONObject(jsonArray, i), "ad");
                        if (jsonObject != null && jsonObject.has("ad_html")) {
                            jsonObject.remove("ad_html");
                            z = true;
                        }
                    }
                    if (z && jSONObjectBuild != null) {
                        str = jSONObjectBuild.toString();
                    }
                }
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pFY = new com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY().gb(string2).pFY(str);
            if (pFY == null || !pFY.gb()) {
                return;
            }
            gb(string2, pFY);
        } catch (Throwable unused2) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.gb, com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(View view, com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
        Map<String, Object> map;
        JSONObject jSONObject;
        super.gb(view, axVar);
        if (axVar == null || (map = axVar.pFY) == null || map.isEmpty() || (jSONObject = axVar.gb) == null || jSONObject.length() == 0) {
            return;
        }
        gb(axVar.pFY.get("admob_ad"), axVar, view);
    }

    private void pFY(String str) {
        String string;
        try {
            JSONArray jsonArray = JSON.getJsonArray(JSON.build(str), "responses");
            if (jsonArray != null) {
                int length = jsonArray.length();
                for (int i = 0; i < length; i++) {
                    try {
                        string = JSON.getString(JSON.getJsonObject(JSON.getJSONObject(jsonArray, i), "common"), "adResponseBody");
                    } catch (Throwable unused) {
                    }
                    if (!TextUtils.isEmpty(string)) {
                        ax(string);
                    } else {
                        try {
                            JSONArray jsonArray2 = JSON.getJsonArray(JSON.getJSONObject(jsonArray, i), "ad_configs");
                            if (jsonArray2 != null) {
                                int length2 = jsonArray2.length();
                                for (int i2 = 0; i2 < length2; i2++) {
                                    try {
                                        JSONObject jSONObject = JSON.getJSONObject(jsonArray2, i2);
                                        if (jSONObject != null && jSONObject.has("ad") && jSONObject.has("debug_dialog_string")) {
                                            gb(jSONObject);
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        } catch (Throwable unused4) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.gb, com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
        Map<String, Object> map;
        JSONObject jSONObject;
        super.gb(axVar);
        if (axVar == null || (map = axVar.pFY) == null || map.isEmpty() || (jSONObject = axVar.gb) == null || jSONObject.length() == 0) {
            return;
        }
        gb(axVar.pFY.get("admob_ad"), axVar, null);
    }

    private void gb(Object obj, com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar, View view) {
        try {
            if (obj == null) {
                gq.gb(gb(), 21, null, axVar);
                return;
            }
            ResponseInfo responseInfoGb = gb(obj);
            String responseId = responseInfoGb != null ? responseInfoGb.getResponseId() : null;
            if (TextUtils.isEmpty(responseId)) {
                gq.gb(gb(), 22, null, axVar);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfyGb = this.gb.gb(responseId);
            if (pfyGb != null && pfyGb.gb()) {
                com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gbVarPFY = com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.pFY(gb());
                if (gbVarPFY != null && gbVarPFY.gb(JSON.getInt(axVar.gb, "adtype"))) {
                    pFY.gb(pfyGb, axVar);
                    if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.ax(gb())) {
                        pFY.gb(gb(), view, pfyGb, axVar, pFY.gb(gb(), gb(pfyGb)));
                        return;
                    }
                    return;
                }
                return;
            }
            gq.gb(gb(), 23, null, axVar);
        } catch (Exception unused) {
        }
    }

    private String gb(com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfy) {
        String string = JSON.getString(JSON.getJsonObject(JSON.getJSONObject(JSON.getJsonArray(JSON.build(pfy.pFY), "ad_networks"), 0), "ad"), "debug_dialog");
        new HashMap();
        for (String str : string.split("&")) {
            try {
                String[] strArrSplit = str.split(m.ae);
                if (strArrSplit.length == 2) {
                    String str2 = strArrSplit[0];
                    String str3 = strArrSplit[1];
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && str2.replace("+", "").toLowerCase().startsWith("creativeid")) {
                        return str3;
                    }
                } else {
                    continue;
                }
            } catch (Throwable unused) {
            }
        }
        return pfy.gb;
    }

    private ResponseInfo gb(Object obj) {
        if (obj instanceof AppOpenAd) {
            return ((AppOpenAd) obj).getResponseInfo();
        }
        if (obj instanceof InterstitialAd) {
            return ((InterstitialAd) obj).getResponseInfo();
        }
        if (obj instanceof NativeAd) {
            return ((NativeAd) obj).getResponseInfo();
        }
        if (obj instanceof RewardedAd) {
            return ((RewardedAd) obj).getResponseInfo();
        }
        if (obj instanceof RewardedInterstitialAd) {
            return ((RewardedInterstitialAd) obj).getResponseInfo();
        }
        if (obj instanceof BaseAdView) {
            return ((BaseAdView) obj).getResponseInfo();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.gb, com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(String str) {
        super.gb(str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("[") && str.contains("\"responses\"") && str.contains("\"common\"")) {
            pFY(str);
        } else if (str.contains("{") && str.contains("\"ad_type\"") && str.contains("\"ad_networks\"") && str.contains("\"backend_query_id\"")) {
            ax(str);
        }
    }

    private void gb(JSONObject jSONObject) {
        JSONObject jsonObject;
        try {
            String string = JSON.getString(jSONObject, "ad_type");
            String string2 = JSON.getString(jSONObject, "backend_query_id");
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                return;
            }
            try {
                if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.gq(gb()) && (jsonObject = JSON.getJsonObject(jSONObject, "ad")) != null && jsonObject.has("ad_html")) {
                    jsonObject.remove("ad_html");
                }
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pFY = new com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY().gb(string2).pFY(jSONObject.toString());
            if (pFY == null || !pFY.gb()) {
                return;
            }
            gb(string2, pFY);
        } catch (Throwable unused2) {
        }
    }
}
