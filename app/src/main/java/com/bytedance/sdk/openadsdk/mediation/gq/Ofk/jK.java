package com.bytedance.sdk.openadsdk.mediation.gq.Ofk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class jK {
    private String BPf;
    private String Bn;
    private int CJb;
    private long Czi;
    private double Db;
    private boolean Dy;
    private int ED;
    private String HMo;
    private kf HzY;
    private long LQ;
    private JSONObject Lb;
    private int MW;
    private double OR;
    private String Ofk;
    private int UF;
    private int Wm;
    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.id Xia;
    private long YM;
    private int ZMn;
    private int ax;
    private String bwT;
    private long cHk;
    private int eo;
    private String fw;
    private String gb;
    private long gq;
    private com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi iwK;
    private int ixo;
    private long jK;
    private boolean jnv;
    private int kf;
    private boolean lK;
    private long lw;
    private int nU;
    private int oD;
    private int pFY;
    private int pn;
    private int pst;
    private boolean rpe;
    private int td;
    private int vA;
    private int we;
    private List<kf> id = new CopyOnWriteArrayList();
    private Map<Integer, List<kf>> Is = new HashMap();
    private List<Integer> Rct = new ArrayList();
    private int QLD = 5;
    private int ChH = -1;
    private int cP = -1;
    private double xQf = -1.0d;

    public jK Czi() {
        List<String> listGb = com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb();
        jK jKVar = new jK();
        jKVar.gb = this.gb;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mRitId");
        jKVar.pFY = this.pFY;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mRitType");
        jKVar.ax = this.ax;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mLookType");
        jKVar.gq = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mMinWaitTime");
        jKVar.jK = this.jK;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mSbFetchTimeOut");
        jKVar.LQ = this.LQ;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mLayerTimeOut");
        jKVar.cHk = this.cHk;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mTotalTimeOut");
        jKVar.Czi = this.Czi;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mCacheTimeOut");
        jKVar.Ofk = this.Ofk;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mVersion");
        jKVar.YM = this.YM;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mWaterFallId");
        jKVar.ED = this.ED;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "reqType");
        jKVar.BPf = this.BPf;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mWaterfallAbTestParam");
        jKVar.ZMn = this.ZMn;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "segmentId");
        jKVar.fw = this.fw;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "segmentVersion");
        jKVar.CJb = this.CJb;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "preLoadSortControl");
        jKVar.eo = this.eo;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "preShowSortControl");
        jKVar.bwT = this.bwT;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "waterfallExtra");
        jKVar.Wm = this.Wm;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mMultilevelAfterP");
        jKVar.lw = this.lw;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mMultilevelTimeOut");
        jKVar.ixo = this.ixo;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mRefreshTime");
        jKVar.OR = this.OR;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mBidFloor");
        jKVar.MW = this.MW;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mParallelType");
        jKVar.nU = this.nU;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mReqParallelNum");
        jKVar.vA = this.vA;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mAdCount");
        jKVar.pst = this.pst;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "serverSideVerifyPreRequestTime");
        jKVar.oD = this.oD;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "serverSideRewardType");
        jKVar.iwK = this.iwK;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mIntervalFreqctlBean");
        jKVar.Xia = this.Xia;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mIntervalPacingBean");
        jKVar.UF = this.UF;
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.gb(listGb, "mWaterFallTimingMode");
        com.bytedance.sdk.openadsdk.mediation.Is.Ofk.pFY(listGb, "AdsenseRitConfig");
        return jKVar;
    }

    public long Db() {
        return this.lw;
    }

    public String Is() {
        return this.bwT;
    }

    public int LQ() {
        return this.ixo;
    }

    public int Ofk() {
        return this.vA;
    }

    public int Rct() {
        return this.Wm;
    }

    public double YM() {
        return this.Db;
    }

    public Map<Integer, List<kf>> ZMn() {
        HashMap map = new HashMap();
        Map<Integer, List<kf>> map2 = this.Is;
        if (map2 != null) {
            for (Map.Entry<Integer, List<kf>> entry : map2.entrySet()) {
                List<kf> value = entry.getValue();
                Integer key = entry.getKey();
                key.intValue();
                map.put(key, new ArrayList(value));
            }
        }
        return map;
    }

    public boolean ax() {
        int i = this.UF;
        return i == 1 || i == 2;
    }

    public boolean cHk() {
        return false;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi gb() {
        return this.iwK;
    }

    public boolean gq() {
        int i = this.MW;
        return i == 3 || i == 4;
    }

    public double id() {
        return this.OR;
    }

    public boolean jK() {
        return this.MW == 4;
    }

    public int kf() {
        return this.kf;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Czi.id pFY() {
        return this.Xia;
    }

    public int pn() {
        return this.ED;
    }

    private void Db(int i) {
        this.td = i;
    }

    private static Long YM(int i) {
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 5) {
                    if (i != 7 && i != 8) {
                        return 0L;
                    }
                }
            }
            return 0L;
        }
        return 1000L;
    }

    private void kf(int i) {
        this.QLD = i;
    }

    private void pn(int i) {
        this.we = i;
    }

    public int BPf() {
        return this.ZMn;
    }

    public int Bn() {
        return this.ChH;
    }

    public String CJb() {
        return this.fw;
    }

    public int ChH() {
        return this.cP;
    }

    public boolean Dy() {
        return this.Dy;
    }

    public boolean ED() {
        return this.rpe;
    }

    public boolean HzY() {
        return this.jnv;
    }

    public void Is(int i) {
        this.MW = i;
    }

    public void LQ(int i) {
        this.oD = i;
    }

    public String Lb() {
        return this.HMo;
    }

    public int MW() {
        return this.pst;
    }

    public long OR() {
        return this.cHk;
    }

    public void Ofk(int i) {
        this.ax = i;
    }

    public int QLD() {
        return this.we;
    }

    public void Rct(int i) {
        this.nU = i;
    }

    public String UF() {
        return this.BPf;
    }

    public List<Integer> Wm() {
        return this.Rct;
    }

    public int Xia() {
        return this.MW;
    }

    public void ax(int i) {
        this.ixo = i;
    }

    public String bwT() {
        return this.Ofk;
    }

    public void cHk(int i) {
        this.ZMn = i;
    }

    public double cP() {
        return this.xQf;
    }

    public boolean eo() {
        return this.lK;
    }

    public long fw() {
        return this.YM;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi czi) {
        this.iwK = czi;
    }

    public void gq(int i) {
        this.Wm = i;
    }

    public void id(int i) {
        this.pst = i;
    }

    public int iwK() {
        return this.nU;
    }

    public long ixo() {
        return this.jK;
    }

    public void jK(int i) {
        this.ED = i;
    }

    public int jnv() {
        return this.QLD;
    }

    public int lK() {
        return this.pFY;
    }

    public String lw() {
        return this.gb;
    }

    public int nU() {
        return this.oD;
    }

    public long oD() {
        return this.Czi;
    }

    public void pFY(int i) {
        this.vA = i;
    }

    public long pst() {
        return Math.max(this.LQ, 10000L);
    }

    public long rpe() {
        return this.gq;
    }

    public String td() {
        return this.Bn;
    }

    public List<kf> vA() {
        return this.id;
    }

    public int we() {
        return this.td;
    }

    @Nullable
    public kf xQf() {
        return this.HzY;
    }

    private void Ofk(String str) {
        this.Bn = str;
    }

    public void ax(String str) {
        this.Ofk = str;
    }

    public void cHk(long j) {
        this.LQ = j;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVar) {
        this.Xia = idVar;
    }

    public void gq(String str) {
        this.gb = str;
    }

    public void jK(long j) {
        this.cHk = j;
    }

    public void pFY(double d) {
        this.Db = d;
    }

    public String toString() {
        return super.toString();
    }

    public void ax(long j) {
        this.gq = j;
    }

    public kf cHk(String str) {
        List<kf> list;
        if (!TextUtils.isEmpty(str) && (list = this.id) != null && list.size() != 0) {
            for (kf kfVar : this.id) {
                if (str.equals(kfVar.YM())) {
                    return kfVar;
                }
            }
        }
        return null;
    }

    public void gb(int i) {
        this.UF = i;
    }

    public void gq(long j) {
        this.jK = j;
    }

    public void jK(String str) {
        this.BPf = str;
    }

    public void pFY(long j) {
        this.YM = j;
    }

    private void ax(boolean z) {
        this.Dy = z;
    }

    private void gq(boolean z) {
        this.jnv = z;
    }

    public void gb(double d) {
        this.OR = d;
    }

    public void pFY(String str) {
        this.fw = str;
    }

    private void ax(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.ChH = jSONObject.optInt("upper", -1);
            this.cP = jSONObject.optInt("lower", -1);
        }
    }

    private static Map<String, String> gq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys == null) {
                return null;
            }
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                    map.put(next, strOptString);
                }
            }
            if (map.size() == 0) {
                return null;
            }
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    public void gb(String str) {
        this.bwT = str;
    }

    public void pFY(boolean z) {
        this.rpe = z;
    }

    public void gb(long j) {
        this.lw = j;
    }

    public void pFY(List<kf> list) {
        List<kf> arrayList;
        int iBwT;
        this.id = list;
        if (list == null) {
            return;
        }
        this.pn = 0;
        this.Is.clear();
        this.Rct.clear();
        this.kf = this.id.size();
        int i = -1000;
        for (int i2 = 0; i2 < list.size(); i2++) {
            kf kfVar = list.get(i2);
            if (kfVar != null) {
                if (kfVar.ZMn() != 100 && kfVar.ZMn() != 0) {
                    if (kfVar.ED() != i) {
                        this.pn++;
                        arrayList = new ArrayList<>();
                        iBwT = kfVar.ED();
                    } else {
                        iBwT = i;
                        arrayList = this.Is.get(Integer.valueOf(i));
                    }
                } else {
                    this.pn++;
                    arrayList = new ArrayList<>();
                    iBwT = kfVar.bwT();
                }
                if (arrayList != null) {
                    arrayList.add(kfVar);
                    this.Is.put(Integer.valueOf(iBwT), arrayList);
                }
                i = iBwT;
            }
        }
        this.Rct.addAll(this.Is.keySet());
    }

    private static Long ZMn(int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                return 5000L;
            }
            if (i != 5) {
                if (i != 7 && i != 8) {
                    return 10000L;
                }
                return 600000L;
            }
        }
        return 10000L;
    }

    public void ax(double d) {
        this.xQf = d;
    }

    public void gb(boolean z) {
        this.lK = z;
    }

    public void gb(List<kf> list) {
        int iED;
        List<kf> arrayList;
        this.id = list;
        if (list == null) {
            return;
        }
        this.pn = 0;
        this.Is.clear();
        this.Rct.clear();
        this.kf = this.id.size();
        int i = -1000;
        for (int i2 = 0; i2 < list.size(); i2++) {
            kf kfVar = list.get(i2);
            if (kfVar != null) {
                if (kfVar.ED() != i) {
                    this.pn++;
                    arrayList = new ArrayList<>();
                    iED = kfVar.ED();
                } else {
                    iED = i;
                    arrayList = this.Is.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(kfVar);
                    this.Is.put(Integer.valueOf(iED), arrayList);
                }
                i = iED;
            }
        }
        this.Rct.addAll(this.Is.keySet());
    }

    public void gb(JSONObject jSONObject) {
        this.Lb = jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0468 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0483 A[Catch: JSONException -> 0x049d, TryCatch #3 {JSONException -> 0x049d, blocks: (B:87:0x0459, B:89:0x0468, B:91:0x046e, B:93:0x0474, B:95:0x0480, B:96:0x0483, B:98:0x048e, B:100:0x0496, B:86:0x0452), top: B:118:0x0468 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK pFY(org.json.JSONObject r27) {
        /*
            Method dump skipped, instruction units count: 1209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK.pFY(org.json.JSONObject):com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK");
    }

    public void Czi(int i) {
        this.pFY = i;
    }

    public void Czi(long j) {
        this.Czi = j;
    }

    private void Czi(String str) {
        this.HMo = str;
    }
}
