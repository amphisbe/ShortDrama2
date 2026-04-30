package com.bytedance.adsdk.ugeno.cHk.gb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends gb {
    @Override // com.bytedance.adsdk.ugeno.cHk.gb.gb
    public Drawable pFY(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public pFY(Context context) {
        super(context);
    }
}
