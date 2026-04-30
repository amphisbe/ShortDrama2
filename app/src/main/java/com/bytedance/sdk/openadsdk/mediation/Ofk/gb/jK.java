package com.bytedance.sdk.openadsdk.mediation.Ofk.gb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK implements gq<com.bytedance.sdk.openadsdk.mediation.gq.Czi.id> {
    private Context gb;

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public synchronized void pFY(com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVar) {
        try {
            if (this.gb != null && idVar != null) {
                ED edGb = ED.gb("pagm_pacing_" + idVar.pFY(), this.gb);
                String strGq = idVar.gq();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("unity_id", idVar.gq());
                    if (!idVar.gb()) {
                        jSONObject.put("waterfall_show_rules_version", idVar.jK());
                        jSONObject.put("adn_rit_show_rules_version", idVar.cHk());
                    }
                    jSONObject.put("timing_mode", idVar.Czi());
                    StringBuilder sb = new StringBuilder();
                    sb.append(idVar.Is());
                    jSONObject.put("show_pacing", sb.toString());
                    jSONObject.put("show_pacing_rule_id", idVar.Rct());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(idVar.Db());
                    jSONObject.put("show_time", sb2.toString());
                    edGb.gb(strGq, jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    public synchronized void pFY(String str) {
        if (this.gb != null && !TextUtils.isEmpty(str)) {
            ED.gb("pagm_pacing_".concat(String.valueOf(str)), this.gb).Czi(str);
        }
    }

    public jK(Context context) {
        if (context != null) {
            this.gb = context.getApplicationContext();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    public synchronized void pFY(String str, String str2) {
        if (this.gb != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ED.gb("pagm_pacing_".concat(String.valueOf(str)), this.gb).Czi(str + "_" + str2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public synchronized com.bytedance.sdk.openadsdk.mediation.gq.Czi.id ax(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return gb(ED.gb("pagm_pacing_".concat(String.valueOf(str)), this.gb).pFY(str, ""), false);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public synchronized com.bytedance.sdk.openadsdk.mediation.gq.Czi.id ax(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return gb(ED.gb("pagm_pacing_".concat(String.valueOf(str)), this.gb).pFY(str + "_" + str2, ""), true);
    }

    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.id gb(String str, boolean z) {
        String str2;
        String string;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
            String[] strArrSplit = jSONObjectJsonObjectInit.getString("unity_id").split("_");
            String str3 = strArrSplit.length > 0 ? strArrSplit[0] : "";
            String str4 = strArrSplit.length > 1 ? strArrSplit[1] : "";
            if (z) {
                str2 = "";
                string = str2;
            } else {
                String string2 = jSONObjectJsonObjectInit.getString("waterfall_show_rules_version");
                string = jSONObjectJsonObjectInit.getString("adn_rit_show_rules_version");
                str2 = string2;
            }
            return new com.bytedance.sdk.openadsdk.mediation.gq.Czi.id(str3, str4, str2, string, jSONObjectJsonObjectInit.getInt("timing_mode"), jSONObjectJsonObjectInit.getString("show_pacing"), jSONObjectJsonObjectInit.getString("show_pacing_rule_id"), jSONObjectJsonObjectInit.getString("show_time"));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.gq
    public synchronized void gb(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVarAx = ax(str);
        idVarAx.gb(j);
        pFY(idVarAx);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.gq
    public synchronized void gb(String str, String str2, long j) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVarAx = ax(str, str2);
            idVarAx.gb(j);
            pFY(idVarAx);
        }
    }
}
