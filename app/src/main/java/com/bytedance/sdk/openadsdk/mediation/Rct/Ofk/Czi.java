package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi {
    private int Czi;
    private ax Ofk;
    private long ax;
    private boolean cHk;
    private final Is gb;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gb gq;
    private Runnable jK;
    private final pFY pFY;

    public Czi(Is is, pFY pfy) {
        this.gb = is;
        this.pFY = pfy;
    }

    public ax gb() {
        return this.Ofk;
    }

    public pFY Czi() {
        return this.pFY;
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.gb ax() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar = this.gq;
        return gbVar == null ? new com.bytedance.sdk.openadsdk.mediation.pFY.gb(0, "unknown error") : gbVar;
    }

    public Is cHk() {
        return this.gb;
    }

    public Czi gb(long j) {
        this.ax = j;
        return this;
    }

    public Runnable gq() {
        return this.jK;
    }

    public int jK() {
        return this.Czi;
    }

    public long pFY() {
        return this.ax;
    }

    public Czi gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        this.gq = gbVar;
        return this;
    }

    public Czi(Is is, pFY pfy, PAGMBaseAd pAGMBaseAd) {
        this.gb = is;
        this.pFY = pfy;
        this.Ofk = new ax(is, pfy, pAGMBaseAd);
    }

    public Czi gb(Runnable runnable) {
        this.jK = runnable;
        return this;
    }

    public Czi gb(boolean z) {
        this.cHk = z;
        return this;
    }

    public Czi gb(int i) {
        this.Czi = i;
        return this;
    }

    public Czi(Is is, pFY pfy, gb gbVar) {
        this.gb = is;
        this.pFY = pfy;
        this.Ofk = new ax(is, pfy, gbVar);
    }
}
