package com.bytedance.sdk.openadsdk.core.id.gb;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.Lb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb {
    @NonNull
    public static Pair<Float, Float> gb(Window window, int i) {
        View decorView = window.getDecorView();
        float[] fArrGb = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArrGb[0] = Lb.ax(window.getContext(), fArrGb[0]);
        float fAx = Lb.ax(window.getContext(), fArrGb[1]);
        fArrGb[1] = fAx;
        if (fArrGb[0] < 10.0f || fAx < 10.0f) {
            fArrGb = gb(window.getContext(), Lb.ax(window.getContext(), Lb.gb()), i);
        }
        float fMax = Math.max(fArrGb[0], fArrGb[1]);
        float fMin = Math.min(fArrGb[0], fArrGb[1]);
        if (i == 1) {
            fArrGb[0] = fMin;
            fArrGb[1] = fMax;
        } else {
            fArrGb[0] = fMax;
            fArrGb[1] = fMin;
        }
        return new Pair<>(Float.valueOf(fArrGb[0]), Float.valueOf(fArrGb[1]));
    }

    public static float pFY(Context context) {
        return Lb.ax(context, Lb.Db(context));
    }

    private static float[] gb(Context context, int i, int i2) {
        float fGb = gb(context);
        float fPFY = pFY(context);
        if ((i2 == 1) != (fGb > fPFY)) {
            float f = fGb + fPFY;
            fPFY = f - fPFY;
            fGb = f - fPFY;
        }
        if (i2 == 1) {
            fGb -= i;
        } else {
            fPFY -= i;
        }
        return new float[]{fPFY, fGb};
    }

    public static float gb(Context context) {
        return Lb.ax(context, Lb.Rct(context));
    }
}
