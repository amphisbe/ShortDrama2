package com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pn;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY {
    private static volatile pFY gb;
    private Map<String, pn> pFY = new HashMap();
    private final AtomicBoolean ax = new AtomicBoolean(false);
    private final List<Ofk> gq = new ArrayList();

    public static pFY gb() {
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

    public void pFY() {
        if (this.ax.get()) {
            return;
        }
        String strPFY = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Is().pFY("splash_config");
        if (TextUtils.isEmpty(strPFY)) {
            return;
        }
        String strPFY2 = com.bytedance.sdk.openadsdk.mediation.Is.gb.pFY(strPFY, com.bytedance.sdk.openadsdk.mediation.Is.gb.gb());
        if (strPFY2 != null && !TextUtils.isEmpty(strPFY2)) {
            try {
                JSONArray jSONArray = new JSONArray(strPFY2);
                HashMap map = new HashMap();
                int length = jSONArray.length();
                HashSet hashSet = new HashSet();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    hashSet.add(jSONObject.optString("rit_id"));
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVarGb = com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq.gb(jSONObject);
                    if (gqVarGb != null) {
                        pn pnVar = (pn) map.get(gqVarGb.ixo());
                        if (pnVar == null) {
                            pnVar = new pn(gqVarGb.ixo(), gqVarGb.pst(), gqVarGb.Lb());
                        }
                        if (gqVarGb.nU() != 0) {
                            pnVar.gb(gqVarGb);
                        } else {
                            pnVar.pFY(gqVarGb);
                        }
                        map.put(gqVarGb.ixo(), pnVar);
                    }
                }
                for (pn pnVar2 : map.values()) {
                    pnVar2.gb();
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVarPFY = pnVar2.pFY();
                    if (gqVarPFY != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb(gqVarPFY);
                    }
                }
                this.pFY = map;
            } catch (JSONException unused) {
            }
        }
        this.ax.set(true);
        synchronized (this.gq) {
            try {
                if (!this.gq.isEmpty()) {
                    for (final Ofk ofk : this.gq) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new com.bytedance.sdk.component.Ofk.Ofk("pamg_parsed") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.pFY.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ofk.gb();
                            }
                        });
                    }
                    this.gq.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private pFY() {
    }

    public void gb(Map<String, pn> map, JSONArray jSONArray) {
        String strGb;
        if (map == null) {
            return;
        }
        this.pFY = map;
        if (jSONArray.length() <= 0 || (strGb = com.bytedance.sdk.openadsdk.mediation.Is.gb.gb(jSONArray.toString(), com.bytedance.sdk.openadsdk.mediation.Is.gb.gb())) == null || TextUtils.isEmpty(strGb)) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.Is().gb("splash_config", strGb);
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gb(String str) {
        Map<String, pn> map;
        if (TextUtils.isEmpty(str) || (map = this.pFY) == null) {
            return null;
        }
        if (map.isEmpty()) {
            pFY();
        }
        pn pnVar = this.pFY.get(str);
        if (pnVar == null) {
            return null;
        }
        return pnVar.pFY();
    }

    public void gb(Ofk ofk) {
        if (this.ax.get()) {
            ofk.gb();
            return;
        }
        synchronized (this.gq) {
            try {
                if (this.ax.get()) {
                    ofk.gb();
                } else {
                    this.gq.add(ofk);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, Is is) {
        pn pnVar = this.pFY.get(is.jK());
        if (pnVar != null) {
            pnVar.gb(axVar, is.jK());
        }
    }
}
