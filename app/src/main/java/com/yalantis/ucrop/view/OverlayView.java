package com.yalantis.ucrop.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;
import com.yalantis.ucrop.R$styleable;
import iLLlI.IL;
import p112iilIl.I1I;
import p112iilIl.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class OverlayView extends View {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public float f29409I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public int f29410I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f14384I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float[] f14385IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public float[] f14386ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public Paint f14387I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14388L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f29411L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public Path f14389LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29412LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f14390LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public Paint f14391LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f29413i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public Paint f29414iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f14392iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f29415iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public boolean f14393iIl1il;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f14394iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public Paint f14395iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f14396ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public boolean f29416ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RectF f14397ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public int f29417l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public IL f14398lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public int f29418lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float[] f14399lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f14400li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public float f14401i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public ValueAnimator f14402i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RectF f14403;

    public class IL1Iii extends AnimatorListenerAdapter {
        public IL1Iii() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (OverlayView.this.f14398lIIiIlL != null) {
                OverlayView.this.f14398lIIiIlL.ILil(OverlayView.this.f14397ill);
            }
        }
    }

    public class ILil implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ int f14406L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ RectF f14407LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public float f14408ill = 0.0f;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f14409;

        public ILil(int i, int i2, RectF rectF) {
            this.f14409 = i;
            this.f14406L11 = i2;
            this.f14407LlIl = rectF;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = this.f14409 * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float fFloatValue2 = this.f14406L11 * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            RectF rectF = OverlayView.this.f14397ill;
            RectF rectF2 = this.f14407LlIl;
            rectF.set(new RectF(rectF2.left + fFloatValue, rectF2.top + fFloatValue2, rectF2.right + fFloatValue, rectF2.bottom + fFloatValue2));
            OverlayView.this.m9263ILl();
            OverlayView.this.postInvalidate();
            if (OverlayView.this.f14398lIIiIlL != null) {
                OverlayView.this.f14398lIIiIlL.IL1Iii(this.f14409 * (((Float) valueAnimator.getAnimatedValue()).floatValue() - this.f14408ill), this.f14406L11 * (((Float) valueAnimator.getAnimatedValue()).floatValue() - this.f14408ill));
            }
            this.f14408ill = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    public OverlayView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m9268iILLL1() {
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void ILL() {
        int i = this.f14388L11;
        float f = this.f14384I1L11L;
        int i2 = (int) (i / f);
        int i3 = this.f14390LlIl;
        if (i2 > i3) {
            int i4 = (i - ((int) (i3 * f))) / 2;
            this.f14397ill.set(getPaddingLeft() + i4, getPaddingTop(), getPaddingLeft() + r1 + i4, getPaddingTop() + this.f14390LlIl);
        } else {
            int i5 = (i3 - i2) / 2;
            this.f14397ill.set(getPaddingLeft(), getPaddingTop() + i5, getPaddingLeft() + this.f14388L11, getPaddingTop() + i2 + i5);
        }
        IL il2 = this.f14398lIIiIlL;
        if (il2 != null) {
            il2.ILil(this.f14397ill);
        }
        m9263ILl();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m9263ILl() {
        this.f14385IIiI = L11I.ILil(this.f14397ill);
        this.f14399lliiI1 = L11I.IL1Iii(this.f14397ill);
        this.f14386ILLIi = null;
        this.f14389LIl.reset();
        this.f14389LIl.addCircle(this.f14397ill.centerX(), this.f14397ill.centerY(), Math.min(this.f14397ill.width(), this.f14397ill.height()) / 2.0f, Path.Direction.CW);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m9264IL(Canvas canvas) {
        if (this.f29415iIilII1) {
            if (this.f14386ILLIi == null && !this.f14397ill.isEmpty()) {
                this.f14386ILLIi = new float[(this.f29412LLL * 4) + (this.f14392iI1iI * 4)];
                int i = 0;
                for (int i2 = 0; i2 < this.f29412LLL; i2++) {
                    float[] fArr = this.f14386ILLIi;
                    RectF rectF = this.f14397ill;
                    fArr[i] = rectF.left;
                    float f = i2 + 1.0f;
                    float fHeight = rectF.height() * (f / (this.f29412LLL + 1));
                    RectF rectF2 = this.f14397ill;
                    fArr[i + 1] = fHeight + rectF2.top;
                    float[] fArr2 = this.f14386ILLIi;
                    int i3 = i + 3;
                    fArr2[i + 2] = rectF2.right;
                    i += 4;
                    fArr2[i3] = (rectF2.height() * (f / (this.f29412LLL + 1))) + this.f14397ill.top;
                }
                for (int i4 = 0; i4 < this.f14392iI1iI; i4++) {
                    float[] fArr3 = this.f14386ILLIi;
                    float f2 = i4 + 1.0f;
                    float fWidth = this.f14397ill.width() * (f2 / (this.f14392iI1iI + 1));
                    RectF rectF3 = this.f14397ill;
                    fArr3[i] = fWidth + rectF3.left;
                    float[] fArr4 = this.f14386ILLIi;
                    fArr4[i + 1] = rectF3.top;
                    int i5 = i + 3;
                    float fWidth2 = rectF3.width() * (f2 / (this.f14392iI1iI + 1));
                    RectF rectF4 = this.f14397ill;
                    fArr4[i + 2] = fWidth2 + rectF4.left;
                    i += 4;
                    this.f14386ILLIi[i5] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.f14386ILLIi;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.f14391LlLiLL);
            }
        }
        if (this.f14400li11) {
            canvas.drawRect(this.f14397ill, this.f14387I);
        }
        if (this.f14394iILilI != 0) {
            canvas.save();
            this.f14403.set(this.f14397ill);
            this.f14403.inset(this.f29410I1IILIIL, -r1);
            RectF rectF5 = this.f14403;
            Region.Op op = Region.Op.DIFFERENCE;
            canvas.clipRect(rectF5, op);
            this.f14403.set(this.f14397ill);
            this.f14403.inset(-r2, this.f29410I1IILIIL);
            canvas.clipRect(this.f14403, op);
            canvas.drawRect(this.f14397ill, this.f14395iiIIi11);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m9265IiL(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R$color.ucrop_color_default_crop_frame));
        this.f14387I.setStrokeWidth(dimensionPixelSize);
        this.f14387I.setColor(color);
        Paint paint = this.f14387I;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f14395iiIIi11.setStrokeWidth(dimensionPixelSize * 3);
        this.f14395iiIIi11.setColor(color);
        this.f14395iiIIi11.setStyle(style);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m9266Ll1() {
        Point point = new Point((getRight() + getLeft()) / 2, (getTop() + getBottom()) / 2);
        int iCenterY = (int) (point.y - this.f14397ill.centerY());
        int iCenterX = (int) (point.x - this.f14397ill.centerX());
        RectF rectF = new RectF(this.f14397ill);
        new RectF(this.f14397ill).offset(iCenterX, iCenterY);
        ValueAnimator valueAnimator = this.f14402i11LL;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f14402i11LL = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f14402i11LL.setInterpolator(new OvershootInterpolator(1.0f));
        this.f14402i11LL.addListener(new IL1Iii());
        this.f14402i11LL.addUpdateListener(new ILil(iCenterX, iCenterY, rectF));
        this.f14402i11LL.start();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m9267L11I(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R$color.ucrop_color_default_crop_grid));
        this.f14391LlLiLL.setStrokeWidth(dimensionPixelSize);
        this.f14391LlLiLL.setColor(color);
        this.f29412LLL = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.f14392iI1iI = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    @NonNull
    public RectF getCropViewRect() {
        return this.f14397ill;
    }

    public int getFreestyleCropMode() {
        return this.f14394iILilI;
    }

    public IL getOverlayViewChangeListener() {
        return this.f14398lIIiIlL;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m9269lIiI(float f, float f2) {
        this.f14403.set(this.f14397ill);
        int i = this.f29411L1iI1;
        if (i == 0) {
            RectF rectF = this.f14403;
            RectF rectF2 = this.f14397ill;
            rectF.set(f, f2, rectF2.right, rectF2.bottom);
        } else if (i == 1) {
            RectF rectF3 = this.f14403;
            RectF rectF4 = this.f14397ill;
            rectF3.set(rectF4.left, f2, f, rectF4.bottom);
        } else if (i == 2) {
            RectF rectF5 = this.f14403;
            RectF rectF6 = this.f14397ill;
            rectF5.set(rectF6.left, rectF6.top, f, f2);
        } else if (i == 3) {
            RectF rectF7 = this.f14403;
            RectF rectF8 = this.f14397ill;
            rectF7.set(f, rectF8.top, rectF8.right, f2);
        } else if (i == 4) {
            this.f14403.offset(f - this.f29409I1, f2 - this.f14401i11i);
            if (this.f14403.left <= getLeft() || this.f14403.top <= getTop() || this.f14403.right >= getRight() || this.f14403.bottom >= getBottom()) {
                return;
            }
            this.f14397ill.set(this.f14403);
            m9263ILl();
            postInvalidate();
            return;
        }
        boolean z = this.f14403.height() >= ((float) this.f29417l1Lll);
        boolean z2 = this.f14403.width() >= ((float) this.f29417l1Lll);
        RectF rectF9 = this.f14397ill;
        rectF9.set(z2 ? this.f14403.left : rectF9.left, z ? this.f14403.top : rectF9.top, z2 ? this.f14403.right : rectF9.right, z ? this.f14403.bottom : rectF9.bottom);
        if (z || z2) {
            m9263ILl();
            postInvalidate();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m9270lLi1LL(float f, float f2) {
        double d = this.f29418lL;
        int i = -1;
        for (int i2 = 0; i2 < 8; i2 += 2) {
            double dSqrt = Math.sqrt(Math.pow(f - this.f14385IIiI[i2], 2.0d) + Math.pow(f2 - this.f14385IIiI[i2 + 1], 2.0d));
            if (dSqrt < d) {
                i = i2 / 2;
                d = dSqrt;
            }
        }
        if (this.f14394iILilI == 1 && i < 0 && this.f14397ill.contains(f, f2)) {
            return 4;
        }
        return i;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f14397ill.isEmpty() && this.f14394iILilI != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                int iM9270lLi1LL = m9270lLi1LL(x, y);
                this.f29411L1iI1 = iM9270lLi1LL;
                boolean z = iM9270lLi1LL != -1;
                if (!z) {
                    this.f29409I1 = -1.0f;
                    this.f14401i11i = -1.0f;
                    return z;
                }
                if (this.f29409I1 < 0.0f) {
                    this.f29409I1 = x;
                    this.f14401i11i = y;
                }
                return z;
            }
            if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.f29411L1iI1 != -1) {
                float fMin = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float fMin2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                m9269lIiI(fMin, fMin2);
                this.f29409I1 = fMin;
                this.f14401i11i = fMin2;
                return true;
            }
            if ((motionEvent.getAction() & 255) == 1) {
                this.f29409I1 = -1.0f;
                this.f14401i11i = -1.0f;
                this.f29411L1iI1 = -1;
                IL il2 = this.f14398lIIiIlL;
                if (il2 != null) {
                    il2.ILil(this.f14397ill);
                }
                if (this.f29416ill1LI1l) {
                    m9266Ll1();
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.f29413i1 = z;
    }

    public void setCircleStrokeColor(@ColorInt int i) {
        this.f29414iI.setColor(i);
    }

    public void setCropFrameColor(@ColorInt int i) {
        this.f14387I.setColor(i);
    }

    public void setCropFrameStrokeWidth(@IntRange(from = 0) int i) {
        this.f14387I.setStrokeWidth(i);
    }

    public void setCropGridColor(@ColorInt int i) {
        this.f14391LlLiLL.setColor(i);
    }

    public void setCropGridColumnCount(@IntRange(from = 0) int i) {
        this.f14392iI1iI = i;
        this.f14386ILLIi = null;
    }

    public void setCropGridRowCount(@IntRange(from = 0) int i) {
        this.f29412LLL = i;
        this.f14386ILLIi = null;
    }

    public void setCropGridStrokeWidth(@IntRange(from = 0) int i) {
        this.f14391LlLiLL.setStrokeWidth(i);
    }

    public void setDimmedColor(@ColorInt int i) {
        this.f14396ili11 = i;
    }

    public void setDimmedStrokeWidth(@IntRange(from = 0) int i) {
        this.f29414iI.setStrokeWidth(i);
    }

    public void setDragSmoothToCenter(boolean z) {
        this.f29416ill1LI1l = z;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.f14394iILilI = z ? 1 : 0;
    }

    public void setFreestyleCropMode(int i) {
        this.f14394iILilI = i;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(IL il2) {
        this.f14398lIIiIlL = il2;
    }

    public void setShowCropFrame(boolean z) {
        this.f14400li11 = z;
    }

    public void setShowCropGrid(boolean z) {
        this.f29415iIilII1 = z;
    }

    public void setTargetAspectRatio(float f) {
        this.f14384I1L11L = f;
        if (this.f14388L11 <= 0) {
            this.f14393iIl1il = true;
        } else {
            ILL();
            postInvalidate();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m9271il(TypedArray typedArray) {
        this.f29413i1 = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R$color.ucrop_color_default_dimmed));
        this.f14396ili11 = color;
        this.f29414iI.setColor(color);
        this.f29414iI.setStyle(Paint.Style.STROKE);
        this.f29414iI.setStrokeWidth(I1I.IL1Iii(getContext(), 1.0f));
        m9265IiL(typedArray);
        this.f14400li11 = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_frame, true);
        m9267L11I(typedArray);
        this.f29415iIilII1 = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14397ill = new RectF();
        this.f14403 = new RectF();
        this.f14386ILLIi = null;
        this.f14389LIl = new Path();
        this.f29414iI = new Paint(1);
        this.f14391LlLiLL = new Paint(1);
        this.f14387I = new Paint(1);
        this.f14395iiIIi11 = new Paint(1);
        this.f14394iILilI = 0;
        this.f29409I1 = -1.0f;
        this.f14401i11i = -1.0f;
        this.f29411L1iI1 = -1;
        this.f29418lL = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.f29417l1Lll = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_min_size);
        this.f29410I1IILIIL = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        m9268iILLL1();
    }

    public void Ilil(Canvas canvas) {
        canvas.save();
        if (this.f29413i1) {
            canvas.clipPath(this.f14389LIl, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f14397ill, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.f14396ili11);
        canvas.restore();
        if (this.f29413i1) {
            canvas.drawCircle(this.f14397ill.centerX(), this.f14397ill.centerY(), Math.min(this.f14397ill.width(), this.f14397ill.height()) / 2.0f, this.f29414iI);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Ilil(canvas);
        m9264IL(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.f14388L11 = width - paddingLeft;
            this.f14390LlIl = height - paddingTop;
            if (this.f14393iIl1il) {
                this.f14393iIl1il = false;
                setTargetAspectRatio(this.f14384I1L11L);
            }
        }
    }
}
