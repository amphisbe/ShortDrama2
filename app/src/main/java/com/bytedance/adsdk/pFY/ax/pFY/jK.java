package com.bytedance.adsdk.pFY.ax.pFY;

import android.graphics.Path;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK implements ax {
    private final String Czi;
    private final boolean LQ;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY Ofk;
    private final com.bytedance.adsdk.pFY.ax.gb.ax ax;
    private final com.bytedance.adsdk.pFY.ax.gb.cHk cHk;
    private final Czi gb;
    private final com.bytedance.adsdk.pFY.ax.gb.gq gq;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY id;
    private final com.bytedance.adsdk.pFY.ax.gb.cHk jK;
    private final Path.FillType pFY;

    public String gb() {
        return this.Czi;
    }

    public com.bytedance.adsdk.pFY.ax.gb.cHk Czi() {
        return this.cHk;
    }

    public boolean Ofk() {
        return this.LQ;
    }

    public Path.FillType ax() {
        return this.pFY;
    }

    public com.bytedance.adsdk.pFY.ax.gb.cHk cHk() {
        return this.jK;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.Ofk(idVar, czi, gbVar, this);
    }

    public com.bytedance.adsdk.pFY.ax.gb.ax gq() {
        return this.ax;
    }

    public com.bytedance.adsdk.pFY.ax.gb.gq jK() {
        return this.gq;
    }

    public Czi pFY() {
        return this.gb;
    }

    public jK(String str, Czi czi, Path.FillType fillType, com.bytedance.adsdk.pFY.ax.gb.ax axVar, com.bytedance.adsdk.pFY.ax.gb.gq gqVar, com.bytedance.adsdk.pFY.ax.gb.cHk chk, com.bytedance.adsdk.pFY.ax.gb.cHk chk2, com.bytedance.adsdk.pFY.ax.gb.pFY pfy, com.bytedance.adsdk.pFY.ax.gb.pFY pfy2, boolean z) {
        this.gb = czi;
        this.pFY = fillType;
        this.ax = axVar;
        this.gq = gqVar;
        this.jK = chk;
        this.cHk = chk2;
        this.Czi = str;
        this.Ofk = pfy;
        this.id = pfy2;
        this.LQ = z;
    }
}
