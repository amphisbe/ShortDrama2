package com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq;

import android.content.Context;
import com.bytedance.sdk.openadsdk.mediation.gq.gb.Czi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK extends com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax {
    private static final String gb = "jK";
    private Czi pFY;

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public com.bytedance.sdk.openadsdk.mediation.pFY.gq gb() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public com.bytedance.sdk.openadsdk.mediation.pFY.gq pFY() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi czi, ax axVar) {
        super.gb(czi, axVar);
        if (this.pFY != null) {
            if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(this.pFY.lw(), 5) && axVar != null) {
                axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40031, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40031)));
                return;
            }
            if (czi != null) {
                if (czi.kf() == 1) {
                    if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().rpe()) {
                        if (axVar != null) {
                            axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40035, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40035)));
                            return;
                        }
                        return;
                    }
                } else if (czi.kf() == 2 && !com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().pst()) {
                    if (axVar != null) {
                        axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40038, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40038)));
                        return;
                    }
                    return;
                }
            }
            this.pFY.gb(ax(), czi, axVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public String gq() {
        Czi czi = this.pFY;
        return czi != null ? czi.lw() : "";
    }

    public jK(Context context, String str) {
        this.pFY = new Czi(context, str);
    }
}
