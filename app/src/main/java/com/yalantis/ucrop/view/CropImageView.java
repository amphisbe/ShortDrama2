package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.AttributeSet;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.media3.session.MediaUtils;
import com.yalantis.ucrop.R$styleable;
import com.yalantis.ucrop.view.TransformImageView;
import iLLlI.I1I;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p112iilIl.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class CropImageView extends TransformImageView {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public float f29395I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public float f29396I1IILIIL;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final RectF f14357I;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public Runnable f29397L1iI1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public float f14358iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final Matrix f14359iiIIi11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public int f29398ill1LI1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public float f29399l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public int f14360lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public Runnable f29400lL;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public I1I f14361i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public long f14362i11LL;

    public static class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public final float f14363I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final float f14364IIiI;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public final boolean f14365ILLIi;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final long f14366L11 = System.currentTimeMillis();

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final float f29401LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final float f14367LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final float f14368iI1iI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final WeakReference f14369ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final float f14370lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final long f14371;

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = (CropImageView) this.f14369ill.get();
            if (cropImageView == null) {
                return;
            }
            float fMin = Math.min(this.f14371, System.currentTimeMillis() - this.f14366L11);
            float fILil = p112iilIl.ILil.ILil(fMin, 0.0f, this.f14370lliiI1, this.f14371);
            float fILil2 = p112iilIl.ILil.ILil(fMin, 0.0f, this.f29401LLL, this.f14371);
            float fIL1Iii = p112iilIl.ILil.IL1Iii(fMin, 0.0f, this.f14363I1L11L, this.f14371);
            if (fMin < this.f14371) {
                float[] fArr = cropImageView.f14422;
                cropImageView.m9273IiL(fILil - (fArr[0] - this.f14367LlIl), fILil2 - (fArr[1] - this.f14364IIiI));
                if (!this.f14365ILLIi) {
                    cropImageView.m9255lIII(this.f14368iI1iI + fIL1Iii, cropImageView.f14357I.centerX(), cropImageView.f14357I.centerY());
                }
                if (cropImageView.iIlLiL()) {
                    return;
                }
                cropImageView.post(this);
            }
        }

        public IL1Iii(CropImageView cropImageView, long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
            this.f14369ill = new WeakReference(cropImageView);
            this.f14371 = j;
            this.f14367LlIl = f;
            this.f14364IIiI = f2;
            this.f14370lliiI1 = f3;
            this.f29401LLL = f4;
            this.f14368iI1iI = f5;
            this.f14363I1L11L = f6;
            this.f14365ILLIi = z;
        }
    }

    public static class ILil implements Runnable {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final float f14372IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final long f14373L11 = System.currentTimeMillis();

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final float f29402LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final float f14374LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final WeakReference f14375ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final float f14376lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final long f14377;

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = (CropImageView) this.f14375ill.get();
            if (cropImageView == null) {
                return;
            }
            float fMin = Math.min(this.f14377, System.currentTimeMillis() - this.f14373L11);
            float fIL1Iii = p112iilIl.ILil.IL1Iii(fMin, 0.0f, this.f14372IIiI, this.f14377);
            if (fMin >= this.f14377) {
                cropImageView.llliI();
            } else {
                cropImageView.m9255lIII(this.f14374LlIl + fIL1Iii, this.f14376lliiI1, this.f29402LLL);
                cropImageView.post(this);
            }
        }

        public ILil(CropImageView cropImageView, long j, float f, float f2, float f3, float f4) {
            this.f14375ill = new WeakReference(cropImageView);
            this.f14377 = j;
            this.f14374LlIl = f;
            this.f14372IIiI = f2;
            this.f14376lliiI1 = f3;
            this.f29402LLL = f4;
        }
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    public void llliI() {
        setImageToWrapCropBounds(true);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void I11L(TypedArray typedArray) {
        float fAbs = Math.abs(typedArray.getFloat(R$styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float fAbs2 = Math.abs(typedArray.getFloat(R$styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if (fAbs == 0.0f || fAbs2 == 0.0f) {
            this.f14358iILilI = 0.0f;
        } else {
            this.f14358iILilI = fAbs / fAbs2;
        }
    }

    public boolean I11li1(float[] fArr) {
        this.f14359iiIIi11.reset();
        this.f14359iiIIi11.setRotate(-getCurrentAngle());
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        this.f14359iiIIi11.mapPoints(fArrCopyOf);
        float[] fArrILil = L11I.ILil(this.f14357I);
        this.f14359iiIIi11.mapPoints(fArrILil);
        return L11I.m10535IL(fArrCopyOf).contains(L11I.m10535IL(fArrILil));
    }

    public void LL1IL(float f) {
        m9252L111(f, this.f14357I.centerX(), this.f14357I.centerY());
    }

    public final float[] Lil() {
        this.f14359iiIIi11.reset();
        this.f14359iiIIi11.setRotate(-getCurrentAngle());
        float[] fArr = this.f14419ill;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        float[] fArrILil = L11I.ILil(this.f14357I);
        this.f14359iiIIi11.mapPoints(fArrCopyOf);
        this.f14359iiIIi11.mapPoints(fArrILil);
        RectF rectFM10535IL = L11I.m10535IL(fArrCopyOf);
        RectF rectFM10535IL2 = L11I.m10535IL(fArrILil);
        float f = rectFM10535IL.left - rectFM10535IL2.left;
        float f2 = rectFM10535IL.top - rectFM10535IL2.top;
        float f3 = rectFM10535IL.right - rectFM10535IL2.right;
        float f4 = rectFM10535IL.bottom - rectFM10535IL2.bottom;
        if (f <= 0.0f) {
            f = 0.0f;
        }
        if (f2 <= 0.0f) {
            f2 = 0.0f;
        }
        if (f3 >= 0.0f) {
            f3 = 0.0f;
        }
        if (f4 >= 0.0f) {
            f4 = 0.0f;
        }
        float[] fArr2 = {f, f2, f3, f4};
        this.f14359iiIIi11.reset();
        this.f14359iiIIi11.setRotate(getCurrentAngle());
        this.f14359iiIIi11.mapPoints(fArr2);
        return fArr2;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m9253LlLLL(float f) {
        m9255lIII(f, this.f14357I.centerX(), this.f14357I.centerY());
    }

    @Nullable
    public I1I getCropBoundsChangeListener() {
        return this.f14361i11i;
    }

    public float getMaxScale() {
        return this.f29399l1Lll;
    }

    public float getMinScale() {
        return this.f29396I1IILIIL;
    }

    public float getTargetAspectRatio() {
        return this.f14358iILilI;
    }

    public boolean iIlLiL() {
        return I11li1(this.f14419ill);
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void mo9254iILLL1(float f, float f2, float f3) {
        if (f > 1.0f && getCurrentScale() * f <= getMaxScale()) {
            super.mo9254iILLL1(f, f2, f3);
        } else {
            if (f >= 1.0f || getCurrentScale() * f < getMinScale()) {
                return;
            }
            super.mo9254iILLL1(f, f2, f3);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m9256lIlii() {
        removeCallbacks(this.f29397L1iI1);
        removeCallbacks(this.f29400lL);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m9257llL1ii(float f, float f2) {
        float fMin = Math.min(Math.min(this.f14357I.width() / f, this.f14357I.width() / f2), Math.min(this.f14357I.height() / f2, this.f14357I.height() / f));
        this.f29396I1IILIIL = fMin;
        this.f29399l1Lll = fMin * this.f29395I1;
    }

    public void setCropBoundsChangeListener(@Nullable I1I i1i) {
        this.f14361i11i = i1i;
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float fMax;
        if (!this.f14421li11 || iIlLiL()) {
            return;
        }
        float[] fArr = this.f14422;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float currentScale = getCurrentScale();
        float fCenterX = this.f14357I.centerX() - f2;
        float fCenterY = this.f14357I.centerY() - f3;
        this.f14359iiIIi11.reset();
        this.f14359iiIIi11.setTranslate(fCenterX, fCenterY);
        float[] fArr2 = this.f14419ill;
        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.f14359iiIIi11.mapPoints(fArrCopyOf);
        boolean zI11li1 = I11li1(fArrCopyOf);
        if (zI11li1) {
            float[] fArrLil = Lil();
            float f4 = -(fArrLil[0] + fArrLil[2]);
            fCenterY = -(fArrLil[1] + fArrLil[3]);
            fMax = 0.0f;
            f = f4;
        } else {
            RectF rectF = new RectF(this.f14357I);
            this.f14359iiIIi11.reset();
            this.f14359iiIIi11.setRotate(getCurrentAngle());
            this.f14359iiIIi11.mapRect(rectF);
            float[] fArrI1I = L11I.I1I(this.f14419ill);
            f = fCenterX;
            fMax = (Math.max(rectF.width() / fArrI1I[0], rectF.height() / fArrI1I[1]) * currentScale) - currentScale;
        }
        float f5 = fCenterY;
        if (z) {
            IL1Iii iL1Iii = new IL1Iii(this, this.f14362i11LL, f2, f3, f, f5, currentScale, fMax, zI11li1);
            this.f29397L1iI1 = iL1Iii;
            post(iL1Iii);
        } else {
            m9273IiL(f, f5);
            if (zI11li1) {
                return;
            }
            m9255lIII(currentScale + fMax, this.f14357I.centerX(), this.f14357I.centerY());
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(@IntRange(from = MediaUtils.POSITION_DIFF_TOLERANCE_MS) long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Animation duration cannot be negative value.");
        }
        this.f14362i11LL = j;
    }

    public void setMaxResultImageSizeX(@IntRange(from = 10) int i) {
        this.f29398ill1LI1l = i;
    }

    public void setMaxResultImageSizeY(@IntRange(from = 10) int i) {
        this.f14360lIIiIlL = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.f29395I1 = f;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m9258lL(float f) {
        m9277lLi1LL(f, this.f14357I.centerX(), this.f14357I.centerY());
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m9259l(float f, float f2) {
        float fWidth = this.f14357I.width();
        float fHeight = this.f14357I.height();
        float fMax = Math.max(this.f14357I.width() / f, this.f14357I.height() / f2);
        RectF rectF = this.f14357I;
        float f3 = ((fWidth - (f * fMax)) / 2.0f) + rectF.left;
        float f4 = ((fHeight - (f2 * fMax)) / 2.0f) + rectF.top;
        this.f14415LlIl.reset();
        this.f14415LlIl.postScale(fMax, fMax);
        this.f14415LlIl.postTranslate(f3, f4);
        setImageMatrix(this.f14415LlIl);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14357I = new RectF();
        this.f14359iiIIi11 = new Matrix();
        this.f29395I1 = 10.0f;
        this.f29400lL = null;
        this.f29398ill1LI1l = 0;
        this.f14360lIIiIlL = 0;
        this.f14362i11LL = 500L;
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    public void Ilil() {
        super.Ilil();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            if (this.f14358iILilI == 0.0f) {
                this.f14358iILilI = intrinsicWidth / intrinsicHeight;
            }
            int i = this.f14411IIiI;
            float f = this.f14358iILilI;
            int i2 = (int) (i / f);
            int i3 = this.f14420lliiI1;
            if (i2 > i3) {
                this.f14357I.set((i - ((int) (i3 * f))) / 2, 0.0f, r4 + r2, i3);
            } else {
                this.f14357I.set(0.0f, (i3 - i2) / 2, i, i2 + r6);
            }
            m9257llL1ii(intrinsicWidth, intrinsicHeight);
            m9259l(intrinsicWidth, intrinsicHeight);
            I1I i1i = this.f14361i11i;
            if (i1i != null) {
                i1i.IL1Iii(this.f14358iILilI);
            }
            TransformImageView.I1I i1i2 = this.f29419LLL;
            if (i1i2 != null) {
                i1i2.I1I(getCurrentScale());
                this.f29419LLL.mo9216IL(getCurrentAngle());
            }
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m9252L111(float f, float f2, float f3) {
        if (f >= getMinScale()) {
            mo9254iILLL1(f / getCurrentScale(), f2, f3);
        }
    }

    public final void LlLI1() {
        if (getDrawable() == null) {
            return;
        }
        m9257llL1ii(r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
    }

    public void iIi1(Bitmap.CompressFormat compressFormat, int i, iLLlI.IL1Iii iL1Iii) {
        m9256lIlii();
        setImageToWrapCropBounds(false);
        p007IILLi.I1I i1i = new p007IILLi.I1I(this.f14357I, L11I.m10535IL(this.f14419ill), getCurrentScale(), getCurrentAngle());
        p007IILLi.IL1Iii iL1Iii2 = new p007IILLi.IL1Iii(this.f29398ill1LI1l, this.f14360lIIiIlL, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo());
        iL1Iii2.m266il(getImageInputUri());
        iL1Iii2.ILL(getImageOutputUri());
        new p245iLL.IL1Iii(getContext(), getViewBitmap(), i1i, iL1Iii2, iL1Iii).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m9255lIII(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            mo9254iILLL1(f / getCurrentScale(), f2, f3);
        }
    }

    public void setCropRect(RectF rectF) {
        this.f14358iILilI = rectF.width() / rectF.height();
        this.f14357I.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        LlLI1();
        llliI();
    }

    public void setTargetAspectRatio(float f) {
        if (getDrawable() == null) {
            this.f14358iILilI = f;
            return;
        }
        if (f == 0.0f) {
            this.f14358iILilI = r0.getIntrinsicWidth() / r0.getIntrinsicHeight();
        } else {
            this.f14358iILilI = f;
        }
        I1I i1i = this.f14361i11i;
        if (i1i != null) {
            i1i.IL1Iii(this.f14358iILilI);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m92601(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        ILil iLil = new ILil(this, j, currentScale, f - currentScale, f2, f3);
        this.f29400lL = iLil;
        post(iLil);
    }
}
