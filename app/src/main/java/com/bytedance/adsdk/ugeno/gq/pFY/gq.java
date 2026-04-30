package com.bytedance.adsdk.ugeno.gq.pFY;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.gq.cHk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq extends gb {
    @Override // com.bytedance.adsdk.ugeno.gq.pFY.gb
    public void pFY() {
    }

    @Override // com.bytedance.adsdk.ugeno.gq.pFY.gb
    public void gb() {
        com.bytedance.adsdk.ugeno.pFY.ax axVar;
        com.bytedance.adsdk.ugeno.pFY.ax axVarPFY;
        com.bytedance.adsdk.ugeno.gb.gb gbVarLQ;
        Map<String, String> map = this.cHk;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.cHk.get("name");
        if (TextUtils.isEmpty(str) || (axVarPFY = (axVar = this.ax).pFY(axVar)) == null || (gbVarLQ = axVarPFY.cHk(str).LQ(str)) == null) {
            return;
        }
        gbVarLQ.pFY();
        gbVarLQ.gb(new com.bytedance.adsdk.ugeno.gb.pFY() { // from class: com.bytedance.adsdk.ugeno.gq.pFY.gq.1
            @Override // com.bytedance.adsdk.ugeno.gb.pFY
            public void gb() {
            }

            @Override // com.bytedance.adsdk.ugeno.gb.pFY
            public void pFY() {
                gq.this.ax();
            }
        });
    }

    public gq(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
        super(axVar, str, gbVar);
    }
}
