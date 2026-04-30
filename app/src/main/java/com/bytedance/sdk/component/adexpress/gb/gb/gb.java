package com.bytedance.sdk.component.adexpress.gb.gb;

import com.bytedance.sdk.component.jK.kf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    private static gb jK = new gb();
    private volatile ax ax;
    private volatile jK cHk;
    private volatile pFY gb;
    private volatile kf gq;
    private volatile gq pFY;

    public static gb gb() {
        return jK;
    }

    public ax ax() {
        return this.ax;
    }

    public jK cHk() {
        return this.cHk;
    }

    public void gb(pFY pfy) {
        this.gb = pfy;
    }

    public gq gq() {
        return this.pFY;
    }

    public kf jK() {
        return this.gq;
    }

    public pFY pFY() {
        return this.gb;
    }

    private gb() {
    }

    public void gb(ax axVar) {
        this.ax = axVar;
    }

    public void gb(gq gqVar) {
        this.pFY = gqVar;
    }

    public void gb(kf kfVar) {
        this.gq = kfVar;
    }
}
