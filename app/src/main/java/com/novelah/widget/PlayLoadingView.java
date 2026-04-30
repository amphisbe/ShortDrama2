package com.novelah.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PlayLoadingView extends View {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IL1Iii f13268ill;

    public static class IL1Iii extends Drawable implements Animatable {

        /* JADX INFO: renamed from: I1, reason: collision with root package name */
        public float f28942I1;

        /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
        public float f13272I;

        /* JADX INFO: renamed from: i1, reason: collision with root package name */
        public Paint f28944i1;

        /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
        public boolean f28946iIilII1;

        /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
        public float f13278iILilI;

        /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
        public float f13279iiIIi11;

        /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
        public float f13280ili11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Context f13281ill;

        /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
        public final int f13283li11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final float f13284 = 0.25f;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final float f13273L11 = 0.375f;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final float f13275LlIl = 0.16f;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final float f13270IIiI = 0.32f;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final float f13282lliiI1 = 400.0f;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final long f28943LLL = 17;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final PorterDuffXfermode f13277iI1iI = new PorterDuffXfermode(PorterDuff.Mode.XOR);

        /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
        public int f13274LIl = 0;

        /* JADX INFO: renamed from: iI, reason: collision with root package name */
        public long f28945iI = -1;

        /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
        public int f13276LlLiLL = -1;

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public final int f13269I1L11L = Color.parseColor("#FE2C55");

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public final int f13271ILLIi = Color.parseColor("#25F4EE");

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Animatable
        public void stop() {
            this.f28946iIilII1 = false;
            this.f13280ili11 = 0.0f;
        }

        public void IL1Iii(int i) {
            this.f13276LlLiLL = i;
            this.f13272I = i / 2.0f;
            float f = (i >> 1) * 0.32f;
            this.f13279iiIIi11 = f;
            float f2 = (i * 0.16f) + f;
            this.f13278iILilI = f2;
            this.f28942I1 = i - (f2 * 2.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.f13283li11;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.f13283li11;
        }

        @Override // android.graphics.drawable.Animatable
        public boolean isRunning() {
            return this.f28946iIilII1;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            Paint paint = this.f28944i1;
            if (paint != null) {
                paint.setAlpha(i);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            Paint paint = this.f28944i1;
            if (paint != null) {
                paint.setColorFilter(colorFilter);
            }
        }

        @Override // android.graphics.drawable.Animatable
        public void start() {
            this.f28945iI = -1L;
            if (this.f28944i1 == null) {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setDither(true);
                paint.setStyle(Paint.Style.FILL);
                this.f28944i1 = paint;
            }
            this.f28946iIilII1 = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }

        public IL1Iii(Context context) {
            this.f13281ill = context;
            this.f13283li11 = PlayLoadingView.IL1Iii(context, 36);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            float f;
            float f2;
            int i;
            int i2;
            if (isRunning()) {
                long jNanoTime = System.nanoTime() / 1000000;
                if (this.f28945iI < 0) {
                    this.f28945iI = jNanoTime;
                }
                float f3 = (jNanoTime - this.f28945iI) / 400.0f;
                this.f13280ili11 = f3;
                int i3 = (int) f3;
                boolean z = true;
                if (((this.f13274LIl + i3) & 1) != 1) {
                    z = false;
                }
                float f4 = f3 - i3;
                this.f13280ili11 = f4;
                if (f4 < 0.5d) {
                    f = f4 * 2.0f * f4;
                } else {
                    f = ((f4 * 2.0f) * (2.0f - f4)) - 1.0f;
                }
                int i4 = this.f13276LlLiLL;
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i4, i4, this.f28944i1, 31);
                float f5 = (this.f28942I1 * f) + this.f13278iILilI;
                if (f < 0.5d) {
                    f2 = f * 2.0f;
                } else {
                    f2 = 2.0f - (f * 2.0f);
                }
                float f6 = this.f13279iiIIi11;
                float f7 = (0.25f * f2 * f6) + f6;
                Paint paint = this.f28944i1;
                if (z) {
                    i = this.f13271ILLIi;
                } else {
                    i = this.f13269I1L11L;
                }
                paint.setColor(i);
                canvas.drawCircle(f5, this.f13272I, f7, this.f28944i1);
                float f8 = this.f13276LlLiLL - f5;
                float f9 = this.f13279iiIIi11;
                float f10 = f9 - ((f2 * 0.375f) * f9);
                Paint paint2 = this.f28944i1;
                if (z) {
                    i2 = this.f13269I1L11L;
                } else {
                    i2 = this.f13271ILLIi;
                }
                paint2.setColor(i2);
                this.f28944i1.setXfermode(this.f13277iI1iI);
                canvas.drawCircle(f8, this.f13272I, f10, this.f28944i1);
                this.f28944i1.setXfermode(null);
                canvas.restoreToCount(iSaveLayer);
                Drawable.Callback callback = getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(this);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
            IL1Iii(Math.max(rect.width(), rect.height()));
        }
    }

    public PlayLoadingView(Context context) {
        super(context);
        ILil();
    }

    public final void ILil() {
        IL1Iii iL1Iii = new IL1Iii(getContext());
        this.f13268ill = iL1Iii;
        setBackground(iL1Iii);
    }

    public PlayLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        ILil();
    }

    public static int IL1Iii(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f13268ill.stop();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            this.f13268ill.start();
        } else {
            this.f13268ill.stop();
        }
    }

    public PlayLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ILil();
    }
}
