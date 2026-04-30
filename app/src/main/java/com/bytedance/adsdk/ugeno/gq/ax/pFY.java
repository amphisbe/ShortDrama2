package com.bytedance.adsdk.ugeno.gq.ax;

import com.bytedance.adsdk.ugeno.gq.cHk;
import com.smartdigimkt.q0.b;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends com.bytedance.adsdk.ugeno.gq.pFY.gb {
    @Override // com.bytedance.adsdk.ugeno.gq.pFY.gb
    public void gb() {
        if (this.ax == null) {
            return;
        }
        int iGb = com.bytedance.adsdk.ugeno.Czi.ax.gb(this.cHk.get(b.b0), 0);
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.ax;
        com.bytedance.adsdk.ugeno.pFY.ax axVarPFY = axVar.pFY(axVar);
        if (axVarPFY == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVarJK = axVarPFY.jK("SwiperView");
        if (axVarJK instanceof com.bytedance.adsdk.ugeno.pFY) {
            ((com.bytedance.adsdk.ugeno.pFY) axVarJK).gb(iGb);
        }
    }

    public pFY(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
        super(axVar, str, gbVar);
    }
}
