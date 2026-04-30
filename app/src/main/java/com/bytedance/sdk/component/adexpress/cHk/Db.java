package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Db extends ImageView {
    private float Czi;
    private boolean Db;
    private int Is;
    private int LQ;
    private float Ofk;
    private volatile boolean Rct;
    private int ax;
    private boolean cHk;
    private Movie gb;
    private AnimatedImageDrawable gq;
    private float id;
    private boolean jK;
    private long pFY;
    private boolean pn;

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void gb() {
        if (this.jK) {
            return;
        }
        setLayerType(1, null);
    }

    private void ax() {
        if (this.gb == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.pFY == 0) {
            this.pFY = jUptimeMillis;
        }
        int iDuration = this.gb.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (this.pn || Math.abs(iDuration - this.ax) >= 60) {
            this.ax = (int) ((jUptimeMillis - this.pFY) % ((long) iDuration));
        } else {
            this.ax = iDuration;
            this.Rct = true;
        }
    }

    private void pFY() {
        if (this.gb == null || this.jK || !this.Db) {
            return;
        }
        postInvalidateOnAnimation();
    }

    private void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && p005IIiI.IL1Iii.IL1Iii(drawable)) {
            AnimatedImageDrawable animatedImageDrawableIL1Iii = ILil.IL1Iii(drawable);
            this.gq = animatedImageDrawableIL1Iii;
            if (!this.Rct) {
                animatedImageDrawableIL1Iii.start();
            }
            if (!this.pn) {
                animatedImageDrawableIL1Iii.setRepeatCount(0);
            }
        }
        pFY();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.gb == null || this.jK) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (this.Rct) {
                gb(canvas);
                return;
            }
            ax();
            gb(canvas);
            pFY();
        } catch (Throwable unused) {
        }
    }

    public void setRepeatConfig(boolean z) {
        AnimatedImageDrawable animatedImageDrawable;
        this.pn = z;
        if (z) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.gq) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception unused) {
        }
    }

    public Db(Context context) {
        boolean z;
        super(context);
        if (Build.VERSION.SDK_INT >= 28) {
            z = true;
        } else {
            z = false;
        }
        this.jK = z;
        this.cHk = false;
        this.Db = true;
        this.pn = true;
        gb();
    }

    private void gb(Canvas canvas) {
        Movie movie = this.gb;
        if (movie == null) {
            return;
        }
        movie.setTime(this.ax);
        float f = this.id;
        if (f == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.gb.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f, f);
            Movie movie2 = this.gb;
            float f2 = this.Czi;
            float f3 = this.id;
            movie2.draw(canvas, f2 / f3, this.Ofk / f3);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.gb != null && !this.jK) {
            this.Czi = (getWidth() - this.LQ) / 2.0f;
            this.Ofk = (getHeight() - this.Is) / 2.0f;
        }
        if (getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Db = z2;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        Movie movie;
        float f;
        float f2;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (!this.jK && (movie = this.gb) != null) {
            int iWidth = movie.width();
            int iHeight = this.gb.height();
            if (View.MeasureSpec.getMode(i) != 0 && iWidth > (size2 = View.MeasureSpec.getSize(i))) {
                f = iWidth / size2;
            } else {
                f = 1.0f;
            }
            if (View.MeasureSpec.getMode(i2) != 0 && iHeight > (size = View.MeasureSpec.getSize(i2))) {
                f2 = iHeight / size;
            } else {
                f2 = 1.0f;
            }
            float fMax = 1.0f / Math.max(f, f2);
            this.id = fMax;
            int i3 = (int) (iWidth * fMax);
            this.LQ = i3;
            int i4 = (int) (iHeight * fMax);
            this.Is = i4;
            setMeasuredDimension(i3, i4);
        }
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.gb != null) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            this.Db = z;
            pFY();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        if (this.gb != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            this.Db = z;
            pFY();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (this.gb != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            this.Db = z;
            pFY();
        }
    }
}
