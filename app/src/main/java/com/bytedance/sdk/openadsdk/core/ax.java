package com.bytedance.sdk.openadsdk.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax {
    private static volatile ax gb;

    public static ax gb() {
        if (gb == null) {
            synchronized (ax.class) {
                try {
                    if (gb == null) {
                        gb = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public String pFY(String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("ttopenadsdk", str, str2);
    }

    public int pFY(String str, int i) {
        return com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("ttopenadsdk", str, i);
    }

    private ax() {
    }

    public Long pFY(String str, long j) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("ttopenadsdk", str, j));
    }

    public void gb(String str, String str2) {
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("ttopenadsdk", str, str2);
    }

    public void gb(String str, int i) {
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("ttopenadsdk", str, Integer.valueOf(i));
    }

    public void gb(String str, long j) {
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("ttopenadsdk", str, Long.valueOf(j));
    }
}
