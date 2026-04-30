package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.ZMn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq {
    public static String gb = "com.bytedance.openadsdk";
    public static String pFY = "content://" + gb + ".TTMultiProvider";

    static {
        gb();
    }

    public static void gb() {
        if (ZMn.gb() != null) {
            gb = ZMn.gb().getPackageName();
            pFY = "content://" + gb + ".TTMultiProvider";
        }
    }
}
