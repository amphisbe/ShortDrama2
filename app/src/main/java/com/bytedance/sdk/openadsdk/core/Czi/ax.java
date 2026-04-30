package com.bytedance.sdk.openadsdk.core.Czi;

import com.bytedance.sdk.component.Czi.pFY.gq;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.eo;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax {
    private static JSONObject pFY(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("timestamp", j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static void gb(String str, long j) {
        JSONObject jSONObjectPFY = pFY(str, j);
        gq gqVarPFY = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().pFY();
        gqVarPFY.pFY(iwK.gq("/api/ad/union/sdk/stats/"));
        gqVarPFY.gq(jSONObjectPFY.toString());
        gqVarPFY.gb(6);
        gqVarPFY.gb("uploadFrequentEvent");
        gqVarPFY.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.Czi.ax.1
            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
            }

            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                iOException.getMessage();
                if (axVar != null) {
                    eo.gb(axVar.gq());
                }
            }
        });
    }
}
