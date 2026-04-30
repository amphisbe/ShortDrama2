package com.bytedance.adsdk.pFY.ax.pFY;

import android.graphics.PointF;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Is implements ax {
    private final com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> ax;
    private final String gb;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY gq;
    private final boolean jK;
    private final com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> pFY;

    public String gb() {
        return this.gb;
    }

    public com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> ax() {
        return this.ax;
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new com.bytedance.adsdk.pFY.gb.gb.kf(idVar, gbVar, this);
    }

    public com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> gq() {
        return this.pFY;
    }

    public boolean jK() {
        return this.jK;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY pFY() {
        return this.gq;
    }

    public String toString() {
        return "RectangleShape{position=" + this.pFY + ", size=" + this.ax + AbstractJsonLexerKt.END_OBJ;
    }

    public Is(String str, com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> db, com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> db2, com.bytedance.adsdk.pFY.ax.gb.pFY pfy, boolean z) {
        this.gb = str;
        this.pFY = db;
        this.ax = db2;
        this.gq = pfy;
        this.jK = z;
    }
}
