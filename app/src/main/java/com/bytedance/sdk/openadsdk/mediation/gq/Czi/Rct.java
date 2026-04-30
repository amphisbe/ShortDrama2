package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import android.text.TextUtils;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Rct {
    private static final String gb = "PAGMediationSDK_" + Rct.class.getSimpleName();
    private Map<String, Long> pFY;

    public static class gb {
        private static Rct gb = new Rct();
    }

    private Rct() {
        this.pFY = new ConcurrentHashMap();
    }

    public static Rct gb() {
        return gb.gb;
    }

    public void pFY(final String str, final String str2) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(Rct.gb, "adn updateShowPacingTime ritId = " + str + " adnSlotId = " + str2);
                id idVarJK = Rct.this.jK(str, str2);
                if (idVarJK != null && idVarJK.Ofk()) {
                    Date date = new Date();
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(Rct.gb, "adn updateShowPacingTime save time = " + cHk.pFY(date.getTime()));
                    Rct.this.gb(str, str2, date.getTime());
                }
            }
        });
    }

    public boolean ax(String str, String str2) {
        id idVarJK = jK(str, str2);
        if (idVarJK != null && idVarJK.Ofk() && idVarJK.pn()) {
            long time = new Date().getTime();
            long jDb = idVarJK.Db();
            long jDb2 = idVarJK.Db() + idVarJK.Is();
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "check adn Pacing currentTime = " + cHk.pFY(time) + " showTime = " + cHk.pFY(jDb) + " pacingBean.getPacing() = " + idVarJK.Is() + " pacingTime = " + cHk.pFY(jDb2));
            if (time > jDb2) {
                return true;
            }
            this.pFY.put(str + "_" + str2, Long.valueOf(time - jDb));
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "check adn Pacing ritId = " + str + " adnSlotId = " + str2 + ", adn Pacing not activated");
        return true;
    }

    public long gb(String str, String str2) {
        Long l = this.pFY.get(str + "_" + str2);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    public void gq(String str, String str2) {
        LQ.gb().gb(str, str2);
    }

    public id jK(String str, String str2) {
        return LQ.gb().pFY(str, str2);
    }

    public void pFY(id idVar) {
        LQ.gb().gb(idVar);
    }

    public boolean gb(id idVar) {
        if (idVar == null) {
            return false;
        }
        id idVarJK = jK(idVar.pFY(), idVar.ax());
        if (idVarJK == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "adn pacing rule is empty direct storage");
            return true;
        }
        if (TextUtils.isEmpty(idVar.Rct())) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "adn pacing ruleId Empty Clear local data ");
            gq(idVar.pFY(), idVar.ax());
            return false;
        }
        if (TextUtils.equals(idVarJK.Rct(), idVar.Rct())) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "adn pacing ruleId unanimous ruleId = " + idVarJK.Rct() + " No need to deal with");
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(gb, "adn pacing ruleId Inconsistent, cache new rules old ruleId = " + idVarJK.Rct() + "  new ruleId = " + idVar.Rct());
        gq(idVar.pFY(), idVar.ax());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, String str2, long j) {
        LQ.gb().gb(str, str2, j);
    }
}
