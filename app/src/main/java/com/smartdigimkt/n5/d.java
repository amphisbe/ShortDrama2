package com.smartdigimkt.n5;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.smartdigimkt.n8.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class d extends com.smartdigimkt.n5.a {
    private int e;
    private Paint f;
    private Paint g;
    private Paint h;
    private Canvas i;
    private RectF j;
    private Bitmap k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            View view = d.this.a;
            if (view == null || view.getVisibility() != 0) {
                return;
            }
            if (d.this.k == null && d.this.i == null) {
                return;
            }
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            d dVar = d.this;
            d.this.p = (int) ((dVar.c + dVar.o + (d.this.q * 2)) * fFloatValue);
            d.this.a.postInvalidate();
        }
    }

    @Override // com.smartdigimkt.n5.a
    public void b() {
        int i;
        super.b();
        if (this.a == null || (i = this.c) == 0 || this.d == 0) {
            return;
        }
        int i2 = (int) (((double) i) * 0.1d);
        try {
            this.o = i2;
            this.n = this.m - i2;
            RectF rectF = new RectF();
            this.j = rectF;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            int i3 = this.c;
            rectF.right = i3;
            int i4 = this.d;
            rectF.bottom = i4;
            this.k = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            this.i = new Canvas(this.k);
        } catch (Throwable unused) {
        }
    }

    public d(View view) {
        super(view);
        if (view == null) {
            return;
        }
        this.q = h.a(view.getContext(), 5.0f);
        this.l = h.a(view.getContext(), 24.0f);
        this.o = h.a(view.getContext(), 30.0f);
        this.e = 20;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(Color.parseColor("#cfffffff"));
        Paint paint2 = new Paint(1);
        this.g = paint2;
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Paint paint3 = new Paint(1);
        this.h = paint3;
        paint3.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f.setStrokeWidth(this.q);
        this.f.setMaskFilter(new BlurMaskFilter(this.e, BlurMaskFilter.Blur.NORMAL));
        int i = -this.q;
        this.m = i;
        this.n = i - this.o;
    }

    @Override // com.smartdigimkt.n5.a, com.smartdigimkt.m5.b
    public void a(int i, int i2) {
        if (this.c != i || this.d != i2) {
            b();
        }
        super.a(i, i2);
    }

    @Override // com.smartdigimkt.n5.a
    public ValueAnimator a() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1200L);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new a());
        return valueAnimatorOfFloat;
    }

    @Override // com.smartdigimkt.n5.a, com.smartdigimkt.m5.b
    public void a(Canvas canvas) {
        ValueAnimator valueAnimator;
        super.a(canvas);
        View view = this.a;
        if (view == null || view.getVisibility() != 0 || (valueAnimator = this.b) == null || !valueAnimator.isStarted() || this.k == null || this.i == null) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.c, this.d, null, 31);
        this.k.eraseColor(0);
        int i = this.m;
        int i2 = this.p;
        canvas.drawLine(i + i2, 0.0f, this.n + i2, this.d, this.f);
        Canvas canvas2 = this.i;
        RectF rectF = this.j;
        float f = this.l;
        canvas2.drawRoundRect(rectF, f, f, this.h);
        canvas.drawBitmap(this.k, 0.0f, 0.0f, this.g);
        canvas.restoreToCount(iSaveLayer);
    }
}
