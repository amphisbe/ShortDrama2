package com.bytedance.sdk.openadsdk.mediation.Rct.jK;

import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.Is.fw;
import com.bytedance.sdk.openadsdk.mediation.Is.pn;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Czi;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class gb implements gq {
    protected long CJb;
    protected String Czi;
    protected String Db;
    protected int ED;
    protected int Is;
    private JSONObject Lb;
    protected String Ofk;
    protected String Rct;
    protected boolean UF;
    protected String YM;
    protected int ZMn;
    protected long ax;
    protected String bwT;
    protected String cHk;
    protected long eo;
    protected ED gb;
    protected long gq;
    protected int id;
    protected JSONObject iwK;
    protected String jK;
    protected String kf;
    protected String pFY;
    protected String pn;
    protected String LQ = "USD";
    protected String fw = null;
    protected int BPf = 0;
    protected int Wm = 0;
    protected Boolean lw = null;
    protected int lK = 16;
    protected int rpe = 16;
    protected long ixo = 60000;
    protected Map<String, String> OR = new ConcurrentHashMap();
    protected int pst = 0;
    protected HashSet<String> oD = new HashSet<>(Arrays.asList("media_show_listen", "media_click_listen", "mediation_request", "mediation_request_end", "total_load_fail", "bidding_win_event", "m_init"));
    protected Map<String, Boolean> MW = new HashMap();
    protected Map<String, List<String>> nU = new ConcurrentHashMap();
    protected Map<String, Czi> vA = new ConcurrentHashMap();
    protected List<String> Xia = null;

    public String Czi() {
        return this.fw;
    }

    public String ax() {
        return this.Ofk;
    }

    public abstract void ax(JSONObject jSONObject);

    public boolean cHk() {
        return Integer.valueOf(this.kf).intValue() > 1;
    }

    public boolean gb() throws Throwable {
        JSONObject jSONObjectRct;
        if (!this.gb.jK("has_config_in_sp") && (jSONObjectRct = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().Rct()) != null) {
            JSONObject jSONObjectPFY = com.bytedance.sdk.openadsdk.mediation.Is.pFY.pFY(jSONObjectRct);
            if (jSONObjectPFY != null) {
                jSONObjectRct = jSONObjectPFY;
            }
            int iOptInt = jSONObjectRct.optInt("state_code");
            String strOptString = jSONObjectRct.optString("message");
            if (iOptInt != 20000 || TextUtils.isEmpty(jSONObjectRct.toString())) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, "decrypt or analyze errors: stateCode =" + iOptInt + ", msg =" + strOptString);
            } else {
                if (jSONObjectRct.optString("app_id").equals(com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK())) {
                    gb(jSONObjectRct, true);
                    com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb((JSONObject) null);
                    return true;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, "local configuration Appid or AppKey illegal");
            }
        }
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb((JSONObject) null);
        return false;
    }

    public boolean gq() {
        return this.id > 0;
    }

    public boolean jK() {
        try {
            return Integer.valueOf(this.kf).intValue() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public String pFY() {
        return this.Czi;
    }

    public abstract void pFY(JSONObject jSONObject);

    public List<String> BPf() {
        return this.Xia;
    }

    public JSONObject CJb() {
        return this.iwK;
    }

    public void Czi(JSONObject jSONObject) {
        this.nU.clear();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                if (jSONArrayOptJSONArray.get(i) != null) {
                                    arrayList.add(jSONArrayOptJSONArray.get(i).toString());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(next) && !arrayList.isEmpty()) {
                            this.nU.put(next, arrayList);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public HashSet<String> Db() {
        return this.oD;
    }

    public String Is() {
        return this.LQ;
    }

    public String LQ() {
        return this.pn;
    }

    public String Ofk() {
        return this.Rct;
    }

    public boolean Rct() {
        Boolean bool = this.lw;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public JSONObject YM() {
        return this.Lb;
    }

    public ED ZMn() {
        return this.gb;
    }

    public void cHk(JSONObject jSONObject) {
        this.OR.clear();
        this.pst = 0;
        if (jSONObject == null) {
            return;
        }
        this.pst = jSONObject.optInt("if_sample", 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("call_stack_path");
        if (jSONObjectOptJSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObjectOptJSONObject.optString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                            this.OR.put(next, strOptString);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public boolean fw() {
        return this.UF;
    }

    public String gq(JSONObject jSONObject) {
        this.MW.clear();
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("ad_event_control")) {
                this.MW.put("ad_event_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_banner_control")) {
                this.MW.put("type_banner_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_interaction_control")) {
                this.MW.put("type_interaction_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_interactionfull_control")) {
                this.MW.put("type_interactionfull_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_splash_control")) {
                this.MW.put("type_splash_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_feed_control")) {
                this.MW.put("type_feed_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_reward_control")) {
                this.MW.put("type_reward_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_full_control")) {
                this.MW.put("type_full_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_native_control")) {
                this.MW.put("type_native_control", Boolean.TRUE);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public String id() {
        return this.Db;
    }

    public String jK(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.ZMn = jSONObject.optInt("fetch_ad_type", 0);
        return jSONObject.toString();
    }

    public int kf() {
        return this.rpe;
    }

    public int pn() {
        return this.lK;
    }

    public void gb(boolean z) throws Throwable {
        try {
            this.pFY = this.gb.pFY(DownloadModel.ETAG);
            this.ax = this.gb.gq("max_age");
            this.gq = this.gb.gq("max_expire_time");
            this.jK = this.gb.pFY("ab_version");
            this.cHk = this.gb.pFY("ab_params");
            this.Czi = this.gb.pFY("country");
            this.LQ = this.gb.pFY("currency");
            this.Ofk = this.gb.pFY("transparent_params");
            this.Is = this.gb.ax("if_test");
            this.Rct = this.gb.pFY("muid");
            this.Db = this.gb.pFY("union_uuid");
            this.pn = this.gb.pFY("union_uuid_source");
            this.id = this.gb.ax("network_permission");
            this.kf = this.gb.pFY("ecpm_precision_level");
            this.YM = this.gb.pFY("fetch_primerit_level");
            this.CJb = this.gb.pFY("break_request_times", 0L);
            this.eo = this.gb.pFY("break_request_hold_time", 10000L);
            this.ED = this.gb.pFY("ex_info", 0);
            this.Wm = this.gb.pFY("if_enable_label", 0);
            com.bytedance.sdk.openadsdk.mediation.gq.cHk.gb.gb().gb(this.CJb, this.eo);
            if (!TextUtils.isEmpty(this.gb.pFY("app_abtest"))) {
                this.fw = this.gb.pFY("app_abtest");
            }
            try {
                if (!TextUtils.isEmpty(this.gb.pFY("perf_con"))) {
                    gb((JSONObject) null, this.gb.pFY("perf_con"));
                }
            } catch (Throwable unused) {
            }
            String strPFY = this.gb.pFY("network_conf");
            if (!TextUtils.isEmpty(strPFY)) {
                jK(PangleNetworkBridge.jsonObjectInit(strPFY));
            }
            String strPFY2 = this.gb.pFY("adn_control_conf");
            if (!TextUtils.isEmpty(strPFY2)) {
                if (!strPFY2.startsWith("[") && !strPFY2.startsWith("{")) {
                    strPFY2 = com.bytedance.sdk.openadsdk.mediation.Is.pFY.pFY(strPFY2);
                }
                gb(new JSONArray(strPFY2));
            }
            String strPFY3 = this.gb.pFY("module_control");
            if (!TextUtils.isEmpty(strPFY3)) {
                gq(PangleNetworkBridge.jsonObjectInit(strPFY3));
            }
            boolean zJK = this.gb.jK("all_active_control");
            if (zJK) {
                this.MW.put("active_control", Boolean.valueOf(zJK));
            }
            String strPFY4 = this.gb.pFY("call_stack");
            if (!TextUtils.isEmpty(strPFY4)) {
                cHk(PangleNetworkBridge.jsonObjectInit(strPFY4));
            }
            String strPFY5 = this.gb.pFY("custom_adn_feature");
            if (!TextUtils.isEmpty(strPFY5)) {
                Czi(PangleNetworkBridge.jsonObjectInit(strPFY5));
            }
            String strPFY6 = this.gb.pFY("key_supervisor_feature");
            if (!TextUtils.isEmpty(strPFY6)) {
                pn.gb(true);
                pn.gb(PangleNetworkBridge.jsonObjectInit(strPFY6));
            } else {
                pn.gb(false);
            }
            String strPFY7 = this.gb.pFY("ex_");
            if (!TextUtils.isEmpty(strPFY7) && !strPFY7.startsWith("[") && !strPFY7.startsWith("{")) {
                this.bwT = com.bytedance.sdk.openadsdk.mediation.Is.pFY.pFY(strPFY7);
            }
            Boolean boolGb = gb(this.gb);
            if (boolGb != null) {
                this.lw = boolGb;
            }
        } catch (Throwable unused2) {
        }
        ax.gb().ax();
    }

    public void gb(JSONObject jSONObject, boolean z) throws Throwable {
        String strGb;
        String strGb2;
        this.pFY = jSONObject.optString(DownloadModel.ETAG);
        this.ax = jSONObject.optLong("max_age");
        this.gq = System.currentTimeMillis() + this.ax;
        this.jK = jSONObject.optString("ab_version");
        this.cHk = jSONObject.optString("ab_params");
        this.Czi = jSONObject.optString("country");
        this.LQ = jSONObject.optString("currency", "USD");
        this.Ofk = jSONObject.optString("transparent_params");
        this.Is = jSONObject.optInt("if_test");
        this.Rct = jSONObject.optString("muid");
        this.Db = jSONObject.optString("union_uuid");
        this.pn = jSONObject.optString("union_uuid_source");
        fw.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), jSONObject.optString("did"));
        this.id = jSONObject.optInt("if_get_detail_return");
        this.kf = jSONObject.optString("ecpm_precision_level");
        this.YM = jSONObject.optString("fetch_primerit_level");
        String strOptString = jSONObject.optString("url");
        this.fw = jSONObject.optString("app_abtest");
        this.BPf = jSONObject.optInt("innerLog", 0);
        String strOptString2 = jSONObject.optString("log_url");
        String strOptString3 = jSONObject.optString("settings_url");
        this.CJb = jSONObject.optLong("break_request_times", 0L);
        this.eo = jSONObject.optLong("break_request_hold_time", 10000L);
        this.ED = jSONObject.optInt("ex_info", 0);
        this.bwT = jSONObject.optString("ex_");
        this.Wm = jSONObject.optInt("if_enable_label", 0);
        pFY(jSONObject);
        ax(jSONObject);
        com.bytedance.sdk.openadsdk.mediation.gq.cHk.gb.gb().gb(this.CJb, this.eo);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("supervisor_feature");
        if (jSONObjectOptJSONObject != null) {
            pn.gb(true);
            pn.gb(jSONObjectOptJSONObject);
        } else {
            pn.gb(false);
        }
        Ofk(jSONObject.optJSONObject("app_common_config"));
        id(jSONObject.optJSONObject("adn_init_conf"));
        LQ(jSONObject.optJSONObject("adn_config"));
        String strGb3 = gb(jSONObject.optJSONArray("adn_control_conf"));
        String strJK = jK(jSONObject.optJSONObject("poor_network_config"));
        pFY(jSONObject.optJSONArray("rit_conf"));
        String strGq = gq(jSONObject.optJSONObject("module_disable_control"));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("call_stack_conf");
        cHk(jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("custom_adn_feature");
        Czi(jSONObjectOptJSONObject3);
        this.gb.gb(DownloadModel.ETAG, this.pFY);
        this.gb.gb("max_age", this.ax);
        this.gb.gb("max_expire_time", this.gq);
        this.gb.gb("ab_version", this.jK);
        this.gb.gb("ab_params", this.cHk);
        this.gb.gb("country", this.Czi);
        this.gb.gb("currency", this.LQ);
        this.gb.gb("transparent_params", this.Ofk);
        this.gb.gb("if_test", this.Is);
        this.gb.gb("muid", this.Rct);
        this.gb.gb("union_uuid", this.Db);
        this.gb.gb("union_uuid_source", this.pn);
        this.gb.gb("network_permission", this.id);
        this.gb.gb("ecpm_precision_level", this.kf);
        this.gb.gb("fetch_primerit_level", this.YM);
        this.gb.gb("app_abtest", this.fw);
        this.gb.gb("module_control", strGq);
        this.gb.gb("break_request_times", this.CJb);
        this.gb.gb("break_request_hold_time", this.eo);
        this.gb.gb("ex_info", this.ED);
        this.gb.gb("if_enable_label", this.Wm);
        this.gb.gb("key_supervisor_feature", jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : "");
        if (jSONObjectOptJSONObject2 != null) {
            this.gb.gb("call_stack", jSONObjectOptJSONObject2.toString());
        } else {
            this.gb.gb("call_stack", "");
        }
        if (jSONObjectOptJSONObject3 != null) {
            this.gb.gb("custom_adn_feature", jSONObjectOptJSONObject3.toString());
        } else {
            this.gb.gb("custom_adn_feature", "");
        }
        if (!TextUtils.isEmpty(strOptString)) {
            this.gb.gb("url_domain", strOptString);
        } else {
            this.gb.Czi("url_domain");
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            this.gb.gb("app_log_domain", strOptString2);
        } else {
            this.gb.Czi("app_log_domain");
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            this.gb.gb("settings_domain", strOptString3);
        } else {
            this.gb.Czi("settings_domain");
        }
        if (strGb3 != null && (strGb2 = com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(strGb3)) != null) {
            this.gb.gb("adn_control_conf", strGb2);
        }
        if (strJK != null) {
            this.gb.gb("network_conf", strJK);
        }
        if (!TextUtils.isEmpty(this.bwT) && (strGb = com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(this.bwT)) != null) {
            this.gb.gb("ex_", strGb);
        }
        this.gb.gb("is_config_from_assert", z);
        this.gb.gb("has_config_in_sp", true);
    }

    public void gb(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.optInt("state_code") != 30004) {
            return;
        }
        this.ax = jSONObject.optLong("max_age");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.ax;
        this.gq = jCurrentTimeMillis + j;
        this.gb.gb("max_age", j);
        this.gb.gb("max_expire_time", this.gq);
        pFY(jSONObject);
    }

    public void gb(String str) {
        try {
            if ("2".equals(str)) {
                this.MW.put("active_control", Boolean.TRUE);
                this.gb.gb("all_active_control", true);
            } else {
                this.MW.put("active_control", Boolean.FALSE);
                this.gb.gb("all_active_control", false);
            }
        } catch (Exception unused) {
        }
    }

    public void gb(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    jSONObject = PangleNetworkBridge.jsonObjectInit(str);
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (jSONObject != null) {
            if (jSONObject.has("perf_con_net_max_request")) {
                this.lK = jSONObject.optInt("perf_con_net_max_request", 16);
            }
            if (jSONObject.has("perf_con_log_net_max_request")) {
                this.rpe = jSONObject.optInt("perf_con_log_net_max_request", 16);
            }
            if (jSONObject.has("perf_con_net_connection_time_out")) {
                this.ixo = jSONObject.optLong("perf_con_net_connection_time_out", 60000L);
            }
            if (jSONObject.has("perf_con_thread_pool_config")) {
                String strOptString = jSONObject.optString("perf_con_thread_pool_config");
                if (!TextUtils.isEmpty(strOptString)) {
                    this.Lb = PangleNetworkBridge.jsonObjectInit(strOptString);
                }
            }
            com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().pFY().gb(this.lK);
            com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().ax().gb(this.rpe);
            com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().gq().gb(this.lK);
            com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().gq().gb(this.ixo);
            if (jSONObject.has("perf_con_high_priority_event")) {
                String strOptString2 = jSONObject.optString("perf_con_high_priority_event");
                if (TextUtils.isEmpty(strOptString2)) {
                    return;
                }
                JSONArray jSONArray = new JSONArray(strOptString2);
                HashSet<String> hashSet = new HashSet<>(jSONArray.length());
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getString(i);
                    if (!TextUtils.isEmpty(string)) {
                        hashSet.add(string);
                    }
                }
                this.oD = hashSet;
            }
        }
    }

    public String gb(JSONArray jSONArray) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONArray != null) {
            ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.gq.Czi.pFY> concurrentHashMap = new ConcurrentHashMap<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("break_request_error_code")) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        arrayList.add(jSONArrayOptJSONArray.optString(i2));
                    }
                    com.bytedance.sdk.openadsdk.mediation.gq.Czi.pFY pfy = new com.bytedance.sdk.openadsdk.mediation.gq.Czi.pFY();
                    pfy.gb(jSONObjectOptJSONObject.optLong("break_request_duration"));
                    pfy.gb(arrayList);
                    concurrentHashMap.put(jSONObjectOptJSONObject.optString("adn_name"), pfy);
                }
            }
            com.bytedance.sdk.openadsdk.mediation.gq.Czi.ax.gb().gb(concurrentHashMap);
            return jSONArray.toString();
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Czi.ax.gb().gb(null);
        return null;
    }

    public static void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar) {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_update_interval") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar2 = gqVar;
                if (gqVar2 == null || gqVar2.ixo() == null) {
                    return;
                }
                if (gqVar.id()) {
                    if (Db.gb().gb(gqVar.Ofk())) {
                        Db.gb().pFY(gqVar.Ofk());
                    }
                    if (Db.gb().gb(gqVar.Czi())) {
                        Db.gb().pFY(gqVar.Czi());
                    }
                } else {
                    Db.gb().gq(gqVar.ixo());
                    Db.gb().id(gqVar.ixo());
                }
                List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> listAx = gqVar.ax();
                if (listAx == null || listAx.isEmpty()) {
                    return;
                }
                for (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy : listAx) {
                    if (pfy.pn()) {
                        if (Rct.gb().gb(pfy.YM())) {
                            Rct.gb().pFY(pfy.YM());
                        }
                        if (Is.gb().gb(pfy.ZMn())) {
                            Is.gb().pFY(pfy.ZMn());
                        }
                    } else {
                        Rct.gb().gq(gqVar.ixo(), pfy.pFY());
                        Is.gb().gq(gqVar.ixo(), pfy.pFY());
                    }
                }
            }
        });
    }

    public static Boolean gb(ED ed) {
        Boolean boolValueOf = ed.cHk("ad_disable") ? Boolean.valueOf(ed.jK("ad_disable")) : null;
        if (com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.YM().cHk("ad_disable")) {
            return Boolean.valueOf(com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.YM().ax("ad_disable") != 1);
        }
        return boolValueOf;
    }

    public static boolean gb(JSONObject jSONObject, ED ed) {
        boolean zOptBoolean = jSONObject.has("ad_disable") ? jSONObject.optBoolean("ad_disable", false) : false;
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.YM().gb("ad_disable", zOptBoolean ? 2 : 1);
        if (ed.cHk("ad_disable")) {
            ed.Czi("ad_disable");
        }
        return zOptBoolean;
    }
}
