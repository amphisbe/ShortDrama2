package com.bytedance.sdk.openadsdk.mediation.gq.Is;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.Czi;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gq implements gb {
    private long cHk;
    private List<Czi> gb = new CopyOnWriteArrayList();
    private final AtomicBoolean pFY = new AtomicBoolean(false);
    private List<Ofk> ax = null;
    private AtomicBoolean gq = new AtomicBoolean(false);
    private final AtomicBoolean jK = new AtomicBoolean(false);

    public static String Czi() {
        return "pagm_sdk_rit_settings_" + com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK();
    }

    public static String Ofk() {
        return "pagm_sdk_switch_settings_" + com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK();
    }

    public static String cHk() {
        return "pagm_sdk_adn_config_settings_" + com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK();
    }

    public static String gq() {
        return "pagm_sdk_splash_settings_" + com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK();
    }

    public static String jK() {
        return "pagm_sdk_adn_init_settings_" + com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK();
    }

    public boolean UF() {
        try {
            return Integer.valueOf(com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().LQ()).intValue() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean Xia() {
        return Integer.valueOf(com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().LQ()).intValue() > 1;
    }

    private static String VsY() {
        return "pagm_user_value_" + com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK();
    }

    public static ED YM() {
        return ED.gb("pagm_ad_disable", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    public static ED ax() {
        return ED.gb(pFY(), com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    private static String jtD() {
        return "pagm_sdk_new_settings_" + com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK();
    }

    public static String pFY() {
        return "pagm_sdk_settings_" + com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK();
    }

    public void Czi(String str) {
        com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().gq(str);
    }

    public boolean Ofk(String str) {
        jK jKVarAx;
        Map<Integer, List<kf>> mapZMn;
        if (com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().jK()) {
            return true;
        }
        return (TextUtils.isEmpty(str) || (jKVarAx = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ax(str)) == null || (mapZMn = jKVarAx.ZMn()) == null || mapZMn.size() == 0) ? false : true;
    }

    public boolean cHk(String str) {
        return (com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ax() || com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().jK() || com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ax(str) == null) ? false : true;
    }

    public boolean gb() {
        return this.pFY.get();
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gq(String str) {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pFY(str);
    }

    public boolean jK(String str) {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().jK(str);
    }

    public boolean xQf() {
        return this.gq.get();
    }

    public static ED Db() {
        return ED.gb(cHk(), com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    public static ED Is() {
        return ED.gb(gq(), com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    public static ED LQ() {
        return ED.gb(jtD(), com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    public static ED Rct() {
        return ED.gb(jK(), com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    public static ED id() {
        return ED.gb(Ofk(), com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    public static ED kf() {
        return ED.gb(VsY(), com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    public static ED pn() {
        return ED.gb(Czi(), com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sNp() {
        if (!Dy()) {
            return;
        }
        synchronized (this.gb) {
            try {
                Iterator<Czi> it = this.gb.iterator();
                while (it.hasNext()) {
                    it.next().gb();
                }
                this.gb.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean tR() {
        Boolean bool = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Db().get("active_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public String BPf() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Ofk();
    }

    public boolean Bn() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().bwT();
    }

    public HashSet<String> CJb() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().rpe();
    }

    public String ChH() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Wm();
    }

    public boolean Dy() {
        if (!com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().jK() && gb()) {
            return true;
        }
        return false;
    }

    public boolean ED() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Is();
    }

    public boolean HMo() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().lK();
    }

    public boolean HzY() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pn();
    }

    public boolean Lb() {
        if (!com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().jK() && !com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ax()) {
            return true;
        }
        return false;
    }

    public String MW() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().BPf();
    }

    public boolean OR() {
        if (!tR()) {
            return false;
        }
        Boolean bool = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Db().get("type_full_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public Map<String, List<String>> QLD() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().YM();
    }

    public boolean Wm() {
        if (!tR()) {
            return false;
        }
        Boolean bool = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Db().get("ad_event_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public String ZMn() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Czi();
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb ax(String str) {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pFY(str);
    }

    public String bwT() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Rct();
    }

    public boolean cP() {
        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().ax()) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ED();
    }

    public String eo() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().MW();
    }

    public String fw() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().lw();
    }

    public jK gb(String str) {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ax(str);
    }

    public long iwK() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().gq();
    }

    public boolean ixo() {
        if (!tR()) {
            return false;
        }
        Boolean bool = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Db().get("type_reward_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public Map<String, String> jnv() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().kf();
    }

    public boolean lK() {
        if (!tR()) {
            return false;
        }
        Boolean bool = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Db().get("type_splash_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public boolean lw() {
        if (!tR()) {
            return false;
        }
        Boolean bool = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Db().get("type_banner_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public String nU() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().CJb();
    }

    public String oD() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().fw();
    }

    public long pFY(String str) {
        jK jKVarGb = gb(str);
        if (jKVarGb != null) {
            return jKVarGb.oD();
        }
        return 3000L;
    }

    public boolean pst() {
        if (!tR()) {
            return false;
        }
        Boolean bool = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Db().get("type_native_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public boolean rpe() {
        if (!tR()) {
            return false;
        }
        Boolean bool = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().Db().get("type_feed_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public Map<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Czi> td() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().eo();
    }

    public boolean vA() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().id();
    }

    public int we() {
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ZMn();
    }

    public boolean gb(String str, int i) {
        jK jKVarAx;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().jK() || (jKVarAx = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ax(str)) == null || jKVarAx.lK() == i;
    }

    public void pFY(final boolean z) {
        if (this.jK.compareAndSet(false, true)) {
            this.cHk = SystemClock.elapsedRealtime();
        }
        final boolean zLb = Lb();
        new com.bytedance.sdk.openadsdk.mediation.id.gb().gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), new com.bytedance.sdk.openadsdk.mediation.gq.jK.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.1
            @Override // com.bytedance.sdk.openadsdk.mediation.gq.jK.gb
            public void gb() {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationSDK_SDK_Init", "MSDK init finish.........hasConfig:" + zLb);
                if (zLb) {
                    if (!gq.this.pFY.get()) {
                        gq.this.pFY.set(true);
                        int iGb = com.bytedance.sdk.openadsdk.mediation.id.gb.gb();
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - com.bytedance.sdk.openadsdk.mediation.id.pFY.gb();
                        long jAx = com.bytedance.sdk.openadsdk.mediation.id.pFY.ax() - com.bytedance.sdk.openadsdk.mediation.id.pFY.gb();
                        long jAx2 = gq.this.cHk - com.bytedance.sdk.openadsdk.mediation.id.pFY.ax();
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - gq.this.cHk;
                        if (com.bytedance.sdk.openadsdk.mediation.id.ax.pFY()) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "------------ normal report to sdk_init_end");
                            cHk.gb(jElapsedRealtime, iGb, z ? 1 : 0, -1L, jAx, jAx2, jElapsedRealtime2);
                        } else {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "------ == ---- Report sdk_init_end");
                            com.bytedance.sdk.openadsdk.mediation.id.ax.gb(jElapsedRealtime, iGb, z ? 1 : 0, jAx, jAx2, jElapsedRealtime2);
                        }
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "sdk init end, duration: " + jElapsedRealtime + ", initAdnCount: " + iGb + ", isFromLocalConfig: " + z);
                    }
                    ax.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax()).gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.1.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY
                        public void gb(List<String> list) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_SDK_Init", "initialized update pangle configuration");
                        }
                    });
                    gq.this.sNp();
                    if (com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()) {
                        com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().gb();
                        com.bytedance.sdk.openadsdk.mediation.id.gb.pFY();
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.Is.gb
    public void gb(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().gb(jSONObject, z);
            pFY(false);
        } catch (Throwable unused) {
            pFY(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.Is.gb
    public void gb(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().gb(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.Is.gb
    public void gb(boolean z) {
        try {
            com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().gb(z);
            if (!z) {
                pFY(true);
                return;
            }
            this.gq.set(true);
            List<Ofk> list = this.ax;
            if (list == null || list.isEmpty()) {
                return;
            }
            Iterator<Ofk> it = this.ax.iterator();
            while (it.hasNext()) {
                it.next().gb();
            }
            this.ax = null;
        } catch (Throwable unused) {
            if (!z) {
                pFY(true);
                return;
            }
            this.gq.set(true);
            List<Ofk> list2 = this.ax;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            Iterator<Ofk> it2 = this.ax.iterator();
            while (it2.hasNext()) {
                it2.next().gb();
            }
            this.ax = null;
        }
    }

    public List<String> gb(List<String> list) {
        if (list != null && list.size() > 0) {
            if (com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().jK()) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ax(str) == null) {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
        }
        return null;
    }

    public void gb(Czi czi) {
        if (czi == null) {
            return;
        }
        if (Dy()) {
            czi.gb();
            return;
        }
        synchronized (this.gb) {
            try {
                if (!this.gb.contains(czi)) {
                    this.gb.add(czi);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void gb(Ofk ofk) {
        if (this.gq.get()) {
            ofk.gb();
            return;
        }
        if (this.ax == null) {
            this.ax = Collections.synchronizedList(new ArrayList());
        }
        this.ax.add(ofk);
    }
}
