package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.Xia;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pst {
    private long Czi;
    private int Is;
    private long LQ;
    private long Ofk;
    private long cHk;
    public boolean gb;
    private long id;
    private long jK;
    public long pFY;
    private Xia ax = Xia.ax();
    private Xia gq = Xia.ax();

    public void gb(Xia xia, Xia xia2, int i, Xia xia3) {
        this.jK = xia.gb(this.ax);
        this.cHk = xia2.gb(xia);
        this.Czi = i;
        this.Ofk = xia3.gb(xia2);
    }

    public void pFY(Xia xia) {
        this.gq = xia;
        this.id = xia.gb(this.ax);
    }

    public long Czi() {
        return this.LQ;
    }

    public int Ofk() {
        return this.Is;
    }

    public long ax() {
        return this.cHk;
    }

    public long cHk() {
        return this.id;
    }

    public long gq() {
        return this.Czi;
    }

    public long jK() {
        return this.Ofk;
    }

    public long pFY() {
        return this.jK;
    }

    public void gb(Xia xia) {
        this.ax = xia;
    }

    public Xia gb() {
        return this.ax;
    }

    public void gb(long j) {
        this.LQ = j;
    }

    public void gb(int i) {
        this.Is = i;
    }
}
