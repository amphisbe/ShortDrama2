package com.bytedance.sdk.openadsdk.mediation.gb;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.CJb;
import com.bytedance.sdk.openadsdk.mediation.Is.Wm;
import com.bytedance.sdk.openadsdk.mediation.Is.YM;
import com.bytedance.sdk.openadsdk.mediation.Is.lw;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.gq.gb.pFY;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class jK {
    private int BPf;
    private double CJb;
    protected int Czi;
    private String ED;
    private com.bytedance.sdk.openadsdk.mediation.gq.gb.pFY HzY;
    private com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK Lb;
    private int MW;
    private int OR;
    public PAGMAdapter Ofk;
    private long Wm;
    private boolean Xia;
    private gb YM;
    private String ZMn;
    protected Is ax;
    private long bwT;
    protected com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY cHk;
    private String eo;
    private int fw;
    protected String gb;
    protected com.bytedance.sdk.openadsdk.mediation.pFY.ax gq;
    private int ixo;
    protected Rct jK;
    private int lK;
    private int lw;
    private boolean nU;
    private boolean oD;
    protected kf pFY;
    private String pst;
    private int rpe;
    private int vA;
    private final int id = 6;
    private final String LQ = "adload_ads";
    private final String Is = "adload_ad";
    private final String Rct = "failed";
    private final String Db = "ad_video_cache";
    private boolean pn = false;
    private boolean kf = false;
    private volatile long UF = -1;
    private String iwK = "1";
    private final pFY.gb Dy = new pFY.gb();

    public interface gb {
        void gb();

        void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, cHk chk);

        void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, cHk chk);

        void gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, cHk chk);
    }

    public class pFY implements Runnable {
        private boolean Czi;
        private com.bytedance.sdk.openadsdk.mediation.ax.ax ax;
        private String cHk;
        private List<com.bytedance.sdk.openadsdk.mediation.ax.ax> gq;
        private com.bytedance.sdk.openadsdk.mediation.pFY.gb jK;
        private String pFY;

        public pFY(String str, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, String str2, boolean z) {
            this.pFY = str;
            this.ax = axVar;
            this.gq = list;
            this.jK = gbVar;
            this.cHk = str2;
            this.Czi = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            jK jKVar;
            int i;
            String str;
            String strPn;
            if (jK.this.HzY != null) {
                if ("adload_ads".equals(this.pFY) || "adload_ad".equals(this.pFY)) {
                    jK.this.HzY.gb(jK.this.Dy, 2);
                } else if ("failed".equals(this.pFY)) {
                    jK.this.HzY.gb(jK.this.Dy, 3);
                }
            }
            if (jK.this.YM != null) {
                cHk chk = new cHk();
                chk.pFY(jK.this.gq.ixo()).gb(jK.this.MW).ax(jK.this.OR).gq(jK.this.fw).jK(jK.this.BPf).pFY(jK.this.pFY.pn()).gb(jK.this.Czi()).ax(jK.this.pst);
                com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = null;
                if ("adload_ads".equals(this.pFY) || "adload_ad".equals(this.pFY)) {
                    boolean zEquals = "adload_ads".equals(this.pFY);
                    int i2 = Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE;
                    if (!zEquals) {
                        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = this.ax;
                        if (axVar2 != null) {
                            i2 = 20000;
                        }
                        jK.this.ax(axVar2);
                        jK.this.gb(i2, this.ax, 1, this.cHk);
                        if (jK.this.YM != null) {
                            jK.this.YM.gb(this.ax, chk);
                        }
                        if (jK.this.gb()) {
                            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 = this.ax;
                            jK jKVar2 = jK.this;
                            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar3, jKVar2.gq, jKVar2.pFY, jKVar2.Wm);
                            return;
                        }
                        return;
                    }
                    List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list = this.gq;
                    int size = list != null ? list.size() : 0;
                    List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2 = this.gq;
                    if (list2 != null && list2.size() > 0) {
                        i2 = 20000;
                    }
                    for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar4 : this.gq) {
                        if (axVar4 != null) {
                            jK.this.ax(axVar4);
                            if (axVar == null) {
                                axVar = axVar4;
                            }
                        }
                    }
                    if (jK.this.pFY() || jK.this.ax() || jK.this.gb()) {
                        for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar5 : this.gq) {
                            if (axVar5 != null) {
                                jK.this.gb(i2, axVar5, 1, this.cHk);
                            }
                        }
                    } else {
                        jK.this.gb(i2, axVar, size, this.cHk);
                    }
                    if (jK.this.YM != null) {
                        jK.this.YM.gb(this.gq, chk);
                    }
                    if (!jK.this.gb() || Wm.pFY(this.gq)) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.mediation.ax.ax axVar6 = this.gq.get(0);
                    jK jKVar3 = jK.this;
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar6, jKVar3.gq, jKVar3.pFY, jKVar3.Wm);
                    return;
                }
                if (!"failed".equals(this.pFY)) {
                    if ("ad_video_cache".equals(this.pFY)) {
                        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar7 = this.ax;
                        if (axVar7 == null || !((i = (jKVar = jK.this).Czi) == 10 || i == 8 || i == 7)) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.ZMn, "fill") + "onAdVideoCache-----ttAd=" + this.ax);
                            return;
                        }
                        jKVar.ax(axVar7);
                        com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar = this.jK;
                        if (gbVar != null && gbVar.gb == 30010 && jK.this.Is()) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gb.jK.pFY.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    pFY.this.ax.pFY(true);
                                    pFY pfy = pFY.this;
                                    jK.this.pFY(pfy.ax);
                                    if (jK.this.gb()) {
                                        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar8 = pFY.this.ax;
                                        jK jKVar4 = jK.this;
                                        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar8, jKVar4.gq, jKVar4.pFY);
                                    }
                                    if (jK.this.YM != null) {
                                        jK.this.YM.gb();
                                    }
                                }
                            }, 1000L);
                            return;
                        }
                        this.ax.pFY(true);
                        jK.this.pFY(this.ax);
                        if (jK.this.gb()) {
                            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar8 = this.ax;
                            jK jKVar4 = jK.this;
                            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar8, jKVar4.gq, jKVar4.pFY);
                        }
                        if (jK.this.YM != null) {
                            jK.this.YM.gb();
                            return;
                        }
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.ax.ax axVar9 = this.ax;
                if (axVar9 != null) {
                    String strValueOf = String.valueOf(axVar9.ixo());
                    strPn = this.ax.pn();
                    str = strValueOf;
                } else {
                    str = null;
                    strPn = null;
                }
                if (jK.this.OR == 2 || !this.Czi) {
                    com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = this.jK;
                    jK jKVar5 = jK.this;
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(gbVar2, jKVar5.gq, jKVar5.pFY, jKVar5.lw, jK.this.lK, jK.this.rpe, jK.this.Ofk(), jK.this.Wm);
                } else {
                    com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar3 = this.jK;
                    jK jKVar6 = jK.this;
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(gbVar3, jKVar6.gq, jKVar6.pFY, jKVar6.lw, jK.this.lK, jK.this.rpe, jK.this.Ofk(), jK.this.Wm, str, strPn, this.cHk);
                }
                if (this.jK != null) {
                    if (com.bytedance.sdk.openadsdk.mediation.ax.pFY.pFY) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.ZMn, "fill_fail"));
                        sb.append("AdNetWorkName[");
                        sb.append(jK.this.cHk());
                        sb.append("] AdUnitId[");
                        sb.append(jK.this.pst);
                        sb.append("] AdType[");
                        jK jKVar7 = jK.this;
                        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar10 = jKVar7.gq;
                        String strJK = jKVar7.jK();
                        int iIxo = jK.this.gq.ixo();
                        int i3 = jK.this.MW;
                        jK jKVar8 = jK.this;
                        sb.append(jKVar7.gb(axVar10, strJK, com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(iIxo, i3, jKVar8.pFY, jKVar8.gq.pn())));
                        sb.append("] Request failure (loadsort =");
                        sb.append(jK.this.fw);
                        sb.append(", showsort =");
                        sb.append(jK.this.BPf);
                        sb.append("), error =");
                        sb.append(this.jK.ax);
                        sb.append(",msg=");
                        sb.append(this.jK.gq);
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, sb.toString());
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.ZMn, "fill_fail"));
                        sb2.append("AdNetWorkName[");
                        sb2.append(jK.this.cHk());
                        sb2.append("] AdType[");
                        jK jKVar9 = jK.this;
                        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar11 = jKVar9.gq;
                        String strJK2 = jKVar9.jK();
                        int iIxo2 = jK.this.gq.ixo();
                        int i4 = jK.this.MW;
                        jK jKVar10 = jK.this;
                        sb2.append(jKVar9.gb(axVar11, strJK2, com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(iIxo2, i4, jKVar10.pFY, jKVar10.gq.pn())));
                        sb2.append("] requested failure error = ");
                        sb2.append(this.jK.ax);
                        sb2.append(",msg=");
                        sb2.append(this.jK.gq);
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, sb2.toString());
                    }
                    if (jK.this.pFY != null) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(this.jK.ax);
                        String string = sb3.toString();
                        String strGb = jK.this.gb(this.jK.gq);
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "errorCode = " + string + " errorCodeList = " + strGb);
                        com.bytedance.sdk.openadsdk.mediation.gq.Czi.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.gq.Czi.ax.gb();
                        String strPn2 = jK.this.pFY.pn();
                        String strYM = jK.this.pFY.YM();
                        jK jKVar11 = jK.this;
                        axVarGb.gb(strPn2, strYM, jKVar11.gb(jKVar11.pFY.pn(), string, strGb));
                    }
                }
                if (jK.this.YM != null) {
                    jK.this.YM.gb(this.jK, chk);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gb(String str, String str2, String str3) {
        return str2;
    }

    public abstract String Ofk();

    public abstract void gb(Context context, Map<String, Object> map);

    public abstract void id();

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Is() {
        boolean zJK = CJb.jK(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        boolean zGq = CJb.gq(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ED()) {
            return zJK || zGq;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        kf kfVar;
        if (axVar == null) {
            return;
        }
        int i = this.OR;
        if (i == 0 || i == 100) {
            double d = this.CJb;
            if (d != 0.0d) {
                axVar.gb(d);
            }
        }
        kf kfVar2 = this.pFY;
        if (kfVar2 != null) {
            axVar.gq(kfVar2.Dy());
        }
        if (gb() && (kfVar = this.pFY) != null) {
            axVar.pFY(kfVar.BPf());
            axVar.ax(this.pFY.CJb());
            if (this.pFY.lK() != null) {
                axVar.ax(this.pFY.lK().ax());
                axVar.gq(this.pFY.lK().gq());
                axVar.gb(this.pFY.lK().LQ());
                axVar.pFY(this.pFY.lK().Is());
                axVar.gb(this.pFY.lK().gb());
            }
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.Lb;
        if (jKVar != null) {
            axVar.Db(jKVar.BPf());
            axVar.ZMn(this.Lb.Lb());
        }
        axVar.LQ(this.OR);
        axVar.Rct(this.fw);
        axVar.Is(this.BPf);
        axVar.Db(Ofk());
        kf kfVar3 = this.pFY;
        axVar.Is(kfVar3 != null ? kfVar3.pn() : jK());
        kf kfVar4 = this.pFY;
        axVar.Rct(kfVar4 != null ? kfVar4.kf() : null);
        axVar.id(this.ED);
        axVar.LQ(this.iwK);
        axVar.kf(this.pst);
        axVar.pn(this.ZMn);
        axVar.pFY("waterfall_abtest", this.gb);
        axVar.Ofk(com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(jK()));
        axVar.gq(this.lK);
        axVar.jK(this.rpe);
        axVar.jK(this.eo);
        axVar.cHk(this.lK);
        axVar.Czi(this.rpe);
        kf kfVar5 = this.pFY;
        axVar.ax(kfVar5 != null ? kfVar5.id() : -1);
        axVar.pFY(this.MW);
        axVar.id(this.Czi);
        axVar.gq(this.pFY.Xia());
        axVar.jK(this.pFY.vA());
        axVar.cHk(this.pFY.UF());
        axVar.ax(this.Xia);
        lw.gb(axVar, this.pFY, this.gq, false);
        Rct rct = this.jK;
        if (rct != null) {
            axVar.pFY("if_test", Integer.valueOf(rct.pFY));
            axVar.pFY("server_bidding_extra", this.jK.gb);
        }
        Is is = this.ax;
        if (is == null || is.pFY() == null) {
            return;
        }
        axVar.gb("extra_data_and_no_parse", this.ax.pFY());
    }

    public String Czi() {
        if (this.pFY == null || !com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().jK(this.pFY.pn())) {
            return null;
        }
        return this.pFY.kf();
    }

    public pFY.gb LQ() {
        return this.Dy;
    }

    public String cHk() {
        if (this.pFY == null) {
            return jK();
        }
        if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().jK(this.pFY.pn())) {
            return jK();
        }
        return this.pFY.kf() + "_" + this.pFY.pn();
    }

    public final String gq() {
        return this.pst;
    }

    public String jK() {
        kf kfVar = this.pFY;
        return kfVar != null ? this.Xia ? kfVar.kf() : kfVar.pn() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        if (this.OR != 2 && axVar != null) {
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.gq, axVar, this.pFY);
        }
        if (com.bytedance.sdk.openadsdk.mediation.ax.pFY.pFY) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.ZMn, "fill") + "AdNetWorkName[" + cHk() + "] AdUnitId[" + this.pst + "] AdType[" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(this.gq.ixo(), this.MW, this.pFY, this.gq.pn()) + "] Video cache success (loadsort =" + this.fw + ", showsort =" + this.BPf + ")");
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.ZMn, "fill") + "AdNetWorkName[" + cHk() + "] AdType[" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(this.gq.ixo(), this.MW, this.pFY, this.gq.pn()) + "] Video cache successful ");
    }

    public final void gb(@NonNull Context context, @NonNull kf kfVar, @NonNull Map<String, Object> map, @NonNull com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, Rct rct, int i, com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy, PAGMAdapter pAGMAdapter, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar, com.bytedance.sdk.openadsdk.mediation.gq.gb.pFY pfy2) {
        JSONObject jSONObjectPFY;
        this.pn = false;
        this.kf = false;
        this.pFY = kfVar;
        this.ZMn = axVar.kf();
        this.ixo = axVar.eo();
        this.eo = axVar.Xia();
        this.Czi = axVar.ixo();
        this.MW = kfVar.jK();
        this.fw = kfVar.ED();
        this.BPf = kfVar.bwT();
        this.pst = kfVar.YM();
        this.ax = kfVar.lK();
        this.ED = kfVar.Db();
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().gb(jK());
        if (axVarGb != null && (jSONObjectPFY = axVarGb.pFY()) != null) {
            this.iwK = jSONObjectPFY.optString("usd_unit_type", "1");
        }
        this.gq = axVar;
        this.jK = rct;
        this.OR = kfVar.ZMn();
        this.gb = kfVar.Wm();
        this.lw = i;
        this.cHk = pfy;
        this.Ofk = pAGMAdapter;
        this.Lb = jKVar;
        this.Xia = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().jK(kfVar.pn());
        Object obj = map.get("key_mediation_rit_req_type");
        this.lK = obj != null ? ((Integer) obj).intValue() : 1;
        Object obj2 = map.get("key_mediation_rit_req_type_src");
        this.rpe = obj2 != null ? ((Integer) obj2).intValue() : 1;
        Object obj3 = map.get("key_is_from_developer_req");
        this.nU = obj3 != null && ((Boolean) obj3).booleanValue();
        Object obj4 = map.get("key_requestwfb_ms");
        long jLongValue = obj4 instanceof Long ? ((Long) obj4).longValue() : -1L;
        Object obj5 = map.get("const_is_custom");
        boolean z = obj5 != null && ((Boolean) obj5).booleanValue();
        if (!kfVar.ixo()) {
            this.vA = this.lK == 4 ? 3 : 0;
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVar, axVar, Ofk(), this.nU, this.vA, i, this.lK, this.rpe, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null, jLongValue);
        }
        if (!gb() && !pFY() && !ax()) {
            this.CJb = kfVar.eo();
        } else {
            this.CJb = 0.0d;
        }
        this.bwT = System.currentTimeMillis();
        if (!z) {
            com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(kfVar.YM(), Ofk());
        }
        if (pfy2 != null) {
            try {
                this.HzY = pfy2;
                pFY.gb gbVar = this.Dy;
                gbVar.gb = this.pst;
                pfy2.gb(gbVar);
            } catch (Throwable th) {
                gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb("ADN request ad crash, " + th.getMessage()));
                return;
            }
        }
        map.put(PAGMConst.KEY_SCENARIO, axVar.gb());
        gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), map);
    }

    public boolean pFY() {
        return this.OR == 1;
    }

    public boolean ax() {
        return this.OR == 3;
    }

    public void gb(boolean z) {
        this.oD = z;
    }

    public final void gb(gb gbVar) {
        this.YM = gbVar;
    }

    public final void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        int i;
        if (this.UF == -1) {
            this.UF = SystemClock.elapsedRealtime();
        }
        if (axVar != null) {
            axVar.LQ(this.OR);
            axVar.id(this.ED);
            axVar.LQ(this.iwK);
            axVar.gb(SystemClock.elapsedRealtime());
            lw.gb(axVar, this.pFY, this.gq, true);
            if (this.gq != null && ((i = this.OR) == 1 || i == 3)) {
                int iIwK = this.pFY.iwK();
                if (iIwK > 0 && iIwK > axVar.ixo()) {
                    gb(axVar, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(95101, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(95101)), true);
                    return;
                } else if (!this.pFY.UF()) {
                    double dJK = this.gq.jK();
                    if (dJK > 0.0d && dJK > axVar.ixo()) {
                        gb(axVar, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(50100, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(50100)), true);
                        return;
                    }
                }
            }
        }
        if (this.pn) {
            return;
        }
        this.pn = true;
        this.Wm = System.currentTimeMillis() - this.bwT;
        gb("adload_ad", axVar, (List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null, true);
        kf kfVar = this.pFY;
        if (kfVar != null && kfVar.Rct() == 10 && this.MW == 1) {
            gb(axVar, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null);
        }
    }

    public final void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        gb((com.bytedance.sdk.openadsdk.mediation.ax.ax) null, gbVar, true);
    }

    private final void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, boolean z) {
        this.kf = true;
        if (this.pn) {
            return;
        }
        this.pn = true;
        this.Wm = System.currentTimeMillis() - this.bwT;
        gb("failed", axVar, (List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null, gbVar, z);
    }

    public final void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        if (this.kf) {
            return;
        }
        gb("ad_video_cache", axVar, (List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null, gbVar, true);
    }

    private void gb(String str, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new pFY(str, axVar, list, gbVar, YM.gb(this.pFY) ? YM.pFY(Thread.currentThread().getStackTrace()) : null, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        r7 = new java.lang.StringBuilder();
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r0.hasNext() == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        r7.append((java.lang.String) r0.next());
        r7.append("_");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        if (r7.length() <= 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        r7.delete(r7.length() - 1, r7.length());
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
    
        return r7.toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String gb(java.lang.String r7) {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 == 0) goto Le
            java.lang.String r7 = ""
            return r7
        Le:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            char[] r7 = r7.toCharArray()
            r2 = 0
            r3 = r2
        L19:
            int r4 = r7.length
            if (r3 >= r4) goto L5a
            char r4 = r7[r3]
            r5 = 48
            if (r4 < r5) goto L36
            r5 = 57
            if (r4 > r5) goto L36
            r1.append(r4)
            int r4 = r7.length
            int r4 = r4 + (-1)
            if (r3 != r4) goto L4a
            java.lang.String r7 = r1.toString()
            r0.add(r7)
            goto L5a
        L36:
            int r4 = r1.length()
            if (r4 <= 0) goto L4a
            java.lang.String r4 = r1.toString()
            r0.add(r4)
            int r4 = r1.length()
            r1.delete(r2, r4)
        L4a:
            int r4 = r0.size()
            if (r4 <= 0) goto L57
            java.lang.Object r7 = r0.get(r2)
            java.lang.String r7 = (java.lang.String) r7
            return r7
        L57:
            int r3 = r3 + 1
            goto L19
        L5a:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.util.Iterator r0 = r0.iterator()
        L63:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L78
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r7.append(r1)
            java.lang.String r1 = "_"
            r7.append(r1)
            goto L63
        L78:
            int r0 = r7.length()
            if (r0 <= 0) goto L8b
            int r0 = r7.length()
            int r0 = r0 + (-1)
            int r1 = r7.length()
            r7.delete(r0, r1)
        L8b:
            java.lang.String r7 = r7.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.gb.jK.gb(java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, int i2, String str) {
        String str2 = i == 20000 ? "load success" : "The request was successful, but no ads are available";
        boolean z = this.oD;
        if (this.OR != 2 && axVar != null) {
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar, i, str2, this.Wm, this.gq, this.lw, i2, z ? 1 : 0, str, this.UF != -1 ? SystemClock.elapsedRealtime() - this.UF : -1L, "");
        }
        if (com.bytedance.sdk.openadsdk.mediation.ax.pFY.pFY) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.ZMn, "fill") + "AdNetWorkName[" + cHk() + "] AdUnitId[" + this.pst + "] AdType[" + gb(this.gq, jK(), com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(this.gq.ixo(), this.MW, this.pFY, this.gq.pn())) + "] Request success (loadSort =" + this.fw + ", showSort =" + this.BPf + ")");
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.ZMn, "fill") + "AdNetWorkName[" + cHk() + "] AdType[" + gb(this.gq, jK(), com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(this.gq.ixo(), this.MW, this.pFY, this.gq.pn())) + "] successful request ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, String str, String str2) {
        return axVar == null ? "" : str2;
    }

    public boolean gb() {
        return this.OR == 2;
    }
}
