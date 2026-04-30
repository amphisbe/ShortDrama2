package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY implements ax {
    private int ax;
    private long gb;
    private int gq;
    private long pFY;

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
            jSONObject.put("buffers_time", this.gb);
            jSONObject.put("total_duration", this.pFY);
            jSONObject.put("vbtt_skip_type", this.ax);
            jSONObject.put("skip_reason", this.gq);
        } catch (Throwable th) {
            CJb.ax("EndcardSkipModel", th.getMessage());
        }
    }
}
