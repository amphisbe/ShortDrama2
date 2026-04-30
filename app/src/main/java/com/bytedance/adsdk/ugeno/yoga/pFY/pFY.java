package com.bytedance.adsdk.ugeno.yoga.pFY;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.yoga.Czi;
import com.bytedance.adsdk.ugeno.yoga.Is;
import com.bytedance.adsdk.ugeno.yoga.LQ;
import com.bytedance.adsdk.ugeno.yoga.pFY.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY extends ViewGroup {
    public LQ getYogaNode() {
        throw null;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof pFY) {
            throw null;
        }
        LQ lqGb = Is.gb();
        ax.gb(new ax.gb(layoutParams), lqGb, view);
        lqGb.gb(view);
        lqGb.gb((Czi) new ax.pFY());
        throw null;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ax.gb;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ax.gb(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ax.gb(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }
}
