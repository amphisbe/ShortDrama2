package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Rct implements ax {
    private long ax;
    private String gb;
    private long gq;
    private long pFY;

    public void gb(String str) {
        this.gb = str;
    }

    public void ax(long j) {
        this.gq = j;
    }

    public void gb(long j) {
        this.pFY = j;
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
            jSONObject.put("preload_url", this.gb);
            jSONObject.put("preload_size", this.pFY);
            jSONObject.put("load_time", this.ax);
            jSONObject.put("local_cache", this.gq);
        } catch (Throwable th) {
            CJb.ax("LoadVideoSuccessModel", th.getMessage());
        }
    }
}
