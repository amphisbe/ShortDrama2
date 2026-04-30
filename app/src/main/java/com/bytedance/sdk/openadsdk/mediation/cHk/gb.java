package com.bytedance.sdk.openadsdk.mediation.cHk;

import com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK;
import com.bytedance.sdk.openadsdk.mediation.jK.pFY.gq;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    private static volatile gb gb;
    private gq ax;
    private gq gq;
    private gq pFY;

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public gq ax() {
        return this.ax;
    }

    public gq gq() {
        return this.gq;
    }

    public gq pFY() {
        return this.pFY;
    }

    private gb() {
        if (jK.gb().ax()) {
            gq gqVarGb = com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().gb();
            this.pFY = gqVarGb;
            gqVarGb.gb(jK.gb().gq().pn());
            gq gqVarPFY = com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().pFY();
            this.ax = gqVarPFY;
            gqVarPFY.gb(jK.gb().gq().kf());
            gq gqVarAx = com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().ax();
            this.gq = gqVarAx;
            gqVarAx.gb(jK.gb().gq().pn());
            return;
        }
        gq gqVarGb2 = com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().gb();
        this.pFY = gqVarGb2;
        gqVarGb2.gb(com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ixo());
        gq gqVarPFY2 = com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().pFY();
        this.ax = gqVarPFY2;
        gqVarPFY2.gb(com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().OR());
        gq gqVarAx2 = com.bytedance.sdk.openadsdk.mediation.jK.gb.gb().pFY().ax();
        this.gq = gqVarAx2;
        gqVarAx2.gb(com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().ixo());
    }
}
