package com.novelah.page.read.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class DepthPageTransformer implements ViewPager2.PageTransformer {
    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View view, float f) {
        boolean z = true;
        if (((ViewGroup) view.getParent()).getLayoutDirection() != 1) {
            z = false;
        }
        int width = view.getWidth();
        if (z) {
            if (f > 0.0f) {
                view.setTranslationX(width * f);
                view.setTranslationZ(-f);
            } else {
                view.setTranslationX(0.0f);
                view.setTranslationZ(0.0f);
            }
        } else if (f <= 0.0f) {
            view.setTranslationX(0.0f);
            view.setTranslationZ(0.0f);
        } else {
            view.setTranslationX((-width) * f);
            view.setTranslationZ(-f);
        }
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }
}
