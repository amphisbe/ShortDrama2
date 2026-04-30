package com.bytedance.adsdk.pFY.ax.pFY;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class id implements ax {
    private final boolean ax;
    private final String gb;
    private final gb pFY;

    public enum gb {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static gb gb(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public String gb() {
        return this.gb;
    }

    public boolean ax() {
        return this.ax;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.Rct(this);
    }

    public gb pFY() {
        return this.pFY;
    }

    public String toString() {
        return "MergePaths{mode=" + this.pFY + AbstractJsonLexerKt.END_OBJ;
    }

    public id(String str, gb gbVar, boolean z) {
        this.gb = str;
        this.pFY = gbVar;
        this.ax = z;
    }
}
