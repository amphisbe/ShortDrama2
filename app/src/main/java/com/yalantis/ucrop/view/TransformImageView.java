package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import p112iilIl.L11I;
import p112iilIl.iILLL1;
import p112iilIl.lLi1LL;
import p128i1Ii11l.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class TransformImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float[] f14410I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f14411IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f14412ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final float[] f14413L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public Uri f14414LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public I1I f29419LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Matrix f14415LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public p007IILLi.ILil f14416LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f29420i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public Uri f29421iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float[] f14417iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f29422iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f14418ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final float[] f14419ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f14420lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f14421li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final float[] f14422;

    public interface I1I {
        void I1I(float f);

        void IL1Iii();

        void ILil(@NonNull Exception exc);

        /* JADX INFO: renamed from: I丨L */
        void mo9216IL(float f);
    }

    public class IL1Iii implements I1I.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Uri f29424IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Uri f29425ILil;

        public IL1Iii(Uri uri, Uri uri2) {
            this.f29424IL1Iii = uri;
            this.f29425ILil = uri2;
        }

        @Override // i丨1Ii11l.I1I.IL1Iii
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(Bitmap bitmap) {
            if (bitmap == null) {
                TransformImageView.this.m9276lIiI(this.f29424IL1Iii, this.f29425ILil);
            } else {
                TransformImageView.this.m9275L11I(bitmap.copy(bitmap.getConfig(), true), new p007IILLi.ILil(0, 0, 0), this.f29424IL1Iii, this.f29425ILil);
            }
        }
    }

    public class ILil implements iLLlI.ILil {
        public ILil() {
        }

        @Override // iLLlI.ILil
        public void IL1Iii(Bitmap bitmap, p007IILLi.ILil iLil, Uri uri, Uri uri2) {
            TransformImageView.this.m9275L11I(bitmap, iLil, uri, uri2);
        }

        @Override // iLLlI.ILil
        public void onFailure(Exception exc) {
            I1I i1i = TransformImageView.this.f29419LLL;
            if (i1i != null) {
                i1i.ILil(exc);
            }
        }
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    public float I1I(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(m9272IL(matrix, 0), 2.0d) + Math.pow(m9272IL(matrix, 3), 2.0d));
    }

    public float ILil(Matrix matrix) {
        return (float) (-(Math.atan2(m9272IL(matrix, 1), m9272IL(matrix, 0)) * 57.29577951308232d));
    }

    public void Ilil() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight));
        RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        this.f14417iI1iI = L11I.ILil(rectF);
        this.f14410I1L11L = L11I.IL1Iii(rectF);
        this.f14421li11 = true;
        I1I i1i = this.f29419LLL;
        if (i1i != null) {
            i1i.IL1Iii();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m9273IiL(float f, float f2) {
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        this.f14415LlIl.postTranslate(f, f2);
        setImageMatrix(this.f14415LlIl);
    }

    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo9254iILLL1(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f14415LlIl.postScale(f, f, f2, f3);
            setImageMatrix(this.f14415LlIl);
            I1I i1i = this.f29419LLL;
            if (i1i != null) {
                i1i.I1I(I1I(this.f14415LlIl));
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m9277lLi1LL(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f14415LlIl.postRotate(f, f2, f3);
            setImageMatrix(this.f14415LlIl);
            I1I i1i = this.f29419LLL;
            if (i1i != null) {
                i1i.mo9216IL(ILil(this.f14415LlIl));
            }
        }
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void ILL() {
        this.f14415LlIl.mapPoints(this.f14419ill, this.f14417iI1iI);
        this.f14415LlIl.mapPoints(this.f14422, this.f14410I1L11L);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public float m9272IL(Matrix matrix, int i) {
        matrix.getValues(this.f14413L11);
        return this.f14413L11[i];
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m9275L11I(Bitmap bitmap, p007IILLi.ILil iLil, Uri uri, Uri uri2) {
        this.f14414LIl = uri;
        this.f29421iI = uri2;
        this.f29420i1 = iILLL1.m10546il(uri.toString()) ? uri.toString() : uri.getPath();
        this.f14418ili11 = uri2 != null ? iILLL1.m10546il(uri2.toString()) ? uri2.toString() : uri2.getPath() : null;
        this.f14416LlLiLL = iLil;
        this.f14412ILLIi = true;
        setImageBitmap(bitmap);
    }

    public float getCurrentAngle() {
        return ILil(this.f14415LlIl);
    }

    public float getCurrentScale() {
        return I1I(this.f14415LlIl);
    }

    public p007IILLi.ILil getExifInfo() {
        return this.f14416LlLiLL;
    }

    public String getImageInputPath() {
        return this.f29420i1;
    }

    public Uri getImageInputUri() {
        return this.f14414LIl;
    }

    public String getImageOutputPath() {
        return this.f14418ili11;
    }

    public Uri getImageOutputUri() {
        return this.f29421iI;
    }

    public int getMaxBitmapSize() {
        if (this.f29422iIilII1 <= 0) {
            this.f29422iIilII1 = p112iilIl.IL1Iii.IL1Iii(getContext());
        }
        return this.f29422iIilII1;
    }

    public void init() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new lLi1LL(bitmap));
    }

    public void setMaxBitmapSize(int i) {
        this.f29422iIilII1 = i;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        }
    }

    public void setTransformImageListener(I1I i1i) {
        this.f29419LLL = i1i;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m9278il(Uri uri, Uri uri2, boolean z) {
        if (p128i1Ii11l.ILil.f30708IL1Iii == null || !z) {
            m9276lIiI(uri, uri2);
        } else {
            m9274Ll1(uri, uri2);
        }
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14419ill = new float[8];
        this.f14422 = new float[2];
        this.f14413L11 = new float[9];
        this.f14415LlIl = new Matrix();
        this.f14412ILLIi = false;
        this.f14421li11 = false;
        this.f29422iIilII1 = 0;
        init();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m9274Ll1(Uri uri, Uri uri2) {
        int[] iArrM10523L11I = p112iilIl.IL1Iii.m10523L11I(getContext(), uri);
        if (iArrM10523L11I[0] > 0 && iArrM10523L11I[1] > 0) {
            p128i1Ii11l.ILil.f30708IL1Iii.IL1Iii(getContext(), uri, iArrM10523L11I[0], iArrM10523L11I[1], new IL1Iii(uri, uri2));
        } else {
            m9276lIiI(uri, uri2);
        }
    }

    @Nullable
    public Bitmap getViewBitmap() {
        if (getDrawable() != null && (getDrawable() instanceof lLi1LL)) {
            return ((lLi1LL) getDrawable()).IL1Iii();
        }
        return null;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m9276lIiI(Uri uri, Uri uri2) {
        int maxBitmapSize = getMaxBitmapSize();
        p112iilIl.IL1Iii.Ilil(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new ILil());
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z && (!this.f14412ILLIi || this.f14421li11)) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        this.f14411IIiI = width - paddingLeft;
        this.f14420lliiI1 = height - paddingTop;
        Ilil();
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f14415LlIl.set(matrix);
        ILL();
    }
}
