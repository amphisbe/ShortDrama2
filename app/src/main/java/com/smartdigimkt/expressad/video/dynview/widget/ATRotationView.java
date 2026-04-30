package com.smartdigimkt.expressad.video.dynview.widget;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ATRotationView extends FrameLayout {
    private Camera e0;
    private Matrix f0;
    private int g0;
    private int h0;
    private int i0;
    private int j0;
    private int k0;
    private int l0;
    private int m0;
    private int n0;
    private float o0;
    private float p0;
    private boolean q0;
    private boolean r0;
    private boolean s0;
    Runnable t0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ATRotationView.this.b();
        }
    }

    public ATRotationView(Context context) {
        super(context);
        this.i0 = 40;
        this.j0 = 20;
        this.k0 = 0;
        this.l0 = 0;
        this.n0 = 0;
        this.o0 = 0.5f;
        this.p0 = 0.9f;
        this.q0 = true;
        this.r0 = false;
        this.s0 = false;
        this.t0 = new a();
        a();
    }

    private void b(Canvas canvas) {
        int height = getHeight() / 2;
        int i = ((this.k0 * this.g0) / 2) / this.i0;
        a(canvas, i, height, 0);
        a(canvas, i, height, 1);
        if (Math.abs(this.k0) > this.i0 / 2) {
            a(canvas, i, height, 3);
            a(canvas, i, height, 2);
        } else {
            a(canvas, i, height, 2);
            a(canvas, i, height, 3);
        }
    }

    private int c(int i) {
        int i2;
        int i3;
        int i4;
        if (i == 0) {
            i2 = this.s0 ? this.l0 - 2 : this.l0 + 2;
        } else if (i != 1) {
            if (i != 2) {
                i2 = i != 3 ? 0 : this.l0;
            } else if (this.s0) {
                i3 = this.l0;
                i2 = i3 - 1;
            } else {
                i4 = this.l0;
                i2 = i4 + 1;
            }
        } else if (this.s0) {
            i4 = this.l0;
            i2 = i4 + 1;
        } else {
            i3 = this.l0;
            i2 = i3 - 1;
        }
        int childCount = i2 % getChildCount();
        return childCount >= 0 ? childCount : childCount + getChildCount();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        float f = i5;
        float f2 = this.o0;
        int i6 = (int) (((1.0f - f2) * f) / 2.0f);
        int i7 = i4 - i2;
        float f3 = i7;
        float f4 = this.p0;
        int i8 = (int) (((1.0f - f4) * f3) / 2.0f);
        this.g0 = (int) (f3 * f4);
        this.h0 = (int) (f * f2);
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            childAt.layout(i6, i8, i5 - i6, i7 - i8);
            childAt.setClickable(true);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            int i10 = layoutParams.width;
            int i11 = this.h0;
            if (i10 != i11) {
                layoutParams.width = i11;
                layoutParams.height = this.g0;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    private void a() {
        this.e0 = new Camera();
        this.f0 = new Matrix();
        setWillNotDraw(false);
    }

    public void setAutoscroll(boolean z) {
        if (z) {
            postDelayed(this.t0, 1000 / this.j0);
        }
        this.q0 = z;
    }

    public void setHeightRatio(float f) {
        this.p0 = f;
    }

    public void setRotateV(boolean z) {
        this.r0 = z;
        invalidate();
    }

    public void setWidthRatio(float f) {
        this.o0 = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (getChildCount() == 0) {
            return;
        }
        if (this.r0) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    private void a(Canvas canvas) {
        int width = getWidth() / 2;
        int i = ((this.k0 * this.h0) / 2) / this.i0;
        b(canvas, i, width, 0);
        b(canvas, i, width, 1);
        if (Math.abs(this.k0) > this.i0 / 2) {
            b(canvas, i, width, 3);
            b(canvas, i, width, 2);
        } else {
            b(canvas, i, width, 2);
            b(canvas, i, width, 3);
        }
    }

    private void b(int i, int i2, int i3) {
        float f = (-i) / 2.0f;
        if (i3 == 0) {
            this.e0.translate(0.0f, f, 0.0f);
            float f2 = -i2;
            this.e0.rotateX(f2);
            this.e0.translate(0.0f, f, 0.0f);
            this.e0.translate(0.0f, f, 0.0f);
            this.e0.rotateX(f2);
            this.e0.translate(0.0f, f, 0.0f);
            return;
        }
        if (i3 == 1) {
            this.e0.translate(0.0f, f, 0.0f);
            this.e0.rotateX(i2);
            this.e0.translate(0.0f, f, 0.0f);
        } else if (i3 != 2) {
            if (i3 != 3) {
                return;
            }
            this.e0.rotateX(0.0f);
        } else {
            this.e0.translate(0.0f, f, 0.0f);
            this.e0.rotateX(-i2);
            this.e0.translate(0.0f, f, 0.0f);
        }
    }

    public ATRotationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i0 = 40;
        this.j0 = 20;
        this.k0 = 0;
        this.l0 = 0;
        this.n0 = 0;
        this.o0 = 0.5f;
        this.p0 = 0.9f;
        this.q0 = true;
        this.r0 = false;
        this.s0 = false;
        this.t0 = new a();
        a();
    }

    private void a(Canvas canvas, int i, int i2, int i3) {
        canvas.save();
        this.e0.save();
        this.f0.reset();
        float f = i;
        this.e0.translate(0.0f, f, 0.0f);
        this.e0.rotateX(this.k0);
        this.e0.translate(0.0f, f, 0.0f);
        if (i == 0) {
            if (this.s0) {
                b(this.g0, this.i0, i3);
            } else {
                b(-this.g0, -this.i0, i3);
            }
        } else if (i > 0) {
            b(this.g0, this.i0, i3);
        } else if (i < 0) {
            b(-this.g0, -this.i0, i3);
        }
        this.e0.getMatrix(this.f0);
        this.e0.restore();
        this.f0.preTranslate((-getWidth()) / 2, -i2);
        this.f0.postTranslate(getWidth() / 2, i2);
        canvas.concat(this.f0);
        View childAt = getChildAt(c(i3));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (getChildCount() == 0) {
            return;
        }
        int i = this.k0 - 1;
        this.k0 = i;
        this.m0 = this.l0;
        a(i);
        if (this.q0) {
            postDelayed(this.t0, 1000 / this.j0);
        }
    }

    public ATRotationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i0 = 40;
        this.j0 = 20;
        this.k0 = 0;
        this.l0 = 0;
        this.n0 = 0;
        this.o0 = 0.5f;
        this.p0 = 0.9f;
        this.q0 = true;
        this.r0 = false;
        this.s0 = false;
        this.t0 = new a();
        a();
    }

    private void b(Canvas canvas, int i, int i2, int i3) {
        canvas.save();
        this.e0.save();
        this.f0.reset();
        float f = i;
        this.e0.translate(f, 0.0f, 0.0f);
        this.e0.rotateY(this.k0);
        this.e0.translate(f, 0.0f, 0.0f);
        if (i == 0) {
            if (this.s0) {
                a(this.h0, this.i0, i3);
            } else {
                a(-this.h0, -this.i0, i3);
            }
        } else if (i > 0) {
            a(this.h0, this.i0, i3);
        } else if (i < 0) {
            a(-this.h0, -this.i0, i3);
        }
        this.e0.getMatrix(this.f0);
        this.e0.restore();
        this.f0.preTranslate(-i2, (-getHeight()) / 2);
        this.f0.postTranslate(i2, getHeight() / 2);
        canvas.concat(this.f0);
        View childAt = getChildAt(c(i3));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    private void a(int i) {
        int i2 = this.i0;
        int i3 = this.m0 - (i / i2);
        this.k0 = i % i2;
        b(i3);
        invalidate();
    }

    private void a(int i, int i2, int i3) {
        if (i3 == 0) {
            float f = (-i) / 2;
            this.e0.translate(f, 0.0f, 0.0f);
            float f2 = -i2;
            this.e0.rotateY(f2);
            this.e0.translate(f, 0.0f, 0.0f);
            this.e0.translate(f, 0.0f, 0.0f);
            this.e0.rotateY(f2);
            this.e0.translate(f, 0.0f, 0.0f);
            return;
        }
        if (i3 == 1) {
            float f3 = i / 2;
            this.e0.translate(f3, 0.0f, 0.0f);
            this.e0.rotateY(i2);
            this.e0.translate(f3, 0.0f, 0.0f);
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                return;
            }
            this.e0.rotateY(0.0f);
        } else {
            float f4 = (-i) / 2;
            this.e0.translate(f4, 0.0f, 0.0f);
            this.e0.rotateY(-i2);
            this.e0.translate(f4, 0.0f, 0.0f);
        }
    }

    private void b(int i) {
        int iC;
        this.l0 = i;
        if (Math.abs(this.k0) > this.i0 / 2) {
            iC = c(2);
        } else {
            iC = c(3);
        }
        if (this.n0 != iC) {
            this.n0 = iC;
        }
    }
}
