package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Wm extends FrameLayout {
    private double Czi;
    private float Ofk;
    private float ax;
    private Drawable cHk;
    LinearLayout gb;
    private float gq;
    private Drawable jK;
    LinearLayout pFY;
    private static final int id = (com.bytedance.sdk.component.adexpress.dynamic.jK.Is.pFY("", 0.0f, true)[1] / 2) + 1;
    private static final int LQ = (com.bytedance.sdk.component.adexpress.dynamic.jK.Is.pFY("", 0.0f, true)[1] / 2) + 3;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.ax, (int) this.gq));
        imageView.setPadding(1, id, 1, LQ);
        return imageView;
    }

    public Drawable getStarEmptyDrawable() {
        return this.jK;
    }

    public Drawable getStarFillDrawable() {
        return this.cHk;
    }

    public Wm(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gb = new LinearLayout(getContext());
        this.pFY = new LinearLayout(getContext());
        this.gb.setOrientation(0);
        this.gb.setGravity(8388611);
        this.pFY.setOrientation(0);
        this.pFY.setGravity(8388611);
        this.jK = com.bytedance.sdk.component.utils.bwT.ax(context, "tt_star_thick");
        this.cHk = com.bytedance.sdk.component.utils.bwT.ax(context, "tt_star");
    }

    public void gb(double d, int i, int i2, int i3) {
        float f = i2;
        this.ax = (int) com.bytedance.sdk.component.adexpress.gq.Czi.ax(getContext(), f);
        this.gq = (int) com.bytedance.sdk.component.adexpress.gq.Czi.ax(getContext(), f);
        this.Czi = d;
        this.Ofk = i3;
        removeAllViews();
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.pFY.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.gb.addView(starImageView2);
        }
        addView(this.gb);
        addView(this.pFY);
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.gb.measure(i, i2);
        double d = this.Czi;
        float f = this.ax;
        this.pFY.measure(View.MeasureSpec.makeMeasureSpec((int) (((double) ((((int) d) * f) + 1.0f)) + (((double) (f - 2.0f)) * (d - ((double) ((int) d))))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.gb.getMeasuredHeight(), 1073741824));
        if (this.Ofk > 0.0f) {
            this.gb.setPadding(0, ((int) (r7.getMeasuredHeight() - this.Ofk)) / 2, 0, 0);
            this.pFY.setPadding(0, ((int) (this.gb.getMeasuredHeight() - this.Ofk)) / 2, 0, 0);
        }
    }
}
