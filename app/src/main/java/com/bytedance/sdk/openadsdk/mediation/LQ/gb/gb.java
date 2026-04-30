package com.bytedance.sdk.openadsdk.mediation.LQ.gb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Db;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb implements com.bytedance.sdk.openadsdk.mediation.LQ.jK {
    private static volatile gb gb;
    private Map<String, Db> ax = new HashMap();
    private ED pFY = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.pn();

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
        String strPFY = com.bytedance.sdk.openadsdk.mediation.Is.gb.pFY(this.pFY.pFY("rit_config"), com.bytedance.sdk.openadsdk.mediation.Is.gb.gb());
        if (strPFY == null || TextUtils.isEmpty(strPFY)) {
            return;
        }
        try {
            pFY(new JSONArray(strPFY));
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public boolean jK() {
        if (this.ax.isEmpty()) {
            pFY();
        }
        return this.ax.isEmpty();
    }

    private gb() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK ax(String str) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVarGb = jK.gb().gb(str);
        if (jKVarGb != null) {
            return jKVarGb;
        }
        if (!TextUtils.isEmpty(str)) {
            if (this.ax.get(str) == null) {
                pFY();
            }
            Db db = this.ax.get(str);
            if (db != null) {
                return db.pFY();
            }
            return null;
        }
        return null;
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
                    com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVarPFY = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK.pFY(jSONObject);
                    if (jKVarPFY != null) {
                        Db db = (Db) map.get(jKVarPFY.lw());
                        if (db == null) {
                            db = new Db(jKVarPFY.lw(), jKVarPFY.HzY());
                        }
                        if (jKVarPFY.we() != 0) {
                            db.gb(jKVarPFY);
                        } else {
                            db.pFY(jKVarPFY);
                        }
                        map.put(jKVarPFY.lw(), db);
                        if (jKVarPFY.lK() == 3) {
                            map2.put(jKVarPFY.lw(), db);
                            jSONArray2.put(jSONObject);
                        }
                    }
                }
                for (Db db2 : map.values()) {
                    db2.gb();
                    com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVarPFY2 = db2.pFY();
                    if (jKVarPFY2 != null) {
                        com.bytedance.sdk.openadsdk.mediation.LQ.gq.gb.gb(jKVarPFY2);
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
                jK.gb().gb(map2, jSONArray2);
            } catch (JSONException unused2) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public void gb(JSONArray jSONArray) {
        String strGb;
        pFY(jSONArray);
        if (jSONArray == null || jSONArray.length() <= 0 || (strGb = com.bytedance.sdk.openadsdk.mediation.Is.gb.gb(jSONArray.toString(), com.bytedance.sdk.openadsdk.mediation.Is.gb.gb())) == null || TextUtils.isEmpty(strGb)) {
            return;
        }
        this.pFY.gb("rit_config", strGb);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2) {
        if (axVar == null || axVar2 == null) {
            return;
        }
        if (axVar2.ixo() == 3) {
            jK.gb().gb(axVar, axVar2);
            return;
        }
        Db db = this.ax.get(axVar2.kf());
        if (db != null) {
            db.gb(axVar, axVar2.kf());
        }
    }
}
