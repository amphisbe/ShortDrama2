package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq {
    private String BPf;
    private double CJb;
    private int Db;
    private int ED;
    private String MW;
    private String Wm;
    private String YM;
    private String ZMn;
    private String bwT;
    private int cHk;
    private int eo;
    private int fw;
    private boolean ixo;
    private String jK;
    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.id lK;
    private int lw;
    private int oD;
    private int pn;
    private int pst;
    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi rpe;
    private List<pFY> gb = new ArrayList();
    private List<pFY> pFY = new ArrayList();
    private List<pFY> ax = new ArrayList();
    private List<id> gq = new ArrayList();
    private int Czi = 0;
    private long Ofk = 0;
    private long id = 0;
    private long LQ = 0;
    private int Is = 3;
    private int Rct = 2;
    private long kf = 0;
    private int OR = 5;
    private int nU = -1;
    private int vA = -1;
    private double UF = -1.0d;
    private int Xia = 0;
    private String iwK = "";
    private String Lb = "";
    private String Dy = "";
    private int HzY = 4;
    private boolean jnv = false;
    private boolean QLD = false;
    private boolean we = true;
    private int td = 2;
    private int Bn = 2;
    private int ChH = 5;

    public int BPf() {
        return this.fw;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi Czi() {
        return this.rpe;
    }

    public int Db() {
        return this.ED;
    }

    public String Is() {
        return this.bwT;
    }

    public String LQ() {
        return this.Wm;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Czi.id Ofk() {
        return this.lK;
    }

    public int Rct() {
        return this.eo;
    }

    public int YM() {
        return this.Db;
    }

    public int ZMn() {
        return this.pn;
    }

    public List<pFY> ax() {
        return this.ax;
    }

    public int cHk() {
        return this.HzY;
    }

    public String fw() {
        return this.ZMn;
    }

    public List<pFY> gb() {
        return this.gb;
    }

    public List<id> gq() {
        return this.gq;
    }

    public boolean id() {
        int i = this.lw;
        return i == 1 || i == 2;
    }

    public boolean jK() {
        return this.jnv;
    }

    public int kf() {
        return this.Is;
    }

    public List<pFY> pFY() {
        return this.pFY;
    }

    public int pn() {
        return this.Rct;
    }

    private static Long BPf(int i) {
        if (i == 1 || i == 3 || i == 5) {
            return 5000L;
        }
        return (i == 7 || i == 8) ? 600000L : 10000L;
    }

    private void Czi(int i) {
        this.Db = i;
    }

    private void Db(int i) {
        this.pst = i;
    }

    private void Is(int i) {
        this.cHk = i;
    }

    private void LQ(int i) {
        this.Czi = i;
    }

    private void Ofk(int i) {
        this.pn = i;
    }

    private void Rct(int i) {
        this.OR = i;
    }

    private void YM(int i) {
        if (i <= 0) {
            this.td = 2;
        } else {
            this.td = i;
        }
    }

    private void ZMn(int i) {
        if (i <= 0) {
            this.Bn = 2;
        } else {
            this.Bn = i;
        }
    }

    private void ax(pFY pfy) {
        this.gb.add(pfy);
    }

    private void cHk(int i) {
        this.Is = i;
    }

    private void cP() {
        Collections.sort(this.ax);
    }

    private void fw(int i) {
        if (i <= 0) {
            this.ChH = 2;
        } else {
            this.ChH = i;
        }
    }

    public static gq gb(JSONObject jSONObject) {
        gq gqVar;
        if (jSONObject != null) {
            gqVar = new gq();
            gqVar.pFY(jSONObject.optBoolean("user_value_enable", false));
            gqVar.Rct(jSONObject.optInt("user_value_show_times", 5));
            gqVar.Db(jSONObject.optInt("user_value_timeout", -1));
            gqVar.pn(jSONObject.optInt("user_value_id", 0));
            gqVar.Czi(jSONObject.optString("user_value_version", ""));
            gqVar.pFY(jSONObject.optJSONObject("user_value_threshold"));
            gqVar.pFY(jSONObject.optDouble("bid_floor", 0.0d));
            gqVar.cHk(jSONObject.optString("rit_id"));
            gqVar.jK(jSONObject.optString("version"));
            gqVar.gq(jSONObject.optLong("waterfall_id", -1L));
            gqVar.Is(jSONObject.optInt("rit_type"));
            gqVar.ax(jSONObject.optLong("layer_time_out", 2000L));
            long jOptLong = jSONObject.optLong("total_time_out", BPf(gqVar.lw()).longValue());
            gqVar.pFY(jOptLong);
            long jOptLong2 = jSONObject.optLong("sb_fetch_time_out", 0L);
            gqVar.gb(jOptLong2 != jOptLong ? jOptLong2 : 0L);
            gqVar.LQ(jSONObject.optInt("req_type", 0));
            gqVar.id(jSONObject.optInt("segment_id"));
            gqVar.gq(jSONObject.optString("segment_version"));
            gqVar.ax(jSONObject.optString("waterfall_extra"));
            gqVar.Czi(jSONObject.optInt("refresh_time", 15000));
            gqVar.Ofk(jSONObject.optInt("pre_load_refresh_time", 0));
            gqVar.cHk(jSONObject.optInt("parallel_type", 3));
            gqVar.jK(jSONObject.optInt("req_parallel_num", 2));
            gqVar.ax(jSONObject.optInt("reward_start_time", 15000));
            gqVar.gq(jSONObject.optInt("reward_callback_type"));
            gqVar.gb(jSONObject.optInt("sb_cache_n", 4));
            gqVar.gb(jSONObject.optBoolean("is_sb_cache", false));
            String strOptString = jSONObject.optString("waterfall_abtest");
            if (strOptString != null) {
                gqVar.pFY(strOptString);
            }
            String strOptString2 = jSONObject.optString("ab_group_name");
            if (strOptString2 != null) {
                gqVar.gb(strOptString2);
            }
            int iOptInt = jSONObject.optInt("waterfall_timing_mode");
            gqVar.pFY(iOptInt);
            if (gqVar.id()) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("waterfall_show_pacing_rule");
                if (jSONObjectOptJSONObject != null) {
                    gqVar.gb(new com.bytedance.sdk.openadsdk.mediation.gq.Czi.id(gqVar.ixo(), "", jSONObject.optString("waterfall_show_rules_version"), "", iOptInt, jSONObjectOptJSONObject.optString("waterfall_show_pacing"), jSONObjectOptJSONObject.optString("waterfall_show_pacing_rule_id")));
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("waterfall_show_freqctl_rules");
                gqVar.gb(new com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi(gqVar.ixo(), "", jSONObject.optString("waterfall_show_rules_version"), "", iOptInt, jSONArrayOptJSONArray == null ? "[]" : jSONArrayOptJSONArray.toString()));
            }
            gqVar.kf(jSONObject.optInt("is_dynamic_waterfall", 0));
            gqVar.Ofk(jSONObject.optString("waterfall_max"));
            gqVar.id(jSONObject.optString("waterfall_min"));
            gqVar.LQ(jSONObject.optString("waterfall_rule_id"));
            gqVar.ax(jSONObject.optBoolean("is_global_cache", false));
            gqVar.gq(jSONObject.optBoolean("bidding_win_event_extra", true));
            gqVar.YM(jSONObject.optInt("global_cache_num", 2));
            gqVar.ZMn(jSONObject.optInt("global_cache_a", 2));
            gqVar.fw(jSONObject.optInt("global_cache_b", 5));
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("adn_rit_conf");
            if (jSONArrayOptJSONArray2 != null) {
                boolean zFw = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().fw();
                List<String> listBPf = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().BPf();
                HashMap map = new HashMap();
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    try {
                        pFY pfyGb = pFY.gb(jSONArrayOptJSONArray2.getJSONObject(i), gqVar);
                        if (pfyGb.gq() == 2) {
                            gqVar.ax(pfyGb);
                        } else if (pfyGb.gq() != 1 || pfyGb.fw()) {
                            gqVar.gb(pfyGb);
                        } else if (!zFw || listBPf == null || listBPf.isEmpty()) {
                            gqVar.pFY(pfyGb);
                        } else {
                            Iterator<String> it = listBPf.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    gqVar.pFY(pfyGb);
                                    break;
                                }
                                if (it.next().equals(pfyGb.gb())) {
                                    String strGb = pfyGb.gb();
                                    id idVar = (id) map.get(strGb);
                                    if (idVar == null) {
                                        idVar = new id();
                                        map.put(strGb, idVar);
                                    }
                                    idVar.gb(pfyGb);
                                }
                            }
                        }
                        String strGb2 = pfyGb.gb();
                        if ("pangle_m".equals(strGb2) || AppLovinMediationProvider.MAX.equals(strGb2)) {
                            com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().pFY(pfyGb.pFY());
                        }
                    } catch (JSONException unused) {
                    }
                }
                Collection collectionValues = map.values();
                if (collectionValues != null && !collectionValues.isEmpty()) {
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        gqVar.gb((id) it2.next());
                    }
                }
            }
        } else {
            gqVar = null;
        }
        gqVar.cP();
        return gqVar;
    }

    private void gq(int i) {
        this.ED = i;
    }

    private void id(int i) {
        this.fw = i;
    }

    private void jK(int i) {
        this.Rct = i;
    }

    private void kf(int i) {
        this.Xia = i;
    }

    private void pFY(pFY pfy) {
        this.pFY.add(pfy);
    }

    private void pn(int i) {
        this.oD = i;
    }

    public int Bn() {
        return this.Bn;
    }

    public String CJb() {
        return this.BPf;
    }

    public int ChH() {
        return this.ChH;
    }

    public String Dy() {
        return this.Lb;
    }

    public long ED() {
        return this.LQ;
    }

    public String HzY() {
        return this.iwK;
    }

    public boolean Lb() {
        return this.Xia == 1;
    }

    public int MW() {
        return this.pst;
    }

    public double OR() {
        return this.CJb;
    }

    public boolean QLD() {
        return this.QLD;
    }

    public int UF() {
        return this.nU;
    }

    public long Wm() {
        return this.id;
    }

    public int Xia() {
        return this.vA;
    }

    public long bwT() {
        return this.Ofk;
    }

    public int eo() {
        return this.Czi;
    }

    public double iwK() {
        return this.UF;
    }

    public String ixo() {
        return this.jK;
    }

    public String jnv() {
        return this.Dy;
    }

    public long lK() {
        return this.kf;
    }

    public int lw() {
        return this.cHk;
    }

    public int nU() {
        return this.oD;
    }

    public int oD() {
        return this.OR;
    }

    public boolean pst() {
        return this.ixo;
    }

    public String rpe() {
        return this.YM;
    }

    public int td() {
        return this.td;
    }

    public String vA() {
        return this.MW;
    }

    public boolean we() {
        return this.we;
    }

    private void Czi(String str) {
        this.MW = str;
    }

    private void LQ(String str) {
        this.Dy = str;
    }

    private void Ofk(String str) {
        this.Lb = str;
    }

    private void ax(int i) {
        this.eo = i;
    }

    private void cHk(String str) {
        this.jK = str;
    }

    private void gq(String str) {
        this.BPf = str;
    }

    private void id(String str) {
        this.iwK = str;
    }

    private void jK(String str) {
        this.YM = str;
    }

    private void pFY(int i) {
        this.lw = i;
    }

    private void ax(String str) {
        this.ZMn = str;
    }

    private void gq(long j) {
        this.kf = j;
    }

    private void pFY(String str) {
        this.bwT = str;
    }

    private void ax(long j) {
        this.id = j;
    }

    private void gq(boolean z) {
        this.we = z;
    }

    private void pFY(long j) {
        this.Ofk = j;
    }

    private void ax(boolean z) {
        this.QLD = z;
    }

    private void pFY(double d) {
        this.CJb = d;
    }

    private void pFY(boolean z) {
        this.ixo = z;
    }

    private void pFY(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.nU = jSONObject.optInt("upper", -1);
            this.vA = jSONObject.optInt("lower", -1);
        }
    }

    private void gb(boolean z) {
        this.jnv = z;
    }

    private void gb(int i) {
        if (i <= 0 || i > 8) {
            i = 4;
        }
        this.HzY = i;
    }

    public static gq gb(Is is) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rit_id", is.jK());
            jSONObject.put("rit_type", is.Is());
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adn_slot_id", is.jK());
            jSONObject2.put("adn_name", PAGMConst.ADN_NAME_PANGLE);
            jSONArray.put(jSONObject2);
            jSONObject.put("adn_rit_conf", jSONArray);
        } catch (JSONException unused) {
        }
        return gb(jSONObject);
    }

    private void gb(pFY pfy) {
        this.ax.add(pfy);
    }

    private void gb(id idVar) {
        this.gq.add(idVar);
    }

    private void gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi czi) {
        this.rpe = czi;
    }

    private void gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVar) {
        this.lK = idVar;
    }

    private void gb(String str) {
        this.Wm = str;
    }

    private void gb(long j) {
        this.LQ = j;
    }

    public void gb(double d) {
        this.UF = d;
    }

    public gq gb(pFY pfy, int i) {
        gq gqVar = new gq();
        gqVar.pFY(this.ixo);
        gqVar.Rct(this.OR);
        gqVar.Db(this.pst);
        gqVar.pn(this.oD);
        gqVar.Czi(this.MW);
        gqVar.pFY(new JSONObject());
        gqVar.pFY(this.CJb);
        gqVar.cHk(this.jK);
        gqVar.jK(this.YM);
        gqVar.gq(this.kf);
        gqVar.Is(this.cHk);
        gqVar.ax(this.id);
        gqVar.pFY(this.Ofk);
        gqVar.gb(this.LQ);
        gqVar.LQ(this.Czi);
        gqVar.id(this.fw);
        gqVar.gq(this.BPf);
        gqVar.ax(this.ZMn);
        gqVar.Czi(this.Db);
        gqVar.cHk(this.Is);
        gqVar.jK(this.Rct);
        gqVar.ax(this.eo);
        gqVar.gq(this.ED);
        gqVar.pFY(this.bwT);
        gqVar.gb(this.Wm);
        gqVar.pFY(this.lw);
        gqVar.gb(this.lK);
        gqVar.gb(this.rpe);
        if (i == 2) {
            gqVar.ax(pfy);
            return gqVar;
        }
        if (i == 1) {
            gqVar.pFY(pfy);
            return gqVar;
        }
        gqVar.gb(pfy);
        return gqVar;
    }
}
