package com.bytedance.sdk.component.Ofk.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class pFY implements Comparable<pFY>, Runnable {
    private Runnable ax;
    private long cHk;
    private int gb;
    private long gq;
    private long jK;
    private String pFY;

    public pFY(String str) {
        this.gb = 5;
        this.pFY = str;
    }

    public long ax() {
        return this.gq;
    }

    public void gb(int i) {
        this.gb = i;
    }

    public String pFY() {
        return this.pFY;
    }

    public void ax(long j) {
        this.cHk = j;
    }

    public Runnable cHk() {
        return this.ax;
    }

    public int gb() {
        return this.gb;
    }

    public long gq() {
        return this.jK;
    }

    public long jK() {
        return this.cHk;
    }

    public void pFY(long j) {
        this.jK = j;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(pFY pfy) {
        if (gb() < pfy.gb()) {
            return 1;
        }
        return gb() >= pfy.gb() ? -1 : 0;
    }

    public pFY(int i, String str) {
        this.gb = i;
        this.pFY = str;
    }

    public void gb(long j) {
        this.gq = j;
    }

    public pFY(String str, Runnable runnable) {
        this.gb = 5;
        this.pFY = str;
        this.ax = runnable;
    }
}
