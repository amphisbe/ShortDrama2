package com.bytedance.adsdk.ugeno.id.gq;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import java.util.HashSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY extends Drawable {
    private ColorStateList BPf;
    private ImageView.ScaleType CJb;
    private final int Czi;
    private Shader.TileMode Db;
    private final RectF Is;
    private final Matrix LQ;
    private final RectF Ofk;
    private Shader.TileMode Rct;
    private final boolean[] YM;
    private boolean ZMn;
    private final RectF ax;
    private final int cHk;
    private float fw;
    private final Bitmap gq;
    private final Paint id;
    private final Paint jK;
    private float kf;
    private boolean pn;
    private final RectF gb = new RectF();
    private final RectF pFY = new RectF();

    public static pFY gb(Bitmap bitmap) {
        if (bitmap != null) {
            return new pFY(bitmap);
        }
        return null;
    }

    public static Bitmap pFY(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.id.gq.pFY$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            gb = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gb[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                gb[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                gb[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                gb[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                gb[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static Drawable gb(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof pFY) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && p005IIiI.IL1Iii.IL1Iii(drawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), gb(layerDrawable.getDrawable(i)));
                }
                return layerDrawable;
            }
        }
        Bitmap bitmapPFY = pFY(drawable);
        return bitmapPFY != null ? new pFY(bitmapPFY) : drawable;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.pn) {
            BitmapShader bitmapShader = new BitmapShader(this.gq, this.Rct, this.Db);
            Shader.TileMode tileMode = this.Rct;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.Db == tileMode2) {
                bitmapShader.setLocalMatrix(this.LQ);
            }
            this.jK.setShader(bitmapShader);
            this.pn = false;
        }
        if (this.ZMn) {
            if (this.fw <= 0.0f) {
                canvas.drawOval(this.pFY, this.jK);
                return;
            } else {
                canvas.drawOval(this.pFY, this.jK);
                canvas.drawOval(this.Ofk, this.id);
                return;
            }
        }
        if (!gb(this.YM)) {
            canvas.drawRect(this.pFY, this.jK);
            if (this.fw > 0.0f) {
                canvas.drawRect(this.Ofk, this.id);
                return;
            }
            return;
        }
        float f = this.kf;
        if (this.fw <= 0.0f) {
            canvas.drawRoundRect(this.pFY, f, f, this.jK);
            gb(canvas);
        } else {
            canvas.drawRoundRect(this.pFY, f, f, this.jK);
            canvas.drawRoundRect(this.Ofk, f, f, this.id);
            gb(canvas);
            pFY(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.jK.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.jK.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.Czi;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.cHk;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.BPf.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.BPf.getColorForState(iArr, 0);
        if (this.id.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.id.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.jK.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.jK.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.jK.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.jK.setFilterBitmap(z);
        invalidateSelf();
    }

    public pFY(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.ax = rectF;
        this.Ofk = new RectF();
        this.LQ = new Matrix();
        this.Is = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.Rct = tileMode;
        this.Db = tileMode;
        this.pn = true;
        this.kf = 0.0f;
        this.YM = new boolean[]{true, true, true, true};
        this.ZMn = false;
        this.fw = 0.0f;
        this.BPf = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.CJb = ImageView.ScaleType.FIT_CENTER;
        this.gq = bitmap;
        int width = bitmap.getWidth();
        this.cHk = width;
        int height = bitmap.getHeight();
        this.Czi = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.jK = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.id = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.BPf.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        paint2.setStrokeWidth(this.fw);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.gb.set(rect);
        gb();
    }

    private void pFY(Canvas canvas) {
        float f;
        float f2;
        if (pFY(this.YM) || this.kf == 0.0f) {
            return;
        }
        RectF rectF = this.pFY;
        float f3 = rectF.left;
        float f4 = rectF.top;
        float fWidth = rectF.width() + f3;
        float fHeight = f4 + this.pFY.height();
        float f5 = this.kf;
        float f6 = this.fw / 2.0f;
        if (this.YM[0]) {
            f = f4;
        } else {
            f = f4;
            canvas.drawLine(f3 - f6, f4, f3 + f5, f, this.id);
            canvas.drawLine(f3, f - f6, f3, f + f5, this.id);
        }
        if (!this.YM[1]) {
            float f7 = f;
            canvas.drawLine((fWidth - f5) - f6, f7, fWidth, f, this.id);
            canvas.drawLine(fWidth, f7 - f6, fWidth, f7 + f5, this.id);
            fWidth = fWidth;
        }
        if (this.YM[2]) {
            f2 = fHeight;
        } else {
            canvas.drawLine((fWidth - f5) - f6, fHeight, fWidth + f6, fHeight, this.id);
            float f8 = fWidth;
            canvas.drawLine(f8, fHeight - f5, fWidth, fHeight, this.id);
            f2 = fHeight;
        }
        if (this.YM[3]) {
            return;
        }
        canvas.drawLine(f3 - f6, f2, f3 + f5, f2, this.id);
        canvas.drawLine(f3, f2 - f5, f3, f2, this.id);
    }

    private void gb() {
        float fWidth;
        float fHeight;
        int i = AnonymousClass1.gb[this.CJb.ordinal()];
        if (i == 1) {
            this.Ofk.set(this.gb);
            RectF rectF = this.Ofk;
            float f = this.fw;
            rectF.inset(f / 2.0f, f / 2.0f);
            this.LQ.reset();
            this.LQ.setTranslate((int) (((this.Ofk.width() - this.cHk) * 0.5f) + 0.5f), (int) (((this.Ofk.height() - this.Czi) * 0.5f) + 0.5f));
        } else if (i == 2) {
            this.Ofk.set(this.gb);
            RectF rectF2 = this.Ofk;
            float f2 = this.fw;
            rectF2.inset(f2 / 2.0f, f2 / 2.0f);
            this.LQ.reset();
            float fWidth2 = 0.0f;
            if (this.cHk * this.Ofk.height() > this.Ofk.width() * this.Czi) {
                fWidth = this.Ofk.height() / this.Czi;
                fHeight = 0.0f;
                fWidth2 = (this.Ofk.width() - (this.cHk * fWidth)) * 0.5f;
            } else {
                fWidth = this.Ofk.width() / this.cHk;
                fHeight = (this.Ofk.height() - (this.Czi * fWidth)) * 0.5f;
            }
            this.LQ.setScale(fWidth, fWidth);
            Matrix matrix = this.LQ;
            float f3 = this.fw;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + (f3 / 2.0f), ((int) (fHeight + 0.5f)) + (f3 / 2.0f));
        } else if (i == 3) {
            this.LQ.reset();
            float fMin = (((float) this.cHk) > this.gb.width() || ((float) this.Czi) > this.gb.height()) ? Math.min(this.gb.width() / this.cHk, this.gb.height() / this.Czi) : 1.0f;
            float fWidth3 = (int) (((this.gb.width() - (this.cHk * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.gb.height() - (this.Czi * fMin)) * 0.5f) + 0.5f);
            this.LQ.setScale(fMin, fMin);
            this.LQ.postTranslate(fWidth3, fHeight2);
            this.Ofk.set(this.ax);
            this.LQ.mapRect(this.Ofk);
            RectF rectF3 = this.Ofk;
            float f4 = this.fw;
            rectF3.inset(f4 / 2.0f, f4 / 2.0f);
            this.LQ.setRectToRect(this.ax, this.Ofk, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.Ofk.set(this.ax);
            this.LQ.setRectToRect(this.ax, this.gb, Matrix.ScaleToFit.END);
            this.LQ.mapRect(this.Ofk);
            RectF rectF4 = this.Ofk;
            float f5 = this.fw;
            rectF4.inset(f5 / 2.0f, f5 / 2.0f);
            this.LQ.setRectToRect(this.ax, this.Ofk, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.Ofk.set(this.ax);
            this.LQ.setRectToRect(this.ax, this.gb, Matrix.ScaleToFit.START);
            this.LQ.mapRect(this.Ofk);
            RectF rectF5 = this.Ofk;
            float f6 = this.fw;
            rectF5.inset(f6 / 2.0f, f6 / 2.0f);
            this.LQ.setRectToRect(this.ax, this.Ofk, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.Ofk.set(this.ax);
            this.LQ.setRectToRect(this.ax, this.gb, Matrix.ScaleToFit.CENTER);
            this.LQ.mapRect(this.Ofk);
            RectF rectF6 = this.Ofk;
            float f7 = this.fw;
            rectF6.inset(f7 / 2.0f, f7 / 2.0f);
            this.LQ.setRectToRect(this.ax, this.Ofk, Matrix.ScaleToFit.FILL);
        } else {
            this.Ofk.set(this.gb);
            RectF rectF7 = this.Ofk;
            float f8 = this.fw;
            rectF7.inset(f8 / 2.0f, f8 / 2.0f);
            this.LQ.reset();
            this.LQ.setRectToRect(this.ax, this.Ofk, Matrix.ScaleToFit.FILL);
        }
        this.pFY.set(this.Ofk);
        this.pn = true;
    }

    public pFY pFY(Shader.TileMode tileMode) {
        if (this.Db != tileMode) {
            this.Db = tileMode;
            this.pn = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean pFY(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }

    private void gb(Canvas canvas) {
        if (pFY(this.YM) || this.kf == 0.0f) {
            return;
        }
        RectF rectF = this.pFY;
        float f = rectF.left;
        float f2 = rectF.top;
        float fWidth = rectF.width() + f;
        float fHeight = this.pFY.height() + f2;
        float f3 = this.kf;
        if (!this.YM[0]) {
            this.Is.set(f, f2, f + f3, f2 + f3);
            canvas.drawRect(this.Is, this.jK);
        }
        if (!this.YM[1]) {
            this.Is.set(fWidth - f3, f2, fWidth, f3);
            canvas.drawRect(this.Is, this.jK);
        }
        if (!this.YM[2]) {
            this.Is.set(fWidth - f3, fHeight - f3, fWidth, fHeight);
            canvas.drawRect(this.Is, this.jK);
        }
        if (this.YM[3]) {
            return;
        }
        this.Is.set(f, fHeight - f3, f3 + f, fHeight);
        canvas.drawRect(this.Is, this.jK);
    }

    public pFY gb(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue) && fFloatValue >= 0.0f) {
                    this.kf = fFloatValue;
                } else {
                    throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(fFloatValue)));
                }
            } else {
                this.kf = 0.0f;
            }
            boolean[] zArr = this.YM;
            zArr[0] = f > 0.0f;
            zArr[1] = f2 > 0.0f;
            zArr[2] = f3 > 0.0f;
            zArr[3] = f4 > 0.0f;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public pFY gb(float f) {
        this.fw = f;
        this.id.setStrokeWidth(f);
        return this;
    }

    public pFY gb(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.BPf = colorStateList;
        this.id.setColor(colorStateList.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        return this;
    }

    public pFY gb(boolean z) {
        this.ZMn = z;
        return this;
    }

    public pFY gb(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.CJb != scaleType) {
            this.CJb = scaleType;
            gb();
        }
        return this;
    }

    public pFY gb(Shader.TileMode tileMode) {
        if (this.Rct != tileMode) {
            this.Rct = tileMode;
            this.pn = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean gb(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }
}
