package com.bytedance.sdk.openadsdk.gq.gb;

import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.lw;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
class Rct implements com.bytedance.sdk.openadsdk.kf.ax.pFY {
    public static final Rct gb = new Rct();

    @Override // com.bytedance.sdk.openadsdk.kf.ax.pFY
    public void gb(com.bytedance.sdk.openadsdk.kf.pFY pfy) {
        gb(pfy, false);
    }

    @Override // com.bytedance.sdk.openadsdk.kf.ax.pFY
    public void gb(final com.bytedance.sdk.openadsdk.kf.pFY pfy, final boolean z) {
        gb(new com.bytedance.sdk.component.Ofk.Ofk("uploadLogEvent") { // from class: com.bytedance.sdk.openadsdk.gq.gb.Rct.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.kf.gb.ax logStats = pfy.getLogStats();
                    if (logStats == null) {
                        return;
                    }
                    com.bytedance.sdk.component.cHk.gb.gq.gb.gb gbVar = new com.bytedance.sdk.component.cHk.gb.gq.gb.gb(lw.gb(), logStats.gb());
                    gbVar.ax((byte) 0);
                    gbVar.pFY(z ? (byte) 2 : (byte) 3);
                    gbVar.gb((byte) 1);
                    if (com.bytedance.sdk.component.cHk.gb.pFY.pFY()) {
                        gq.gb(ZMn.gb(), com.bytedance.sdk.openadsdk.multipro.pFY.ax());
                    }
                    com.bytedance.sdk.component.cHk.gb.pFY.gb(gbVar);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private Rct() {
    }

    private void gb(com.bytedance.sdk.component.Ofk.Ofk ofk) {
        if (ofk == null) {
            return;
        }
        if (!UF.Czi()) {
            UF.pFY(ofk, 5);
        } else {
            ofk.run();
        }
    }
}
