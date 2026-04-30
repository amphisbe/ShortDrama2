package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class K4 extends ImageView {
    public I4 a;
    public float b;
    public boolean c;
    public String d;

    public K4(Context context) {
        super(context, null);
        this.b = 1.0f;
        this.c = true;
        this.d = "unspecified";
        setLayerType(1, null);
    }

    private static /* synthetic */ void getMContentMode$annotations() {
    }

    public final void a(Canvas canvas) {
        float fMin;
        float f;
        float f2;
        canvas.save();
        float f3 = this.b;
        canvas.scale(f3, f3);
        float width = getWidth();
        float height = getHeight();
        float fC = (this.a != null ? r4.c() : 0) * this.b;
        float fA = (this.a != null ? r6.a() : 0) * this.b;
        String str = this.d;
        if (Intrinsics.areEqual(str, "aspectFill")) {
            fMin = Math.max(height / fA, width / fC);
            float f4 = width - (fC * fMin);
            float f5 = 2;
            float f6 = this.b * fMin;
            f = (f4 / f5) / f6;
            f2 = ((height - (fA * fMin)) / f5) / f6;
            canvas.scale(fMin, fMin);
        } else if (Intrinsics.areEqual(str, "aspectFit")) {
            fMin = Math.min(height / fA, width / fC);
            float f7 = width - (fC * fMin);
            float f8 = 2;
            float f9 = this.b * fMin;
            f = (f7 / f8) / f9;
            f2 = ((height - (fA * fMin)) / f8) / f9;
            canvas.scale(fMin, fMin);
        } else {
            fMin = height / fA;
            canvas.scale(width / fC, fMin);
            f = 0.0f;
            f2 = 0.0f;
        }
        float[] fArr = {f, f2, fMin};
        I4 i4 = this.a;
        if (i4 != null) {
            i4.a(canvas, fArr[0], fArr[1]);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    private final int getDensity() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (!(getContext() instanceof Activity)) {
            return 240;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        I4 i4 = this.a;
        if (i4 != null) {
            if (!i4.b()) {
                a(canvas);
                return;
            }
            i4.d();
            a(canvas);
            if (this.c) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        boolean z = i == 0;
        this.c = z;
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    public final void setContentMode(@NotNull String contentMode) {
        Intrinsics.checkNotNullParameter(contentMode, "contentMode");
        this.d = contentMode;
    }

    public final void setGifImpl(@Nullable I4 i4) {
        this.a = i4;
        if (i4 != null) {
            i4.a(this);
            i4.start();
        }
        requestLayout();
    }

    public final void setPaused(boolean z) {
        I4 i4 = this.a;
        if (i4 != null) {
            i4.a(z);
        }
    }

    private final float getScale() {
        float density = getContext().getResources().getDisplayMetrics().densityDpi / getDensity();
        this.b = density;
        if (density < 0.1f) {
            this.b = 0.1f;
        }
        if (this.b > 5.0f) {
            this.b = 5.0f;
        }
        return this.b;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        if (getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int intrinsicWidth;
        this.b = getScale();
        Drawable drawable = getDrawable();
        I4 i4 = this.a;
        int i3 = 1;
        if (drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth <= 0) {
                intrinsicWidth = 1;
            }
            if (intrinsicHeight > 0) {
                i3 = intrinsicHeight;
            }
        } else if (i4 != null) {
            int iC = i4.c();
            int iA = i4.a();
            if (iC <= 0) {
                iC = 1;
            }
            if (iA > 0) {
                i3 = iA;
            }
            intrinsicWidth = iC;
        } else {
            i3 = 0;
            intrinsicWidth = 0;
        }
        setMeasuredDimension(View.resolveSize(Math.max(getPaddingLeft() + getPaddingRight() + intrinsicWidth, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(getPaddingTop() + getPaddingBottom() + i3, getSuggestedMinimumHeight()), i2));
    }

    @Override // android.view.View
    public final void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.c = z;
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (z) {
            postInvalidateOnAnimation();
        }
    }
}
