package com.novelah.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import com.novelah.storyon.R$styleable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LightingAnimationView extends View {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f13220I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Path f13221IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f13222ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ValueAnimator f13223L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int[] f28936LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f13224LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f28937i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float[] f13225iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public float f28938iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f13226ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Paint f13227ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RectF f13228lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f13229li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Path f13230;

    public LightingAnimationView(Context context) {
        this(context, null);
    }

    public LightingAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public float getMk() {
        return this.f28938iIilII1;
    }

    public int getMw() {
        return this.f28937i1;
    }

    public int getRadius() {
        return this.f13224LlIl;
    }

    public void setMk(float f) {
        this.f28938iIilII1 = f;
    }

    public void setMw(int i) {
        this.f28937i1 = i;
    }

    public void setRadius(int i) {
        this.f13224LlIl = i;
    }

    public LightingAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13227ill = new Paint();
        this.f13230 = new Path();
        this.f13223L11 = null;
        this.f13224LlIl = -1;
        this.f13221IIiI = new Path();
        this.f13228lliiI1 = new RectF();
        this.f28936LLL = new int[]{ViewCompat.MEASURED_SIZE_MASK, -2130706433, -2130706433, ViewCompat.MEASURED_SIZE_MASK};
        this.f13225iI1iI = new float[]{0.0f, 0.4f, 0.5f, 1.0f};
        this.f13220I1L11L = 1;
        this.f13222ILLIi = 1600;
        this.f13229li11 = -1;
        this.f28938iIilII1 = 0.45f;
        this.f28937i1 = -1;
        this.f13226ili11 = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.LightingAnimationView);
            String string = typedArrayObtainStyledAttributes.getString(0);
            String string2 = typedArrayObtainStyledAttributes.getString(4);
            if (string != null && string2 != null) {
                String[] strArrSplit = string.split(",");
                String[] strArrSplit2 = string2.split(",");
                int length = strArrSplit.length;
                if (length == strArrSplit2.length) {
                    this.f28936LLL = new int[length];
                    this.f13225iI1iI = new float[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        this.f28936LLL[i2] = Color.parseColor(strArrSplit[i2]);
                        this.f13225iI1iI[i2] = Float.parseFloat(strArrSplit2[i2]);
                    }
                }
            }
            this.f13220I1L11L = typedArrayObtainStyledAttributes.getInt(3, this.f13220I1L11L);
            int i3 = typedArrayObtainStyledAttributes.getInt(6, this.f13229li11);
            this.f13229li11 = i3;
            if (i3 < 0 && i3 != -1) {
                this.f13229li11 = -1;
            }
            this.f13222ILLIi = typedArrayObtainStyledAttributes.getInt(1, this.f13222ILLIi);
            this.f13224LlIl = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, this.f13224LlIl);
            this.f28938iIilII1 = typedArrayObtainStyledAttributes.getFloat(2, this.f28938iIilII1);
            this.f28937i1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, this.f28937i1);
            typedArrayObtainStyledAttributes.recycle();
            if (this.f13220I1L11L == 1) {
                this.f13226ili11 = true;
            }
        }
    }

    public final void I1I(int i, long j) {
        int width = getWidth();
        int height = getHeight();
        this.f13230.reset();
        this.f13230.moveTo(0.0f, 0.0f);
        float f = width;
        this.f13230.lineTo(f, 0.0f);
        float f2 = height;
        this.f13230.lineTo(f, f2);
        this.f13230.lineTo(0.0f, f2);
        this.f13230.close();
        final float f3 = this.f28938iIilII1;
        if (this.f28937i1 < 0) {
            this.f28937i1 = width / 3;
        }
        final float f4 = this.f28937i1;
        ValueAnimator valueAnimator = this.f13223L11;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f13223L11.removeAllUpdateListeners();
            this.f13223L11.removeAllListeners();
        }
        float f5 = 2.0f * f4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f - f5, f + f5);
        this.f13223L11 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setRepeatCount(i);
        this.f13223L11.setInterpolator(new LinearInterpolator());
        this.f13223L11.setDuration(j);
        this.f13223L11.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.novelah.widget.丨丨
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f13852ill.ILil(f3, f4, valueAnimator2);
            }
        });
        this.f13223L11.start();
    }

    public final /* synthetic */ void ILil(float f, float f2, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f3 = fFloatValue + f2;
        this.f13227ill.setShader(new LinearGradient(fFloatValue, f * fFloatValue, f3, f * f3, this.f28936LLL, this.f13225iI1iI, Shader.TileMode.CLAMP));
        invalidate();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f13223L11;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f13223L11 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f13221IIiI.reset();
        if (this.f13224LlIl < 0) {
            this.f13224LlIl = getHeight() / 2;
        }
        this.f13228lliiI1.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.f13221IIiI;
        RectF rectF = this.f13228lliiI1;
        int i = this.f13224LlIl;
        path.addRoundRect(rectF, i, i, Path.Direction.CW);
        canvas.clipPath(this.f13221IIiI);
        canvas.drawPath(this.f13230, this.f13227ill);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f13226ili11) {
            I1I(this.f13229li11, this.f13222ILLIi);
        }
    }
}
