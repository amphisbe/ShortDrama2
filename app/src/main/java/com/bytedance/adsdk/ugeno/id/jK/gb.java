package com.bytedance.adsdk.ugeno.id.jK;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.gq;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb extends FrameLayout {
    private Context Czi;
    private gq Ofk;
    private double ax;
    private LinearLayout cHk;
    private float gb;
    private float gq;
    private LinearLayout jK;
    private float pFY;

    public void gb(double d, int i, int i2, float f, int i3) {
        removeAllViews();
        this.jK.removeAllViews();
        this.cHk.removeAllViews();
        this.gb = (int) Ofk.gb(this.Czi, f);
        this.pFY = (int) Ofk.gb(this.Czi, f);
        this.ax = d;
        this.gq = i3;
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(com.bytedance.adsdk.ugeno.Czi.gq.pFY(this.Czi, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.cHk.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(com.bytedance.adsdk.ugeno.Czi.gq.pFY(this.Czi, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i2);
            this.jK.addView(starImageView2);
        }
        addView(this.jK);
        addView(this.cHk);
        requestLayout();
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.gb, (int) this.pFY);
        float f = this.gq;
        layoutParams.leftMargin = (int) f;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gq gqVar = this.Ofk;
        if (gqVar != null) {
            gqVar.gb(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        gq gqVar = this.Ofk;
        if (gqVar != null) {
            gqVar.gb(i, i2);
        }
        super.onMeasure(i, i2);
        this.jK.measure(i, i2);
        double dFloor = Math.floor(this.ax);
        float f = this.gq;
        float f2 = this.gb;
        this.cHk.measure(View.MeasureSpec.makeMeasureSpec((int) ((((double) (f + f + f2)) * dFloor) + ((double) f) + ((this.ax - dFloor) * ((double) f2))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.jK.getMeasuredHeight(), 1073741824));
    }

    public gb(Context context) {
        super(context);
        this.Czi = context;
        this.jK = new LinearLayout(context);
        this.cHk = new LinearLayout(context);
        this.jK.setOrientation(0);
        this.jK.setGravity(8388611);
        this.cHk.setOrientation(0);
        this.cHk.setGravity(8388611);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        gq gqVar = this.Ofk;
        if (gqVar != null) {
            gqVar.Czi();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gq gqVar = this.Ofk;
        if (gqVar != null) {
            gqVar.Ofk();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gq gqVar = this.Ofk;
        if (gqVar != null) {
            gqVar.pFY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void gb(gq gqVar) {
        this.Ofk = gqVar;
    }
}
