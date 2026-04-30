package com.bytedance.adsdk.ugeno.id.gq;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.gb.Czi;
import com.bytedance.adsdk.ugeno.gb.Ofk;
import com.bytedance.adsdk.ugeno.gq;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb extends ImageView implements IAnimation, Czi {
    public static final Shader.TileMode gb = Shader.TileMode.CLAMP;
    private static final ImageView.ScaleType[] gq = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    static final /* synthetic */ boolean pFY = true;
    private Shader.TileMode BPf;
    private gq CJb;
    private ColorStateList Czi;
    private boolean Db;
    private Drawable Is;
    private boolean LQ;
    private float Ofk;
    private boolean Rct;
    private int YM;
    private ImageView.ScaleType ZMn;
    private float ax;
    private Drawable cHk;
    private Ofk eo;
    private Shader.TileMode fw;
    private ColorFilter id;
    private final float[] jK;
    private int kf;
    private boolean pn;

    private Drawable gb() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.kf;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception unused) {
                this.kf = 0;
            }
        }
        return pFY.gb(drawable);
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.kf = 0;
        this.Is = pFY.gb(bitmap);
        ax();
        super.setImageDrawable(this.Is);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.kf = 0;
        this.Is = pFY.gb(drawable);
        ax();
        super.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.id.gq.gb$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            gb = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gb[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                gb[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                gb[ImageView.ScaleType.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                gb[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                gb[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void ax() {
        gb(this.Is, this.ZMn);
    }

    private void gq() {
        Drawable drawable = this.Is;
        if (drawable == null || !this.LQ) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.Is = drawableMutate;
        if (this.Rct) {
            drawableMutate.setColorFilter(this.id);
        }
    }

    public int getBorderColor() {
        return this.Czi.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.Czi;
    }

    public float getBorderRadius() {
        return this.eo.gb();
    }

    public float getBorderWidth() {
        return this.Ofk;
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f : this.jK) {
            fMax = Math.max(f, fMax);
        }
        return fMax;
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation, com.bytedance.adsdk.ugeno.gb.Czi
    public float getRipple() {
        return this.ax;
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getRubIn() {
        return this.eo.getRubIn();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.ZMn;
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getShine() {
        return this.eo.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getStretch() {
        return this.eo.getStretch();
    }

    public Shader.TileMode getTileModeX() {
        return this.fw;
    }

    public Shader.TileMode getTileModeY() {
        return this.BPf;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gq gqVar = this.CJb;
        if (gqVar != null) {
            gqVar.gb(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        gq gqVar = this.CJb;
        if (gqVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] iArrGb = gqVar.gb(i, i2);
            super.onMeasure(iArrGb[0], iArrGb[1]);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.cHk = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.cHk = drawable;
        gb(true);
        super.setBackgroundDrawable(this.cHk);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.YM != i) {
            this.YM = i;
            Drawable drawablePFY = pFY();
            this.cHk = drawablePFY;
            setBackgroundDrawable(drawablePFY);
        }
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.Czi.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        this.Czi = colorStateList;
        ax();
        gb(false);
        if (this.Ofk > 0.0f) {
            invalidate();
        }
    }

    public void setBorderRadius(float f) {
        Ofk ofk = this.eo;
        if (ofk != null) {
            ofk.gb(f);
        }
    }

    public void setBorderWidth(float f) {
        if (this.Ofk == f) {
            return;
        }
        this.Ofk = f;
        ax();
        gb(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.id != colorFilter) {
            this.id = colorFilter;
            this.Rct = true;
            this.LQ = true;
            gq();
            invalidate();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (this.kf != i) {
            this.kf = i;
            this.Is = gb();
            ax();
            super.setImageDrawable(this.Is);
        }
    }

    public void setOval(boolean z) {
        this.Db = z;
        ax();
        gb(false);
        invalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f) {
        this.ax = f;
        Ofk ofk = this.eo;
        if (ofk != null) {
            ofk.pFY(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        Ofk ofk = this.eo;
        if (ofk != null) {
            ofk.jK(f);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!pFY && scaleType == null) {
            throw new AssertionError();
        }
        if (this.ZMn != scaleType) {
            this.ZMn = scaleType;
            int i = AnonymousClass1.gb[scaleType.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                super.setScaleType(scaleType);
            } else {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            ax();
            gb(false);
            invalidate();
        }
    }

    public void setShine(float f) {
        Ofk ofk = this.eo;
        if (ofk != null) {
            ofk.ax(f);
        }
    }

    public void setStretch(float f) {
        Ofk ofk = this.eo;
        if (ofk != null) {
            ofk.gq(f);
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.fw == tileMode) {
            return;
        }
        this.fw = tileMode;
        ax();
        gb(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.BPf == tileMode) {
            return;
        }
        this.BPf = tileMode;
        ax();
        gb(false);
        invalidate();
    }

    public gb(Context context) {
        super(context);
        this.jK = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.Czi = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.Ofk = 0.0f;
        this.id = null;
        this.LQ = false;
        this.Rct = false;
        this.Db = false;
        this.pn = false;
        Shader.TileMode tileMode = gb;
        this.fw = tileMode;
        this.BPf = tileMode;
        this.eo = new Ofk(this);
    }

    private Drawable pFY() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.YM;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception unused) {
                this.YM = 0;
            }
        }
        return pFY.gb(drawable);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        gq gqVar = this.CJb;
        if (gqVar != null) {
            gqVar.pFY(canvas);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        gq gqVar = this.CJb;
        if (gqVar != null) {
            gqVar.Czi();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gq gqVar = this.CJb;
        if (gqVar != null) {
            gqVar.Ofk();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        gq gqVar = this.CJb;
        if (gqVar != null) {
            gqVar.gb(canvas, this);
            this.CJb.gb(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gq gqVar = this.CJb;
        if (gqVar != null) {
            gqVar.pFY(i, i2, i3, i3);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setCornerRadius(float f) {
        gb(f, f, f, f);
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        gb(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    private void gb(boolean z) {
        if (this.pn) {
            if (z) {
                this.cHk = pFY.gb(this.cHk);
            }
            gb(this.cHk, ImageView.ScaleType.FIT_XY);
        }
    }

    private void gb(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof pFY) {
            pFY pfy = (pFY) drawable;
            pfy.gb(scaleType).gb(this.Ofk).gb(this.Czi).gb(this.Db).gb(this.fw).pFY(this.BPf);
            float[] fArr = this.jK;
            if (fArr != null) {
                pfy.gb(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            gq();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                gb(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    public void gb(float f, float f2, float f3, float f4) {
        float[] fArr = this.jK;
        if (fArr[0] == f && fArr[1] == f2 && fArr[2] == f4 && fArr[3] == f3) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f2;
        fArr[3] = f3;
        fArr[2] = f4;
        ax();
        gb(false);
        invalidate();
    }

    public void gb(gq gqVar) {
        this.CJb = gqVar;
    }
}
