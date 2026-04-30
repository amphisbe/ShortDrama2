package com.bytedance.sdk.openadsdk.mediation.Rct.LQ;

import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.Ofk;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq {
    public static String gb(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy) {
        String strCHk = is != null ? is.cHk() : null;
        if (pfy == null) {
            return strCHk;
        }
        return (strCHk + "_") + pfy.pFY();
    }

    public static com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> gb(int i) {
        if (i == 1) {
            return new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.jK();
        }
        if (i == 3) {
            return new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gq();
        }
        if (i == 5) {
            return new Ofk();
        }
        if (i == 7) {
            return new id();
        }
        if (i != 8) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.Czi();
    }
}
