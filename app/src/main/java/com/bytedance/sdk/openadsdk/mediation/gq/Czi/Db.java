package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import android.text.TextUtils;
import android.util.Pair;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Db {
    private Map<String, Long> gb;
    private Map<String, Pair<String, String>> pFY;

    public static class gb {
        private static Db gb = new Db();
    }

    public void pFY() {
        this.pFY = new ConcurrentHashMap();
        this.gb = new ConcurrentHashMap();
    }

    private Db() {
        pFY();
    }

    public static Db gb() {
        return gb.gb;
    }

    public void Czi(final String str) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "addShowFreqctlCount ritId = " + str);
                Czi cziLQ = Db.this.LQ(str);
                if (cziLQ == null || !cziLQ.Ofk()) {
                    return;
                }
                for (jK jKVar : cziLQ.Db()) {
                    if (jKVar.jK() < jKVar.gb()) {
                        Db.this.gb(cziLQ, jKVar.ax(), jKVar.jK() + 1);
                    }
                }
            }
        });
    }

    public Pair<String, String> cHk(String str) {
        return this.pFY.get(str);
    }

    public Czi LQ(String str) {
        return Ofk.gb().pFY(str);
    }

    public boolean Ofk(String str) {
        Czi cziLQ = LQ(str);
        if (cziLQ != null && cziLQ.Ofk()) {
            for (jK jKVar : cziLQ.Db()) {
                Date date = new Date();
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "checkFreqctl date = " + date.getTime() + " item.getEffectiveTime() = " + jKVar.gq());
                if (jKVar.gb() == 0) {
                    return true;
                }
                if (!cziLQ.LQ() && date.getTime() > jKVar.gq()) {
                    gb(cziLQ, jKVar.ax(), 0);
                    gb(cziLQ, jKVar.ax(), cHk.gb(jKVar.pFY()));
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "checkFreqctl The count outside the validity period needs to be cleared to 0, and the expiration time needs to be updated = " + jKVar.ax());
                } else if (jKVar.jK() < jKVar.gb()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "checkFreqctl Can be displayed before it is online ruleId = " + jKVar.ax() + " count = " + jKVar.jK());
                } else {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "checkFreqctl It cannot be displayed when it is online ruleId = " + jKVar.ax() + " count = " + jKVar.jK());
                    Map<String, Pair<String, String>> map = this.pFY;
                    String strAx = jKVar.ax();
                    StringBuilder sb = new StringBuilder();
                    sb.append(jKVar.jK());
                    map.put(str, new Pair<>(strAx, sb.toString()));
                    return false;
                }
            }
        }
        return true;
    }

    public boolean ax(String str) {
        id idVarJK = jK(str);
        if (idVarJK != null && idVarJK.Ofk() && idVarJK.pn()) {
            long time = new Date().getTime();
            long jDb = idVarJK.Db();
            long jDb2 = idVarJK.Db() + idVarJK.Is();
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "checkPacing currentTime = " + cHk.pFY(time) + " showTime = " + cHk.pFY(jDb) + " pacingBean.getPacing() = " + idVarJK.Is() + " pacingTime = " + cHk.pFY(jDb2));
            if (time <= jDb2) {
                this.gb.put(str, Long.valueOf(time - jDb));
                return false;
            }
        }
        return true;
    }

    public long gb(String str) {
        Long l = this.gb.get(str);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    public void gq(String str) {
        LQ.gb().gb(str);
    }

    public void id(String str) {
        Ofk.gb().gb(str);
    }

    public id jK(String str) {
        return LQ.gb().pFY(str);
    }

    public void pFY(final String str) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "updateShowPacingTime ritId = " + str);
                id idVarJK = Db.this.jK(str);
                if (idVarJK == null || !idVarJK.Ofk()) {
                    return;
                }
                Date date = new Date();
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "updateShowPacingTime save time = " + cHk.pFY(date.getTime()));
                Db.this.gb(str, date.getTime());
            }
        });
    }

    public void pFY(id idVar) {
        LQ.gb().gb(idVar);
    }

    public boolean gb(id idVar) {
        if (idVar == null) {
            return false;
        }
        id idVarJK = jK(idVar.pFY());
        if (idVarJK == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "pacing rule is empty direct storage");
            return true;
        }
        if (TextUtils.isEmpty(idVar.Rct())) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "pacing ruleId Empty Clear local data ");
            gq(idVar.gq());
            return false;
        }
        if (TextUtils.equals(idVarJK.Rct(), idVar.Rct())) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "pacing ruleId unanimous ruleId = " + idVarJK.Rct() + " No need to deal with");
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "pacing ruleId Inconsistent, cache new rules old ruleId = " + idVarJK.Rct() + "  new ruleId = " + idVar.Rct());
        StringBuilder sb = new StringBuilder("pacing delete ritId = ");
        sb.append(idVar.gq());
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", sb.toString());
        gq(idVar.gq());
        return true;
    }

    public void pFY(Czi czi) {
        Ofk.gb().gb(czi);
    }

    public void gb(String str, long j) {
        LQ.gb().gb(str, j);
    }

    public boolean gb(Czi czi) {
        if (czi == null) {
            return false;
        }
        Czi cziLQ = LQ(czi.pFY());
        if (cziLQ == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "freqctl rule is empty direct storage");
            return true;
        }
        if (TextUtils.isEmpty(czi.jK())) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "freqctl version Empty Clear local data ");
            id(cziLQ.pFY());
            return false;
        }
        if (TextUtils.equals(cziLQ.jK(), czi.jK())) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "freqctl version unanimous version = " + cziLQ.jK() + "No need to deal with");
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalShowControl", "freqctl version Inconsistent, cache new rules old version = " + cziLQ.jK() + "  new version " + czi.jK());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Czi czi, String str, int i) {
        Ofk.gb().gb(czi, str, i);
    }

    private void gb(Czi czi, String str, long j) {
        Ofk.gb().gb(czi, str, j);
    }
}
