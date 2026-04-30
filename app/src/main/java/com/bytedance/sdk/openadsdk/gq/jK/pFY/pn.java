package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pn implements ax {
    private final int ax;
    private long gb;
    private final int gq;
    private final String jK;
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
            jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, this.ax);
            jSONObject.put("extra_error_code", this.gq);
            jSONObject.put(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, this.jK);
        } catch (Throwable th) {
            CJb.ax("PlayErrorModel", th.getMessage());
        }
    }

    public void pFY(long j) {
        this.pFY = j;
    }

    public pn(com.bykv.vk.openvk.gb.gb.gb.ax.gb gbVar) {
        this.ax = gbVar.gb();
        this.gq = gbVar.pFY();
        this.jK = gbVar.ax();
    }
}
