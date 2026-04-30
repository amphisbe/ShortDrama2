package com.smartdigimkt.o2;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.smartdigimkt.v0.v;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    public static void a(View view, int i, int i2, String str, String str2) {
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor(str2));
            gradientDrawable.setCornerRadius(v.a(view.getContext(), i2));
            gradientDrawable.setStroke(v.a(view.getContext(), i), Color.parseColor(str));
            view.setBackgroundDrawable(gradientDrawable);
        }
    }

    public static void a(View view, float f, float f2, String str, String[] strArr, GradientDrawable.Orientation orientation) {
        if (view == null || strArr == null) {
            return;
        }
        int[] iArr = new int[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            iArr[i] = Color.parseColor(strArr[i]);
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setCornerRadius(v.a(view.getContext(), f2));
        gradientDrawable.setStroke(v.a(view.getContext(), f), Color.parseColor(str));
        view.setBackgroundDrawable(gradientDrawable);
    }
}
