package com.bytedance.sdk.openadsdk.mediation.LQ.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY implements com.bytedance.sdk.openadsdk.mediation.LQ.ax {
    private static volatile pFY gb;
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> pFY = new ConcurrentHashMap();

    private void gb(JSONObject jSONObject) {
        this.pFY.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVarGb = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb.gb(next, jSONObjectOptJSONObject);
            if (jSONObjectOptJSONObject != null && gbVarGb != null) {
                this.pFY.put(next, gbVarGb);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public void pFY(JSONObject jSONObject) {
        if (jSONObject != null) {
            gb(jSONObject);
            String strGb = com.bytedance.sdk.openadsdk.mediation.Is.gb.gb(jSONObject.toString(), com.bytedance.sdk.openadsdk.mediation.Is.gb.gb());
            if (strGb == null || TextUtils.isEmpty(strGb)) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Rct().gb("adn_init_config", strGb);
        }
    }

    private Set<String> cHk() {
        HashSet hashSet = new HashSet();
        if (!this.pFY.isEmpty()) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> entry : this.pFY.entrySet()) {
                com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb value = entry.getValue();
                if (value != null && !value.gq()) {
                    hashSet.add(entry.getKey());
                }
            }
        }
        return hashSet;
    }

    public static pFY gq() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public boolean ax() {
        if (this.pFY.isEmpty()) {
            jK();
        }
        return this.pFY.isEmpty();
    }

    private pFY() {
    }

    public void jK() {
        String strPFY = com.bytedance.sdk.openadsdk.mediation.Is.gb.pFY(com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Rct().pFY("adn_init_config"), com.bytedance.sdk.openadsdk.mediation.Is.gb.gb());
        if (strPFY != null && !TextUtils.isEmpty(strPFY)) {
            try {
                gb(PangleNetworkBridge.jsonObjectInit(strPFY));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb pFY(String str) {
        if (this.pFY.isEmpty()) {
            jK();
        }
        return this.pFY.get(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public synchronized void gb() {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.gb() == null) {
            return;
        }
        Set<String> setCHk = cHk();
        if (setCHk.isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("PAGMediationSDK_SDK_Init", "------------------ PAGMediation Version Information start ---------------------");
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_SDK_Init", "The currently connected PAGMediation SDK version is: 7.5.6.2");
        for (String str : setCHk) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    PAGMAdapter pAGMAdapterGb = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().gb(str);
                    if (pAGMAdapterGb != null) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationSDK_InitChecker", "The adater of [" + str + "] sdk is detected, the version number of adater is " + pAGMAdapterGb.getAdapterVersion() + ", and the version number of sdk is " + pAGMAdapterGb.getSDKVersionInfo());
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationSDK_InitChecker", "Not introduced [" + str + "] Adapter, please check the related introduction");
                    }
                }
            } catch (Throwable unused) {
            }
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("PAGMediationSDK_SDK_Init", "------------------ PAGMediation version information end --------------------- ");
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> pFY() {
        if (this.pFY.isEmpty()) {
            jK();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb>> it = this.pFY.entrySet().iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb value = it.next().getValue();
            if (value != null && value.gq()) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }
}
