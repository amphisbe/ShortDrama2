package com.bytedance.adsdk.ugeno.gq.pFY;

import com.bytedance.adsdk.ugeno.gq.cHk;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY extends gb {
    private List<com.bytedance.adsdk.ugeno.gq.gb.gq> id;

    @Override // com.bytedance.adsdk.ugeno.gq.pFY.gb
    public void gb() {
        com.bytedance.adsdk.ugeno.gq.gb.ax axVarGb;
        Map<String, String> map = this.cHk;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.cHk.get("name");
        com.bytedance.adsdk.ugeno.gq.gb.gb gbVarDy = this.ax.Dy();
        if (gbVarDy == null || (axVarGb = gbVarDy.gb(str)) == null) {
            return;
        }
        axVarGb.gb(str);
    }

    public pFY(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
        super(axVar, str, gbVar);
        this.id = new CopyOnWriteArrayList();
    }
}
