package com.bytedance.sdk.openadsdk.kf.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
class gq implements pFY {
    private static volatile gq gb;

    @Override // com.bytedance.sdk.openadsdk.kf.ax.pFY
    public void gb(com.bytedance.sdk.openadsdk.kf.pFY pfy) {
    }

    @Override // com.bytedance.sdk.openadsdk.kf.ax.pFY
    public void gb(com.bytedance.sdk.openadsdk.kf.pFY pfy, boolean z) {
    }

    private gq() {
    }

    public static gq gb() {
        if (gb == null) {
            synchronized (gq.class) {
                try {
                    if (gb == null) {
                        gb = new gq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }
}
