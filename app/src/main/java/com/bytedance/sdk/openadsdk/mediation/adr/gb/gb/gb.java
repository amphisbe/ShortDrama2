package com.bytedance.sdk.openadsdk.mediation.adr.gb.gb;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.cHk;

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

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.pFY
    public String ax() {
        pFY pfy = cHk.Czi;
        return pfy != null ? pfy.ax() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.pFY
    public Activity pFY() {
        pFY pfy = cHk.Czi;
        if (pfy != null) {
            return pfy.pFY();
        }
        return null;
    }

    private gb() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.pFY
    public String gb(String str) {
        pFY pfy = cHk.Czi;
        if (pfy != null) {
            return pfy.gb(str);
        }
        return "";
    }
}
