package com.bytedance.sdk.component.adexpress.gq;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax {
    public static Drawable gb(Context context, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        if (context == null || czi == null) {
            return null;
        }
        return gb(context, (int) Czi.gb(context, czi.ZMn()), czi.YM(), czi.ixo());
    }

    public static Drawable gb(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i, i2);
        }
        gradientDrawable.setColor(i3);
        return gradientDrawable;
    }
}
