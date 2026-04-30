package com.bytedance.sdk.openadsdk.component.jK;

import com.bytedance.sdk.openadsdk.core.model.bwT;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY {
    private boolean Czi;
    private bwT ax;
    private String cHk;
    private int gb;
    private com.bytedance.sdk.openadsdk.core.model.gb gq;
    private int jK;
    private int pFY;

    public pFY(int i, int i2, bwT bwt, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        this.gb = i;
        this.pFY = i2;
        this.ax = bwt;
        this.gq = gbVar;
    }

    public com.bytedance.sdk.openadsdk.core.model.gb gb() {
        return this.gq;
    }

    public int ax() {
        return this.pFY;
    }

    public String cHk() {
        return this.cHk;
    }

    public void gb(boolean z) {
        this.Czi = z;
    }

    public bwT gq() {
        return this.ax;
    }

    public int jK() {
        return this.jK;
    }

    public int pFY() {
        return this.gb;
    }

    public pFY(int i, int i2, int i3, String str) {
        this.gb = i;
        this.pFY = i2;
        this.jK = i3;
        this.cHk = str;
    }
}
