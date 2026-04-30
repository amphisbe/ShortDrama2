package com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.mediation.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.gq.gb.LQ;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.jK;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.id;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb extends com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax {
    private int ax;
    private LQ gb;
    private long pFY;

    public boolean Czi() {
        LQ lq = this.gb;
        if (lq == null) {
            return false;
        }
        boolean zIsEmpty = lq.rpe().isEmpty();
        cHk.gb(this.pFY, ax(), zIsEmpty, this.ax);
        return !zIsEmpty;
    }

    public boolean cHk() {
        LQ lq = this.gb;
        if (lq != null) {
            return lq.pFY();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public gq gb() {
        LQ lq = this.gb;
        if (lq != null) {
            return lq.lK();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public String gq() {
        LQ lq = this.gb;
        return lq != null ? lq.lw() : "";
    }

    public Map<String, Object> jK() {
        LQ lq = this.gb;
        return lq != null ? lq.sF() : new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public gq pFY() {
        LQ lq = this.gb;
        if (lq != null) {
            return lq.cHk();
        }
        return null;
    }

    public gb(Context context, String str) {
        this.gb = new LQ(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public void gb(id idVar, jK jKVar, ax axVar) {
        this.pFY = SystemClock.elapsedRealtime();
        this.ax = idVar.kf();
        super.gb(idVar, jKVar, axVar);
        if (this.gb != null) {
            if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(this.gb.lw(), 3) && axVar != null) {
                axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40031, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40031)));
                return;
            }
            if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().lK()) {
                this.gb.gb(this.ax);
                this.gb.gb(ax(), idVar, jKVar, axVar);
            } else if (axVar != null) {
                axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40034, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40034)));
            }
        }
    }

    public void gb(pFY pfy) {
        LQ lq = this.gb;
        if (lq != null) {
            lq.gb(pfy);
        }
    }

    public void gb(final Activity activity, final Map<String, Object> map) {
        LQ lq = this.gb;
        if (lq != null) {
            lq.pFY((com.bytedance.sdk.openadsdk.mediation.ax.ax) null);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    if (gb.this.gb != null) {
                        gb.this.gb.gb(activity, map);
                    }
                }
            });
        }
    }
}
