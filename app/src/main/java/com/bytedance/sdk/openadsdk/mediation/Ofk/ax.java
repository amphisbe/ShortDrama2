package com.bytedance.sdk.openadsdk.mediation.Ofk;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax {
    protected int BPf;
    protected long CJb;
    protected String Czi;
    public String Db;
    protected long Is;
    protected String LQ;
    public String OR;
    protected String Ofk;
    protected String Rct;
    public int YM;
    protected String ZMn;
    protected String ax;
    protected String bwT;
    protected String cHk;
    protected String fw;
    public String gb;
    protected String gq;
    protected int id;
    public String ixo;
    protected String jK;
    protected String kf;
    public String lK;
    public boolean lw;
    protected String pFY;
    protected String pn;
    public JSONObject pst;
    public String rpe;
    protected int eo = -1;
    protected int ED = -1;
    protected Map<String, Object> Wm = new HashMap();
    private long oD = -1;

    public ax Czi(String str) {
        this.jK = str;
        return this;
    }

    public ax Ofk(String str) {
        this.cHk = str;
        return this;
    }

    public ax ax(String str) {
        this.Rct = str;
        return this;
    }

    public ax cHk(String str) {
        this.gq = str;
        return this;
    }

    public ax gb(int i) {
        this.kf = String.valueOf(i);
        return this;
    }

    public ax gq(String str) {
        this.pFY = str;
        return this;
    }

    public ax jK(String str) {
        this.ax = str;
        return this;
    }

    public ax pFY(String str) {
        this.LQ = str;
        return this;
    }

    public ax Czi(int i) {
        this.eo = i;
        return this;
    }

    public ax Db(String str) {
        this.OR = str;
        return this;
    }

    public ax Is(String str) {
        this.Db = str;
        return this;
    }

    public ax LQ(String str) {
        this.Ofk = str;
        return this;
    }

    public ax Ofk(int i) {
        this.ED = i;
        return this;
    }

    public ax Rct(String str) {
        this.bwT = str;
        return this;
    }

    public void YM(String str) {
        this.ixo = str;
    }

    public ax ax(int i) {
        this.YM = i;
        return this;
    }

    public ax cHk(int i) {
        this.BPf = i;
        return this;
    }

    public ax gb(long j) {
        this.CJb = j;
        return this;
    }

    public ax gq(int i) {
        this.ZMn = String.valueOf(i);
        return this;
    }

    public ax id(String str) {
        this.Czi = str;
        return this;
    }

    public ax jK(int i) {
        this.fw = String.valueOf(i);
        return this;
    }

    public void kf(String str) {
        this.rpe = str;
    }

    public ax pFY(long j) {
        this.Is = j;
        return this;
    }

    public void pn(String str) {
        this.lK = str;
    }

    public ax ax(long j) {
        this.oD = j;
        return this;
    }

    public ax gb(String str) {
        this.gb = str;
        return this;
    }

    public ax pFY(int i) {
        this.id = i;
        return this;
    }

    public static ax pFY() {
        return new ax();
    }

    public ax gb(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.Wm.put(str, obj);
        }
        return this;
    }

    public void pFY(Context context) {
        gb gbVarGb = gb.gb(context, this, gb(context));
        com.bytedance.sdk.openadsdk.mediation.jK.gb.ax axVar = new com.bytedance.sdk.openadsdk.mediation.jK.gb.ax(gbVarGb.gb, gbVarGb);
        axVar.gb((byte) 3);
        axVar.pFY((byte) 2);
        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.gb(axVar);
    }

    public ax gb(Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            this.Wm.putAll(map);
        }
        return this;
    }

    public void gb(boolean z) {
        this.lw = z;
    }

    public long gb() {
        return this.oD;
    }

    public ax gb(JSONObject jSONObject) {
        this.pst = jSONObject;
        return this;
    }

    public ax gb(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, JSONObject jSONObject) {
        if (is != null) {
            pFY(is.jK()).gq(is.cHk()).ax(is.BPf().rpe()).pFY(is.BPf().lK()).cHk(is.Is()).gb("if_test", Integer.valueOf(is.pn())).gb("segment_id", Integer.valueOf(is.BPf().BPf())).gb("segment_version", is.BPf().CJb()).gb("waterfall_extra", is.BPf().fw()).gb("transparent_params", com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().ax()).gb("primerit_req_type", Integer.valueOf(is.Rct())).gb("req_type", Integer.valueOf(is.BPf().eo())).gb("parallel_type", Integer.valueOf(is.BPf().kf())).gb("req_parallel_num", Integer.valueOf(is.BPf().pn())).gb("server_bidding_extra", is.YM()).gb("waterfall_abtest", is.BPf().Is()).gb("mediationrit_req_type", Integer.valueOf(is.CJb())).gb("if_test", Integer.valueOf(is.pn()));
            double dOR = is.BPf().OR();
            if (dOR > 0.0d) {
                gb("waterfall_bidfloor", Double.valueOf(dOR));
            }
            if (!TextUtils.isEmpty(is.Ofk())) {
                gb(PAGMConst.KEY_SCENARIO, is.Ofk());
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                if (is.BPf().Lb()) {
                    if (!"mediation_request".equals(this.gb) && !"mediation_fill".equals(this.gb) && !"mediation_request_end".equals(this.gb) && !"total_load_fail".equals(this.gb)) {
                        if ("media_request".equals(this.gb) || "media_fill".equals(this.gb) || "media_fill_fail".equals(this.gb) || "media_will_show".equals(this.gb) || "media_show".equals(this.gb) || "media_show_listen".equals(this.gb) || "media_click_listen".equals(this.gb) || "media_show_fail".equals(this.gb) || "media_show_fail_listen".equals(this.gb)) {
                            jSONObject.put("waterfall_avg_ecpm", is.eo());
                            jSONObject.put("waterfall_rule_id", is.BPf().jnv());
                        }
                    } else {
                        jSONObject.put("waterfall_avg_ecpm", is.eo());
                        jSONObject.put("waterfall_rule_id", is.BPf().jnv());
                        jSONObject.put("waterfall_max", is.BPf().Dy());
                        jSONObject.put("waterfall_min", is.BPf().HzY());
                    }
                }
                jSONObject.put("is_global_cache", is.BPf().QLD());
                jSONObject.put("is_sb_cache", is.BPf().jK());
            } catch (JSONException unused) {
            }
        }
        if (pfy != null) {
            jK(pfy.gb()).Ofk(pfy.pFY()).gq(pfy.id()).jK(pfy.LQ()).gb(pfy.gq()).id(pfy.jK()).LQ(pfy.kf()).Rct(pfy.Ofk()).gb("waterfall_abtest", pfy.Db()).gb("origin_type", 0).gb("sub_adtype", Integer.valueOf(pfy.Czi())).cHk(com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().ax(pfy.gb()));
            if (pfy.Is() > 0) {
                gb("rit_bidfloor", Integer.valueOf(pfy.Is()));
            }
        }
        if (axVar != null) {
            cHk(axVar.gq().Is()).Czi(axVar.Rct()).id(String.valueOf(axVar.Ofk())).pFY(axVar.Db()).Db(String.valueOf(axVar.BPf())).gb("sub_adtype", Integer.valueOf(axVar.jK().Czi())).gb(PAGMConst.KEY_SCENARIO, axVar.cHk());
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is Is = axVar.Is();
            if (Is != null) {
                String strAx = Is.ax();
                String strGq = Is.gq();
                gb("pricing_type", Integer.valueOf(Is.gb()));
                if (!TextUtils.isEmpty(strAx)) {
                    gb("m_aid", strAx);
                }
                if (!TextUtils.isEmpty(strGq) && jSONObject != null) {
                    try {
                        jSONObject.putOpt("ad_extra", strGq);
                    } catch (JSONException unused2) {
                    }
                }
                if (TextUtils.equals(this.gb, "bidding_win_event")) {
                    if (!TextUtils.isEmpty(Is.LQ())) {
                        gb("win_callback", Is.LQ());
                    }
                    if (!TextUtils.isEmpty(Is.Is())) {
                        gb("fail_callback", Is.Is());
                    }
                }
                if (!TextUtils.isEmpty(Is.pn())) {
                    gb("adm_request_id", Is.pn());
                }
            }
        }
        if (is != null) {
            String str = is.cHk() + "_";
            if (pfy != null) {
                gb("client_req_id", str + pfy.pFY());
            } else if (axVar != null) {
                gb("client_req_id", str + axVar.jK().pFY());
            }
        }
        return this;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:0|2|221|3|4|(2:6|(1:8))(2:11|(1:13))|14|(1:16)|17|(1:19)|20|(1:22)|23|(1:25)|26|(1:28)|29|30|(1:58)|59|60|(11:62|223|63|(0)(1:88)|110|(23:156|155|157|(1:159)(1:160)|161|(3:165|(1:167)(1:168)|169)|170|(1:172)(1:173)|174|(1:176)|177|(1:179)|180|(3:184|(4:187|(1:230)(3:227|190|231)|228|185)|225)|191|(1:193)(1:195)|194|217|196|197|(2:205|(1:207)(1:208))(1:202)|209|210)(24:120|(0)(2:140|(0)(2:148|(23:150|(21:152|(1:154)|161|(4:163|165|(0)(0)|169)|170|(0)(0)|174|(0)|177|(0)|180|(4:182|184|(1:185)|225)|191|(0)(0)|194|217|196|197|(4:199|201|205|(0)(0))(0)|209|210)|157|(0)(0)|161|(0)|170|(0)(0)|174|(0)|177|(0)|180|(0)|191|(0)(0)|194|217|196|197|(0)(0)|209|210)))|155|157|(0)(0)|161|(0)|170|(0)(0)|174|(0)|177|(0)|180|(0)|191|(0)(0)|194|217|196|197|(0)(0)|209|210)|219|211|(1:213)|214|215)(1:91)|92|(1:94)|95|(1:97)(3:98|(2:100|(1:102)(1:103))(1:104)|105)|106|(1:108)|109|110|(24:112|156|155|157|(0)(0)|161|(0)|170|(0)(0)|174|(0)|177|(0)|180|(0)|191|(0)(0)|194|217|196|197|(0)(0)|209|210)(0)|219|211|(0)|214|215) */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038a A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0394 A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a2 A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03b6 A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03cf A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03de A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03f0 A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0412 A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0423 A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x042e A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0444 A[Catch: all -> 0x0219, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0460 A[Catch: all -> 0x0219, TRY_LEAVE, TryCatch #3 {all -> 0x0219, blocks: (B:63:0x01b0, B:65:0x01b8, B:67:0x01c0, B:69:0x01c8, B:71:0x01d0, B:73:0x01d8, B:75:0x01e0, B:77:0x01e8, B:79:0x01f0, B:81:0x01f8, B:83:0x0200, B:85:0x0208, B:110:0x02ac, B:112:0x02b4, B:114:0x02bc, B:116:0x02c4, B:118:0x02ce, B:120:0x02d6, B:122:0x02e0, B:124:0x02ea, B:126:0x02f4, B:128:0x02fc, B:130:0x0304, B:132:0x030c, B:134:0x0314, B:136:0x031c, B:138:0x0324, B:140:0x032e, B:142:0x0338, B:144:0x0342, B:146:0x034c, B:148:0x0356, B:150:0x0360, B:152:0x036a, B:157:0x037b, B:159:0x038a, B:160:0x0394, B:161:0x039a, B:163:0x03a2, B:165:0x03ac, B:167:0x03b6, B:169:0x03d1, B:168:0x03cf, B:170:0x03d4, B:172:0x03de, B:174:0x03fd, B:176:0x0412, B:177:0x041b, B:179:0x0423, B:180:0x042a, B:182:0x042e, B:184:0x0434, B:185:0x043e, B:187:0x0444, B:190:0x0458, B:191:0x045c, B:193:0x0460, B:173:0x03f0, B:92:0x0220, B:94:0x0224, B:95:0x022b, B:97:0x0235, B:106:0x0281, B:108:0x0285, B:109:0x029a, B:98:0x024f, B:100:0x0261, B:105:0x027a), top: B:223:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x049b A[Catch: all -> 0x04b0, TRY_ENTER, TryCatch #0 {all -> 0x04b0, blocks: (B:196:0x0469, B:199:0x049b, B:202:0x04a4, B:209:0x04d3, B:205:0x04b2, B:207:0x04bc, B:208:0x04c8), top: B:217:0x0469 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04b2 A[Catch: all -> 0x04b0, TryCatch #0 {all -> 0x04b0, blocks: (B:196:0x0469, B:199:0x049b, B:202:0x04a4, B:209:0x04d3, B:205:0x04b2, B:207:0x04bc, B:208:0x04c8), top: B:217:0x0469 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04bc A[Catch: all -> 0x04b0, TryCatch #0 {all -> 0x04b0, blocks: (B:196:0x0469, B:199:0x049b, B:202:0x04a4, B:209:0x04d3, B:205:0x04b2, B:207:0x04bc, B:208:0x04c8), top: B:217:0x0469 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04c8 A[Catch: all -> 0x04b0, TryCatch #0 {all -> 0x04b0, blocks: (B:196:0x0469, B:199:0x049b, B:202:0x04a4, B:209:0x04d3, B:205:0x04b2, B:207:0x04bc, B:208:0x04c8), top: B:217:0x0469 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04e5 A[Catch: all -> 0x0517, TryCatch #1 {all -> 0x0517, blocks: (B:211:0x04db, B:213:0x04e5, B:214:0x04f9), top: B:219:0x04db }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject gb(android.content.Context r25) {
        /*
            Method dump skipped, instruction units count: 1304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Ofk.ax.gb(android.content.Context):org.json.JSONObject");
    }
}
