package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY {
    public static Boolean gb;

    public static boolean ax() {
        Boolean bool = gb;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!pn.jK()) {
            return false;
        }
        if (gb == null) {
            gb = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_info", "is_support_multi_process", false));
        }
        return gb.booleanValue();
    }

    public static void gb() {
        Boolean bool = Boolean.TRUE;
        gb = bool;
        com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_info", "is_support_multi_process", bool);
    }

    public static void pFY() {
        gb = Boolean.FALSE;
        BinderPoolService.gb = true;
    }
}
