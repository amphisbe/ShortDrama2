package com.bytedance.sdk.openadsdk.kf.ax;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax {

    public static class gb {
        public final String gb;
        public final JSONObject pFY;

        public gb(String str, JSONObject jSONObject) {
            this.gb = str;
            this.pFY = jSONObject;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("device_info");
            if (jSONObjectOptJSONObject != null) {
                try {
                    jSONObjectOptJSONObject.put("gaid", com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY());
                    jSONObject.put("device_info", jSONObjectOptJSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static pFY gb() {
        return gq.gb();
    }
}
