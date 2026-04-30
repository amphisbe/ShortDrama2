package com.bytedance.adsdk.ugeno.cHk.pFY;

import android.view.View;
import com.bytedance.adsdk.ugeno.Ofk.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb implements ax.jK {
    @Override // com.bytedance.adsdk.ugeno.Ofk.ax.jK
    public void gb(View view, float f) {
        view.setPivotX(f < 0.0f ? view.getWidth() : 0.0f);
        view.setPivotY(view.getHeight() * 0.5f);
        view.setRotationY(f * 90.0f);
    }
}
