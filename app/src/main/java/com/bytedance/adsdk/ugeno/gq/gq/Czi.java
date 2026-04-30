package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Czi extends ax {
    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iGb = com.bytedance.adsdk.ugeno.Czi.ax.gb(String.valueOf(objArr[0]), 0);
            Map<String, String> map = this.jK;
            if (map == null || map.isEmpty() || iGb == com.bytedance.adsdk.ugeno.Czi.ax.gb(this.jK.get("type"), 0)) {
                this.gb.gb(this.pFY, this.cHk, this.ax.pFY());
            }
        }
        return false;
    }

    public Czi(Context context) {
        super(context);
    }
}
