package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class id {
    private final List<pFY> gb = new ArrayList();

    public interface gb {
        void gb();

        void gb(ax axVar);

        void gb(pFY pfy, boolean z);
    }

    public void gb(pFY pfy) {
        this.gb.add(pfy);
    }

    public void gb(Is is, gb gbVar) {
        if (this.gb.isEmpty()) {
            gbVar.gb();
            return;
        }
        ax axVar = null;
        int i = 0;
        while (i < this.gb.size()) {
            pFY pfy = this.gb.get(i);
            String strJK = is.jK();
            String strPFY = pfy.pFY();
            if (com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is.gb().ax(strJK, strPFY) && com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct.gb().ax(strJK, strPFY) && com.bytedance.sdk.openadsdk.mediation.gq.Czi.ax.gb().gb(pfy.gb(), strPFY)) {
                synchronized (com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb) {
                    try {
                        if (!com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb(strPFY)) {
                            ax axVarGb = com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().gb(pfy, is);
                            if (axVarGb == null) {
                                gbVar.gb(pfy, i == 0);
                                return;
                            } else if (axVar == null || axVarGb.fw() < axVar.fw()) {
                                axVar = axVarGb;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            i++;
        }
        if (axVar == null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(is, this.gb.get(0), 2, 4);
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40053, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40053)), is, this.gb.get(0), 1L);
            gbVar.gb();
        } else {
            pFY pfy2 = this.gb.get(0);
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(is, pfy2, 1, 3);
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(is, axVar, 1L, 2);
            gbVar.gb(new ax(is, pfy2, axVar.pFY()));
        }
    }
}
