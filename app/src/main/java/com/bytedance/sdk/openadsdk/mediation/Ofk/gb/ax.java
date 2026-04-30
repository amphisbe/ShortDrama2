package com.bytedance.sdk.openadsdk.mediation.Ofk.gb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax implements pFY<com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi> {
    private Context gb;

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    /* JADX INFO: renamed from: gb, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void pFY(com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi czi) {
        if (this.gb != null && czi != null) {
            ED edGb = ED.gb("pagm_freqctl_" + czi.pFY(), this.gb);
            String strGq = czi.gq();
            JSONObject jSONObjectGb = gb(czi, true);
            if (jSONObjectGb != null) {
                edGb.gb(strGq, jSONObjectGb.toString());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    public synchronized void pFY(String str) {
        if (this.gb != null && !TextUtils.isEmpty(str)) {
            ED.gb("pagm_freqctl_".concat(String.valueOf(str)), this.gb).Czi(str);
        }
    }

    public ax(Context context) {
        if (context != null) {
            this.gb = context.getApplicationContext();
        }
    }

    private void ax(com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi czi) {
        if (this.gb == null || czi == null || !czi.id()) {
            return;
        }
        ED edGb = ED.gb("pagm_freqctl_" + czi.pFY(), this.gb);
        JSONObject jSONObjectGb = gb(czi, false);
        if (jSONObjectGb != null) {
            edGb.gb(czi.gq(), jSONObjectGb.toString());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    public synchronized void pFY(String str, String str2) {
        if (this.gb != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ED.gb("pagm_freqctl_".concat(String.valueOf(str)), this.gb).Czi(str + "_" + str2);
        }
    }

    private JSONObject gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi czi, boolean z) {
        if (czi == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unity_id", czi.gq());
            if (czi.gb()) {
                jSONObject.put("adn_rit_show_rules_version", czi.cHk());
            } else {
                jSONObject.put("waterfall_show_rules_version", czi.jK());
            }
            jSONObject.put("timing_mode", czi.Czi());
            jSONObject.put("show_freqctl_rules", z ? czi.Is() : czi.Rct());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.pFY
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public synchronized void gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi czi) {
        if (czi != null) {
            ax(czi);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public synchronized com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi ax(String str) {
        if (this.gb == null) {
            return null;
        }
        return gb(ED.gb("pagm_freqctl_".concat(String.valueOf(str)), this.gb).pFY(str, ""), false);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.gb.cHk
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public synchronized com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi ax(String str, String str2) {
        if (this.gb == null) {
            return null;
        }
        return gb(ED.gb("pagm_freqctl_".concat(String.valueOf(str)), this.gb).pFY(str + "_" + str2, ""), true);
    }

    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi gb(String str, boolean z) {
        String string;
        String string2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
            String[] strArrSplit = jSONObjectJsonObjectInit.getString("unity_id").split("_");
            String str2 = strArrSplit.length > 0 ? strArrSplit[0] : "";
            String str3 = strArrSplit.length > 1 ? strArrSplit[1] : "";
            if (z) {
                string2 = jSONObjectJsonObjectInit.getString("adn_rit_show_rules_version");
                string = "";
            } else {
                string = jSONObjectJsonObjectInit.getString("waterfall_show_rules_version");
                string2 = "";
            }
            return new com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi(str2, str3, string, string2, jSONObjectJsonObjectInit.getInt("timing_mode"), jSONObjectJsonObjectInit.getString("show_freqctl_rules"));
        } catch (JSONException unused) {
            return null;
        }
    }
}
