package com.bytedance.adsdk.ugeno.gq;

import com.bytedance.adsdk.ugeno.gq.cHk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class jK implements ax {
    @Override // com.bytedance.adsdk.ugeno.gq.ax
    public List<pFY> gb() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new pFY("update") { // from class: com.bytedance.adsdk.ugeno.gq.jK.1
            @Override // com.bytedance.adsdk.ugeno.gq.pFY
            public com.bytedance.adsdk.ugeno.gq.pFY.gb gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
                return new com.bytedance.adsdk.ugeno.gq.pFY.jK(axVar, str, gbVar);
            }
        });
        arrayList.add(new pFY("emit") { // from class: com.bytedance.adsdk.ugeno.gq.jK.2
            @Override // com.bytedance.adsdk.ugeno.gq.pFY
            public com.bytedance.adsdk.ugeno.gq.pFY.gb gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
                return new com.bytedance.adsdk.ugeno.gq.pFY.pFY(axVar, str, gbVar);
            }
        });
        arrayList.add(new pFY("startAnimate") { // from class: com.bytedance.adsdk.ugeno.gq.jK.3
            @Override // com.bytedance.adsdk.ugeno.gq.pFY
            public com.bytedance.adsdk.ugeno.gq.pFY.gb gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, cHk.gb gbVar) {
                return new com.bytedance.adsdk.ugeno.gq.pFY.gq(axVar, str, gbVar);
            }
        });
        return arrayList;
    }
}
