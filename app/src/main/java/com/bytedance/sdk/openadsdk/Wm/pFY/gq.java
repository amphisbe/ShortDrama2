package com.bytedance.sdk.openadsdk.Wm.pFY;

import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.ax;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gq {
    public static void gb(final bwT bwt, final gb gbVar, final jK.gb gbVar2) {
        bwt.BY();
        UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("mrc_report") { // from class: com.bytedance.sdk.openadsdk.Wm.pFY.gq.1
            @Override // java.lang.Runnable
            public void run() {
                if (bwt.Rb()) {
                    if (bwt.uSv()) {
                        com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(bwt.sS(), new ax.pFY("show_urls", bwt));
                    } else {
                        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt);
                    }
                }
                String strGb = iwK.gb(bwt);
                JSONObject jSONObject = new JSONObject();
                gb gbVar3 = gbVar;
                if (gbVar3 != null) {
                    try {
                        jSONObject.put("root_view", gb.gb(gbVar3));
                        jK.gb gbVar4 = gbVar2;
                        if (gbVar4 != null) {
                            int i = gbVar4.gb;
                            if (i != -1) {
                                jSONObject.put("dynamic_show_type", i);
                            }
                            int i2 = gbVar2.pFY;
                            if (i2 != -1) {
                                com.bytedance.sdk.openadsdk.gq.ax.gb(i2 + 1, jSONObject);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, strGb, "mrc_show", jSONObject);
            }
        });
    }
}
