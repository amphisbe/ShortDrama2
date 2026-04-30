package com.bytedance.adsdk.pFY.ax;

import android.graphics.PointF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb {
    private final PointF ax;
    private final PointF gb;
    private final PointF pFY;

    public gb() {
        this.gb = new PointF();
        this.pFY = new PointF();
        this.ax = new PointF();
    }

    public void ax(float f, float f2) {
        this.ax.set(f, f2);
    }

    public void gb(float f, float f2) {
        this.gb.set(f, f2);
    }

    public void pFY(float f, float f2) {
        this.pFY.set(f, f2);
    }

    public PointF ax() {
        return this.ax;
    }

    public PointF gb() {
        return this.gb;
    }

    public PointF pFY() {
        return this.pFY;
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.ax.x), Float.valueOf(this.ax.y), Float.valueOf(this.gb.x), Float.valueOf(this.gb.y), Float.valueOf(this.pFY.x), Float.valueOf(this.pFY.y));
    }

    public gb(PointF pointF, PointF pointF2, PointF pointF3) {
        this.gb = pointF;
        this.pFY = pointF2;
        this.ax = pointF3;
    }
}
