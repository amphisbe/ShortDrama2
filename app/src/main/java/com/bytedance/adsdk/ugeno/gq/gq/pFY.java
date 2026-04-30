package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY extends ax implements com.bytedance.adsdk.ugeno.gb.pFY {
    private String Is;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        com.bytedance.adsdk.ugeno.pFY.ax axVar;
        com.bytedance.adsdk.ugeno.pFY.ax axVarPFY;
        com.bytedance.adsdk.ugeno.gb.gb gbVarLQ;
        Map<String, String> map = this.jK;
        if (map != null && map.size() > 0) {
            String str = this.jK.get("name");
            this.Is = this.jK.get("state");
            if (!TextUtils.isEmpty(str) && (axVarPFY = (axVar = this.pFY).pFY(axVar)) != null && (gbVarLQ = axVarPFY.cHk(str).LQ(str)) != null) {
                gbVarLQ.gb(this);
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY
    public void pFY() {
        com.bytedance.adsdk.ugeno.gq.Is is;
        if ((TextUtils.equals(this.Is, "complete") || TextUtils.isEmpty(this.Is)) && (is = this.gb) != null) {
            is.gb(this.pFY, this.cHk, this.ax.pFY());
        }
    }

    public pFY(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY
    public void gb() {
        com.bytedance.adsdk.ugeno.gq.Is is;
        if ((TextUtils.equals(this.Is, "start") || TextUtils.isEmpty(this.Is)) && (is = this.gb) != null) {
            is.gb(this.pFY, this.cHk, this.ax.pFY());
        }
    }
}
