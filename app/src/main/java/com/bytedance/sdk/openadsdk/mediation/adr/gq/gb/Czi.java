package com.bytedance.sdk.openadsdk.mediation.adr.gq.gb;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.JSON;
import com.five_corp.ad.FiveAdCustomLayout;
import com.five_corp.ad.FiveAdInterstitial;
import com.five_corp.ad.FiveAdNative;
import com.five_corp.ad.FiveAdVideoReward;
import com.five_corp.ad.internal.ad.a;
import com.safedk.android.analytics.brandsafety.m;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class Czi extends gb {
    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public String gb() {
        return PAGMConst.ADN_NAME_LINE;
    }

    private void pFY(String str) {
        JSONArray jsonArray;
        com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pFY;
        try {
            JSONObject jSONObjectBuild = JSON.build(str);
            if (jSONObjectBuild == null || !jSONObjectBuild.has("t") || !jSONObjectBuild.has(m.r) || (jsonArray = JSON.getJsonArray(jSONObjectBuild, m.r)) == null || jsonArray.length() <= 0) {
                return;
            }
            int length = jsonArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSON.getJSONObject(jsonArray, i);
                    if (jSONObject != null && jSONObject.has("ad")) {
                        String string = JSON.getString(JSON.getJsonObject(jSONObject, "ad"), "ots");
                        if (!TextUtils.isEmpty(string) && (pFY = new com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY().gb(string).pFY(jSONObject.toString())) != null && pFY.gb()) {
                            gb(string, pFY);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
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
        gb(axVar.pFY.get("raw_adn_ad_obj"), axVar, view);
    }

    private void gb(Object obj, com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar, View view) {
        String str;
        long j;
        try {
            if (obj == null) {
                gq.gb(gb(), 21, null, axVar);
                return;
            }
            try {
                a aVarGb = gb(obj);
                str = aVarGb.b;
                try {
                    j = aVarGb.d.c;
                } catch (Throwable unused) {
                    j = 0;
                }
            } catch (Throwable unused2) {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                gq.gb(gb(), 22, null, axVar);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfyGb = this.gb.gb(str);
            if (pfyGb != null && pfyGb.gb()) {
                com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gbVarPFY = com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.pFY(gb());
                if (gbVarPFY != null && gbVarPFY.gb(JSON.getInt(axVar.gb, "adtype"))) {
                    pFY.gb(pfyGb, axVar);
                    if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.ax(gb())) {
                        pFY.gb(gb(), view, pfyGb, axVar, pFY.gb(gb(), String.valueOf(j)));
                        return;
                    }
                    return;
                }
                return;
            }
            gq.gb(gb(), 23, null, axVar);
        } catch (Throwable unused3) {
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
        gb(axVar.pFY.get("raw_adn_ad_obj"), axVar, null);
    }

    private a gb(Object obj) {
        if (obj instanceof FiveAdVideoReward) {
            return ((FiveAdVideoReward) obj).i.l.b;
        }
        if (obj instanceof FiveAdNative) {
            return ((FiveAdNative) obj).j.l.b;
        }
        if (obj instanceof FiveAdInterstitial) {
            return ((FiveAdInterstitial) obj).i.l.b;
        }
        if (obj instanceof FiveAdCustomLayout) {
            return ((FiveAdCustomLayout) obj).k.l.b;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.gb, com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(String str) {
        super.gb(str);
        if (!TextUtils.isEmpty(str) && str.contains("[") && str.contains(m.r) && str.contains("ots") && str.contains("ad")) {
            pFY(str);
        }
    }
}
