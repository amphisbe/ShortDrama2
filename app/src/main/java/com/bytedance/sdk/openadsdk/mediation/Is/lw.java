package com.bytedance.sdk.openadsdk.mediation.Is;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lw {
    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf kfVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2, boolean z) {
        if (axVar == null || !axVar.Dy()) {
            return;
        }
        if (kfVar == null) {
            axVar.gb(0.0d);
        }
        String strPn = axVar.pn();
        Map<String, String> mapRpe = kfVar.rpe();
        if (TextUtils.isEmpty(strPn)) {
            if (z) {
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVar, axVar2, axVar, 40061, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40061));
            }
            axVar.Ofk(com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40061));
            axVar.gb(0.0d);
            return;
        }
        if (mapRpe == null) {
            if (z) {
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVar, axVar2, axVar, 40062, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40062));
            }
            axVar.Ofk(com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40062));
            axVar.gb(0.0d);
            return;
        }
        String str = mapRpe.get(strPn);
        if (TextUtils.isEmpty(str)) {
            if (z) {
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVar, axVar2, axVar, 40062, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40062));
            }
            axVar.gb(0.0d);
        } else {
            try {
                axVar.gb(Double.valueOf(str).doubleValue());
            } catch (Exception unused) {
                axVar.gb(0.0d);
            }
        }
    }
}
