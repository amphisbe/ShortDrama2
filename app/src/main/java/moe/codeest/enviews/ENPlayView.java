package moe.codeest.enviews;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AnticipateInterpolator;
import com.shuyu.gsyvideoplayer.R$styleable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ENPlayView extends View {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static int f32146I1 = 4;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static int f17997I = 1;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public static int f32147L1iI1 = 1200;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static int f17998LlLiLL = 0;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static int f17999iILilI = -328966;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static int f18000iiIIi11 = -1;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static int f18001i11i = 4;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public RectF f18002I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f18003IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public RectF f18004ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Paint f18005L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public float f18006LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f32148LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f18007LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Path f32149i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f32150iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f18008iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public Path f32151iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public PathMeasure f18009ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f18010ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f18011lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public float f18012li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Paint f18013;

    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
        public IL1Iii() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f18012li11 = 1.0f - valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public class ILil implements ValueAnimator.AnimatorUpdateListener {
        public ILil() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f18012li11 = valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public ENPlayView(Context context) {
        super(context);
        this.f18010ill = f17997I;
        this.f18012li11 = 1.0f;
    }

    public final int ILil(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }

    public void I1I() {
        int i = this.f18010ill;
        int i2 = f17997I;
        if (i == i2) {
            return;
        }
        this.f18010ill = i2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        valueAnimatorOfFloat.setDuration(this.f32150iI);
        valueAnimatorOfFloat.setInterpolator(new AnticipateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ILil());
        if (valueAnimatorOfFloat.isRunning()) {
            return;
        }
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m14220IL() {
        int i = this.f18010ill;
        int i2 = f17998LlLiLL;
        if (i == i2) {
            return;
        }
        this.f18010ill = i2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        valueAnimatorOfFloat.setDuration(this.f32150iI);
        valueAnimatorOfFloat.setInterpolator(new AnticipateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new IL1Iii());
        if (valueAnimatorOfFloat.isRunning()) {
            return;
        }
        valueAnimatorOfFloat.start();
    }

    public int getCurrentState() {
        return this.f18010ill;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f18011lliiI1, this.f32148LLL, this.f18007LlIl / 2, this.f18005L11);
        float f = this.f18012li11;
        if (f < 0.0f) {
            int i = this.f18011lliiI1;
            int i2 = this.f18008iI1iI;
            int i3 = this.f32148LLL;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f), this.f18013);
            int i4 = this.f18011lliiI1;
            int i5 = this.f18008iI1iI;
            int i6 = this.f32148LLL;
            canvas.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.f18013);
            canvas.drawArc(this.f18004ILLIi, -105.0f, 360.0f, false, this.f18013);
            return;
        }
        if (f <= 0.3d) {
            int i7 = this.f18011lliiI1;
            int i8 = this.f18008iI1iI;
            int i9 = this.f32148LLL;
            canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f), i7 + i8, i9 + (i8 * 1.6f), this.f18013);
            int i10 = this.f18011lliiI1;
            int i11 = this.f18008iI1iI;
            int i12 = this.f32148LLL;
            canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.f18013);
            float f2 = this.f18012li11;
            if (f2 != 0.0f) {
                canvas.drawArc(this.f18002I1L11L, 0.0f, f2 * 600.0f, false, this.f18013);
            }
            canvas.drawArc(this.f18004ILLIi, (r1 * 360.0f) - 105.0f, (1.0f - this.f18012li11) * 360.0f, false, this.f18013);
            return;
        }
        if (f <= 0.6d) {
            canvas.drawArc(this.f18002I1L11L, (f - 0.3f) * 600.0f, 180.0f - ((f - 0.3f) * 600.0f), false, this.f18013);
            this.f32149i1.reset();
            PathMeasure pathMeasure = this.f18009ili11;
            float f3 = this.f18006LIl;
            pathMeasure.getSegment(0.02f * f3, (0.38f * f3) + (((f3 * 0.42f) / 0.3f) * (this.f18012li11 - 0.3f)), this.f32149i1, true);
            canvas.drawPath(this.f32149i1, this.f18013);
            canvas.drawArc(this.f18004ILLIi, (r3 * 360.0f) - 105.0f, (1.0f - this.f18012li11) * 360.0f, false, this.f18013);
            return;
        }
        if (f > 0.8d) {
            this.f32149i1.reset();
            this.f18009ili11.getSegment(this.f18008iI1iI * 10 * (this.f18012li11 - 1.0f), this.f18006LIl, this.f32149i1, true);
            canvas.drawPath(this.f32149i1, this.f18013);
            return;
        }
        this.f32149i1.reset();
        PathMeasure pathMeasure2 = this.f18009ili11;
        float f4 = this.f18006LIl;
        float f5 = this.f18012li11;
        pathMeasure2.getSegment((0.02f * f4) + (((f4 * 0.2f) / 0.2f) * (f5 - 0.6f)), (0.8f * f4) + (((f4 * 0.2f) / 0.2f) * (f5 - 0.6f)), this.f32149i1, true);
        canvas.drawPath(this.f32149i1, this.f18013);
        canvas.drawArc(this.f18004ILLIi, (r1 * 360.0f) - 105.0f, (1.0f - this.f18012li11) * 360.0f, false, this.f18013);
    }

    public void setDuration(int i) {
        this.f32150iI = i;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = (i * 9) / 10;
        this.f18007LlIl = i5;
        this.f18003IIiI = (i2 * 9) / 10;
        this.f18008iI1iI = i5 / ILil(4);
        this.f18011lliiI1 = i / 2;
        this.f32148LLL = i2 / 2;
        int i6 = this.f18011lliiI1;
        int i7 = this.f18008iI1iI;
        int i8 = this.f32148LLL;
        this.f18002I1L11L = new RectF(i6 - i7, i8 + (i7 * 0.6f), i6 + i7, i8 + (i7 * 2.6f));
        int i9 = this.f18011lliiI1;
        int i10 = this.f18007LlIl;
        int i11 = this.f32148LLL;
        int i12 = this.f18003IIiI;
        this.f18004ILLIi = new RectF(i9 - (i10 / 2), i11 - (i12 / 2), i9 + (i10 / 2), i11 + (i12 / 2));
        Path path = this.f32151iIilII1;
        int i13 = this.f18011lliiI1;
        path.moveTo(i13 - r7, this.f32148LLL + (this.f18008iI1iI * 1.8f));
        Path path2 = this.f32151iIilII1;
        int i14 = this.f18011lliiI1;
        path2.lineTo(i14 - r7, this.f32148LLL - (this.f18008iI1iI * 1.8f));
        this.f32151iIilII1.lineTo(this.f18011lliiI1 + this.f18008iI1iI, this.f32148LLL);
        this.f32151iIilII1.close();
        this.f18009ili11.setPath(this.f32151iIilII1, false);
        this.f18006LIl = this.f18009ili11.getLength();
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18010ill = f17997I;
        this.f18012li11 = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.play);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.play_play_line_color, f18000iiIIi11);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.play_play_bg_line_color, f17999iILilI);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.play_play_line_width, ILil(f32146I1));
        int integer2 = typedArrayObtainStyledAttributes.getInteger(R$styleable.play_play_bg_line_width, ILil(f18001i11i));
        typedArrayObtainStyledAttributes.recycle();
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.f18013 = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f18013;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.f18013.setColor(color);
        this.f18013.setStrokeWidth(integer);
        this.f18013.setPathEffect(new CornerPathEffect(1.0f));
        Paint paint3 = new Paint(1);
        this.f18005L11 = paint3;
        paint3.setStyle(style);
        this.f18005L11.setStrokeCap(cap);
        this.f18005L11.setColor(color2);
        this.f18005L11.setStrokeWidth(integer2);
        this.f32151iIilII1 = new Path();
        this.f32149i1 = new Path();
        this.f18009ili11 = new PathMeasure();
        this.f32150iI = f32147L1iI1;
    }
}
