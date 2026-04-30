package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.UF;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.model.bwT;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    public static void gb(final bwT bwt, final boolean z, final boolean z2) {
        com.bytedance.sdk.openadsdk.core.pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.1
            @Override // java.lang.Runnable
            public void run() {
                bwT bwt2 = bwt;
                if (bwt2 == null || bwt2.Hb()) {
                    return;
                }
                try {
                    Context contextGb = ZMn.gb();
                    AdSlot adSlotMIe = bwt.MIe();
                    if (adSlotMIe != null) {
                        int iPFY = jK.pFY();
                        if (iPFY == 0 || iPFY == 2) {
                            if (z2) {
                                Db.gb(contextGb).gb(adSlotMIe.getCodeId(), bwt);
                            } else {
                                jK.gb(contextGb).gb(adSlotMIe.getCodeId(), bwt);
                            }
                        }
                        if (z) {
                            if (z2) {
                                Db.gb(contextGb).gb(adSlotMIe);
                            } else {
                                jK.gb(contextGb).gb(adSlotMIe);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static boolean gb(final com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        com.bytedance.sdk.openadsdk.activity.pFY pfyIwK;
        int iLw = 0;
        if (gbVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.activity.Ofk ofk = gbVar.yF;
        if (ofk == null || ofk.iwK() == null) {
            pfyIwK = null;
        } else {
            pfyIwK = gbVar.yF.iwK();
            if (pfyIwK != null) {
                iLw = pfyIwK.lw();
            }
        }
        boolean zGb = UF.gb(gbVar.Lb, gbVar.pFY, gbVar.jK, gbVar.gq ? 7 : 5, iLw);
        if (zGb) {
            if (gbVar.pFY != null) {
                ixo.gb().gb(gbVar.pFY, new ixo.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.2
                    @Override // com.bytedance.sdk.openadsdk.core.ixo.gb
                    public void gb() {
                        com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy;
                        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = gbVar;
                        if (gbVar2 == null || (pfy = gbVar2.Dy) == null) {
                            return;
                        }
                        pfy.cHk();
                    }
                });
            }
            if (pfyIwK != null && pfyIwK.eo()) {
                pfyIwK.Wm();
            }
        }
        return zGb;
    }
}
