package com.bytedance.sdk.openadsdk.kf.gb;

import com.facebook.internal.NativeProtocol;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK {
    public static void gb(final String str, final String str2, final int i, final String str3) {
        com.bytedance.sdk.openadsdk.kf.ax.gb(str, false, 10, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.kf.gb.jK.1
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", str2);
                jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                jSONObject.put("error_msg", str3);
                return gq.pFY().gb(str).pFY(jSONObject.toString());
            }
        });
    }
}
