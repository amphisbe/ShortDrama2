package com.luck.picture.lib.photoview;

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
import p262lILiL.IL;
import p262lILiL.ILL;
import p262lILiL.IiL;
import p262lILiL.InterfaceC3815il;
import p262lILiL.L11I;
import p262lILiL.Ll1;
import p262lILiL.iILLL1;
import p262lILiL.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class PhotoView extends AppCompatImageView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Ll1 f7994ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ImageView.ScaleType f7995;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void init() {
        this.f7994ill = new Ll1(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f7995;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f7995 = null;
        }
    }

    public Ll1 getAttacher() {
        return this.f7994ill;
    }

    public RectF getDisplayRect() {
        return this.f7994ill.m16988lIII();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f7994ill.m16994LLlI1();
    }

    public float getMaximumScale() {
        return this.f7994ill.m16987l1IIi1();
    }

    public float getMediumScale() {
        return this.f7994ill.m16982L1l();
    }

    public float getMinimumScale() {
        return this.f7994ill.m16991iILLl();
    }

    public float getScale() {
        return this.f7994ill.m16975IIi();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f7994ill.m16979LIll();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f7994ill.m16976L11(z);
    }

    public void setMaximumScale(float f) {
        this.f7994ill.m16973IIiI(f);
    }

    public void setMediumScale(float f) {
        this.f7994ill.m16989lliiI1(f);
    }

    public void setMinimumScale(float f) {
        this.f7994ill.LLL(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f7994ill.setOnClickListener(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f7994ill.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f7994ill.setOnLongClickListener(onLongClickListener);
    }

    public void setOnMatrixChangeListener(IL il2) {
        this.f7994ill.setOnMatrixChangeListener(il2);
    }

    public void setOnOutsidePhotoTapListener(lLi1LL lli1ll) {
        this.f7994ill.setOnOutsidePhotoTapListener(lli1ll);
    }

    public void setOnPhotoTapListener(iILLL1 iilll1) {
        this.f7994ill.setOnPhotoTapListener(iilll1);
    }

    public void setOnScaleChangeListener(IiL iiL) {
        this.f7994ill.setOnScaleChangeListener(iiL);
    }

    public void setOnSingleFlingListener(L11I l11i) {
        this.f7994ill.setOnSingleFlingListener(l11i);
    }

    public void setOnViewDragListener(InterfaceC3815il interfaceC3815il) {
        this.f7994ill.setOnViewDragListener(interfaceC3815il);
    }

    public void setOnViewTapListener(ILL ill) {
        this.f7994ill.setOnViewTapListener(ill);
    }

    public void setRotationBy(float f) {
        this.f7994ill.m16984iI1iI(f);
    }

    public void setRotationTo(float f) {
        this.f7994ill.m16972I1L11L(f);
    }

    public void setScale(float f) {
        this.f7994ill.m16974ILLIi(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        Ll1 ll1 = this.f7994ill;
        if (ll1 == null) {
            this.f7995 = scaleType;
        } else {
            ll1.i1(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.f7994ill.m16985ili11(i);
    }

    public void setZoomable(boolean z) {
        this.f7994ill.m16978LIl(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f7994ill.iI();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        Ll1 ll1 = this.f7994ill;
        if (ll1 != null) {
            ll1.iI();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        Ll1 ll1 = this.f7994ill;
        if (ll1 != null) {
            ll1.iI();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        Ll1 ll1 = this.f7994ill;
        if (ll1 != null) {
            ll1.iI();
        }
    }
}
