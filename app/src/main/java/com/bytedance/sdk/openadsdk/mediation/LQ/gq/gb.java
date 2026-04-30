package com.bytedance.sdk.openadsdk.mediation.LQ.gq;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.pFY;
import com.bytedance.sdk.openadsdk.mediation.LQ.gb.ax;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Is.gq;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Db;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb extends ax {
    private static volatile gb UF;
    private Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> Xia = new ConcurrentHashMap();
    private Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> iwK = new ConcurrentHashMap();
    private Map<String, Db> Lb = new HashMap();
    private int Dy = 100;
    private int HzY = 1;
    private int jnv = 0;
    private long QLD = 120000;

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public boolean ax() {
        return this.Xia.isEmpty() && this.iwK.isEmpty();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gb.ax, com.bytedance.sdk.openadsdk.mediation.gq.Is.gb
    public void gb(JSONObject jSONObject, boolean z) throws Throwable {
        super.gb(jSONObject, z);
        int iOptInt = jSONObject.optInt("use_new_sdk_init", 0);
        boolean zOptBoolean = jSONObject.optBoolean("is_new_mediation", false);
        gq.id().gb("use_new_sdk_init", iOptInt);
        gq.id().gb("is_new_mediation", zOptBoolean);
        if (iOptInt != 0) {
            com.bytedance.sdk.openadsdk.mediation.LQ.gb.gq.oD().gb(jSONObject, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gq
    public long gq() {
        return this.QLD;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public boolean jK() {
        return this.Lb.isEmpty();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public void pFY(JSONObject jSONObject) {
        String strGb;
        String strLQ = LQ(jSONObject);
        if (strLQ == null || (strGb = pFY.gb(strLQ)) == null) {
            return;
        }
        this.gb.gb("adn_init_conf", strGb);
    }

    private String LQ(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 == null) {
            return null;
        }
        vA();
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
                        this.iwK.put(next, gbVar);
                    } else {
                        this.Xia.put(next, gbVar);
                    }
                }
                jSONObject2 = jSONObject;
            }
        }
        return jSONObject.toString();
    }

    private void UF() throws JSONException {
        String strPFY = this.gb.pFY("tt_app_common_config");
        if (!TextUtils.isEmpty(strPFY)) {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
            this.HzY = jSONObjectJsonObjectInit.optInt("event_cache_size", 1);
            int iOptInt = jSONObjectJsonObjectInit.optInt("event_batch_size", 100);
            this.Dy = iOptInt;
            if (iOptInt <= 0 || iOptInt > 1000) {
                this.Dy = 100;
            }
            this.jnv = jSONObjectJsonObjectInit.optInt("event_send_type", 0);
            long jOptLong = jSONObjectJsonObjectInit.optLong("event_routine_interval", 120000L);
            this.QLD = jOptLong;
            if (jOptLong < 10000 || jOptLong > 300000) {
                this.QLD = 120000L;
            }
            com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(jSONObjectJsonObjectInit.optInt("pre_fetch_count", 20));
            com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.gb(jSONObjectJsonObjectInit.optInt("if_use_new_loglib", 1));
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("TTSETTING", "load--mEventBatchSize=" + this.Dy + ",mEventSendType=" + this.jnv + ", routineInterval=" + this.QLD);
    }

    private void Xia() throws JSONException {
        String strPFY = this.gb.pFY("adn_init_conf");
        if (TextUtils.isEmpty(strPFY)) {
            return;
        }
        if (!strPFY.startsWith("[") && !strPFY.startsWith("{")) {
            strPFY = pFY.pFY(strPFY);
        }
        LQ(PangleNetworkBridge.jsonObjectInit(strPFY));
    }

    private void iwK() throws JSONException {
        String strPFY = this.gb.pFY("rit_conf");
        if (TextUtils.isEmpty(strPFY)) {
            return;
        }
        if (!strPFY.startsWith("[") && !strPFY.startsWith("{")) {
            strPFY = pFY.pFY(strPFY);
        }
        ax(new JSONArray(strPFY));
    }

    public static gb oD() {
        if (UF == null) {
            synchronized (gb.class) {
                try {
                    if (UF == null) {
                        UF = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return UF;
    }

    private void vA() {
        this.Xia.clear();
        this.iwK.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.pFY.pFY
    public String MW() {
        if (this.pFY == null) {
            this.pFY = gq.ax().pFY(DownloadModel.ETAG);
        }
        return this.pFY;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public jK ax(String str) {
        Db db = this.Lb.get(str);
        if (db != null) {
            return db.pFY();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gb.ax
    public void gq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.lw = Boolean.valueOf(com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb(jSONObject, gq.ax()));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gb.ax
    public void jK(JSONObject jSONObject) {
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("perf_con");
                if (jSONObjectOptJSONObject != null) {
                    gb(jSONObjectOptJSONObject, (String) null);
                    gq.ax().gb("perf_con", jSONObjectOptJSONObject.toString());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> nU() {
        return this.Xia;
    }

    private gb() {
        this.gb = gq.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.pFY
    public void a_(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().a_(jSONObject);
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
                jK jKVarPFY = jK.pFY(jSONObject);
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
                jK jKVarPFY2 = db2.pFY();
                if (jKVarPFY2 != null) {
                    gb(jKVarPFY2);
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
            this.Lb = map;
        } catch (JSONException unused2) {
        }
        return jSONArray.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb pFY(String str) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar = this.Xia.get(str);
        return gbVar != null ? gbVar : this.iwK.get(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> pFY() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb>> it = this.iwK.entrySet().iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb value = it.next().getValue();
            if (value != null && value.gq()) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gb.ax, com.bytedance.sdk.openadsdk.mediation.gq.Is.gb
    public void gb(boolean z) throws Throwable {
        if (cHk()) {
            return;
        }
        Xia();
        iwK();
        UF();
        super.gb(z);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public void gb() {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.gb() == null || this.Xia == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_SDK_Init", "The currently connected PAGMediation SDK version is: 7.5.6.2");
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("PAGMediationSDK_SDK_Init", "------------------ PAGMediation Version Information start ---------------------");
        Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> map = this.Xia;
        if (map != null) {
            for (String str : map.keySet()) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        PAGMAdapter pAGMAdapterGb = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().gb(str);
                        if (pAGMAdapterGb == null) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationSDK_InitChecker", "Not introduced [" + str + "] Adapter, please check the related introduction");
                        } else {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationSDK_InitChecker", "The adater of [" + str + "] sdk is detected, the version number of adater is " + pAGMAdapterGb.getAdapterVersion() + ", and the version number of sdk is " + pAGMAdapterGb.getSDKVersionInfo());
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("PAGMediationSDK_SDK_Init", "------------------ PAGMediation version information end --------------------- ");
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public void gb(JSONArray jSONArray) {
        String strGb;
        String strAx = ax(jSONArray);
        if (strAx == null || (strGb = pFY.gb(strAx)) == null) {
            return;
        }
        this.gb.gb("rit_conf", strGb);
    }

    public static void gb(final jK jKVar) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.ax(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.LQ.gq.gb.1
            @Override // java.lang.Runnable
            public void run() {
                jK jKVar2 = jKVar;
                if (jKVar2 == null || jKVar2.lw() == null) {
                    return;
                }
                if (jKVar.ax()) {
                    if (com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.gb().gb(jKVar.pFY())) {
                        com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.gb().pFY(jKVar.pFY());
                    }
                    if (com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.gb().gb(jKVar.gb())) {
                        com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.gb().pFY(jKVar.gb());
                    }
                } else {
                    com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.gb().gq(jKVar.lw());
                    com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.gb().id(jKVar.lw());
                }
                for (kf kfVar : jKVar.vA()) {
                    if (kfVar.ax()) {
                        if (Rct.gb().gb(kfVar.pFY())) {
                            Rct.gb().pFY(kfVar.pFY());
                        }
                        if (Is.gb().gb(kfVar.gb())) {
                            Is.gb().pFY(kfVar.gb());
                        }
                    } else {
                        Rct.gb().gq(jKVar.lw(), kfVar.YM());
                        Is.gb().gq(jKVar.lw(), kfVar.YM());
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gq
    public void ax(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.HzY = jSONObject.optInt("event_cache_size", 1);
            int iOptInt = jSONObject.optInt("event_batch_size", 100);
            this.Dy = iOptInt;
            if (iOptInt <= 0 || iOptInt > 1000) {
                this.Dy = 100;
            }
            this.jnv = jSONObject.optInt("event_send_type", 0);
            long jOptLong = jSONObject.optLong("event_routine_interval", 120000L);
            this.QLD = jOptLong;
            if (jOptLong < 10000 || jOptLong > 300000) {
                this.QLD = 120000L;
            }
            com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(jSONObject.optInt("pre_fetch_count", 20));
            com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.gb(jSONObject.optInt("if_use_new_loglib", 1));
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("TTSETTING", "save--mEventBatchSize=" + this.Dy + ",mEventSendType=" + this.jnv + ", routineInterval=" + this.QLD);
            this.gb.gb("tt_app_common_config", jSONObject.toString());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.pFY
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax gb(String str) {
        return com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().gb(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2) {
        Db db;
        if (axVar == null || axVar2 == null || (db = this.Lb.get(axVar2.kf())) == null) {
            return;
        }
        db.gb(axVar, axVar2.kf());
    }
}
