package com.bytedance.adsdk.pFY.ax.pFY;

import com.bytedance.adsdk.pFY.gb.gb.eo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class BPf implements ax {
    private final com.bytedance.adsdk.pFY.ax.gb.pFY ax;
    private final boolean cHk;
    private final String gb;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY gq;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY jK;
    private final gb pFY;

    public enum gb {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static gb gb(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i)));
        }
    }

    public String gb() {
        return this.gb;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY ax() {
        return this.gq;
    }

    public boolean cHk() {
        return this.cHk;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new eo(gbVar, this);
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY gq() {
        return this.ax;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY jK() {
        return this.jK;
    }

    public gb pFY() {
        return this.pFY;
    }

    public String toString() {
        return "Trim Path: {start: " + this.ax + ", end: " + this.gq + ", offset: " + this.jK + "}";
    }

    public BPf(String str, gb gbVar, com.bytedance.adsdk.pFY.ax.gb.pFY pfy, com.bytedance.adsdk.pFY.ax.gb.pFY pfy2, com.bytedance.adsdk.pFY.ax.gb.pFY pfy3, boolean z) {
        this.gb = str;
        this.pFY = gbVar;
        this.ax = pfy;
        this.gq = pfy2;
        this.jK = pfy3;
        this.cHk = z;
    }
}
