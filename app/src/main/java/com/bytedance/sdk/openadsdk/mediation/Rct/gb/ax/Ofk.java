package com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax;

import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Ofk implements cHk {
    cHk gb;

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.cHk
    public void gb(String str) {
        try {
            cHk chk = this.gb;
            if (chk == null) {
                return;
            }
            chk.gb(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq(PAGMUserInfoForSegment.TAG, "setMinPrice error:" + th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.cHk
    public void ax() {
        cHk chk = this.gb;
        if (chk == null) {
            return;
        }
        chk.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.cHk
    public void pFY() {
        cHk chk = this.gb;
        if (chk == null) {
            return;
        }
        chk.pFY();
    }

    public Ofk(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> chk, ax axVar, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar, gb.pFY pfy, gb gbVar) {
        this.gb = null;
        if (gqVar.kf() == 3) {
            this.gb = new id(is, chk, axVar, gqVar, pfy, gbVar);
        } else {
            this.gb = new LQ(is, chk, axVar, gqVar, pfy, gbVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.cHk
    public boolean gb() {
        cHk chk = this.gb;
        if (chk == null) {
            return false;
        }
        return chk.gb();
    }
}
