package p033IilL;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IL1Iii extends Drawable implements Animatable {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f744I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Animation f745IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f746L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f21909LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View f747LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f748iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f750lliiI1;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final Interpolator f742ILLIi = new LinearInterpolator();

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final Interpolator f743li11 = new FastOutSlowInInterpolator();

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final int[] f21908iIilII1 = {ViewCompat.MEASURED_STATE_MASK};

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f749ill = new ArrayList();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final I1I f751 = new I1I();

    public class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Paint f21911I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final RectF f21912IL1Iii = new RectF();

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public float f21913ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Paint f21914ILil;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public boolean f752ILl;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public float f21915Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public float f753IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public float f754IiL;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public Path f21916Lil;

        /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
        public float f21917LlLI1;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public float f755Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int[] f756L11I;

        /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
        public int f21918iIi1;

        /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
        public int f21919iIlLiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public float f757iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public float f758lIiI;

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public int f759lIlii;

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public double f760llL1ii;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public float f761lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public int f762il;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m1179iILLL1() {
            this.f21913ILL = 0.0f;
            this.f755Ll1 = 0.0f;
            this.f758lIiI = 0.0f;
            this.f753IL = 0.0f;
            this.f21915Ilil = 0.0f;
            this.f761lLi1LL = 0.0f;
        }

        public I1I() {
            Paint paint = new Paint();
            this.f21914ILil = paint;
            Paint paint2 = new Paint();
            this.f21911I1I = paint2;
            this.f753IL = 0.0f;
            this.f21915Ilil = 0.0f;
            this.f761lLi1LL = 0.0f;
            this.f757iILLL1 = 5.0f;
            this.f754IiL = 2.5f;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }

        public int I1I() {
            return this.f756L11I[m1176IL()];
        }

        public void IL1Iii(Canvas canvas, Rect rect) {
            float f;
            Canvas canvas2;
            RectF rectF = this.f21912IL1Iii;
            rectF.set(rect);
            float f2 = this.f754IiL;
            rectF.inset(f2, f2);
            float f3 = this.f753IL;
            float f4 = this.f761lLi1LL;
            float f5 = (f3 + f4) * 360.0f;
            float f6 = ((this.f21915Ilil + f4) * 360.0f) - f5;
            if (f6 != 0.0f) {
                this.f21914ILil.setColor(this.f21919iIlLiL);
                f = f5;
                canvas2 = canvas;
                canvas2.drawArc(rectF, f, f6, false, this.f21914ILil);
            } else {
                f = f5;
                canvas2 = canvas;
            }
            ILil(canvas2, f, f6, rect);
        }

        public final void ILil(Canvas canvas, float f, float f2, Rect rect) {
            if (this.f752ILl) {
                Path path = this.f21916Lil;
                if (path == null) {
                    Path path2 = new Path();
                    this.f21916Lil = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f3 = (((int) this.f754IiL) / 2) * this.f21917LlLI1;
                float fCos = (float) ((this.f760llL1ii * Math.cos(0.0d)) + ((double) rect.exactCenterX()));
                float fSin = (float) ((this.f760llL1ii * Math.sin(0.0d)) + ((double) rect.exactCenterY()));
                this.f21916Lil.moveTo(0.0f, 0.0f);
                this.f21916Lil.lineTo(this.f759lIlii * this.f21917LlLI1, 0.0f);
                Path path3 = this.f21916Lil;
                float f4 = this.f759lIlii;
                float f5 = this.f21917LlLI1;
                path3.lineTo((f4 * f5) / 2.0f, this.f21918iIi1 * f5);
                this.f21916Lil.offset(fCos - f3, fSin);
                this.f21916Lil.close();
                this.f21911I1I.setColor(this.f21919iIlLiL);
                canvas.rotate((f + f2) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.f21916Lil, this.f21911I1I);
            }
        }

        public int Ilil() {
            return this.f756L11I[this.f762il];
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int m1176IL() {
            return (this.f762il + 1) % this.f756L11I.length;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public void m1177IiL(int i) {
            this.f762il = i;
            this.f21919iIlLiL = this.f756L11I[i];
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public void m1181il() {
            this.f21913ILL = this.f753IL;
            this.f755Ll1 = this.f21915Ilil;
            this.f758lIiI = this.f761lLi1LL;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void m1178L11I(int i, int i2) {
            double dCeil;
            float fMin = Math.min(i, i2);
            double d = this.f760llL1ii;
            if (d > 0.0d && fMin >= 0.0f) {
                dCeil = ((double) (fMin / 2.0f)) - d;
            } else {
                dCeil = Math.ceil(this.f757iILLL1 / 2.0f);
            }
            this.f754IiL = (float) dCeil;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m1180lLi1LL() {
            m1177IiL(m1176IL());
        }
    }

    /* JADX INFO: renamed from: I丨ilL丨丨.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0027IL1Iii extends Animation {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ I1I f763ill;

        public C0027IL1Iii(I1I i1i) {
            this.f763ill = i1i;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            IL1Iii iL1Iii = IL1Iii.this;
            if (iL1Iii.f744I1L11L) {
                iL1Iii.IL1Iii(f, this.f763ill);
                return;
            }
            float fI1I = iL1Iii.I1I(this.f763ill);
            I1I i1i = this.f763ill;
            float f2 = i1i.f755Ll1;
            float f3 = i1i.f21913ILL;
            float f4 = i1i.f758lIiI;
            IL1Iii.this.m1170Ll1(f, i1i);
            if (f <= 0.5f) {
                this.f763ill.f753IL = f3 + ((0.8f - fI1I) * IL1Iii.f743li11.getInterpolation(f / 0.5f));
            }
            if (f > 0.5f) {
                this.f763ill.f21915Ilil = f2 + ((0.8f - fI1I) * IL1Iii.f743li11.getInterpolation((f - 0.5f) / 0.5f));
            }
            IL1Iii.this.m1174lLi1LL(f4 + (0.25f * f));
            IL1Iii iL1Iii2 = IL1Iii.this;
            iL1Iii2.m1172iILLL1((f * 216.0f) + ((iL1Iii2.f750lliiI1 / 5.0f) * 1080.0f));
        }
    }

    public class ILil implements Animation.AnimationListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ I1I f21920IL1Iii;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        public ILil(I1I i1i) {
            this.f21920IL1Iii = i1i;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            this.f21920IL1Iii.m1181il();
            this.f21920IL1Iii.m1180lLi1LL();
            I1I i1i = this.f21920IL1Iii;
            i1i.f753IL = i1i.f21915Ilil;
            IL1Iii iL1Iii = IL1Iii.this;
            if (!iL1Iii.f744I1L11L) {
                iL1Iii.f750lliiI1 = (iL1Iii.f750lliiI1 + 1.0f) % 5.0f;
                return;
            }
            iL1Iii.f744I1L11L = false;
            animation.setDuration(1332L);
            IL1Iii.this.ILL(false);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            IL1Iii.this.f750lliiI1 = 0.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public float I1I(I1I i1i) {
        return (float) Math.toRadians(((double) i1i.f757iILLL1) / (i1i.f760llL1ii * 6.283185307179586d));
    }

    public void ILL(boolean z) {
        I1I i1i = this.f751;
        if (i1i.f752ILl != z) {
            i1i.f752ILl = z;
            invalidateSelf();
        }
    }

    public final int ILil(float f, int i, int i2) {
        return ((((i >> 24) & 255) + ((int) ((((i2 >> 24) & 255) - r0) * f))) << 24) | ((((i >> 16) & 255) + ((int) ((((i2 >> 16) & 255) - r1) * f))) << 16) | ((((i >> 8) & 255) + ((int) ((((i2 >> 8) & 255) - r2) * f))) << 8) | ((i & 255) + ((int) (f * ((i2 & 255) - r8))));
    }

    public void Ilil(int... iArr) {
        I1I i1i = this.f751;
        i1i.f756L11I = iArr;
        i1i.m1177IiL(0);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m1168IL(float f) {
        I1I i1i = this.f751;
        if (i1i.f21917LlLI1 != f) {
            i1i.f21917LlLI1 = f;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m1170Ll1(float f, I1I i1i) {
        if (f > 0.75f) {
            i1i.f21919iIlLiL = ILil((f - 0.75f) / 0.25f, i1i.Ilil(), i1i.I1I());
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1171L11I(float f, float f2) {
        I1I i1i = this.f751;
        i1i.f753IL = f;
        i1i.f21915Ilil = f2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f748iI1iI;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.f21909LLL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1172iILLL1(float f) {
        this.f746L11 = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        List list = this.f749ill;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Animation animation = (Animation) list.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m1173lIiI(int i) {
        if (i == 0) {
            m1169IiL(56, 56, 12.5f, 3.0f, 12.0f, 6.0f);
        } else {
            m1169IiL(40, 40, 8.75f, 2.5f, 10.0f, 5.0f);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1174lLi1LL(float f) {
        this.f751.f761lLi1LL = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f751.f21914ILil.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f745IIiI.reset();
        this.f751.m1181il();
        I1I i1i = this.f751;
        if (i1i.f21915Ilil != i1i.f753IL) {
            this.f744I1L11L = true;
            this.f745IIiI.setDuration(666L);
            this.f747LlIl.startAnimation(this.f745IIiI);
        } else {
            i1i.m1177IiL(0);
            this.f751.m1179iILLL1();
            this.f745IIiI.setDuration(1332L);
            this.f747LlIl.startAnimation(this.f745IIiI);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f747LlIl.clearAnimation();
        this.f751.m1177IiL(0);
        this.f751.m1179iILLL1();
        ILL(false);
        m1172iILLL1(0.0f);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m1175il() {
        I1I i1i = this.f751;
        C0027IL1Iii c0027IL1Iii = new C0027IL1Iii(i1i);
        c0027IL1Iii.setRepeatCount(-1);
        c0027IL1Iii.setRepeatMode(1);
        c0027IL1Iii.setInterpolator(f742ILLIi);
        c0027IL1Iii.setAnimationListener(new ILil(i1i));
        this.f745IIiI = c0027IL1Iii;
    }

    public IL1Iii(View view) {
        this.f747LlIl = view;
        Ilil(f21908iIilII1);
        m1173lIiI(1);
        m1175il();
    }

    public void IL1Iii(float f, I1I i1i) {
        m1170Ll1(f, i1i);
        float fFloor = (float) (Math.floor(i1i.f758lIiI / 0.8f) + 1.0d);
        float fI1I = I1I(i1i);
        float f2 = i1i.f21913ILL;
        float f3 = i1i.f755Ll1;
        m1171L11I(f2 + (((f3 - fI1I) - f2) * f), f3);
        float f4 = i1i.f758lIiI;
        m1174lLi1LL(f4 + ((fFloor - f4) * f));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m1169IiL(int i, int i2, float f, float f2, float f3, float f4) {
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        this.f21909LLL = i * f5;
        this.f748iI1iI = i2 * f5;
        this.f751.m1177IiL(0);
        float f6 = f2 * f5;
        this.f751.f21914ILil.setStrokeWidth(f6);
        I1I i1i = this.f751;
        i1i.f757iILLL1 = f6;
        i1i.f760llL1ii = f * f5;
        i1i.f759lIlii = (int) (f3 * f5);
        i1i.f21918iIi1 = (int) (f4 * f5);
        i1i.m1178L11I((int) this.f21909LLL, (int) this.f748iI1iI);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.f746L11, bounds.exactCenterX(), bounds.exactCenterY());
        this.f751.IL1Iii(canvas, bounds);
        canvas.restoreToCount(iSave);
    }
}
