package com.bytedance.sdk.openadsdk.mediation.LQ.ax;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb implements pFY {
    private long ax;
    private final String gb = gb.class.getSimpleName();
    private String gq;
    private long pFY;

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax.pFY
    public boolean Dy() {
        String str = this.gq;
        String str2 = com.bytedance.sdk.openadsdk.mediation.Ofk.gb.ax;
        boolean zEquals = TextUtils.equals(str, str2);
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(this.gb, "canUploadInitDuration = " + zEquals + " when sessionId = " + str2 + " Stored sessionId = " + this.gq);
        return !zEquals;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax.pFY
    public boolean Lb() {
        return TextUtils.isEmpty(this.gq);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax.pFY
    public long UF() {
        long j = this.ax - this.pFY;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(this.gb, "InitMethodDuration = ".concat(String.valueOf(j)));
        return j;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax.pFY
    public void cHk(String str) {
        this.gq = str;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax.pFY
    public long Xia() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.pFY;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(this.gb, "SplashRequestDuration = ".concat(String.valueOf(jCurrentTimeMillis)));
        return jCurrentTimeMillis;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax.pFY
    public long iwK() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.pFY;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(this.gb, "SplashFillDuration = ".concat(String.valueOf(jCurrentTimeMillis)));
        return jCurrentTimeMillis;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax.pFY
    public void nU() {
        this.pFY = System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax.pFY
    public void vA() {
        this.ax = System.currentTimeMillis();
    }
}
