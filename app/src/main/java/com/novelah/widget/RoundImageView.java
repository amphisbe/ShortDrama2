package com.novelah.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$styleable;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class RoundImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Paint f13285I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float f13286IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Paint f13287ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public Bitmap f13288I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f13289L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public RectF f13290LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f28947LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f13291LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f13292LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public BitmapShader f28948i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public Path f28949iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f13293iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public Matrix f28950iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public float f13294iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f13295ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13296ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f13297lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public float f13298li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f13299;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public final int IL1Iii(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void init() {
        this.f28949iI = new Path();
        this.f28950iIilII1 = new Matrix();
        this.f13285I1L11L = new Paint(1);
        Paint paint = new Paint(1);
        this.f13287ILLIi = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public final Bitmap ILil(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public RoundImageView Ilil(int i) {
        if (this.f13296ill != i) {
            if (i != 0 && i != 1 && i != 2) {
                i = 2;
            }
            this.f13296ill = i;
            requestLayout();
        }
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m8598IL() {
        this.f28949iI.reset();
        float f = this.f13286IIiI;
        if (f == 0.0f && this.f28947LLL == 0.0f && this.f13297lliiI1 == 0.0f && this.f13293iI1iI == 0.0f) {
            float[] fArr = new float[8];
            Arrays.fill(fArr, this.f13291LlIl);
            this.f28949iI.addRoundRect(this.f13290LIl, fArr, Path.Direction.CW);
        } else {
            Path path = this.f28949iI;
            RectF rectF = this.f13290LIl;
            float f2 = this.f13297lliiI1;
            float f3 = this.f13293iI1iI;
            float f4 = this.f28947LLL;
            path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8599iILLL1(boolean z) {
        this.f13292LlLiLL = z;
        invalidate();
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13294iiIIi11 = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundImageView, i, 0);
        this.f13296ill = typedArrayObtainStyledAttributes.getInt(9, 1);
        this.f13299 = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.f13289L11 = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.f13291LlIl = typedArrayObtainStyledAttributes.getDimension(2, IL1Iii(10));
        this.f13286IIiI = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.f28947LLL = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.f13297lliiI1 = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        this.f13293iI1iI = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f13292LlLiLL = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.f13294iiIIi11 = typedArrayObtainStyledAttributes.getFloat(7, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    public RoundImageView I1I(int i) {
        this.f13291LlIl = IL1Iii(i);
        invalidate();
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m8600lLi1LL() {
        Bitmap bitmapILil;
        Drawable drawable = getDrawable();
        if (drawable == null || (bitmapILil = ILil(drawable)) == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f28948i1 = new BitmapShader(bitmapILil, tileMode, tileMode);
        this.f28950iIilII1.reset();
        if (this.f13296ill == 0) {
            float fMin = (this.f13295ili11 * 1.0f) / Math.min(bitmapILil.getWidth(), bitmapILil.getHeight());
            this.f28950iIilII1.preScale(fMin, fMin);
            this.f28950iIilII1.postTranslate(-(((bitmapILil.getWidth() * fMin) - this.f13295ili11) / 2.0f), -(((bitmapILil.getHeight() * fMin) - this.f13295ili11) / 2.0f));
        } else {
            float fMax = Math.max((getWidth() * 1.0f) / bitmapILil.getWidth(), (getHeight() * 1.0f) / bitmapILil.getHeight());
            this.f28950iIilII1.preScale(fMax, fMax);
            this.f28950iIilII1.postTranslate(-(((bitmapILil.getWidth() * fMax) - getWidth()) / 2.0f), -(((bitmapILil.getHeight() * fMax) - getHeight()) / 2.0f));
        }
        this.f28948i1.setLocalMatrix(this.f28950iIilII1);
        this.f13285I1L11L.setShader(this.f28948i1);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            if (!(drawable instanceof BitmapDrawable) || !((BitmapDrawable) drawable).getBitmap().isRecycled()) {
                m8600lLi1LL();
                this.f13287ILLIi.setColor(this.f13299);
                this.f13287ILLIi.setStrokeWidth(this.f13289L11);
                int i = this.f13296ill;
                if (i != 0) {
                    if (i != 2) {
                        m8598IL();
                        canvas.drawPath(this.f28949iI, this.f13285I1L11L);
                        canvas.drawPath(this.f28949iI, this.f13287ILLIi);
                    } else {
                        canvas.drawOval(this.f13290LIl, this.f13285I1L11L);
                        canvas.drawOval(this.f13290LIl, this.f13287ILLIi);
                    }
                } else {
                    float f = this.f13298li11;
                    float f2 = (this.f13289L11 / 2.0f) + f;
                    canvas.drawCircle(f2, f2, f, this.f13285I1L11L);
                    canvas.drawCircle(f2, f2, this.f13298li11, this.f13287ILLIi);
                }
                if (this.f13292LlLiLL) {
                    if (this.f13288I == null) {
                        this.f13288I = BitmapFactory.decodeResource(getResources(), R$drawable.icon_exclusive);
                    }
                    Matrix matrix = new Matrix();
                    float f3 = this.f13294iiIIi11;
                    matrix.postScale(f3, f3);
                    Bitmap bitmap = this.f13288I;
                    canvas.drawBitmap(Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.f13288I.getHeight(), matrix, true), 0.0f, 0.0f, this.f13285I1L11L);
                }
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f13296ill == 0) {
            int iMin = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            this.f13295ili11 = iMin;
            this.f13298li11 = (iMin / 2.0f) - (this.f13289L11 / 2.0f);
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.f13296ill;
        if (i5 != 1 && i5 != 2) {
            return;
        }
        float f = this.f13289L11;
        this.f13290LIl = new RectF(f / 2.0f, f / 2.0f, i - (f / 2.0f), i2 - (f / 2.0f));
    }
}
