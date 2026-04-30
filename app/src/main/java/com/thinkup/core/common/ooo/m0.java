package com.thinkup.core.common.ooo;

import com.thinkup.core.api.TUAdInfo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class m0 {
    public static void o(String str, String str2, TUAdInfo tUAdInfo, boolean z) {
        if (tUAdInfo != null) {
            return;
        }
        try {
            com.thinkup.core.common.oo0.oo.m("TUAdInfo is null", String.format("An exception occurred for placementId (%s) in the method %s. External adInfo is null: %s", str, str2, Boolean.valueOf(z)), com.thinkup.core.common.n.o0n.m().o0m());
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
