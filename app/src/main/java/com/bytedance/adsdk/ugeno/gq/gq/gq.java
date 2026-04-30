package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gq extends ax implements com.bytedance.adsdk.ugeno.gq.gb.gq {
    private com.bytedance.adsdk.ugeno.gq.gb.ax Is;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        com.bytedance.adsdk.ugeno.gq.gb.gb gbVarDy = this.pFY.Dy();
        if (gbVarDy == null) {
            return false;
        }
        com.bytedance.adsdk.ugeno.gq.gb.ax axVarGb = gbVarDy.gb(this.cHk);
        this.Is = axVarGb;
        if (axVarGb != null) {
            axVarGb.gb(this);
            return false;
        }
        gbVarDy.gb(this.cHk, new com.bytedance.adsdk.ugeno.gq.gb.pFY());
        return false;
    }

    public gq(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.gq.gb.gq
    public void gb(String str) {
        this.gb.gb(this.pFY, this.cHk, this.ax.pFY());
    }
}
