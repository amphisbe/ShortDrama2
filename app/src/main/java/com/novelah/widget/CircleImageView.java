package com.novelah.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.novelah.storyon.R$styleable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class CircleImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static final ImageView.ScaleType f28923I1 = ImageView.ScaleType.CENTER_INSIDE;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static final Bitmap.Config f13133i11i = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f13134I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Paint f13135IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Bitmap f13136ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f13137I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Matrix f13138L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public float f13139LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f28924LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Paint f13140LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f13141LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f28925i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public ColorFilter f28926iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f13142iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f28927iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean f13143iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean f13144iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public float f13145ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RectF f13146ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final Paint f13147lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public BitmapShader f13148li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RectF f13149;

    public class IL1Iii extends ViewOutlineProvider {
        public IL1Iii() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Rect rect = new Rect();
            CircleImageView.this.f13149.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }

    public CircleImageView(Context context) {
        super(context);
        this.f13146ill = new RectF();
        this.f13149 = new RectF();
        this.f13138L11 = new Matrix();
        this.f13140LlIl = new Paint();
        this.f13135IIiI = new Paint();
        this.f13147lliiI1 = new Paint();
        this.f28924LLL = ViewCompat.MEASURED_STATE_MASK;
        this.f13142iI1iI = 0;
        this.f13134I1L11L = 0;
        init();
    }

    public final Bitmap getBitmapFromDrawable(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, f13133i11i) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f13133i11i);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void I1I() {
        int i;
        if (!this.f13141LlLiLL) {
            this.f13137I = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        Bitmap bitmap = this.f13136ILLIi;
        if (bitmap == null || bitmap.isRecycled()) {
            invalidate();
            return;
        }
        Bitmap bitmap2 = this.f13136ILLIi;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f13148li11 = new BitmapShader(bitmap2, tileMode, tileMode);
        this.f13140LlIl.setAntiAlias(true);
        this.f13140LlIl.setShader(this.f13148li11);
        this.f13135IIiI.setStyle(Paint.Style.STROKE);
        this.f13135IIiI.setAntiAlias(true);
        this.f13135IIiI.setColor(this.f28924LLL);
        this.f13135IIiI.setStrokeWidth(this.f13142iI1iI);
        this.f13147lliiI1.setStyle(Paint.Style.FILL);
        this.f13147lliiI1.setAntiAlias(true);
        this.f13147lliiI1.setColor(this.f13134I1L11L);
        this.f28925i1 = this.f13136ILLIi.getHeight();
        this.f28927iIilII1 = this.f13136ILLIi.getWidth();
        this.f13149.set(calculateBounds());
        this.f13139LIl = Math.min((this.f13149.height() - this.f13142iI1iI) / 2.0f, (this.f13149.width() - this.f13142iI1iI) / 2.0f);
        this.f13146ill.set(this.f13149);
        if (!this.f13144iiIIi11 && (i = this.f13142iI1iI) > 0) {
            this.f13146ill.inset(i - 1.0f, i - 1.0f);
        }
        this.f13145ili11 = Math.min(this.f13146ill.height() / 2.0f, this.f13146ill.width() / 2.0f);
        ILil();
        updateShaderMatrix();
        invalidate();
    }

    private void init() {
        super.setScaleType(f28923I1);
        this.f13141LlLiLL = true;
        setOutlineProvider(new IL1Iii());
        if (this.f13137I) {
            I1I();
            this.f13137I = false;
        }
    }

    public final void ILil() {
        Paint paint = this.f13140LlIl;
        if (paint != null) {
            paint.setColorFilter(this.f28926iI);
        }
    }

    public int getBorderColor() {
        return this.f28924LLL;
    }

    public int getBorderWidth() {
        return this.f13142iI1iI;
    }

    public int getCircleBackgroundColor() {
        return this.f13134I1L11L;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f28926iI;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f28923I1;
    }

    public final void initializeBitmap() {
        if (this.f13143iILilI) {
            this.f13136ILLIi = null;
        } else {
            this.f13136ILLIi = getBitmapFromDrawable(getDrawable());
        }
        I1I();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f13143iILilI) {
            try {
                super.onDraw(canvas);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        Bitmap bitmap = this.f13136ILLIi;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (this.f13134I1L11L != 0) {
            canvas.drawCircle(this.f13146ill.centerX(), this.f13146ill.centerY(), this.f13145ili11, this.f13147lliiI1);
        }
        canvas.drawCircle(this.f13146ill.centerX(), this.f13146ill.centerY(), this.f13145ili11, this.f13140LlIl);
        if (this.f13142iI1iI > 0) {
            canvas.drawCircle(this.f13149.centerX(), this.f13149.centerY(), this.f13139LIl, this.f13135IIiI);
        }
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (z) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(@ColorInt int i) {
        if (i == this.f28924LLL) {
            return;
        }
        this.f28924LLL = i;
        this.f13135IIiI.setColor(i);
        invalidate();
    }

    public void setBorderOverlay(boolean z) {
        if (z == this.f13144iiIIi11) {
            return;
        }
        this.f13144iiIIi11 = z;
        I1I();
    }

    public void setBorderWidth(int i) {
        if (i == this.f13142iI1iI) {
            return;
        }
        this.f13142iI1iI = i;
        I1I();
    }

    public void setCircleBackgroundColor(@ColorInt int i) {
        if (i == this.f13134I1L11L) {
            return;
        }
        this.f13134I1L11L = i;
        this.f13147lliiI1.setColor(i);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.f28926iI) {
            return;
        }
        this.f28926iI = colorFilter;
        ILil();
        invalidate();
    }

    public void setDisableCircularTransformation(boolean z) {
        if (this.f13143iILilI == z) {
            return;
        }
        this.f13143iILilI = z;
        initializeBitmap();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != f28923I1) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public final void updateShaderMatrix() {
        float fWidth;
        float fHeight;
        this.f13138L11.set(null);
        float fWidth2 = 0.0f;
        if (this.f28927iIilII1 * this.f13146ill.height() > this.f13146ill.width() * this.f28925i1) {
            fWidth = this.f13146ill.height() / this.f28925i1;
            fHeight = 0.0f;
            fWidth2 = (this.f13146ill.width() - (this.f28927iIilII1 * fWidth)) * 0.5f;
        } else {
            fWidth = this.f13146ill.width() / this.f28927iIilII1;
            fHeight = (this.f13146ill.height() - (this.f28925i1 * fWidth)) * 0.5f;
        }
        this.f13138L11.setScale(fWidth, fWidth);
        Matrix matrix = this.f13138L11;
        RectF rectF = this.f13146ill;
        matrix.postTranslate(((int) (fWidth2 + 0.5f)) + rectF.left, ((int) (fHeight + 0.5f)) + rectF.top);
        this.f13148li11.setLocalMatrix(this.f13138L11);
    }

    public final RectF calculateBounds() {
        int iMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((r0 - iMin) / 2.0f);
        float paddingTop = getPaddingTop() + ((r1 - iMin) / 2.0f);
        float f = iMin;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
    }

    @Deprecated
    public int getFillColor() {
        return getCircleBackgroundColor();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        I1I();
    }

    @Deprecated
    public void setBorderColorResource(@ColorRes int i) {
        setBorderColor(getContext().getResources().getColor(i));
    }

    public void setCircleBackgroundColorResource(@ColorRes int i) {
        setCircleBackgroundColor(getContext().getResources().getColor(i));
    }

    @Deprecated
    public void setFillColor(@ColorInt int i) {
        setCircleBackgroundColor(i);
    }

    @Deprecated
    public void setFillColorResource(@ColorRes int i) {
        setCircleBackgroundColorResource(i);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        initializeBitmap();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        initializeBitmap();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        super.setImageResource(i);
        initializeBitmap();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        initializeBitmap();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        I1I();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        I1I();
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13146ill = new RectF();
        this.f13149 = new RectF();
        this.f13138L11 = new Matrix();
        this.f13140LlIl = new Paint();
        this.f13135IIiI = new Paint();
        this.f13147lliiI1 = new Paint();
        this.f28924LLL = ViewCompat.MEASURED_STATE_MASK;
        this.f13142iI1iI = 0;
        this.f13134I1L11L = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CircleImageView, i, 0);
        this.f13142iI1iI = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f28924LLL = typedArrayObtainStyledAttributes.getColor(0, ViewCompat.MEASURED_STATE_MASK);
        this.f13144iiIIi11 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f13134I1L11L = typedArrayObtainStyledAttributes.getColor(3, 0);
        } else if (typedArrayObtainStyledAttributes.hasValue(4)) {
            this.f13134I1L11L = typedArrayObtainStyledAttributes.getColor(4, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        init();
    }
}
