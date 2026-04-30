package com.bytedance.sdk.openadsdk.kf.pFY;

import com.bytedance.sdk.component.Ofk.ax;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.kf.gb.gq;
import com.bytedance.sdk.openadsdk.kf.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb implements ax {
    @Override // com.bytedance.sdk.component.Ofk.ax
    public void gb(final com.bytedance.sdk.component.Ofk.pFY.gb gbVar) {
        com.bytedance.sdk.openadsdk.kf.ax.gb();
        com.bytedance.sdk.openadsdk.kf.ax.gb("stats_sdk_thread_num", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.kf.pFY.gb.1
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                com.bytedance.sdk.component.Ofk.pFY.gb gbVar2;
                if (!ZMn.gq().td() || (gbVar2 = gbVar) == null || gbVar2.gb() == null) {
                    return null;
                }
                return gq.pFY().gb("stats_sdk_thread_num").pFY(gbVar.gb().toString());
            }
        });
    }
}
