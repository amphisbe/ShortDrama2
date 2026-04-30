package com.bytedance.sdk.openadsdk.kf;

import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.gq.gb.cHk;
import com.bytedance.sdk.openadsdk.utils.UF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb {
    /* JADX INFO: Access modifiers changed from: private */
    public static void ax() {
        com.bytedance.sdk.openadsdk.gq.gb.gb.pFY();
        cHk.gb();
        lw.gb();
    }

    public static void gb() {
        if (UF.cHk()) {
            UF.gb(new Ofk("DailyTaskHelper") { // from class: com.bytedance.sdk.openadsdk.kf.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    gb.ax();
                }
            });
        } else {
            ax();
        }
    }
}
