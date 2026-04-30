package com.bytedance.sdk.openadsdk.mediation.gq.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class gb {
    private static boolean gb;
    private static int pFY;

    public static boolean gb() {
        boolean z = gb;
        if (z) {
            return true;
        }
        int i = pFY + 1;
        pFY = i;
        if (i > 10) {
            return z;
        }
        try {
            cHk.gb();
            gb = true;
            return true;
        } catch (Throwable unused) {
            gb = false;
            return false;
        }
    }
}
