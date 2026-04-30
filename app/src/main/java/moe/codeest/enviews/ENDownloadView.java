package moe.codeest.enviews;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import com.shuyu.gsyvideoplayer.R$styleable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ENDownloadView extends View {

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public static final DownloadUnit f32139L1iI1 = DownloadUnit.B;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public float f32140I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Paint f17976I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f17977IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Paint f17978ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public float f17979I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public double f17980L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public float f17981LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public DownloadUnit f32141LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public double f17982LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public float f17983LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public RectF f32142i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public float f32143iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Paint f17984iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public RectF f32144iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public float f17985iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public float f17986iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ValueAnimator f17987ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f17988ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f17989lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Path f17990li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public float f17991i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f17992;

    public enum DownloadUnit {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    public class I1I implements ValueAnimator.AnimatorUpdateListener {
        public I1I() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.f17981LIl = valueAnimator.getAnimatedFraction();
            if (ENDownloadView.this.f32141LLL != DownloadUnit.NONE && ENDownloadView.this.f17982LlIl > 0.0d) {
                ENDownloadView eNDownloadView = ENDownloadView.this;
                eNDownloadView.f17980L11 = ((double) eNDownloadView.f17981LIl) * ENDownloadView.this.f17982LlIl;
            }
            ENDownloadView.this.invalidate();
        }
    }

    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
        public IL1Iii() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.f17981LIl = valueAnimator.getAnimatedFraction();
            ENDownloadView.this.invalidate();
        }
    }

    public class ILil extends AnimatorListenerAdapter {
        public ILil() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f17988ill = 1;
            ENDownloadView.this.m14217IiL();
        }
    }

    /* JADX INFO: renamed from: moe.codeest.enviews.ENDownloadView$I丨L, reason: invalid class name */
    public class IL extends AnimatorListenerAdapter {
        public IL() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f17988ill = 1;
            ENDownloadView.this.m14217IiL();
        }
    }

    /* JADX INFO: renamed from: moe.codeest.enviews.ENDownloadView$iI丨LLL1, reason: invalid class name */
    public interface iILLL1 {
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public void setOnDownloadStateListener(iILLL1 iilll1) {
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m14219il() {
        this.f17981LIl = 0.0f;
        this.f17988ill = 0;
        ValueAnimator valueAnimator = this.f17987ili11;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f17987ili11.removeAllUpdateListeners();
            if (this.f17987ili11.isRunning()) {
                this.f17987ili11.cancel();
            }
            this.f17987ili11 = null;
        }
    }

    /* JADX INFO: renamed from: moe.codeest.enviews.ENDownloadView$l丨Li1LL, reason: invalid class name */
    public static /* synthetic */ class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f32145IL1Iii;

        static {
            int[] iArr = new int[DownloadUnit.values().length];
            f32145IL1Iii = iArr;
            try {
                iArr[DownloadUnit.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32145IL1Iii[DownloadUnit.MB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32145IL1Iii[DownloadUnit.KB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32145IL1Iii[DownloadUnit.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.download);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.download_download_line_color, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.download_download_bg_line_color, -12959931);
        int color3 = typedArrayObtainStyledAttributes.getColor(R$styleable.download_download_text_color, -1);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.download_download_line_width, 9);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(R$styleable.download_download_bg_line_width, 9);
        int integer3 = typedArrayObtainStyledAttributes.getInteger(R$styleable.download_download_text_size, 14);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f17984iI1iI = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f17984iI1iI;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.f17984iI1iI.setStrokeWidth(integer);
        this.f17984iI1iI.setColor(color);
        Paint paint3 = new Paint(1);
        this.f17976I1L11L = paint3;
        paint3.setStyle(style);
        this.f17976I1L11L.setStrokeCap(cap);
        this.f17976I1L11L.setStrokeWidth(integer2);
        this.f17976I1L11L.setColor(color2);
        Paint paint4 = new Paint(1);
        this.f17978ILLIi = paint4;
        paint4.setColor(color3);
        this.f17978ILLIi.setTextSize(integer3);
        this.f17978ILLIi.setTextAlign(Paint.Align.CENTER);
        this.f17990li11 = new Path();
        this.f17977IIiI = integer3;
        this.f17988ill = 0;
        this.f32141LLL = f32139L1iI1;
        this.f17989lliiI1 = 2000;
    }

    public void ILL() {
        ValueAnimator valueAnimator = this.f17987ili11;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f17987ili11.removeAllUpdateListeners();
            if (this.f17987ili11.isRunning()) {
                this.f17987ili11.cancel();
            }
            this.f17987ili11 = null;
        }
        this.f17988ill = 1;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f17987ili11 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1500L);
        this.f17987ili11.setInterpolator(new OvershootInterpolator());
        this.f17987ili11.addUpdateListener(new IL1Iii());
        this.f17987ili11.addListener(new ILil());
        this.f17987ili11.start();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m14217IiL() {
        ValueAnimator valueAnimator = this.f17987ili11;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f17987ili11.removeAllUpdateListeners();
            if (this.f17987ili11.isRunning()) {
                this.f17987ili11.cancel();
            }
            this.f17987ili11 = null;
        }
        if (this.f17988ill != 1) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f17987ili11 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f17989lliiI1);
        this.f17987ili11.setInterpolator(new LinearInterpolator());
        this.f17987ili11.addUpdateListener(new I1I());
        this.f17987ili11.addListener(new IL());
        this.f17987ili11.start();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String m14218L11I(DownloadUnit downloadUnit) {
        int i = lLi1LL.f32145IL1Iii[downloadUnit.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? " b" : " kb" : " mb" : " gb";
    }

    public int getCurrentState() {
        return this.f17988ill;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f17988ill;
        if (i == 0) {
            float f = this.f17981LIl;
            if (f <= 0.4d) {
                canvas.drawCircle(this.f17979I, this.f17986iiIIi11, this.f32140I1, this.f17976I1L11L);
                float f2 = this.f17979I;
                float f3 = this.f17985iILilI;
                float f4 = this.f17986iiIIi11;
                canvas.drawLine(f2 - f3, f4, f2, f3 + f4, this.f17984iI1iI);
                float f5 = this.f17979I;
                float f6 = this.f17986iiIIi11;
                float f7 = this.f17985iILilI;
                canvas.drawLine(f5, f6 + f7, f5 + f7, f6, this.f17984iI1iI);
                float f8 = this.f17979I;
                float f9 = this.f17986iiIIi11;
                float f10 = this.f17985iILilI;
                float f11 = this.f17981LIl;
                canvas.drawLine(f8, (f9 + f10) - (((f10 * 1.3f) / 0.4f) * f11), f8, (f9 - (1.6f * f10)) + (((f10 * 1.3f) / 0.4f) * f11), this.f17984iI1iI);
                return;
            }
            if (f <= 0.6d) {
                canvas.drawCircle(this.f17979I, this.f17986iiIIi11, this.f32140I1, this.f17976I1L11L);
                canvas.drawCircle(this.f17979I, this.f17986iiIIi11 - (this.f17985iILilI * 0.3f), 2.0f, this.f17984iI1iI);
                float f12 = this.f17979I;
                float f13 = this.f17985iILilI;
                float f14 = this.f17981LIl;
                float f15 = this.f17986iiIIi11;
                canvas.drawLine((f12 - f13) - (((f13 * 1.2f) / 0.2f) * (f14 - 0.4f)), f15, f12, (f15 + f13) - ((f13 / 0.2f) * (f14 - 0.4f)), this.f17984iI1iI);
                float f16 = this.f17979I;
                float f17 = this.f17986iiIIi11;
                float f18 = this.f17985iILilI;
                float f19 = this.f17981LIl;
                canvas.drawLine(f16, (f17 + f18) - ((f18 / 0.2f) * (f19 - 0.4f)), f16 + f18 + (((f18 * 1.2f) / 0.2f) * (f19 - 0.4f)), f17, this.f17984iI1iI);
                return;
            }
            if (f > 1.0f) {
                canvas.drawCircle(this.f17979I, this.f17986iiIIi11, this.f32140I1, this.f17976I1L11L);
                canvas.drawCircle(this.f17979I, (this.f17986iiIIi11 - this.f32140I1) - ((this.f17985iILilI * 3.0f) * (this.f17981LIl - 1.0f)), 3.0f, this.f17984iI1iI);
                float f20 = this.f17979I;
                float f21 = this.f17985iILilI;
                float f22 = f20 - (f21 * 2.2f);
                float f23 = this.f17986iiIIi11;
                canvas.drawLine(f22, f23, f20 + (f21 * 2.2f), f23, this.f17984iI1iI);
                return;
            }
            canvas.drawCircle(this.f17979I, this.f17986iiIIi11, this.f32140I1, this.f17976I1L11L);
            float f24 = this.f17979I;
            float f25 = this.f17986iiIIi11;
            float f26 = this.f17985iILilI;
            canvas.drawCircle(f24, (f25 - (f26 * 0.3f)) - (((this.f32140I1 - (f26 * 0.3f)) / 0.4f) * (this.f17981LIl - 0.6f)), 2.0f, this.f17984iI1iI);
            float f27 = this.f17979I;
            float f28 = this.f17985iILilI;
            float f29 = f27 - (f28 * 2.2f);
            float f30 = this.f17986iiIIi11;
            canvas.drawLine(f29, f30, f27 + (f28 * 2.2f), f30, this.f17984iI1iI);
            return;
        }
        if (i == 1) {
            float f31 = this.f17981LIl;
            if (f31 <= 0.2d) {
                this.f17978ILLIi.setTextSize((this.f17977IIiI / 0.2f) * f31);
            }
            canvas.drawCircle(this.f17979I, this.f17986iiIIi11, this.f32140I1, this.f17976I1L11L);
            canvas.drawArc(this.f32144iIilII1, -90.0f, this.f17981LIl * 359.99f, false, this.f17984iI1iI);
            this.f17990li11.reset();
            float f32 = this.f17992 + 2.0f;
            this.f17992 = f32;
            float f33 = this.f17979I;
            float f34 = this.f17991i11i;
            if (f32 > f33 - (6.0f * f34)) {
                this.f17992 = f33 - (f34 * 10.0f);
            }
            this.f17990li11.moveTo(this.f17992, this.f17986iiIIi11);
            for (int i2 = 0; i2 < 4; i2++) {
                Path path = this.f17990li11;
                float f35 = this.f17991i11i;
                path.rQuadTo(f35, (-(1.0f - this.f17981LIl)) * f35, f35 * 2.0f, 0.0f);
                Path path2 = this.f17990li11;
                float f36 = this.f17991i11i;
                path2.rQuadTo(f36, (1.0f - this.f17981LIl) * f36, f36 * 2.0f, 0.0f);
            }
            canvas.save();
            canvas.clipRect(this.f32142i1);
            canvas.drawPath(this.f17990li11, this.f17984iI1iI);
            canvas.restore();
            DownloadUnit downloadUnit = DownloadUnit.GB;
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            canvas.drawCircle(this.f17979I, this.f17986iiIIi11, this.f32140I1, this.f17976I1L11L);
            float f37 = this.f17979I;
            float f38 = this.f17985iILilI;
            float f39 = f37 - f38;
            float f40 = this.f17986iiIIi11;
            float f41 = this.f17981LIl;
            canvas.drawLine(f39, f40, (f37 - (f38 * 0.5f)) + (f38 * 0.5f * f41), (f38 * 0.35f * f41) + (f38 * 0.65f) + f40, this.f17984iI1iI);
            float f42 = this.f17979I;
            float f43 = this.f17985iILilI;
            float f44 = this.f17981LIl;
            float f45 = this.f17986iiIIi11;
            canvas.drawLine((f42 - (f43 * 0.5f)) + (f43 * 0.5f * f44), (f43 * 0.65f) + f45 + (f43 * 0.35f * f44), (f42 + (1.2f * f43)) - ((0.2f * f43) * f44), (f45 - (f43 * 1.3f)) + (f43 * 1.3f * f44), this.f17984iI1iI);
            float f46 = this.f17979I;
            float f47 = this.f17985iILilI;
            float f48 = this.f17981LIl;
            float f49 = this.f17986iiIIi11;
            canvas.drawLine((f46 - (f47 * 0.5f)) + (f47 * 0.5f * f48), (f47 * 0.65f) + f49 + (0.35f * f47 * f48), (f46 - (f47 * 0.5f)) + (0.5f * f47 * f48), (f49 + (0.65f * f47)) - ((f47 * 2.25f) * f48), this.f17984iI1iI);
            return;
        }
        canvas.drawCircle(this.f17979I, this.f17986iiIIi11, this.f32140I1, this.f17984iI1iI);
        float f50 = this.f17981LIl;
        if (f50 <= 0.5d) {
            Paint paint = this.f17978ILLIi;
            int i3 = this.f17977IIiI;
            paint.setTextSize(i3 - ((i3 / 0.2f) * f50));
        } else {
            this.f17978ILLIi.setTextSize(0.0f);
        }
        if (this.f32141LLL != DownloadUnit.NONE && this.f17980L11 > 0.0d) {
            canvas.drawText(String.format("%.2f", Double.valueOf(this.f17980L11)) + m14218L11I(this.f32141LLL), this.f17979I, this.f17986iiIIi11 + (this.f17985iILilI * 1.4f), this.f17978ILLIi);
        }
        float f51 = this.f17979I;
        float f52 = this.f17985iILilI;
        float f53 = this.f17981LIl;
        float f54 = (f51 - (f52 * 2.2f)) + (1.2f * f52 * f53);
        float f55 = this.f17986iiIIi11;
        canvas.drawLine(f54, f55, f51 - (f52 * 0.5f), f55 + (f52 * 0.5f * f53 * 1.3f), this.f17984iI1iI);
        float f56 = this.f17979I;
        float f57 = this.f17985iILilI;
        float f58 = this.f17986iiIIi11;
        float f59 = this.f17981LIl;
        canvas.drawLine(f56 - (f57 * 0.5f), (0.5f * f57 * f59 * 1.3f) + f58, (f56 + (2.2f * f57)) - (f57 * f59), f58 - ((f57 * f59) * 1.3f), this.f17984iI1iI);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i;
        this.f32143iI = f;
        float f2 = i2;
        this.f17983LlLiLL = f2;
        float f3 = f / 2.0f;
        this.f17979I = f3;
        this.f17986iiIIi11 = f2 / 2.0f;
        float f4 = (f * 5.0f) / 12.0f;
        this.f32140I1 = f4;
        float f5 = f4 / 3.0f;
        this.f17985iILilI = f5;
        float f6 = (f5 * 4.4f) / 12.0f;
        this.f17991i11i = f6;
        this.f17992 = f3 - (f6 * 10.0f);
        float f7 = this.f17979I;
        float f8 = this.f32140I1;
        float f9 = this.f17986iiIIi11;
        this.f32144iIilII1 = new RectF(f7 - f8, f9 - f8, f7 + f8, f9 + f8);
        float f10 = this.f17979I;
        float f11 = this.f17991i11i;
        this.f32142i1 = new RectF(f10 - (f11 * 6.0f), 0.0f, f10 + (f11 * 6.0f), this.f17983LlLiLL);
    }
}
