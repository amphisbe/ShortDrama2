package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class cHk implements ax {
    private int ax = 0;
    private long gb;
    private long pFY;

    public void gb(long j) {
        this.gb = j;
    }

    public void gb(int i) {
        this.ax = i;
    }

    public void pFY(long j) {
        this.pFY = j;
    }

    @Override // com.bytedance.sdk.openadsdk.gq.jK.pFY.ax
    public void gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.gb);
            jSONObject.put("buffers_time", this.pFY);
            jSONObject.put("video_backup", this.ax);
        } catch (Throwable th) {
            CJb.ax("FeedOverModel", th.getMessage());
        }
    }
}
