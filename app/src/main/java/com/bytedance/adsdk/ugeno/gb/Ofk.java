package com.bytedance.adsdk.ugeno.gb;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ofk implements Czi {
    private float ax;
    private float cHk;
    private View gb;
    private float gq;
    private float jK;
    private float pFY;

    public void gb(float f) {
        View view = this.gb;
        if (view == null) {
            return;
        }
        this.pFY = f;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f);
        }
    }

    public void ax(float f) {
        View view = this.gb;
        if (view == null) {
            return;
        }
        this.gq = f;
        view.postInvalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getRipple() {
        return this.ax;
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getRubIn() {
        return this.cHk;
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getShine() {
        return this.gq;
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getStretch() {
        return this.jK;
    }

    public void gq(float f) {
        this.jK = f;
        this.gb.postInvalidate();
    }

    public void jK(float f) {
        this.cHk = f;
        this.gb.postInvalidate();
    }

    public void pFY(float f) {
        View view = this.gb;
        if (view == null) {
            return;
        }
        this.ax = f;
        view.postInvalidate();
    }

    public Ofk(View view) {
        this.gb = view;
    }

    public float gb() {
        return this.pFY;
    }

    public void gb(int i) {
        View view = this.gb;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i);
        }
    }
}
