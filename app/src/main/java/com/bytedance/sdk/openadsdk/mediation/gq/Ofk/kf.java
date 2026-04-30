package com.bytedance.sdk.openadsdk.mediation.gq.Ofk;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class kf implements Comparable<kf> {
    private Map<String, String> BPf;
    private int CJb;
    private int Czi;
    private int Db;
    private int ED;
    private String Is;
    private String LQ;
    private int OR;
    private int Ofk;
    private String Rct;
    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi Wm;
    private int YM;
    private int ZMn;
    private String ax;
    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.id bwT;
    private int cHk;
    private String eo;
    private Is fw;
    private String gb;
    private int id;
    private boolean ixo;
    private int kf;
    private boolean lK;
    private JSONObject lw;
    private String pFY;
    private int pn;
    private boolean rpe;
    private String gq = "1";
    private String jK = "0";
    private int pst = 5000;
    private double oD = 0.0d;

    public int Czi() {
        return this.Db;
    }

    public String Db() {
        return this.gq;
    }

    public int Is() {
        return this.ZMn;
    }

    public int LQ() {
        return this.YM;
    }

    public int Ofk() {
        return this.pn;
    }

    public int Rct() {
        return this.id;
    }

    public boolean ax() {
        return this.ED == 1;
    }

    public String cHk() {
        return this.LQ;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi gb() {
        return this.Wm;
    }

    public kf gq() {
        ConcurrentHashMap concurrentHashMap;
        List<String> listPFY = com.bytedance.sdk.openadsdk.mediation.Is.Ofk.pFY();
        kf kfVar = new kf();
        kfVar.gb = this.gb;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mAdnetworkName");
        kfVar.ax = this.ax;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mAdnetwokrSlotId");
        kfVar.gq = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mExchangeRate");
        kfVar.jK = this.jK;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mEcpm");
        kfVar.cHk = this.cHk;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mAdnetworkSlotType");
        kfVar.Czi = this.Czi;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mLoadSort");
        kfVar.Ofk = this.Ofk;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mShowSort");
        kfVar.id = this.id;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mRitType");
        kfVar.kf = this.kf;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "originType");
        kfVar.CJb = this.CJb;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mSubAdType");
        kfVar.LQ = this.LQ;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mLoaderAdapterName");
        kfVar.Is = this.Is;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mWaterfallAbTestParam");
        kfVar.Rct = this.Rct;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mServerBiddingExtra");
        kfVar.Db = this.Db;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "adExpiredTime");
        kfVar.pn = this.pn;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "ifReuseAds");
        kfVar.YM = this.YM;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "ifPreRequest");
        kfVar.ZMn = this.ZMn;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "ifIsReady");
        kfVar.pFY = this.pFY;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mCustomAdnetworkName");
        Map<String, String> map = this.BPf;
        if (map == null || map.size() <= 0) {
            concurrentHashMap = null;
        } else {
            concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap.putAll(this.BPf);
        }
        kfVar.BPf = concurrentHashMap;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mMultilevelSlotCpm");
        kfVar.eo = this.eo;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mCustomAdapterJson");
        kfVar.ED = this.ED;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mAdnRitTimingMode");
        kfVar.Wm = this.Wm;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mIntervalFreqctlBean");
        kfVar.bwT = this.bwT;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mIntervalPacingBean");
        kfVar.lK = this.lK;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mBottom");
        kfVar.rpe = this.rpe;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mDef");
        kfVar.lw = this.lw;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "serverParams");
        kfVar.oD = this.oD;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listPFY, "mEstBiddingPrice");
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.pFY(listPFY, "WaterFallConfig");
        kfVar.pst = this.pst;
        return kfVar;
    }

    public int id() {
        return this.kf;
    }

    public int jK() {
        return this.CJb;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Czi.id pFY() {
        return this.bwT;
    }

    public double BPf() {
        Is is = this.fw;
        if (is != null && !TextUtils.isEmpty(is.cHk())) {
            try {
                return Double.valueOf(this.fw.cHk()).doubleValue();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("WaterFallConfig", "getServerBiddingShowEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    public double CJb() {
        Is is = this.fw;
        if (is != null && !TextUtils.isEmpty(is.Czi())) {
            try {
                return Double.valueOf(this.fw.Czi()).doubleValue();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("WaterFallConfig", "getServerBiddingLoadEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    public void Czi(int i) {
        this.ZMn = i;
    }

    public void Db(int i) {
        this.pst = i;
    }

    public double Dy() {
        return this.oD;
    }

    public int ED() {
        return this.Czi;
    }

    public void Is(int i) {
        this.Ofk = i;
    }

    public void LQ(int i) {
        this.Czi = i;
    }

    public int Lb() {
        return this.pst;
    }

    public boolean OR() {
        return this.cHk == 1;
    }

    public void Ofk(int i) {
        this.id = i;
    }

    public void Rct(int i) {
        this.OR = i;
    }

    public boolean UF() {
        return this.lK;
    }

    public String Wm() {
        return this.Is;
    }

    public boolean Xia() {
        return this.rpe;
    }

    public String YM() {
        return this.ax;
    }

    public int ZMn() {
        return this.cHk;
    }

    public void ax(int i) {
        this.Db = i;
    }

    public int bwT() {
        return this.Ofk;
    }

    public void cHk(int i) {
        this.YM = i;
    }

    public double eo() {
        try {
            return Double.valueOf(this.jK).doubleValue() * Double.valueOf(this.gq).doubleValue();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("WaterFallConfig", "getEcpm error " + e.toString());
            return 0.0d;
        }
    }

    public boolean fw() {
        int i = this.cHk;
        return i == 0 || i == 100 || (i == 1 && !this.ixo);
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi czi) {
        this.Wm = czi;
    }

    public void id(int i) {
        this.cHk = i;
    }

    public int iwK() {
        return this.OR;
    }

    public boolean ixo() {
        return this.cHk == 2;
    }

    public void jK(int i) {
        this.kf = i;
    }

    public String kf() {
        return this.pFY;
    }

    public Is lK() {
        return this.fw;
    }

    public String lw() {
        return this.Rct;
    }

    public JSONObject nU() {
        return this.lw;
    }

    public boolean oD() {
        return this.cHk == 3;
    }

    public void pFY(int i) {
        this.CJb = i;
    }

    public String pn() {
        return this.gb;
    }

    public boolean pst() {
        return this.cHk == 100;
    }

    public Map<String, String> rpe() {
        return this.BPf;
    }

    public String toString() {
        return "WaterFallConfig{mAdnetworkName='" + this.gb + "', mCustomAdnetworkName='" + this.pFY + "', mAdnetwokrSlotId='" + this.ax + "', mExchangeRate=" + this.gq + ", mSlotEcpm=" + this.jK + ", mAdnetworkSlotType=" + this.cHk + ", mLoadSort=" + this.Czi + ", mShowSort=" + this.Ofk + ", mBottom=" + this.lK + ", mLL=" + this.ixo + ", mDef=" + this.rpe + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean vA() {
        return this.ixo;
    }

    public void Czi(String str) {
        this.Is = str;
    }

    public void LQ(String str) {
        if (TextUtils.isEmpty(str)) {
            this.oD = 0.0d;
            return;
        }
        try {
            this.oD = Double.valueOf(str).doubleValue();
        } catch (Exception unused) {
            this.oD = 0.0d;
        }
    }

    public boolean MW() {
        return com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().jK(this.gb);
    }

    public void Ofk(String str) {
        this.Rct = str;
    }

    public void ax(String str) {
        this.gb = str;
    }

    public void cHk(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        this.jK = str;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVar) {
        this.bwT = idVar;
    }

    public void id(String str) {
        this.eo = str;
    }

    public void jK(String str) {
        this.ax = str;
    }

    public void pFY(String str) {
        this.gq = str;
    }

    public void ax(boolean z) {
        this.ixo = z;
    }

    public void gb(int i) {
        this.ED = i;
    }

    public void pFY(boolean z) {
        this.rpe = z;
    }

    public void gb(String str) {
        this.LQ = str;
    }

    public void gb(Is is) {
        this.fw = is;
    }

    public void gb(Map<String, String> map) {
        this.BPf = map;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(kf kfVar) {
        if (kfVar != null && this.Czi <= kfVar.ED()) {
            return this.Czi < kfVar.ED() ? -1 : 0;
        }
        return 1;
    }

    public void gb(JSONObject jSONObject) {
        this.lw = jSONObject;
    }

    public void gb(boolean z) {
        this.lK = z;
    }

    public void gq(int i) {
        this.pn = i;
    }

    public void gq(String str) {
        this.pFY = str;
    }
}
