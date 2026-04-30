package com.bytedance.adsdk.pFY.cHk;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.pFY.ax.pFY.pn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class jK {
    private static final PointF gb = new PointF();

    public static boolean ax(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static float gb(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    private static int pFY(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static int gb(int i, int i2, float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static PointF gb(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float pFY(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static void gb(pn pnVar, Path path) {
        Path path2;
        path.reset();
        PointF pointFGb = pnVar.gb();
        path.moveTo(pointFGb.x, pointFGb.y);
        gb.set(pointFGb.x, pointFGb.y);
        int i = 0;
        while (i < pnVar.ax().size()) {
            com.bytedance.adsdk.pFY.ax.gb gbVar = pnVar.ax().get(i);
            PointF pointFGb2 = gbVar.gb();
            PointF pointFPFY = gbVar.pFY();
            PointF pointFAx = gbVar.ax();
            PointF pointF = gb;
            if (pointFGb2.equals(pointF) && pointFPFY.equals(pointFAx)) {
                path.lineTo(pointFAx.x, pointFAx.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFGb2.x, pointFGb2.y, pointFPFY.x, pointFPFY.y, pointFAx.x, pointFAx.y);
            }
            pointF.set(pointFAx.x, pointFAx.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (pnVar.pFY()) {
            path3.close();
        }
    }

    public static int gb(float f, float f2) {
        return gb((int) f, (int) f2);
    }

    private static int gb(int i, int i2) {
        return i - (i2 * pFY(i, i2));
    }

    public static int gb(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }
}
