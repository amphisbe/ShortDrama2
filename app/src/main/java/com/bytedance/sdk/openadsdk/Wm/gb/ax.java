package com.bytedance.sdk.openadsdk.Wm.gb;

import com.bytedance.sdk.openadsdk.core.model.bwT;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ax {
    public static String ax = "engaged_view";
    public static boolean gb = false;
    public static int pFY = 6;

    public static void gb(bwT bwt) {
        pFY pfyAx = ax(bwt);
        if (pfyAx == null) {
            return;
        }
        pfyAx.gb();
    }

    private static pFY ax(bwT bwt) {
        if (bwt == null || !bwt.qa()) {
            return null;
        }
        return bwt.iQs();
    }

    public static void gb(bwT bwt, int i) {
        pFY pfyAx = ax(bwt);
        if (pfyAx == null || pfyAx.ax()) {
            return;
        }
        pfyAx.gb(i);
    }

    public static void pFY(bwT bwt) {
        pFY pfyAx = ax(bwt);
        if (pfyAx == null) {
            return;
        }
        pfyAx.pFY();
    }

    public static void gb(bwT bwt, boolean z) {
        pFY pfyAx = ax(bwt);
        if (pfyAx == null || pfyAx.ax()) {
            return;
        }
        pfyAx.gb(z);
        pfyAx.gb(z ? 4 : 8);
    }
}
