package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.thinkup.core.common.oo.o;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY implements Comparable<pFY> {
    private boolean BPf;
    private String CJb;
    private JSONObject Czi;
    private int Db;
    private int ED;
    private int Is;
    private String LQ;
    private int Ofk;
    private int Rct;
    private boolean Wm;
    private int YM;
    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.id ZMn;
    private int ax;
    private int bwT;
    private int cHk;
    private String eo;
    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi fw;
    private String gb;
    private int gq;
    private String id = "1";
    private String jK;
    private boolean kf;
    private gb lK;
    private int lw;
    private String pFY;
    private boolean pn;

    public static class gb {
        private int gb;
        private int pFY;

        public boolean gb() {
            return this.gb == 1;
        }

        public boolean pFY() {
            return this.pFY == 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb(int i) {
            this.gb = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pFY(int i) {
            this.pFY = i;
        }
    }

    public int Czi() {
        return this.Ofk;
    }

    public int Is() {
        return this.Is;
    }

    public int LQ() {
        return this.bwT;
    }

    public String Ofk() {
        return this.id;
    }

    public int Rct() {
        return this.Rct;
    }

    public int ax() {
        return this.ax;
    }

    public JSONObject cHk() {
        return this.Czi;
    }

    public String gb() {
        return this.gb;
    }

    public int gq() {
        return this.gq;
    }

    public int id() {
        return this.ED;
    }

    public String jK() {
        return this.jK;
    }

    public String pFY() {
        return this.pFY;
    }

    private void Czi(int i) {
        this.Rct = i;
    }

    private void Is(int i) {
        this.Db = i;
    }

    private void LQ(int i) {
        this.kf = i == 1;
    }

    private void Ofk(int i) {
        this.YM = i;
    }

    private void Rct(int i) {
        this.lw = i;
    }

    private void ax(String str) {
        this.jK = str;
    }

    private void cHk(int i) {
        this.Is = i;
    }

    private void gb(String str) {
        this.gb = str;
    }

    private void gq(String str) {
        this.id = str;
    }

    private void id(int i) {
        this.pn = i == 1;
    }

    private void jK(int i) {
        this.bwT = i;
        this.cHk = this.ED + i;
    }

    private void pFY(String str) {
        this.pFY = str;
    }

    public boolean BPf() {
        return this.pn;
    }

    public boolean CJb() {
        return this.kf;
    }

    public String Db() {
        return this.eo;
    }

    public boolean ED() {
        return this.gq == 1;
    }

    public boolean Wm() {
        return this.lw == 1;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Czi.id YM() {
        return this.ZMn;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi ZMn() {
        return this.fw;
    }

    public PAGMAdapter bwT() {
        return this.BPf ? com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().pFY(this.gb) : com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().gb(this.gb);
    }

    public boolean eo() {
        return this.gq == 2;
    }

    public boolean fw() {
        return this.Wm;
    }

    public String kf() {
        return this.LQ;
    }

    public boolean lK() {
        gb gbVar = this.lK;
        if (gbVar != null) {
            return gbVar.pFY();
        }
        return false;
    }

    public boolean lw() {
        gb gbVar = this.lK;
        if (gbVar != null) {
            return gbVar.gb();
        }
        return false;
    }

    public boolean pn() {
        return this.YM == 1;
    }

    private void Czi(String str) {
        this.LQ = str;
    }

    private void ax(int i) {
        this.Ofk = i;
    }

    private void cHk(String str) {
        this.BPf = true;
        this.CJb = str;
    }

    private void gb(int i) {
        this.ax = i;
    }

    private void gq(int i) {
        this.ED = i;
    }

    private void pFY(int i) {
        this.gq = i;
    }

    private void gb(JSONObject jSONObject) {
        this.Czi = jSONObject;
    }

    private void jK(String str) {
        this.eo = str;
    }

    private void gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVar) {
        this.ZMn = idVar;
    }

    private void gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi czi) {
        this.fw = czi;
    }

    private void gb(boolean z) {
        this.Wm = z;
    }

    public void gb(gb gbVar) {
        this.lK = gbVar;
    }

    public static pFY gb(JSONObject jSONObject, gq gqVar) {
        JSONObject jSONObjectOptJSONObject;
        pFY pfy = new pFY();
        pfy.gb(jSONObject.optString("adn_name"));
        pfy.cHk(jSONObject.optInt("rit_bidfloor"));
        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().jK(jSONObject.optString("adn_name"))) {
            pfy.cHk(jSONObject.optString("custom_adn_name"));
        }
        pfy.jK(gqVar.Is());
        int iOptInt = jSONObject.optInt("max_timeout", 0);
        if (iOptInt == gqVar.bwT()) {
            iOptInt = 0;
        }
        pfy.Czi(iOptInt);
        String strOptString = jSONObject.optString("adn_slot_id");
        pfy.pFY(strOptString);
        int iOptInt2 = jSONObject.optInt("freqctl_timing_mode");
        pfy.Ofk(iOptInt2);
        if (pfy.pn()) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("show_pacing_rule");
            if (jSONObjectOptJSONObject2 != null) {
                pfy.gb(new com.bytedance.sdk.openadsdk.mediation.gq.Czi.id(gqVar.ixo(), strOptString, "", "", iOptInt2, jSONObjectOptJSONObject2.optString("pacing"), jSONObjectOptJSONObject2.optString(o.C0953o.nn)));
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("show_freqctl_rules");
            pfy.gb(new com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi(gqVar.ixo(), strOptString, "", jSONObject.optString("show_freqctl_rules_version"), iOptInt2, jSONArrayOptJSONArray == null ? "[]" : jSONArrayOptJSONArray.toString()));
        }
        pfy.pFY(jSONObject.optInt("req_bidding_type"));
        pfy.ax(jSONObject.optString("slot_cpm", "0"));
        pfy.gq(jSONObject.optString("exchange_rate", "1"));
        pfy.gq(jSONObject.optInt("load_sort"));
        pfy.jK(jSONObject.optInt("show_sort"));
        pfy.gb(jSONObject.optInt("ad_expired_time", 1800000));
        pfy.gb(jSONObject.optJSONObject("server_params"));
        pfy.id(jSONObject.optInt("if_reuse_ads", 0));
        pfy.LQ(jSONObject.optInt("if_pre_request", 0));
        pfy.Is(gqVar.lw());
        pfy.ax(jSONObject.optInt("sub_adtype"));
        pfy.Czi(jSONObject.optString("est_bidding_price", "0"));
        pfy.gb(jSONObject.optInt("is_bottom", 0) == 1);
        pfy.Rct(jSONObject.optInt("serial_req", 0));
        if (pfy.Wm() && pfy.Rct() == 0) {
            pfy.Czi(Long.valueOf(gqVar.bwT()).intValue());
        }
        try {
            if (jSONObject.has("hook_config") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("hook_config")) != null) {
                gb gbVar = new gb();
                gbVar.gb(jSONObjectOptJSONObject.optInt("hook", 0));
                gbVar.pFY(jSONObjectOptJSONObject.optInt("is_real_time", 0));
                pfy.gb(gbVar);
                return pfy;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Is.id.gb("AdPlacementConfigModel", th.getMessage());
        }
        return pfy;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(pFY pfy) {
        if (pfy == null) {
            return 1;
        }
        int i = this.ED;
        int i2 = pfy.ED;
        if (i == i2) {
            return Integer.compare(this.bwT, pfy.bwT);
        }
        return Integer.compare(i, i2);
    }
}
