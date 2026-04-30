package com.bytedance.adsdk.ugeno.gq.pFY;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.gq.cHk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK extends gb {
    @Override // com.bytedance.adsdk.ugeno.gq.pFY.gb
    public void gb() {
        Map<String, String> map = this.cHk;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.cHk.get("id");
        if (TextUtils.isEmpty(str)) {
            gb(this.ax);
            return;
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.ax;
        com.bytedance.adsdk.ugeno.pFY.ax axVarPFY = axVar.pFY(axVar);
        if (axVarPFY == null) {
            return;
        }
        gb(axVarPFY.gq(str));
    }

    public jK(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
        super(axVar, str, gbVar);
    }

    private void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        if (axVar == null) {
            return;
        }
        for (String str : this.cHk.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                axVar.gb(str, this.cHk.get(str));
            }
        }
        axVar.gb(this.cHk.containsKey("width"), this.cHk.containsKey("height"));
        axVar.pFY();
    }
}
