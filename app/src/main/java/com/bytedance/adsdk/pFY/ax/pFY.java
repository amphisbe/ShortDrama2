package com.bytedance.adsdk.pFY.ax;

import android.graphics.PointF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY {
    public float Czi;
    public PointF Db;
    public boolean Is;
    public float LQ;
    public int Ofk;
    public PointF Rct;
    public float ax;
    public float cHk;
    public String gb;
    public gb gq;
    public int id;
    public int jK;
    public String pFY;

    public enum gb {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public pFY(String str, String str2, float f, gb gbVar, int i, float f2, float f3, int i2, int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        gb(str, str2, f, gbVar, i, f2, f3, i2, i3, f4, z, pointF, pointF2);
    }

    public void gb(String str, String str2, float f, gb gbVar, int i, float f2, float f3, int i2, int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        this.gb = str;
        this.pFY = str2;
        this.ax = f;
        this.gq = gbVar;
        this.jK = i;
        this.cHk = f2;
        this.Czi = f3;
        this.Ofk = i2;
        this.id = i3;
        this.LQ = f4;
        this.Is = z;
        this.Rct = pointF;
        this.Db = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.gb.hashCode() * 31) + this.pFY.hashCode()) * 31) + this.ax)) * 31) + this.gq.ordinal()) * 31) + this.jK;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.cHk);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.Ofk;
    }

    public pFY() {
    }
}
