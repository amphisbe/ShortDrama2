package com.bytedance.sdk.openadsdk.mediation.LQ;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb implements pFY {
    private static volatile gb gb;
    private Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax> ax = new ConcurrentHashMap();
    private ED pFY = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Db();

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public void pFY() {
        String strPFY = com.bytedance.sdk.openadsdk.mediation.Is.pFY.pFY(this.pFY.pFY("adn_config"));
        if (strPFY == null || TextUtils.isEmpty(strPFY)) {
            return;
        }
        try {
            pFY(PangleNetworkBridge.jsonObjectInit(strPFY));
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.pFY
    public void a_(JSONObject jSONObject) {
        if (jSONObject != null) {
            pFY(jSONObject);
            String strGb = com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(jSONObject.toString());
            if (strGb == null || TextUtils.isEmpty(strGb)) {
                return;
            }
            this.pFY.gb("adn_config", strGb);
        }
    }

    private gb() {
    }

    private void pFY(JSONObject jSONObject) {
        this.ax.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax.gb(jSONObject.optJSONObject(next));
            if (axVarGb != null) {
                this.ax.put(next, axVarGb);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.pFY
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.ax.size() == 0) {
            pFY();
        }
        return this.ax.get(str);
    }
}
