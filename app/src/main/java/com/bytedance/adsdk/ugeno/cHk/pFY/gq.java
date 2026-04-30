package com.bytedance.adsdk.ugeno.cHk.pFY;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.Ofk.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gq implements ax.jK {
    private String gb;

    public void gb(String str) {
        this.gb = str;
    }

    @Override // com.bytedance.adsdk.ugeno.Ofk.ax.jK
    public void gb(View view, float f) {
        if (f < -1.0f || f > 1.0f) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(1.0f);
            view.setTranslationX(view.getWidth() * (-f));
            view.setTranslationY(view.getHeight() * f);
        }
        if (TextUtils.equals(this.gb, "cube")) {
            float height = f < 0.0f ? view.getHeight() : 0.0f;
            view.setPivotX(view.getWidth() * 0.5f);
            view.setPivotY(height);
            view.setRotationX(f * (-90.0f));
        }
    }
}
