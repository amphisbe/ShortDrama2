package com.bytedance.adsdk.pFY.ax.pFY;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ZMn implements ax {
    private final com.bytedance.adsdk.pFY.ax.gb.Ofk ax;
    private final String gb;
    private final boolean gq;
    private final int pFY;

    public String gb() {
        return this.gb;
    }

    public boolean ax() {
        return this.gq;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.fw(idVar, gbVar, this);
    }

    public com.bytedance.adsdk.pFY.ax.gb.Ofk pFY() {
        return this.ax;
    }

    public String toString() {
        return "ShapePath{name=" + this.gb + ", index=" + this.pFY + AbstractJsonLexerKt.END_OBJ;
    }

    public ZMn(String str, int i, com.bytedance.adsdk.pFY.ax.gb.Ofk ofk, boolean z) {
        this.gb = str;
        this.pFY = i;
        this.ax = ofk;
        this.gq = z;
    }
}
