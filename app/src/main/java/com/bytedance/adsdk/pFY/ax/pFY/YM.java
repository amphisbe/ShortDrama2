package com.bytedance.adsdk.pFY.ax.pFY;

import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class YM implements ax {
    private final boolean ax;
    private final String gb;
    private final List<ax> pFY;

    public String gb() {
        return this.gb;
    }

    public boolean ax() {
        return this.ax;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.gq(idVar, gbVar, this, czi);
    }

    public List<ax> pFY() {
        return this.pFY;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.gb + "' Shapes: " + Arrays.toString(this.pFY.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }

    public YM(String str, List<ax> list, boolean z) {
        this.gb = str;
        this.pFY = list;
        this.ax = z;
    }
}
