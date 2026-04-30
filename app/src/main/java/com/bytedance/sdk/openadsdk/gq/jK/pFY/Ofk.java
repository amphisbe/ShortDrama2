package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Ofk implements ax {
    private int ax;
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
            jSONObject.put("video_start_duration", this.gb);
            jSONObject.put("video_cache_size", this.pFY);
            jSONObject.put("is_auto_play", this.ax);
        } catch (Throwable th) {
            CJb.ax("FeedPlayModel", th.getMessage());
        }
    }
}
