package com.bytedance.adsdk.pFY.ax.pFY;

import android.graphics.Path;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class kf implements ax {
    private final String ax;
    private final boolean cHk;
    private final boolean gb;
    private final com.bytedance.adsdk.pFY.ax.gb.gb gq;
    private final com.bytedance.adsdk.pFY.ax.gb.gq jK;
    private final Path.FillType pFY;

    public String gb() {
        return this.ax;
    }

    public com.bytedance.adsdk.pFY.ax.gb.gq ax() {
        return this.jK;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.Czi(idVar, gbVar, this);
    }

    public Path.FillType gq() {
        return this.pFY;
    }

    public boolean jK() {
        return this.cHk;
    }

    public com.bytedance.adsdk.pFY.ax.gb.gb pFY() {
        return this.gq;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.gb + AbstractJsonLexerKt.END_OBJ;
    }

    public kf(String str, boolean z, Path.FillType fillType, com.bytedance.adsdk.pFY.ax.gb.gb gbVar, com.bytedance.adsdk.pFY.ax.gb.gq gqVar, boolean z2) {
        this.ax = str;
        this.gb = z;
        this.pFY = fillType;
        this.gq = gbVar;
        this.jK = gqVar;
        this.cHk = z2;
    }
}
