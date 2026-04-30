package com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax {
    private static volatile ax gb;
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> pFY = new ConcurrentHashMap();
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> ax = new ConcurrentHashMap();

    public static ax gb() {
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

    private void pFY(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarGb = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb.gb(next, jSONObjectOptJSONObject);
            if (jSONObjectOptJSONObject != null && gbVarGb != null) {
                if (gbVarGb.gq()) {
                    this.ax.put(next, gbVarGb);
                } else {
                    this.pFY.put(next, gbVarGb);
                }
            }
        }
    }

    public boolean ax() {
        return this.pFY.isEmpty() && this.ax.isEmpty();
    }

    private ax() {
    }

    public void gb(JSONObject jSONObject) {
        if (jSONObject != null) {
            pFY(jSONObject);
            String strGb = com.bytedance.sdk.openadsdk.mediation.Is.gb.gb(jSONObject.toString(), com.bytedance.sdk.openadsdk.mediation.Is.gb.gb());
            if (strGb == null || TextUtils.isEmpty(strGb)) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Rct().gb("adn_init_config", strGb);
        }
    }

    public void pFY() {
        String strPFY = com.bytedance.sdk.openadsdk.mediation.Is.gb.pFY(com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Rct().pFY("adn_init_config"), com.bytedance.sdk.openadsdk.mediation.Is.gb.gb());
        if (strPFY == null || TextUtils.isEmpty(strPFY)) {
            return;
        }
        try {
            pFY(PangleNetworkBridge.jsonObjectInit(strPFY));
        } catch (JSONException unused) {
        }
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gb(String str) {
        if (this.pFY.isEmpty()) {
            pFY();
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar = this.pFY.get(str);
        return gbVar == null ? this.ax.get(str) : gbVar;
    }

    public boolean pFY(String str) {
        return this.ax.containsKey(str);
    }

    public Collection<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> gb(boolean z) {
        if (this.pFY.isEmpty()) {
            pFY();
        }
        if (z) {
            return this.ax.values();
        }
        return this.pFY.values();
    }
}
