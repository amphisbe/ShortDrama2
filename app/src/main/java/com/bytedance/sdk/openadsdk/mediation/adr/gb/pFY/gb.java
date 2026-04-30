package com.bytedance.sdk.openadsdk.mediation.adr.gb.pFY;

import com.bytedance.sdk.openadsdk.mediation.adr.utils.cHk;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb implements pFY {
    private static volatile gb gb;

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private gb() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.pFY.pFY
    public void gb(String str, JSONObject jSONObject) {
        pFY pfy = cHk.jK;
        if (pfy != null) {
            pfy.gb(str, jSONObject);
        }
    }
}
