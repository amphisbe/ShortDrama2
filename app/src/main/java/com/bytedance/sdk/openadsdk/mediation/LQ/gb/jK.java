package com.bytedance.sdk.openadsdk.mediation.LQ.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Db;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class jK {
    private static volatile jK gb;
    private Map<String, Db> pFY = new HashMap();
    private final AtomicBoolean ax = new AtomicBoolean(false);
    private final List<Ofk> gq = new ArrayList();

    public static jK gb() {
        if (gb == null) {
            synchronized (jK.class) {
                try {
                    if (gb == null) {
                        gb = new jK();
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
                    }
                }
                for (Db db2 : map.values()) {
                    db2.gb();
                    com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVarPFY2 = db2.pFY();
                    if (jKVarPFY2 != null) {
                        com.bytedance.sdk.openadsdk.mediation.LQ.gq.gb.gb(jKVarPFY2);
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
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new com.bytedance.sdk.component.Ofk.Ofk("pamg_parsed") { // from class: com.bytedance.sdk.openadsdk.mediation.LQ.gb.jK.1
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

    private jK() {
    }

    public void gb(Map<String, Db> map, JSONArray jSONArray) {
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

    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK gb(String str) {
        Map<String, Db> map;
        if (TextUtils.isEmpty(str) || (map = this.pFY) == null) {
            return null;
        }
        if (map.isEmpty()) {
            pFY();
        }
        Db db = this.pFY.get(str);
        if (db == null) {
            return null;
        }
        return db.pFY();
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

    public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2) {
        Db db = this.pFY.get(axVar2.kf());
        if (db != null) {
            db.gb(axVar, axVar2.kf());
        }
    }
}
