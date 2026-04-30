package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq implements ax {
    public int ax;
    public long gb;
    public int gq = 0;
    public long pFY;

    public void gb(long j) {
        this.gb = j;
    }

    public void pFY(long j) {
        this.pFY = j;
    }

    public void gb(int i) {
        this.ax = i;
    }

    public void pFY(int i) {
        this.gq = i;
    }

    @Override // com.bytedance.sdk.openadsdk.gq.jK.pFY.ax
    public void gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.gb);
            jSONObject.put("buffers_time", this.pFY);
            jSONObject.put("break_reason", this.ax);
            jSONObject.put("video_backup", this.gq);
        } catch (Throwable th) {
            CJb.ax("FeedBreakModel", th.getMessage());
        }
    }
}
