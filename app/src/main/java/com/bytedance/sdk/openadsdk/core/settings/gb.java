package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.openadsdk.core.settings.Rct;
import com.bytedance.sdk.openadsdk.core.settings.jK;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb extends Rct {
    public gb() {
        super("tt_set_apm.prop", new Rct.gb() { // from class: com.bytedance.sdk.openadsdk.core.settings.gb.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.Rct.gb
            public void gb() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.Rct.gb
            public void pFY() {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.jK
    public void gb(JSONObject jSONObject) {
        jK.gb gbVarGb = gb();
        if (jSONObject.has("apm_url")) {
            gbVarGb.gb("apm_url", jSONObject.optString("apm_url"));
        }
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("perf_con");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("perf_con_apm")) {
                    gbVarGb.gb("perf_con_apm", jSONObjectOptJSONObject.optInt("perf_con_apm"));
                }
            } catch (Exception unused) {
            }
        }
        gbVarGb.gb();
        gq();
    }
}
