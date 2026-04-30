package com.bytedance.sdk.openadsdk.mediation.adr.gb.gq;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.JSON;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.cHk;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax implements pFY {
    private static volatile ax gb;

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.pFY
    public JSONObject gb() {
        pFY pfy = cHk.cHk;
        if (pfy != null) {
            return pfy.gb();
        }
        return null;
    }

    public static ax pFY() {
        if (gb == null) {
            synchronized (ax.class) {
                try {
                    if (gb == null) {
                        gb = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private ax() {
    }

    public boolean ax() {
        return JSON.getBoolean(gb(), "enable", false);
    }

    public com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gb(String str) {
        JSONArray jSONArrayGq;
        if (!TextUtils.isEmpty(str) && (jSONArrayGq = gq()) != null) {
            int length = jSONArrayGq.length();
            for (int i = 0; i < length; i++) {
                com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gbVarGb = com.bytedance.sdk.openadsdk.mediation.adr.ax.gb.gb(JSON.getJSONObject(jSONArrayGq, i));
                if (gbVarGb != null && !TextUtils.isEmpty(gbVarGb.gb) && gbVarGb.gb.equalsIgnoreCase(str)) {
                    return gbVarGb;
                }
            }
        }
        return null;
    }

    public JSONArray gq() {
        return JSON.getJsonArray(gb(), "adns");
    }
}
