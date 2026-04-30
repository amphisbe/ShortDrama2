package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.component.utils.CJb;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LQ implements ax {
    private long ax;
    private String cHk;
    private String gb;
    private int gq;
    private String jK;
    private long pFY;

    public void gb(String str) {
        this.gb = str;
    }

    public void pFY(long j) {
        this.ax = j;
    }

    public void ax(String str) {
        this.cHk = str;
    }

    public void gb(long j) {
        this.pFY = j;
    }

    public void pFY(String str) {
        this.jK = str;
    }

    public void gb(int i) {
        this.gq = i;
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
            jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, this.gq);
            jSONObject.put(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, this.jK);
            jSONObject.put("error_message_server", this.cHk);
        } catch (Throwable th) {
            CJb.ax("LoadVideoErrorModel", th.getMessage());
        }
    }
}
