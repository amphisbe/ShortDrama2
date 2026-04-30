package com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.pFY.ax;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.jK;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Ofk;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ax implements com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb {
    private final ax.gb gb = new ax.gb();

    private void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy) {
        if (pfy != null) {
            this.gb.gb(pfy.cHk());
            this.gb.pFY(pfy.jK());
            this.gb.jK(pfy.Is());
            if (pfy instanceof id) {
                this.gb.gb(pfy.gb(((id) pfy).gq()));
            } else {
                this.gb.gb(pfy.gb(false));
            }
            this.gb.gb(pfy.Db());
            this.gb.pFY(pfy.Rct());
            this.gb.gq(true);
            this.gb.gb(pfy.pn());
        }
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.ax ax() {
        return this.gb.gb();
    }

    public String gq() {
        return "";
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax axVar) {
        if (gbVar != null) {
            gb(gbVar);
            this.gb.gb(gbVar.gb(), gbVar.pFY());
            this.gb.ax(gbVar.ax());
        }
    }

    public void gb(gq gqVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.ax axVar) {
        if (gqVar != null) {
            gb(gqVar);
            this.gb.gq(gqVar.gb());
            this.gb.cHk(gqVar.pFY());
            this.gb.pFY(gqVar.ax());
            this.gb.jK(gqVar.gq());
        }
    }

    public void gb(Czi czi, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.ax axVar) {
        if (czi != null) {
            gb(czi);
            this.gb.gb(czi.gb(), czi.ax());
            this.gb.gq(czi.gq());
            this.gb.Ofk(czi.kf());
            this.gb.gq(czi.pFY());
        }
    }

    public void gb(Ofk ofk, @NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK.ax axVar) {
        if (ofk != null) {
            gb(ofk);
            this.gb.pFY(ofk.gb());
            this.gb.jK(ofk.pFY());
            this.gb.gq(ofk.ax());
            this.gb.cHk(ofk.gq());
        }
    }

    public void gb(id idVar, jK jKVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.ax axVar) {
        if (idVar != null) {
            gb(idVar);
            this.gb.gb(idVar.gb(), idVar.pFY());
            this.gb.gq(idVar.ax());
            this.gb.gb(idVar.YM());
            this.gb.jK(idVar.ZMn());
            this.gb.gb(idVar.fw());
        }
    }
}
