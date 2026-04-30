package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Db implements ax {
    public long ax;
    public long gb;
    public int pFY;

    public void gb(long j) {
        this.gb = j;
    }

    public void gb(int i) {
        this.pFY = i;
    }

    public void pFY(long j) {
        this.ax = j;
    }

    @Override // com.bytedance.sdk.openadsdk.gq.jK.pFY.ax
    public void gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.gb);
            jSONObject.put("buffers_count", this.pFY);
            jSONObject.put("total_duration", this.ax);
        } catch (Throwable th) {
            CJb.ax("PlayBufferModel", th.getMessage());
        }
    }
}
