package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK implements ax {
    private long gb;
    private long pFY;

    public void gb(long j) {
        this.gb = j;
    }

    @Override // com.bytedance.sdk.openadsdk.gq.jK.pFY.ax
    public void gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.gb);
            jSONObject.put("total_duration", this.pFY);
        } catch (Throwable th) {
            CJb.ax("FeedContinueModel", th.getMessage());
        }
    }

    public void pFY(long j) {
        this.pFY = j;
    }
}
