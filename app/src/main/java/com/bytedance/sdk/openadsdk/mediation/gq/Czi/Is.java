package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import android.text.TextUtils;
import android.util.Pair;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Is {
    private static final String gb = "PAGMediationSDK_" + Is.class.getSimpleName();
    private Map<String, Pair<String, String>> pFY;

    public static class gb {
        private static Is gb = new Is();
    }

    private Is() {
        this.pFY = new ConcurrentHashMap();
    }

    public void pFY(final String str, final String str2) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(Is.gb, "adn addShowFreqctlCount ritId = " + str + " adnSlotId = " + str2);
                Czi cziJK = Is.this.jK(str, str2);
                if (cziJK != null && cziJK.Ofk()) {
                    for (jK jKVar : cziJK.Db()) {
                        if (jKVar.jK() < jKVar.gb()) {
                            Is.this.gb(cziJK, jKVar.ax(), jKVar.jK() + 1);
                        }
                    }
                }
            }
        });
    }

    public static Is gb() {
        return gb.gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Czi jK(String str, String str2) {
        return Ofk.gb().pFY(str, str2);
    }

    public boolean ax(String str, String str2) {
        Czi cziJK = jK(str, str2);
        if (cziJK != null && cziJK.Ofk()) {
            for (jK jKVar : cziJK.Db()) {
                Date date = new Date();
                String str3 = gb;
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(str3, "check adn FreqControl ritId = " + str + " adnSlotId = " + str2 + "  date = " + date.getTime() + " item.getEffectiveTime() = " + jKVar.gq());
                if (date.getTime() <= jKVar.gq()) {
                    if (jKVar.jK() < jKVar.gb()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(str3, "check adn FreqControl can display showCount<limitCount ,ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + jKVar.ax() + " count = " + jKVar.jK() + " showFreCount = " + jKVar.gb());
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(str3, "check adn FreqControl can't display showCount>=limitCount ,ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + jKVar.ax() + " count = " + jKVar.jK() + " showFreCount = " + jKVar.gb());
                        Map<String, Pair<String, String>> map = this.pFY;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append("_");
                        sb.append(str2);
                        String string = sb.toString();
                        String strAx = jKVar.ax();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(jKVar.jK());
                        map.put(string, new Pair<>(strAx, sb2.toString()));
                        return false;
                    }
                } else {
                    gb(cziJK, jKVar.ax(), 0);
                    gb(cziJK, jKVar.ax(), cHk.gb(jKVar.pFY()));
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(str3, "check adn FreqControl expired count needs to be cleared to 0, expiration time needs to be updated = " + jKVar.ax());
                }
            }
            return true;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "check adn FreqControl ritId = " + str + " adnSlotId = " + str2 + ", adn FreqControl not activated");
        return true;
    }

    public void gq(String str, String str2) {
        Ofk.gb().gb(str, str2);
    }

    public void pFY(Czi czi) {
        Db.gb().pFY(czi);
    }

    public Pair<String, String> gb(String str, String str2) {
        return this.pFY.get(str + "_" + str2);
    }

    public boolean gb(Czi czi) {
        if (czi == null) {
            return false;
        }
        Czi cziJK = jK(czi.pFY(), czi.ax());
        if (cziJK == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "adn freqctl rule is empty direct storage");
            return true;
        }
        if (TextUtils.isEmpty(czi.cHk())) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "adn freqctl version Empty Clear local data ");
            gq(cziJK.pFY(), cziJK.ax());
            return false;
        }
        if (TextUtils.equals(cziJK.cHk(), czi.cHk())) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "adn freqctl version unanimous version = " + cziJK.cHk() + " No need to deal with");
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "adn freqctl version Inconsistent, cache new rules old version = " + cziJK.cHk() + "  new version " + czi.cHk());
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
