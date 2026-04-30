package com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.gq.gb.cHk;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb extends com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax {
    private cHk gb;

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public gq gb() {
        cHk chk = this.gb;
        if (chk != null) {
            return chk.lK();
        }
        return null;
    }

    public boolean cHk() {
        cHk chk = this.gb;
        if (chk != null) {
            return chk.iwK();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public String gq() {
        cHk chk = this.gb;
        return chk != null ? chk.lw() : "";
    }

    public Map<String, Object> jK() {
        cHk chk = this.gb;
        return chk != null ? chk.sF() : new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public gq pFY() {
        cHk chk = this.gb;
        if (chk != null) {
            return chk.cHk();
        }
        return null;
    }

    public gb(Context context, String str) {
        this.gb = new cHk(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gq gqVar, @NonNull ax axVar) {
        super.gb(gqVar, axVar);
        if (this.gb != null) {
            if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(this.gb.lw(), 8) && axVar != null) {
                axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40031, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40031)));
            } else if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().OR()) {
                this.gb.gb(ax(), gqVar, axVar);
            } else if (axVar != null) {
                axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40037, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40037)));
            }
        }
    }

    @MainThread
    public void gb(Activity activity, Map<String, Object> map) {
        cHk chk = this.gb;
        if (chk != null) {
            chk.gb(activity, map);
            this.gb.pFY((com.bytedance.sdk.openadsdk.mediation.ax.ax) null);
        }
    }

    public void gb(pFY pfy) {
        cHk chk = this.gb;
        if (chk != null) {
            chk.gb(pfy);
        }
    }
}
