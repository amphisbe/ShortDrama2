package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class eo {
    private long gb = 10000;
    private long pFY = 10000;
    private long ax = 10;
    private long gq = 20;
    private String jK = "";

    public long ax() {
        return this.ax;
    }

    public long gb() {
        return this.gb;
    }

    public long gq() {
        return this.gq;
    }

    public long pFY() {
        return this.pFY;
    }

    public void ax(long j) {
        if (j <= 0) {
            this.ax = 10L;
        } else {
            this.ax = j;
        }
    }

    public void gb(long j) {
        if (j <= 0) {
            this.gb = 10L;
        } else {
            this.gb = j;
        }
    }

    public void gq(long j) {
        if (j < 0) {
            this.gq = 20L;
        } else {
            this.gq = j;
        }
    }

    public String jK() {
        return this.jK;
    }

    public void pFY(long j) {
        if (j < 0) {
            this.pFY = 20L;
        } else {
            this.pFY = j;
        }
    }

    public void gb(String str) {
        this.jK = str;
    }
}
