package com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb;

import com.bytedance.sdk.openadsdk.mediation.pFY.ax;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Ofk;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.cHk;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.id;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.jK;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    public static com.bytedance.sdk.openadsdk.mediation.pFY.ax gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy) {
        ax.gb gbVarPFY = pFY(pfy);
        if (pfy instanceof Ofk) {
            Ofk ofk = (Ofk) pfy;
            gbVarPFY.pFY(ofk.gb());
            gbVarPFY.jK(ofk.pFY());
            gbVarPFY.gq(ofk.ax());
            gbVarPFY.cHk(ofk.gq());
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb = gbVarPFY.gb();
            axVarGb.gq(7);
            axVarGb.ax(1);
            return axVarGb;
        }
        if (pfy instanceof gq) {
            gq gqVar = (gq) pfy;
            gbVarPFY.gq(gqVar.gb());
            gbVarPFY.cHk(gqVar.pFY());
            gbVarPFY.pFY(gqVar.ax());
            gbVarPFY.jK(gqVar.gq());
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb2 = gbVarPFY.gb();
            axVarGb2.gq(8);
            axVarGb2.ax(1);
            return axVarGb2;
        }
        if (pfy instanceof cHk) {
            cHk chk = (cHk) pfy;
            gbVarPFY.gb(chk.ax(), chk.gq());
            gbVarPFY.gq(chk.kf());
            gbVarPFY.cHk(chk.YM());
            gbVarPFY.pFY(chk.ZMn());
            gbVarPFY.jK(chk.fw());
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb3 = gbVarPFY.gb();
            axVarGb3.gq(10);
            axVarGb3.ax(1);
            return axVarGb3;
        }
        if (pfy instanceof id) {
            id idVar = (id) pfy;
            gbVarPFY.gb(idVar.gb(), idVar.pFY());
            gbVarPFY.gq(idVar.ax());
            gbVarPFY.gb(idVar.YM());
            gbVarPFY.jK(idVar.ZMn());
            gbVarPFY.gb(idVar.fw());
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb4 = gbVarPFY.gb();
            axVarGb4.gq(3);
            axVarGb4.ax(1);
            return axVarGb4;
        }
        if (pfy instanceof Czi) {
            Czi czi = (Czi) pfy;
            gbVarPFY.gb(czi.gb(), czi.ax());
            gbVarPFY.gq(czi.gq());
            gbVarPFY.Ofk(czi.kf());
            gbVarPFY.gq(czi.pFY());
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb5 = gbVarPFY.gb();
            axVarGb5.gq(5);
            if (axVarGb5.eo() > 3) {
                axVarGb5.ax(3);
                return axVarGb5;
            }
            if (axVarGb5.eo() <= 0) {
                axVarGb5.ax(1);
            }
            return axVarGb5;
        }
        if (pfy instanceof com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.ax) {
            throw null;
        }
        if (pfy instanceof com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb) {
            com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb gbVar = (com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb) pfy;
            gbVarPFY.gb(gbVar.gb(), gbVar.pFY());
            gbVarPFY.ax(gbVar.ax());
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb6 = gbVarPFY.gb();
            axVarGb6.gq(1);
            axVarGb6.ax(1);
            return axVarGb6;
        }
        if (!(pfy instanceof jK)) {
            return gbVarPFY.gb();
        }
        jK jKVar = (jK) pfy;
        gbVarPFY.gb(jKVar.gb(), jKVar.pFY());
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb7 = gbVarPFY.gb();
        axVarGb7.gq(2);
        axVarGb7.ax(1);
        return axVarGb7;
    }

    private static ax.gb pFY(com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy) {
        if (pfy == null) {
            return null;
        }
        ax.gb gbVar = new ax.gb();
        gbVar.pFY(pfy.jK());
        gbVar.jK(pfy.Is());
        if (pfy instanceof id) {
            gbVar.gb(pfy.gb(((id) pfy).gq()));
        } else {
            gbVar.gb(pfy.gb(false));
        }
        gbVar.gb(pfy.Db());
        gbVar.pFY(pfy.Rct());
        gbVar.gq(true);
        gbVar.gb(pfy.pn());
        return gbVar;
    }

    public static gq Czi(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        if (axVar == null) {
            return null;
        }
        gq.gb gbVarGq = new gq.gb().ax(axVar.Czi()).ax(axVar.LQ()).gq(axVar.id());
        for (Map.Entry<String, Object> entry : axVar.Db().gb().entrySet()) {
            gbVarGq.gb(entry.getKey(), entry.getValue());
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.cHk chkRct = axVar.Rct();
        if (chkRct != null) {
            gbVarGq.gb(chkRct.pFY());
            gbVarGq.gb(chkRct.ax());
            gbVarGq.pFY(chkRct.gb());
        }
        if (axVar.rpe() == 2) {
            gbVarGq.pFY(2);
        } else {
            gbVarGq.pFY(1);
        }
        gbVarGq.pFY(axVar.lK());
        gbVarGq.gb(axVar.lw());
        gbVarGq.gb(axVar.bwT());
        gbVarGq.gb(axVar.ED());
        return gbVarGq.gb();
    }

    public static com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb Ofk(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        if (axVar == null) {
            return null;
        }
        gb.C0348gb c0348gbAx = new gb.C0348gb().gq(axVar.Czi()).pFY(axVar.LQ()).ax(axVar.id());
        for (Map.Entry<String, Object> entry : axVar.Db().gb().entrySet()) {
            c0348gbAx.gb(entry.getKey(), entry.getValue());
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.cHk chkRct = axVar.Rct();
        if (chkRct != null) {
            c0348gbAx.pFY(chkRct.pFY());
            c0348gbAx.gb(chkRct.ax());
            c0348gbAx.ax(chkRct.gb());
        }
        c0348gbAx.gb(axVar.fw(), axVar.BPf());
        c0348gbAx.gb(axVar.Is());
        c0348gbAx.gb(axVar.lK());
        c0348gbAx.gb(axVar.lw());
        return c0348gbAx.gb();
    }

    public static id ax(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        if (axVar == null) {
            return null;
        }
        id.gb gbVarJK = new id.gb().gb(axVar.Ofk()).gb(axVar.fw(), axVar.BPf()).gb(axVar.lK()).gq(axVar.Czi()).pFY(axVar.LQ()).pFY(axVar.id()).gb(axVar.pFY()).jK(axVar.cHk());
        for (Map.Entry<String, Object> entry : axVar.Db().gb().entrySet()) {
            gbVarJK.gb(entry.getKey(), entry.getValue());
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.cHk chkRct = axVar.Rct();
        if (chkRct != null) {
            gbVarJK.pFY(chkRct.pFY());
            gbVarJK.gb(chkRct.ax());
            gbVarJK.ax(chkRct.gb());
        }
        gbVarJK.gb(axVar.lw());
        return gbVarJK.gb();
    }

    public static jK cHk(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        if (axVar == null) {
            return null;
        }
        jK.gb gbVarGb = new jK.gb().ax(axVar.Czi()).gb(axVar.LQ()).gb(axVar.id());
        for (Map.Entry<String, Object> entry : axVar.Db().gb().entrySet()) {
            gbVarGb.gb(entry.getKey(), entry.getValue());
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.cHk chkRct = axVar.Rct();
        if (chkRct != null) {
            gbVarGb.gb(chkRct.pFY());
            gbVarGb.gb(chkRct.ax());
            gbVarGb.pFY(chkRct.gb());
        }
        gbVarGb.gb(axVar.fw(), axVar.BPf());
        gbVarGb.gb(axVar.lw());
        return gbVarGb.gb();
    }

    public static Ofk gq(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        if (axVar == null) {
            return null;
        }
        Ofk.gb gbVarGq = new Ofk.gb().ax(axVar.Czi()).ax(axVar.LQ()).gq(axVar.id());
        for (Map.Entry<String, Object> entry : axVar.Db().gb().entrySet()) {
            gbVarGq.gb(entry.getKey(), entry.getValue());
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.cHk chkRct = axVar.Rct();
        if (chkRct != null) {
            gbVarGq.gb(chkRct.pFY());
            gbVarGq.gb(chkRct.ax());
            gbVarGq.pFY(chkRct.gb());
        }
        if (axVar.rpe() == 2) {
            gbVarGq.pFY(2);
        } else {
            gbVarGq.pFY(1);
        }
        gbVarGq.pFY(axVar.lK());
        gbVarGq.gb(axVar.lw());
        gbVarGq.gb(axVar.bwT());
        gbVarGq.gb(axVar.ED());
        return gbVarGq.gb();
    }

    public static Czi jK(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        if (axVar == null) {
            return null;
        }
        Czi.gb gbVarGq = new Czi.gb().ax(axVar.Czi()).pFY(axVar.LQ()).gq(axVar.id());
        for (Map.Entry<String, Object> entry : axVar.Db().gb().entrySet()) {
            gbVarGq.gb(entry.getKey(), entry.getValue());
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.cHk chkRct = axVar.Rct();
        if (chkRct != null) {
            gbVarGq.gb(chkRct.pFY());
            gbVarGq.gb(chkRct.ax());
            gbVarGq.pFY(chkRct.gb());
        }
        gbVarGq.gb(axVar.fw(), axVar.BPf());
        gbVarGq.gb(axVar.eo());
        gbVarGq.pFY(axVar.pn());
        gbVarGq.gb(axVar.lK());
        gbVarGq.gb(axVar.lw());
        return gbVarGq.gb();
    }

    public static cHk pFY(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        if (axVar == null) {
            return null;
        }
        cHk.gb gbVarAx = new cHk.gb().ax(axVar.Czi()).ax(axVar.LQ()).ax(axVar.id());
        for (Map.Entry<String, Object> entry : axVar.Db().gb().entrySet()) {
            gbVarAx.gb(entry.getKey(), entry.getValue());
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.cHk chkRct = axVar.Rct();
        if (chkRct != null) {
            gbVarAx.gb(chkRct.pFY());
            gbVarAx.gb(chkRct.ax());
            gbVarAx.pFY(chkRct.gb());
        }
        if (axVar.rpe() == 2) {
            gbVarAx.gb(2);
        } else {
            gbVarAx.gb(1);
        }
        gbVarAx.gb(axVar.fw(), axVar.BPf());
        gbVarAx.gb(axVar.lK());
        gbVarAx.gb(axVar.lw());
        gbVarAx.pFY(axVar.bwT());
        gbVarAx.pFY(axVar.ED());
        return gbVarAx.gb();
    }

    public static com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        int iIxo = axVar.ixo();
        if (iIxo == 1) {
            return Ofk(axVar);
        }
        if (iIxo == 2) {
            return cHk(axVar);
        }
        if (iIxo == 3) {
            return ax(axVar);
        }
        if (iIxo == 5) {
            return jK(axVar);
        }
        if (iIxo == 10) {
            return pFY(axVar);
        }
        if (iIxo == 7) {
            return gq(axVar);
        }
        if (iIxo != 8) {
            return null;
        }
        return Czi(axVar);
    }
}
