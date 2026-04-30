package com.lxj.xpopup.photoview;

import LIL.IL;
import LIL.ILL;
import LIL.IiL;
import LIL.InterfaceC1256il;
import LIL.L11I;
import LIL.Ll1;
import LIL.iILLL1;
import LIL.lLi1LL;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PhotoView extends AppCompatImageView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Ll1 f8227ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ImageView.ScaleType f8228;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void init() {
        this.f8227ill = new Ll1(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f8228;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f8228 = null;
        }
    }

    public Ll1 getAttacher() {
        return this.f8227ill;
    }

    public RectF getDisplayRect() {
        return this.f8227ill.LL1IL();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f8227ill.m2021();
    }

    public float getMaximumScale() {
        return this.f8227ill.m2011L1l();
    }

    public float getMediumScale() {
        return this.f8227ill.m2020iILLl();
    }

    public float getMinimumScale() {
        return this.f8227ill.m2004IIi();
    }

    public float getScale() {
        return this.f8227ill.m2008LIll();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f8227ill.m2015ill();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f8227ill.m2009LlIl(z);
    }

    public void setMaximumScale(float f) {
        this.f8227ill.m2018lliiI1(f);
    }

    public void setMediumScale(float f) {
        this.f8227ill.LLL(f);
    }

    public void setMinimumScale(float f) {
        this.f8227ill.m2013iI1iI(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f8227ill.setOnClickListener(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f8227ill.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8227ill.setOnLongClickListener(onLongClickListener);
    }

    public void setOnMatrixChangeListener(IL il2) {
        this.f8227ill.setOnMatrixChangeListener(il2);
    }

    public void setOnOutsidePhotoTapListener(lLi1LL lli1ll) {
        this.f8227ill.setOnOutsidePhotoTapListener(lli1ll);
    }

    public void setOnPhotoTapListener(iILLL1 iilll1) {
        this.f8227ill.setOnPhotoTapListener(iilll1);
    }

    public void setOnScaleChangeListener(IiL iiL) {
        this.f8227ill.setOnScaleChangeListener(iiL);
    }

    public void setOnSingleFlingListener(L11I l11i) {
        this.f8227ill.setOnSingleFlingListener(l11i);
    }

    public void setOnViewDragListener(InterfaceC1256il interfaceC1256il) {
        this.f8227ill.setOnViewDragListener(interfaceC1256il);
    }

    public void setOnViewTapListener(ILL ill) {
        this.f8227ill.setOnViewTapListener(ill);
    }

    public void setRotationBy(float f) {
        this.f8227ill.m2000I1L11L(f);
    }

    public void setRotationTo(float f) {
        this.f8227ill.m2002ILLIi(f);
    }

    public void setScale(float f) {
        this.f8227ill.m2019li11(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        Ll1 ll1 = this.f8227ill;
        if (ll1 == null) {
            this.f8228 = scaleType;
        } else {
            ll1.m2014ili11(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.f8227ill.m2007LIl(i);
    }

    public void setZoomable(boolean z) {
        this.f8227ill.iI(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f8227ill.m2010LlLiLL();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        Ll1 ll1 = this.f8227ill;
        if (ll1 != null) {
            ll1.m2010LlLiLL();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        Ll1 ll1 = this.f8227ill;
        if (ll1 != null) {
            ll1.m2010LlLiLL();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        Ll1 ll1 = this.f8227ill;
        if (ll1 != null) {
            ll1.m2010LlLiLL();
        }
    }
}
