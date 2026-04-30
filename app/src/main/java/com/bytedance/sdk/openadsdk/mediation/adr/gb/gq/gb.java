package com.bytedance.sdk.openadsdk.mediation.adr.gb.gq;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb {
    public static boolean ax(String str) {
        boolean zAx = ax.pFY().ax();
        com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gbVarPFY = pFY(str);
        if (zAx && gbVarPFY != null && gbVarPFY.pFY && gbVarPFY.gq) {
            return true;
        }
        return false;
    }

    public static boolean gb(String str) {
        boolean z;
        boolean zAx = ax.pFY().ax();
        com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gbVarGb = ax.pFY().gb(str);
        if (gbVarGb != null && gbVarGb.pFY) {
            z = true;
        } else {
            z = false;
        }
        if (!zAx || !z) {
            return false;
        }
        return true;
    }

    public static boolean gq(String str) {
        com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gbVarPFY = pFY(str);
        if (gbVarPFY != null && gbVarPFY.Ofk) {
            return true;
        }
        return false;
    }

    public static com.bytedance.sdk.openadsdk.mediation.adr.ax.gb pFY(String str) {
        return ax.pFY().gb(str);
    }
}
