package com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb extends com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax {
    private Ofk gb;

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public com.bytedance.sdk.openadsdk.mediation.pFY.gq gb() {
        Ofk ofk = this.gb;
        if (ofk != null) {
            return ofk.cHk();
        }
        return null;
    }

    public boolean Czi() {
        Ofk ofk = this.gb;
        if (ofk != null) {
            return ofk.pFY();
        }
        return false;
    }

    @Nullable
    public View Ofk() {
        Ofk ofk = this.gb;
        if (ofk != null) {
            return ofk.ax();
        }
        return null;
    }

    public void cHk() {
        Ofk ofk = this.gb;
        if (ofk != null) {
            ofk.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public String gq() {
        Ofk ofk = this.gb;
        return ofk != null ? ofk.gq() : "";
    }

    public Map<String, Object> jK() {
        Ofk ofk = this.gb;
        return ofk != null ? ofk.jK() : new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public com.bytedance.sdk.openadsdk.mediation.pFY.gq pFY() {
        Ofk ofk = this.gb;
        if (ofk != null) {
            return ofk.Czi();
        }
        return null;
    }

    public gb(Context context, String str) {
        this.gb = new Ofk(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb gbVar, ax axVar) {
        super.gb(gbVar, axVar);
        if (this.gb != null) {
            if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(this.gb.gq(), 1) && axVar != null) {
                axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40031, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40031)));
                return;
            }
            if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().lw()) {
                this.gb.gb(gbVar.gq());
                this.gb.gb(ax(), gbVar, axVar);
            } else if (axVar != null) {
                axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40032, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40032)));
            }
        }
    }

    public void gb(pFY pfy) {
        Ofk ofk = this.gb;
        if (ofk != null) {
            ofk.gb(pfy);
        }
    }
}
