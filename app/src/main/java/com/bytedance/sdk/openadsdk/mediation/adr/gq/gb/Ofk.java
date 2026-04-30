package com.bytedance.sdk.openadsdk.mediation.adr.gq.gb;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.JSON;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.t;
import com.vungle.ads.BaseAd;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
class Ofk extends gb {
    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public String gb() {
        return PAGMConst.ADN_NAME_LIFTOFF;
    }

    private void pFY(String str) {
        JSONArray jsonArray;
        com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pFY;
        try {
            JSONObject jSONObjectBuild = JSON.build(str);
            if (jSONObjectBuild == null || (jsonArray = JSON.getJsonArray(jSONObjectBuild, "ads")) == null || jsonArray.length() <= 0) {
                return;
            }
            int length = jsonArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSON.getJSONObject(jsonArray, i);
                    if (jSONObject != null && jSONObject.has(t.c)) {
                        String string = JSON.getString(JSON.getJsonObject(jSONObject, t.c), "id");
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
    public void gb(com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
        Map<String, Object> map;
        JSONObject jSONObject;
        super.gb(axVar);
        if (axVar == null || (map = axVar.pFY) == null || map.isEmpty() || (jSONObject = axVar.gb) == null || jSONObject.length() == 0) {
            return;
        }
        gb(axVar.pFY.get("raw_adn_ad_obj"), axVar, null);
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
        try {
            if (!(obj instanceof BaseAd)) {
                gq.gb(gb(), 21, null, axVar);
                return;
            }
            BaseAd baseAd = (BaseAd) obj;
            String eventId = baseAd.getEventId();
            if (TextUtils.isEmpty(eventId)) {
                gq.gb(gb(), 22, null, axVar);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfyGb = this.gb.gb(eventId);
            if (pfyGb != null && pfyGb.gb()) {
                com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gbVarPFY = com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.pFY(gb());
                if (gbVarPFY != null && gbVarPFY.gb(JSON.getInt(axVar.gb, "adtype"))) {
                    pFY.gb(pfyGb, axVar);
                    if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.ax(gb())) {
                        pFY.gb(gb(), view, pfyGb, axVar, pFY.gb(gb(), baseAd.getCreativeId()));
                        return;
                    }
                    return;
                }
                return;
            }
            gq.gb(gb(), 23, null, axVar);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.gb, com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(String str) {
        super.gb(str);
        if (!TextUtils.isEmpty(str) && str.contains("ads") && str.contains(t.c)) {
            pFY(str);
        }
    }
}
