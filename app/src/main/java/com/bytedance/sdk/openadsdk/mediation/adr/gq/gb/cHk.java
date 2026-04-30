package com.bytedance.sdk.openadsdk.mediation.adr.gq.gb;

import android.text.TextUtils;
import android.view.View;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.JSON;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class cHk extends gb {
    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public String gb() {
        return PAGMConst.ADN_NAME_APPLOVIN;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.gb, com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(View view, com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
        Map<String, Object> map;
        JSONObject jSONObject;
        super.gb(view, axVar);
        if (axVar == null || (map = axVar.pFY) == null || map.isEmpty() || (jSONObject = axVar.gb) == null || jSONObject.length() == 0) {
            return;
        }
        gb(axVar.pFY.get("applovin_ad"), axVar, view);
    }

    private void pFY(String str) {
        com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pFY;
        try {
            JSONObject jSONObjectBuild = JSON.build(str);
            String string = JSON.getString(jSONObjectBuild, "event_id");
            JSONArray jsonArray = JSON.getJsonArray(jSONObjectBuild, "ads");
            if (!TextUtils.isEmpty(string) && jsonArray != null && jsonArray.length() > 0 && (pFY = new com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY().gb(string).pFY(str)) != null && pFY.gb()) {
                gb(string, pFY);
            }
        } catch (Throwable unused) {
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
        gb(axVar.pFY.get("applovin_ad"), axVar, null);
    }

    private void gb(Object obj, com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar, View view) {
        String mediationServeId;
        String strValueOf;
        AppLovinAdImpl appLovinAdImplGb;
        long adIdNumber;
        try {
            if (obj == null) {
                gq.gb(gb(), 21, null, axVar);
                return;
            }
            try {
                appLovinAdImplGb = gb(obj);
            } catch (Throwable unused) {
                mediationServeId = null;
            }
            if (appLovinAdImplGb != null) {
                mediationServeId = appLovinAdImplGb.getMediationServeId();
                try {
                    adIdNumber = appLovinAdImplGb.getAdIdNumber();
                } catch (Throwable unused2) {
                }
                strValueOf = adIdNumber > 0 ? String.valueOf(adIdNumber) : null;
            } else {
                strValueOf = null;
                mediationServeId = null;
            }
            if (TextUtils.isEmpty(mediationServeId)) {
                gq.gb(gb(), 22, null, axVar);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfyGb = this.gb.gb(mediationServeId);
            if (pfyGb != null && pfyGb.gb()) {
                com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gbVarPFY = com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.pFY(gb());
                if (gbVarPFY != null && gbVarPFY.gb(JSON.getInt(axVar.gb, "adtype"))) {
                    pFY.gb(pfyGb, axVar);
                    if (com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.ax(gb())) {
                        pFY.gb(gb(), view, pfyGb, axVar, pFY.gb(gb(), strValueOf));
                        return;
                    }
                    return;
                }
                return;
            }
            gq.gb(gb(), 23, null, axVar);
        } catch (Exception unused3) {
        }
    }

    private AppLovinAdImpl gb(Object obj) {
        if (obj instanceof AppLovinAdImpl) {
            return (AppLovinAdImpl) obj;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.gb, com.bytedance.sdk.openadsdk.mediation.adr.gq.gb
    public void gb(String str) {
        super.gb(str);
        if (!TextUtils.isEmpty(str) && str.contains("{") && str.contains("event_id") && str.contains("ads")) {
            pFY(str);
        }
    }
}
