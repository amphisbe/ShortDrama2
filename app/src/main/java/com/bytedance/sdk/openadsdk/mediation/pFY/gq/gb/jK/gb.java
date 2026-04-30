package com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.gq.gb.id;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Ofk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb extends com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax {
    private final id gb;

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public gq gb() {
        return this.gb.lK();
    }

    public boolean cHk() {
        return this.gb.iwK();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public void gb(Ofk ofk, @NonNull ax axVar) {
        super.gb(ofk, axVar);
        if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(this.gb.lw(), 7) && axVar != null) {
            axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40031, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40031)));
        } else if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ixo()) {
            this.gb.gb(ax(), ofk, axVar);
        } else if (axVar != null) {
            axVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40036, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40036)));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax
    public String gq() {
        id idVar = this.gb;
        return idVar != null ? idVar.lw() : "";
    }

    public Map<String, Object> jK() {
        return this.gb.sF();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb
    public gq pFY() {
        return this.gb.cHk();
    }

    public gb(Context context, String str) {
        this.gb = new id(context, str);
    }

    @MainThread
    public void gb(Activity activity, Map<String, Object> map) {
        this.gb.gb(activity, map);
        this.gb.pFY((com.bytedance.sdk.openadsdk.mediation.ax.ax) null);
    }

    public void gb(pFY pfy) {
        this.gb.gb(pfy);
    }
}
