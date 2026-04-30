package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import android.content.Context;
import android.os.SystemClock;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class jK extends com.bytedance.sdk.openadsdk.mediation.gq.cHk.cHk {
    private com.bytedance.sdk.openadsdk.mediation.pFY.gb ax() {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar;
        if (!this.we || (axVar = this.Ofk) == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.pFY.gb(axVar);
        axVarGb.Ofk(com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.ax());
        axVarGb.gb(this.gq);
        com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(40048, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40048));
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVarGb, jKVar != null ? jKVar.UF() : null, true, Wm(), 40048);
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar2 = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVarGb, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) gbVar, jKVar2 != null ? jKVar2.UF() : null, Wm(), SystemClock.elapsedRealtime() - this.vA, true);
        return gbVar;
    }

    private com.bytedance.sdk.openadsdk.mediation.pFY.gb iwK() {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar;
        if (!this.QLD || (axVar = this.Ofk) == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.pFY.gb(axVar);
        axVarGb.Ofk(com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.ax());
        axVarGb.gb(this.gq);
        com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(40047, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40047));
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVarGb, jKVar != null ? jKVar.UF() : null, true, Wm(), 40047);
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar2 = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVarGb, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) gbVar, jKVar2 != null ? jKVar2.UF() : null, Wm(), SystemClock.elapsedRealtime() - this.vA, true);
        return gbVar;
    }

    public boolean Czi() {
        if (this.Ofk == null) {
            return true;
        }
        final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVarAx = ax();
        if (gbVarAx == null && (gbVarAx = iwK()) == null) {
            return true;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.jK.1
            @Override // java.lang.Runnable
            public void run() {
                jK.this.gb(gbVarAx);
            }
        });
        return false;
    }

    public jK(Context context, String str) {
        super(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void Ofk() {
        JSONArray jSONArrayAx = com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.ax();
        if (jSONArrayAx != null && jSONArrayAx.length() != 0 && !com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().xQf()) {
            com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.jK.2
                @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk
                public void gb() {
                    jK.this.id();
                }
            });
        } else {
            id();
        }
    }

    public void id() {
        super.Ofk();
    }
}
