package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class id implements ax {
    private final String gb;
    private final long pFY;

    @Override // com.bytedance.sdk.openadsdk.gq.jK.pFY.ax
    public void gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.gb);
            jSONObject.put("preload_size", this.pFY);
        } catch (Throwable th) {
            CJb.ax("LoadVideoCancelModel", th.getMessage());
        }
    }

    public id(String str, long j) {
        this.gb = str;
        this.pFY = j;
    }
}
