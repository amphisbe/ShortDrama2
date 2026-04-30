package com.bytedance.sdk.openadsdk.gq.pFY;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ax implements pFY {
    pFY gb;

    @Override // com.bytedance.sdk.openadsdk.gq.pFY.pFY
    public void gb(JSONObject jSONObject, long j) throws JSONException {
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.gb(jSONObject, j);
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j);
    }
}
