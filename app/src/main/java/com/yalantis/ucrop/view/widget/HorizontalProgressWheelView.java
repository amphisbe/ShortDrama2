package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class HorizontalProgressWheelView extends View {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f14432I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Paint f14433IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public float f14434ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f14435L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29430LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Paint f14436LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f14437iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Rect f14438ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f14439lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f14440li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public IL1Iii f14441;

    public interface IL1Iii {
        void I1I(float f, float f2);

        void IL1Iii();

        void ILil();
    }

    public HorizontalProgressWheelView(Context context) {
        this(context, null);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void ILil(MotionEvent motionEvent, float f) {
        this.f14434ILLIi -= f;
        postInvalidate();
        this.f14435L11 = motionEvent.getX();
        IL1Iii iL1Iii = this.f14441;
        if (iL1Iii != null) {
            iL1Iii.I1I(-f, this.f14434ILLIi);
        }
    }

    public void setMiddleLineColor(@ColorInt int i) {
        this.f14440li11 = i;
        this.f14433IIiI.setColor(i);
        invalidate();
    }

    public void setScrollingListener(IL1Iii iL1Iii) {
        this.f14441 = iL1Iii;
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14438ill = new Rect();
        IL1Iii();
    }

    public final void IL1Iii() {
        this.f14440li11 = ContextCompat.getColor(getContext(), R$color.ucrop_color_widget_rotate_mid_line);
        this.f14439lliiI1 = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_width_horizontal_wheel_progress_line);
        this.f29430LLL = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_height_horizontal_wheel_progress_line);
        this.f14437iI1iI = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_margin_horizontal_wheel_progress_line);
        Paint paint = new Paint(1);
        this.f14436LlIl = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f14436LlIl.setStrokeWidth(this.f14439lliiI1);
        this.f14436LlIl.setColor(getResources().getColor(R$color.ucrop_color_progress_wheel_line));
        Paint paint2 = new Paint(this.f14436LlIl);
        this.f14433IIiI = paint2;
        paint2.setColor(this.f14440li11);
        this.f14433IIiI.setStrokeCap(Paint.Cap.ROUND);
        this.f14433IIiI.setStrokeWidth(getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_width_middle_wheel_progress_line));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.getClipBounds(this.f14438ill);
        int iWidth = this.f14438ill.width() / (this.f14439lliiI1 + this.f14437iI1iI);
        float f = this.f14434ILLIi % (r3 + r2);
        for (int i = 0; i < iWidth; i++) {
            int i2 = iWidth / 4;
            if (i < i2) {
                this.f14436LlIl.setAlpha((int) ((i / i2) * 255.0f));
            } else if (i > (iWidth * 3) / 4) {
                this.f14436LlIl.setAlpha((int) (((iWidth - i) / i2) * 255.0f));
            } else {
                this.f14436LlIl.setAlpha(255);
            }
            float f2 = -f;
            Rect rect = this.f14438ill;
            Rect rect2 = this.f14438ill;
            canvas.drawLine(rect.left + f2 + ((this.f14439lliiI1 + this.f14437iI1iI) * i), rect.centerY() - (this.f29430LLL / 4.0f), f2 + rect2.left + ((this.f14439lliiI1 + this.f14437iI1iI) * i), rect2.centerY() + (this.f29430LLL / 4.0f), this.f14436LlIl);
        }
        canvas.drawLine(this.f14438ill.centerX(), this.f14438ill.centerY() - (this.f29430LLL / 2.0f), this.f14438ill.centerX(), (this.f29430LLL / 2.0f) + this.f14438ill.centerY(), this.f14433IIiI);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX() - this.f14435L11;
                    if (x != 0.0f) {
                        if (!this.f14432I1L11L) {
                            this.f14432I1L11L = true;
                            IL1Iii iL1Iii = this.f14441;
                            if (iL1Iii != null) {
                                iL1Iii.ILil();
                            }
                        }
                        ILil(motionEvent, x);
                    }
                }
            } else {
                IL1Iii iL1Iii2 = this.f14441;
                if (iL1Iii2 != null) {
                    this.f14432I1L11L = false;
                    iL1Iii2.IL1Iii();
                }
            }
        } else {
            this.f14435L11 = motionEvent.getX();
        }
        return true;
    }
}
