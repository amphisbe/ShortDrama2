package com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.mediation.Is.pFY;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pn;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gb extends com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb {
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> Lb = new ConcurrentHashMap();
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> Dy = new ConcurrentHashMap();
    private Map<String, pn> HzY = new HashMap();
    private int jnv = 100;
    private int QLD = 1;
    private int we = 0;
    private long td = 120000;

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public gq ax(String str) {
        pn pnVar = this.HzY.get(str);
        if (pnVar != null) {
            return pnVar.pFY();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb pFY(String str) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar = this.Lb.get(str);
        return gbVar == null ? this.Dy.get(str) : gbVar;
    }

    private void Is(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 != null) {
            rpe();
            Iterator<String> itKeys = jSONObject2.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("app_id");
                        String strOptString2 = jSONObjectOptJSONObject.optString("app_key");
                        String strOptString3 = jSONObjectOptJSONObject.optString("custom_type");
                        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb(next, strOptString, strOptString2, jSONObjectOptJSONObject.optString("adapter_class_name"), strOptString3, jSONObjectOptJSONObject.optString("no_initialize", "0"), jSONObjectOptJSONObject.optInt("token_time_out", 2000), jSONObjectOptJSONObject.optJSONObject("server_params"), com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb.gb(jSONObjectOptJSONObject, "iv"), com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb.gb(jSONObjectOptJSONObject, "rv"), com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb.gb(jSONObjectOptJSONObject, "banner"), com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb.gb(jSONObjectOptJSONObject, "native_ad"), com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb.gb(jSONObjectOptJSONObject, "open"), jSONObjectOptJSONObject.optString("price_key", ""), jSONObjectOptJSONObject.optString("unit_key", ""), jSONObjectOptJSONObject.optDouble("ex_rate", 1.0d));
                        if (TextUtils.equals(strOptString3, "1")) {
                            this.Dy.put(next, gbVar);
                        } else {
                            this.Lb.put(next, gbVar);
                        }
                    }
                    jSONObject2 = jSONObject;
                }
            }
        }
    }

    private void Wm() {
        String strPFY = this.gb.pFY("adn_init_conf");
        if (TextUtils.isEmpty(strPFY)) {
            return;
        }
        if (!strPFY.startsWith("[") && !strPFY.startsWith("{")) {
            strPFY = pFY.pFY(strPFY);
        }
        try {
            Is(PangleNetworkBridge.jsonObjectInit(strPFY));
        } catch (JSONException unused) {
        }
    }

    private void lK() {
        try {
            String strPFY = this.gb.pFY("tt_app_common_config");
            if (!TextUtils.isEmpty(strPFY)) {
                JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
                this.iwK = jSONObjectJsonObjectInit.optJSONObject("ad_review_setting");
                this.QLD = jSONObjectJsonObjectInit.optInt("event_cache_size", 1);
                int iOptInt = jSONObjectJsonObjectInit.optInt("event_batch_size", 100);
                this.jnv = iOptInt;
                if (iOptInt <= 0 || iOptInt > 1000) {
                    this.jnv = 100;
                }
                this.we = jSONObjectJsonObjectInit.optInt("event_send_type", 0);
                long jOptLong = jSONObjectJsonObjectInit.optLong("event_routine_interval", 120000L);
                this.td = jOptLong;
                if (jOptLong < 10000 || jOptLong > 300000) {
                    this.td = 120000L;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gb(jSONObjectJsonObjectInit.optInt("pre_fetch_count", 20));
                boolean zOptBoolean = jSONObjectJsonObjectInit.optBoolean("alternately_send_enable", false);
                this.UF = zOptBoolean;
                if (zOptBoolean) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObjectJsonObjectInit.optJSONArray("alternately_send_list");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i);
                            if (!TextUtils.isEmpty(strOptString)) {
                                arrayList.add(strOptString);
                            }
                        }
                        this.Xia = arrayList;
                    }
                }
            }
            jK.gq("TTSETTING", "load--mEventBatchSize=" + this.jnv + ",mEventSendType=" + this.we + ", routineInterval=" + this.td);
        } catch (JSONException unused) {
        }
    }

    private void lw() {
        String strPFY = this.gb.pFY("rit_conf");
        if (TextUtils.isEmpty(strPFY)) {
            return;
        }
        if (!strPFY.startsWith("[") && !strPFY.startsWith("{")) {
            strPFY = pFY.pFY(strPFY);
        }
        try {
            ax(new JSONArray(strPFY));
        } catch (JSONException unused) {
        }
    }

    private void rpe() {
        this.Lb.clear();
        this.Dy.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public String ED() {
        if (this.pFY == null) {
            this.pFY = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.ax().pFY(DownloadModel.ETAG);
        }
        return this.pFY;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void Ofk(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.iwK = jSONObject.optJSONObject("ad_review_setting");
            this.QLD = jSONObject.optInt("event_cache_size", 1);
            int iOptInt = jSONObject.optInt("event_batch_size", 100);
            this.jnv = iOptInt;
            if (iOptInt <= 0 || iOptInt > 1000) {
                this.jnv = 100;
            }
            this.we = jSONObject.optInt("event_send_type", 0);
            long jOptLong = jSONObject.optLong("event_routine_interval", 120000L);
            this.td = jOptLong;
            if (jOptLong < 10000 || jOptLong > 300000) {
                this.td = 120000L;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gb(jSONObject.optInt("pre_fetch_count", 20));
            jK.gq("TTSETTING", "save--mEventBatchSize=" + this.jnv + ",mEventSendType=" + this.we + ", routineInterval=" + this.td);
            boolean zOptBoolean = jSONObject.optBoolean("alternately_send_enable", false);
            this.UF = zOptBoolean;
            if (zOptBoolean) {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("alternately_send_list");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList.add(strOptString);
                        }
                    }
                    this.Xia = arrayList;
                }
            }
            this.gb.gb("tt_app_common_config", jSONObject.toString());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public boolean bwT() {
        return this.Lb.isEmpty() && this.Dy.isEmpty();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public long eo() {
        return this.td;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void gb(final ax axVar, final Is is) {
        if (axVar == null || is == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_user_value") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb.1
            @Override // java.lang.Runnable
            public void run() {
                pn pnVar = (pn) gb.this.HzY.get(is.jK());
                if (pnVar != null) {
                    pnVar.gb(axVar, is.jK());
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public boolean jK(String str) {
        return this.Dy.containsKey(str);
    }

    public gb() {
        this.gb = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.ax();
    }

    private String ax(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        HashMap map = new HashMap();
        int length = jSONArray.length();
        try {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                hashSet.add(jSONObject.optString("rit_id"));
                gq gqVarGb = gq.gb(jSONObject);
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
                gq gqVarPFY = pnVar2.pFY();
                if (gqVarPFY != null) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb(gqVarPFY);
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                jSONArray2.put((String) it.next());
            }
            try {
                SharedPreferences.Editor editorEdit = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb().getSharedPreferences("tt_mediation_rits", 0).edit();
                editorEdit.putString("rits", jSONArray2.toString());
                editorEdit.apply();
                com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.gb(jSONArray2);
            } catch (Throwable unused) {
            }
            this.HzY = map;
        } catch (JSONException unused2) {
        }
        return jSONArray.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void LQ(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().a_(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb
    public void gb(boolean z) throws Throwable {
        if (gb()) {
            return;
        }
        Wm();
        lK();
        lw();
        super.gb(z);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax gq(String str) {
        return com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().gb(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void id(JSONObject jSONObject) {
        String strGb;
        Is(jSONObject);
        if (jSONObject != null) {
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string) && (strGb = pFY.gb(string)) != null) {
                this.gb.gb("adn_init_conf", strGb);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public Collection<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> pFY(boolean z) {
        if (z) {
            return this.Dy.values();
        }
        return this.Lb.values();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void pFY(JSONArray jSONArray) {
        String strGb;
        String strAx = ax(jSONArray);
        if (strAx == null || (strGb = pFY.gb(strAx)) == null) {
            return;
        }
        this.gb.gb("rit_conf", strGb);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb
    public void gb(JSONObject jSONObject, boolean z) throws Throwable {
        super.gb(jSONObject, z);
        int iOptInt = jSONObject.optInt("use_new_sdk_init", 0);
        boolean zOptBoolean = jSONObject.optBoolean("is_new_mediation", false);
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.id().gb("use_new_sdk_init", iOptInt);
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.id().gb("is_new_mediation", zOptBoolean);
        if (iOptInt != 0) {
            new com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gq().gb(jSONObject, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb
    public void pFY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.lw = Boolean.valueOf(com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb(jSONObject, com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.ax()));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb
    public void ax(JSONObject jSONObject) {
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("perf_con");
                if (jSONObjectOptJSONObject != null) {
                    gb(jSONObjectOptJSONObject, (String) null);
                    com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.ax().gb("perf_con", jSONObjectOptJSONObject.toString());
                }
            } catch (Throwable unused) {
            }
        }
    }
}
