package com.bytedance.sdk.openadsdk.mediation.adr.gb.ax;

import com.bytedance.sdk.openadsdk.mediation.adr.gb.ax.gb;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.cHk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY implements gb {
    private static volatile pFY gb;

    public static pFY gb() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private pFY() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.ax.gb
    public void gb(String str, Map<String, String> map, Map<String, String> map2, gb.InterfaceC0332gb interfaceC0332gb) {
        gb gbVar = cHk.gq;
        if (gbVar != null) {
            gbVar.gb(str, map, map2, interfaceC0332gb);
        }
    }
}
