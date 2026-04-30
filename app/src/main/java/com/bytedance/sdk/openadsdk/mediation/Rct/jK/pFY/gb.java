package com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pn;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    private static volatile gb gb;
    private Map<String, pn> ax = new HashMap();
    private ED pFY = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.pn();

    public void pFY() {
        String strPFY = com.bytedance.sdk.openadsdk.mediation.Is.gb.pFY(this.pFY.pFY("rit_config"), com.bytedance.sdk.openadsdk.mediation.Is.gb.gb());
        if (strPFY == null || TextUtils.isEmpty(strPFY)) {
            return;
        }
        try {
            pFY(new JSONArray(strPFY));
        } catch (JSONException unused) {
        }
    }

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

    private gb() {
    }

    private void pFY(JSONArray jSONArray) {
        if (jSONArray != null) {
            HashMap map = new HashMap();
            int length = jSONArray.length();
            try {
                HashMap map2 = new HashMap();
                JSONArray jSONArray2 = new JSONArray();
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
                        if (gqVarGb.lw() == 3) {
                            map2.put(gqVarGb.ixo(), pnVar);
                            jSONArray2.put(jSONObject);
                        }
                    }
                }
                for (pn pnVar2 : map.values()) {
                    pnVar2.gb();
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVarPFY = pnVar2.pFY();
                    if (gqVarPFY != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb(gqVarPFY);
                    }
                }
                JSONArray jSONArray3 = new JSONArray();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    jSONArray3.put((String) it.next());
                }
                try {
                    SharedPreferences.Editor editorEdit = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb().getSharedPreferences("tt_mediation_rits", 0).edit();
                    editorEdit.putString("rits", jSONArray3.toString());
                    editorEdit.apply();
                    com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.gb(jSONArray3);
                } catch (Throwable unused) {
                }
                this.ax = map;
                pFY.gb().gb(map2, jSONArray2);
            } catch (JSONException unused2) {
            }
        }
    }

    public void gb(JSONArray jSONArray) {
        String strGb;
        pFY(jSONArray);
        if (jSONArray == null || jSONArray.length() <= 0 || (strGb = com.bytedance.sdk.openadsdk.mediation.Is.gb.gb(jSONArray.toString(), com.bytedance.sdk.openadsdk.mediation.Is.gb.gb())) == null || TextUtils.isEmpty(strGb)) {
            return;
        }
        this.pFY.gb("rit_config", strGb);
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gb(String str) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVarGb = pFY.gb().gb(str);
        if (gqVarGb != null) {
            return gqVarGb;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.ax.get(str) == null) {
            pFY();
        }
        pn pnVar = this.ax.get(str);
        if (pnVar != null) {
            return pnVar.pFY();
        }
        return null;
    }

    public void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, final Is is) {
        if (axVar == null || is == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_user_value") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb.1
            @Override // java.lang.Runnable
            public void run() {
                if (is.Is() == 3) {
                    pFY.gb().gb(axVar, is);
                    return;
                }
                pn pnVar = (pn) gb.this.ax.get(is.jK());
                if (pnVar != null) {
                    pnVar.gb(axVar, is.jK());
                }
            }
        });
    }
}
