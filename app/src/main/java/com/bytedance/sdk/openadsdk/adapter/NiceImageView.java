package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.jK.gq;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class NiceImageView extends gq {
    private final float[] BPf;
    private RectF CJb;
    private int Czi;
    private int Db;
    private final Paint ED;
    private int Is;
    private int LQ;
    private int Ofk;
    private int Rct;
    private Path Wm;
    private int YM;
    private float ZMn;
    private boolean ax;
    private final Path bwT;
    private int cHk;
    private final RectF eo;
    private final float[] fw;
    private final Context gb;
    private int gq;
    private int id;
    private int jK;
    private int kf;
    private boolean pFY;
    private final Xfermode pn;

    public NiceImageView(Context context) {
        this(context, null);
    }

    private void gb(Canvas canvas) {
        if (!this.pFY) {
            int i = this.gq;
            if (i > 0) {
                gb(canvas, i, this.jK, this.eo, this.fw);
                return;
            }
            return;
        }
        int i2 = this.gq;
        if (i2 > 0) {
            gb(canvas, i2, this.jK, this.ZMn - (i2 / 2.0f));
        }
        int i3 = this.cHk;
        if (i3 > 0) {
            gb(canvas, i3, this.Czi, (this.ZMn - this.gq) - (i3 / 2.0f));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.gq, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.gq, android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void ax() {
        if (this.pFY) {
            return;
        }
        int i = 0;
        if (this.Ofk <= 0) {
            float[] fArr = this.fw;
            int i2 = this.id;
            float f = i2;
            fArr[1] = f;
            fArr[0] = f;
            int i3 = this.LQ;
            float f2 = i3;
            fArr[3] = f2;
            fArr[2] = f2;
            int i4 = this.Rct;
            float f3 = i4;
            fArr[5] = f3;
            fArr[4] = f3;
            int i5 = this.Is;
            float f4 = i5;
            fArr[7] = f4;
            fArr[6] = f4;
            float[] fArr2 = this.BPf;
            int i6 = this.gq;
            float f5 = i2 - (i6 / 2.0f);
            fArr2[1] = f5;
            fArr2[0] = f5;
            float f6 = i3 - (i6 / 2.0f);
            fArr2[3] = f6;
            fArr2[2] = f6;
            float f7 = i4 - (i6 / 2.0f);
            fArr2[5] = f7;
            fArr2[4] = f7;
            float f8 = i5 - (i6 / 2.0f);
            fArr2[7] = f8;
            fArr2[6] = f8;
            return;
        }
        while (true) {
            float[] fArr3 = this.fw;
            if (i >= fArr3.length) {
                return;
            }
            int i7 = this.Ofk;
            fArr3[i] = i7;
            this.BPf[i] = i7 - (this.gq / 2.0f);
            i++;
        }
    }

    private void gq() {
        if (this.pFY) {
            return;
        }
        this.cHk = 0;
    }

    private void pFY() {
        if (!this.pFY) {
            this.CJb.set(0.0f, 0.0f, this.kf, this.YM);
            if (this.ax) {
                this.CJb = this.eo;
                return;
            }
            return;
        }
        float fMin = Math.min(this.kf, this.YM) / 2.0f;
        this.ZMn = fMin;
        RectF rectF = this.CJb;
        int i = this.kf;
        int i2 = this.YM;
        rectF.set((i / 2.0f) - fMin, (i2 / 2.0f) - fMin, (i / 2.0f) + fMin, (i2 / 2.0f) + fMin);
    }

    public void isCircle(boolean z) {
        this.pFY = z;
        gq();
        pFY();
        invalidate();
    }

    public void isCoverSrc(boolean z) {
        this.ax = z;
        pFY();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.saveLayer(this.CJb, null, 31);
        if (!this.ax) {
            int i = this.kf;
            int i2 = this.gq;
            int i3 = this.cHk;
            int i4 = this.YM;
            canvas.scale((((i - (i2 * 2)) - (i3 * 2)) * 1.0f) / i, (((i4 - (i2 * 2)) - (i3 * 2)) * 1.0f) / i4, i / 2.0f, i4 / 2.0f);
        }
        super.onDraw(canvas);
        this.ED.reset();
        this.bwT.reset();
        if (this.pFY) {
            this.bwT.addCircle(this.kf / 2.0f, this.YM / 2.0f, this.ZMn, Path.Direction.CCW);
        } else {
            this.bwT.addRoundRect(this.CJb, this.BPf, Path.Direction.CCW);
        }
        this.ED.setAntiAlias(true);
        this.ED.setStyle(Paint.Style.FILL);
        this.ED.setXfermode(this.pn);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.bwT, this.ED);
        } else {
            this.Wm.addRect(this.CJb, Path.Direction.CCW);
            this.Wm.op(this.bwT, Path.Op.DIFFERENCE);
            canvas.drawPath(this.Wm, this.ED);
        }
        this.ED.setXfermode(null);
        int i5 = this.Db;
        if (i5 != 0) {
            this.ED.setColor(i5);
            canvas.drawPath(this.bwT, this.ED);
        }
        canvas.restore();
        gb(canvas);
    }

    public void setBorderColor(@ColorInt int i) {
        this.jK = i;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.gq = Lb.pFY(this.gb, i);
        gb(false);
    }

    public void setCornerBottomLeftRadius(int i) {
        this.Is = Lb.pFY(this.gb, i);
        gb(true);
    }

    public void setCornerBottomRightRadius(int i) {
        this.Rct = Lb.pFY(this.gb, i);
        gb(true);
    }

    public void setCornerRadius(int i) {
        this.Ofk = Lb.pFY(this.gb, i);
        gb(false);
    }

    public void setCornerTopLeftRadius(int i) {
        this.id = Lb.pFY(this.gb, i);
        gb(true);
    }

    public void setCornerTopRightRadius(int i) {
        this.LQ = Lb.pFY(this.gb, i);
        gb(true);
    }

    public void setInnerBorderColor(@ColorInt int i) {
        this.Czi = i;
        invalidate();
    }

    public void setInnerBorderWidth(int i) {
        this.cHk = Lb.pFY(this.gb, i);
        gq();
        invalidate();
    }

    public void setMaskColor(@ColorInt int i) {
        this.Db = i;
        invalidate();
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.jK = -1;
        this.Czi = -1;
        this.gb = context;
        this.Ofk = Lb.pFY(context, 10.0f);
        this.fw = new float[8];
        this.BPf = new float[8];
        this.eo = new RectF();
        this.CJb = new RectF();
        this.ED = new Paint();
        this.bwT = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.pn = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.pn = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.Wm = new Path();
        }
        ax();
        gq();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.kf = i;
        this.YM = i2;
        gb();
        pFY();
    }

    private void gb(Canvas canvas, int i, int i2, float f) {
        gb(i, i2);
        this.bwT.addCircle(this.kf / 2.0f, this.YM / 2.0f, f, Path.Direction.CCW);
        canvas.drawPath(this.bwT, this.ED);
    }

    private void gb(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        gb(i, i2);
        this.bwT.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.bwT, this.ED);
    }

    private void gb(int i, int i2) {
        this.bwT.reset();
        this.ED.setStrokeWidth(i);
        this.ED.setColor(i2);
        this.ED.setStyle(Paint.Style.STROKE);
    }

    private void gb() {
        if (this.pFY) {
            return;
        }
        RectF rectF = this.eo;
        int i = this.gq;
        rectF.set(i / 2.0f, i / 2.0f, this.kf - (i / 2.0f), this.YM - (i / 2.0f));
    }

    private void gb(boolean z) {
        if (z) {
            this.Ofk = 0;
        }
        ax();
        gb();
        invalidate();
    }
}
