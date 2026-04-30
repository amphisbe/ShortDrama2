package com.bytedance.sdk.openadsdk.mediation.adr.utils;

import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class jK {
    public static int ax;
    public static int gb;
    public static int gq;
    public static int pFY;

    public static int gb(String str) {
        if ("admob".equalsIgnoreCase(str)) {
            return gb;
        }
        if (PAGMConst.ADN_NAME_APPLOVIN.equalsIgnoreCase(str)) {
            return pFY;
        }
        if (PAGMConst.ADN_NAME_LINE.equalsIgnoreCase(str)) {
            return ax;
        }
        if (PAGMConst.ADN_NAME_LIFTOFF.equalsIgnoreCase(str)) {
            return gq;
        }
        return 0;
    }

    public static void ax() {
        int i = ax;
        if (i < 100) {
            ax = i + 1;
        }
    }

    public static void gq() {
        int i = gq;
        if (i < 100) {
            gq = i + 1;
        }
    }

    public static void pFY() {
        int i = pFY;
        if (i < 100) {
            pFY = i + 1;
        }
    }

    public static void gb() {
        int i = gb;
        if (i < 100) {
            gb = i + 1;
        }
    }
}
