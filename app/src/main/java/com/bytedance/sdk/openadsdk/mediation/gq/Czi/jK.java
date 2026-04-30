package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class jK {
    private String ax;
    private int gb;
    private long gq;
    private int jK;
    private long pFY;

    public void gb(jK jKVar) {
        this.gb = jKVar.gb();
        this.pFY = jKVar.pFY();
        this.ax = jKVar.ax();
        this.gq = jKVar.gq();
        this.jK = jKVar.jK();
    }

    public long pFY() {
        return this.pFY;
    }

    public String ax() {
        return this.ax;
    }

    public long gq() {
        return this.gq;
    }

    public int jK() {
        return this.jK;
    }

    public void pFY(long j) {
        this.gq = j;
    }

    public void pFY(int i) {
        this.jK = i;
    }

    public int gb() {
        return this.gb;
    }

    public void gb(int i) {
        this.gb = i;
    }

    public void gb(long j) {
        this.pFY = j;
    }

    public void gb(String str) {
        this.ax = str;
    }
}
