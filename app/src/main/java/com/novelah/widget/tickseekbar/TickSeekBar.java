package com.novelah.widget.tickseekbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import com.novelah.storyon.R$styleable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import p197I.I1I;
import p197I.IL;
import p197I.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class TickSeekBar extends View {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f29072I1;

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public int f13776I11IIi;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public int f29073I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f13777I1L11L;

    /* JADX INFO: renamed from: IIi1II, reason: collision with root package name */
    public int f29074IIi1II;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Rect f13778IIiI;

    /* JADX INFO: renamed from: IL1, reason: collision with root package name */
    public boolean f29075IL1;

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public float f13779IL11L;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public int f29076ILI1Ll;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f13780ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public float f13781I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextPaint f13782L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public float[] f29077L1iI1;

    /* JADX INFO: renamed from: L1ii1, reason: collision with root package name */
    public float f29078L1ii1;

    /* JADX INFO: renamed from: L1li1, reason: collision with root package name */
    public boolean f29079L1li1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int f29080LI11;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public float f29081LII;

    /* JADX INFO: renamed from: LIiiILi, reason: collision with root package name */
    public int f29082LIiiILi;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public Bitmap f29083LIlLi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f13783LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public int f29084LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f29085LLL;

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public Drawable f13784LL;

    /* JADX INFO: renamed from: Li1l, reason: collision with root package name */
    public Bitmap f29086Li1l;

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public int f13785Li1IL1;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public Typeface f29087LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public int f29088Liil1L1l;

    /* JADX INFO: renamed from: Ll1, reason: collision with root package name */
    public IL f29089Ll1;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public I1I f13786LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public float f13787LlLiLL;

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public int f13788LllI11;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f29090i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public float f29091iI;

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public RectF f13789iI1L1Ll;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f13790iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f29092iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public float f13791iIl1il;

    /* JADX INFO: renamed from: iIlL1, reason: collision with root package name */
    public boolean f29093iIlL1;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public int f13792iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean f13793iILilI;

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public RectF f13794iLiLI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean f13795iiIIi11;

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public boolean f13796iil1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public float f13797ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public String[] f29094ill1LI1l;

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public int f13798iliiL;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f13799ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public int f13800i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public float[] f13801iILiiLl;

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public float f13802iLI;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public int f29095l1Lll;

    /* JADX INFO: renamed from: lI11lLL, reason: collision with root package name */
    public int f29096lI11lLL;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public Bitmap f29097lI1I1;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public float[] f13803lIIiIlL;

    /* JADX INFO: renamed from: lIlIl, reason: collision with root package name */
    public boolean f29098lIlIl;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public boolean f29099lL;

    /* JADX INFO: renamed from: lLIL1, reason: collision with root package name */
    public boolean f29100lLIL1;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public Drawable f29101li;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public int f13804l;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f13805lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f13806li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public CharSequence[] f138071;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public int f138081iIl;

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public Bitmap f13809IL1iLI;

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public int f13810ILI;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public int f13811IillIi;

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public int[] f13812i;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f13813i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public float[] f13814i11LL;

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public int f13815ili;

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public int f13816li1Ii1i;

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public int f13817llI11I;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Paint f13818;

    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ float f13820ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f13821;

        public IL1Iii(float f, int i) {
            this.f13820ill = f;
            this.f13821 = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TickSeekBar tickSeekBar = TickSeekBar.this;
            tickSeekBar.f29085LLL = tickSeekBar.f13781I;
            if (this.f13820ill - TickSeekBar.this.f29077L1iI1[this.f13821] > 0.0f) {
                TickSeekBar.this.f13781I = this.f13820ill - ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else {
                TickSeekBar.this.f13781I = this.f13820ill + ((Float) valueAnimator.getAnimatedValue()).floatValue();
            }
            TickSeekBar tickSeekBar2 = TickSeekBar.this;
            tickSeekBar2.m8861ILLIi(tickSeekBar2.f13781I);
            TickSeekBar.this.setSeekListener(false);
            TickSeekBar.this.invalidate();
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TickSeekBar.this.requestLayout();
        }
    }

    public TickSeekBar(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m8864IiL() {
        if (this.f29076ILI1Ll < 3 || !this.f13813i11i || !this.f29098lIlIl) {
            return false;
        }
        int closestIndex = getClosestIndex();
        float f = this.f13781I;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, Math.abs(f - this.f29077L1iI1[closestIndex]));
        valueAnimatorOfFloat.start();
        valueAnimatorOfFloat.addUpdateListener(new IL1Iii(f, closestIndex));
        return true;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m8870L1l() {
        Drawable drawable = this.f29101li;
        if (!(drawable instanceof StateListDrawable)) {
            Bitmap bitmapM8879lIlii = m8879lIlii(drawable, false);
            this.f29083LIlLi = bitmapM8879lIlii;
            this.f29097lI1I1 = bitmapM8879lIlii;
            return;
        }
        StateListDrawable stateListDrawable = (StateListDrawable) drawable;
        try {
            Class<?> cls = stateListDrawable.getClass();
            int iIntValue = ((Integer) cls.getMethod("getStateCount", null).invoke(stateListDrawable, null)).intValue();
            if (iIntValue != 2) {
                throw new IllegalArgumentException("the format of the selector TickMarks drawable is wrong!");
            }
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getStateSet", cls2);
            Method method2 = cls.getMethod("getStateDrawable", cls2);
            for (int i = 0; i < iIntValue; i++) {
                int[] iArr = (int[]) method.invoke(stateListDrawable, Integer.valueOf(i));
                if (iArr.length <= 0) {
                    this.f29083LIlLi = m8879lIlii((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), false);
                } else {
                    if (iArr[0] != 16842913) {
                        throw new IllegalArgumentException("the state of the selector TickMarks drawable is wrong!");
                    }
                    this.f29097lI1I1 = m8879lIlii((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), false);
                }
            }
        } catch (Exception unused) {
            Bitmap bitmapM8879lIlii2 = m8879lIlii(this.f29101li, false);
            this.f29083LIlLi = bitmapM8879lIlii2;
            this.f29097lI1I1 = bitmapM8879lIlii2;
        }
    }

    public synchronized float getProgressFloat() {
        return BigDecimal.valueOf(this.f13781I).setScale(this.f29082LIiiILi, 4).floatValue();
    }

    public synchronized float getTouchX() {
        m8861ILLIi(this.f13781I);
        if (this.f29099lL) {
            return this.f13794iLiLI.right;
        }
        return this.f13789iI1L1Ll.right;
    }

    public final void llI() {
        Drawable drawable = this.f13784LL;
        if (drawable == null) {
            return;
        }
        if (!(drawable instanceof StateListDrawable)) {
            Bitmap bitmapM8879lIlii = m8879lIlii(drawable, true);
            this.f29086Li1l = bitmapM8879lIlii;
            this.f13809IL1iLI = bitmapM8879lIlii;
            return;
        }
        try {
            StateListDrawable stateListDrawable = (StateListDrawable) drawable;
            Class<?> cls = stateListDrawable.getClass();
            int iIntValue = ((Integer) cls.getMethod("getStateCount", null).invoke(stateListDrawable, null)).intValue();
            if (iIntValue != 2) {
                throw new IllegalArgumentException("the format of the selector thumb drawable is wrong!");
            }
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getStateSet", cls2);
            Method method2 = cls.getMethod("getStateDrawable", cls2);
            for (int i = 0; i < iIntValue; i++) {
                int[] iArr = (int[]) method.invoke(stateListDrawable, Integer.valueOf(i));
                if (iArr.length <= 0) {
                    this.f29086Li1l = m8879lIlii((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), true);
                } else {
                    if (iArr[0] != 16842919) {
                        throw new IllegalArgumentException("the state of the selector thumb drawable is wrong!");
                    }
                    this.f13809IL1iLI = m8879lIlii((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), true);
                }
            }
        } catch (Exception unused) {
            Bitmap bitmapM8879lIlii2 = m8879lIlii(this.f13784LL, true);
            this.f29086Li1l = bitmapM8879lIlii2;
            this.f13809IL1iLI = bitmapM8879lIlii2;
        }
    }

    @Override // android.view.View
    public synchronized void onDraw(Canvas canvas) {
        m8880llL1ii(canvas);
        Lil(canvas);
        LlLI1(canvas);
        m8877lIiI(canvas);
        m8862ILl(canvas);
    }

    public synchronized void setMax(float f) {
        this.f29091iI = Math.max(this.f13787LlLiLL, f);
        m8872LlLLL();
        m8859I1L11L();
        invalidate();
    }

    public synchronized void setMin(float f) {
        this.f13787LlLiLL = Math.min(this.f29091iI, f);
        m8872LlLLL();
        m8859I1L11L();
        invalidate();
    }

    public synchronized void setProgress(float f) {
        try {
            this.f29085LLL = this.f13781I;
            float f2 = this.f13787LlLiLL;
            if (f < f2) {
                f = f2;
            } else {
                f2 = this.f29091iI;
                if (f > f2) {
                    f = f2;
                }
            }
            this.f13781I = f;
            if (this.f29076ILI1Ll > 2) {
                this.f13781I = this.f29077L1iI1[getClosestIndex()];
            }
            setSeekListener(false);
            m8861ILLIi(this.f13781I);
            postInvalidate();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setTickCount(int i) {
        int i2 = this.f29076ILI1Ll;
        if (i2 < 0 || i2 > 50) {
            throw new IllegalArgumentException("the Argument: TICK COUNT must be limited between (0-50), Now is " + this.f29076ILI1Ll);
        }
        this.f29076ILI1Ll = i;
        m8869Ll1();
        m8888LLlI1();
        m8878lIII();
        m8859I1L11L();
        invalidate();
    }

    public TickSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getClosestIndex() {
        float fAbs = Math.abs(this.f29091iI - this.f13787LlLiLL);
        int i = 0;
        int i2 = 0;
        while (true) {
            float[] fArr = this.f29077L1iI1;
            if (i >= fArr.length) {
                return i2;
            }
            float fAbs2 = Math.abs(fArr[i] - this.f13781I);
            if (fAbs2 <= fAbs) {
                i2 = i;
                fAbs = fAbs2;
            }
            i++;
        }
    }

    private int getLeftSideTickColor() {
        return this.f29099lL ? this.f13804l : this.f138081iIl;
    }

    private int getLeftSideTickTextsColor() {
        return this.f29099lL ? this.f29088Liil1L1l : this.f29084LL;
    }

    private int getLeftSideTrackSize() {
        return this.f29099lL ? this.f13815ili : this.f13785Li1IL1;
    }

    private int getRightSideTickColor() {
        return this.f29099lL ? this.f138081iIl : this.f13804l;
    }

    private int getRightSideTickTextsColor() {
        return this.f29099lL ? this.f29088Liil1L1l : this.f29088Liil1L1l;
    }

    private int getRightSideTrackSize() {
        return this.f29099lL ? this.f13785Li1IL1 : this.f13815ili;
    }

    private float getThumbCenterX() {
        return this.f29099lL ? this.f13794iLiLI.right : this.f13789iI1L1Ll.right;
    }

    private int getThumbPosOnTick() {
        if (this.f29076ILI1Ll != 0) {
            return Math.round((getThumbCenterX() - this.f13777I1L11L) / this.f13797ili11);
        }
        return 0;
    }

    private float getThumbPosOnTickFloat() {
        if (this.f29076ILI1Ll != 0) {
            return (getThumbCenterX() - this.f13777I1L11L) / this.f13797ili11;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeekListener(boolean z) {
        if (this.f13786LlIl != null && LLL()) {
            this.f13786LlIl.IL1Iii(ILL(z));
        }
    }

    public final boolean I11L() {
        return (this.f29076ILI1Ll != 0 && this.f29095l1Lll == 1) || this.f29096lI11lLL == 1;
    }

    public final String I11li1(int i) {
        CharSequence[] charSequenceArr = this.f138071;
        return charSequenceArr == null ? iIlLiL(this.f29077L1iI1[i]) : i < charSequenceArr.length ? String.valueOf(charSequenceArr[i]) : "";
    }

    public final IL ILL(boolean z) {
        String[] strArr;
        if (this.f29089Ll1 == null) {
            this.f29089Ll1 = new IL(this);
        }
        this.f29089Ll1.f33050ILil = getProgress();
        this.f29089Ll1.f33048I1I = getProgressFloat();
        this.f29089Ll1.f19216IL = z;
        if (this.f29076ILI1Ll > 2) {
            int thumbPosOnTick = getThumbPosOnTick();
            if (this.f29095l1Lll != 0 && (strArr = this.f29094ill1LI1l) != null) {
                this.f29089Ll1.f19217lLi1LL = strArr[thumbPosOnTick];
            }
            if (this.f29099lL) {
                this.f29089Ll1.f33051Ilil = (this.f29076ILI1Ll - thumbPosOnTick) - 1;
            } else {
                this.f29089Ll1.f33051Ilil = thumbPosOnTick;
            }
        }
        return this.f29089Ll1;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m8861ILLIi(float f) {
        if (!this.f29099lL) {
            RectF rectF = this.f13789iI1L1Ll;
            float f2 = this.f13787LlLiLL;
            float f3 = (((f - f2) * this.f29090i1) / (this.f29091iI - f2)) + this.f13777I1L11L;
            rectF.right = f3;
            this.f13794iLiLI.left = f3;
            return;
        }
        RectF rectF2 = this.f13794iLiLI;
        float f4 = this.f13777I1L11L;
        float f5 = this.f29090i1;
        float f6 = this.f13787LlLiLL;
        float f7 = f4 + (f5 * (1.0f - ((f - f6) / (this.f29091iI - f6))));
        rectF2.right = f7;
        this.f13789iI1L1Ll.left = f7;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m8862ILl(Canvas canvas) {
        int i = this.f29096lI11lLL;
        if (i == 0 || this.f29095l1Lll == i) {
            return;
        }
        this.f13782L11.setColor(this.f13788LllI11);
        canvas.drawText(iIlLiL(this.f13781I), getThumbCenterX(), this.f13802iLI, this.f13782L11);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m8863IIi(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            this.f29088Liil1L1l = i;
            this.f29084LL = i;
            this.f13800i1I1I1l = i;
            return;
        }
        try {
            int[][] iArr = null;
            int[] iArr2 = null;
            for (Field field : colorStateList.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if ("mStateSpecs".equals(field.getName())) {
                    iArr = (int[][]) field.get(colorStateList);
                }
                if ("mColors".equals(field.getName())) {
                    iArr2 = (int[]) field.get(colorStateList);
                }
            }
            if (iArr == null || iArr2 == null) {
                return;
            }
            if (iArr.length == 1) {
                int i2 = iArr2[0];
                this.f29088Liil1L1l = i2;
                this.f29084LL = i2;
                this.f13800i1I1I1l = i2;
                return;
            }
            if (iArr.length != 3) {
                throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_texts_color is in wrong format.");
            }
            for (int i3 = 0; i3 < iArr.length; i3++) {
                int[] iArr3 = iArr[i3];
                if (iArr3.length == 0) {
                    this.f29088Liil1L1l = iArr2[i3];
                } else {
                    int i4 = iArr3[0];
                    if (i4 == 16842913) {
                        this.f29084LL = iArr2[i3];
                    } else {
                        if (i4 != 16843623) {
                            throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_texts_color is in wrong format.");
                        }
                        this.f13800i1I1I1l = iArr2[i3];
                    }
                }
            }
        } catch (Exception unused) {
            throw new RuntimeException("Something wrong happened when parseing thumb selector color.");
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final boolean m8865L11(float f, float f2) {
        if (this.f13790iI1iI == -1.0f) {
            this.f13790iI1iI = lLi1LL.IL1Iii(this.f13799ill, 5.0f);
        }
        float f3 = this.f13777I1L11L;
        float f4 = this.f13790iI1iI;
        boolean z = f >= f3 - (f4 * 2.0f) && f <= ((float) (this.f13806li11 - this.f13780ILLIi)) + (2.0f * f4);
        float f5 = this.f13789iI1L1Ll.top;
        float f6 = this.f29078L1ii1;
        return z && ((f2 > ((f5 - f6) - f4) ? 1 : (f2 == ((f5 - f6) - f4) ? 0 : -1)) >= 0 && (f2 > ((f5 + f6) + f4) ? 1 : (f2 == ((f5 + f6) + f4) ? 0 : -1)) <= 0);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m8866L111() {
        if (this.f13782L11 == null) {
            TextPaint textPaint = new TextPaint();
            this.f13782L11 = textPaint;
            textPaint.setAntiAlias(true);
            this.f13782L11.setTextAlign(Paint.Align.CENTER);
            this.f13782L11.setTextSize(this.f29080LI11);
        }
        if (this.f13778IIiI == null) {
            this.f13778IIiI = new Rect();
        }
    }

    public final void LL1IL() {
        if (this.f13818 == null) {
            this.f13818 = new Paint();
        }
        if (this.f29100lLIL1) {
            this.f13818.setStrokeCap(Paint.Cap.ROUND);
        }
        this.f13818.setAntiAlias(true);
        int i = this.f13815ili;
        if (i > this.f13785Li1IL1) {
            this.f13785Li1IL1 = i;
        }
    }

    public final boolean LLL() {
        return this.f13795iiIIi11 ? this.f29085LLL != this.f13781I : Math.round(this.f29085LLL) != Math.round(this.f13781I);
    }

    public final void Lil(Canvas canvas) {
        Canvas canvas2;
        Canvas canvas3;
        Bitmap bitmap;
        if (this.f29076ILI1Ll != 0) {
            if (this.f13811IillIi == 0 && this.f29101li == null) {
                return;
            }
            float thumbCenterX = getThumbCenterX();
            int i = 0;
            while (i < this.f13801iILiiLl.length) {
                float thumbPosOnTickFloat = getThumbPosOnTickFloat();
                if ((!this.f29093iIlL1 || thumbCenterX < this.f13801iILiiLl[i]) && (!(this.f13796iil1 && (i == 0 || i == this.f13801iILiiLl.length - 1)) && (i != getThumbPosOnTick() || this.f29076ILI1Ll <= 2 || this.f13813i11i))) {
                    float f = i;
                    if (f <= thumbPosOnTickFloat) {
                        this.f13818.setColor(getLeftSideTickColor());
                    } else {
                        this.f13818.setColor(getRightSideTickColor());
                    }
                    if (this.f29101li != null) {
                        if (this.f29097lI1I1 == null || this.f29083LIlLi == null) {
                            m8870L1l();
                        }
                        Bitmap bitmap2 = this.f29097lI1I1;
                        if (bitmap2 == null || (bitmap = this.f29083LIlLi) == null) {
                            throw new IllegalArgumentException("the format of the selector TickMarks drawable is wrong!");
                        }
                        if (f <= thumbPosOnTickFloat) {
                            canvas.drawBitmap(bitmap2, this.f13801iILiiLl[i] - (bitmap.getWidth() / 2.0f), this.f13789iI1L1Ll.top - (this.f29083LIlLi.getHeight() / 2.0f), this.f13818);
                        } else {
                            canvas.drawBitmap(bitmap, this.f13801iILiiLl[i] - (bitmap.getWidth() / 2.0f), this.f13789iI1L1Ll.top - (this.f29083LIlLi.getHeight() / 2.0f), this.f13818);
                        }
                    } else {
                        int i2 = this.f13811IillIi;
                        if (i2 == 1) {
                            canvas.drawCircle(this.f13801iILiiLl[i], this.f13789iI1L1Ll.top, this.f29081LII, this.f13818);
                        } else {
                            if (i2 == 3) {
                                int iIL1Iii = lLi1LL.IL1Iii(this.f13799ill, 1.0f);
                                float leftSideTrackSize = thumbCenterX >= this.f13801iILiiLl[i] ? getLeftSideTrackSize() : getRightSideTrackSize();
                                float f2 = this.f13801iILiiLl[i];
                                float f3 = iIL1Iii;
                                float f4 = this.f13789iI1L1Ll.top;
                                float f5 = leftSideTrackSize / 2.0f;
                                canvas2 = canvas;
                                canvas2.drawRect(f2 - f3, f4 - f5, f2 + f3, f4 + f5, this.f13818);
                            } else {
                                canvas2 = canvas;
                                if (i2 == 2) {
                                    float f6 = this.f13801iILiiLl[i];
                                    int i3 = this.f13810ILI;
                                    float f7 = f6 - (i3 / 2.0f);
                                    float f8 = this.f13789iI1L1Ll.top;
                                    float f9 = f8 - (i3 / 2.0f);
                                    float f10 = f6 + (i3 / 2.0f);
                                    float f11 = f8 + (i3 / 2.0f);
                                    canvas3 = canvas2;
                                    canvas3.drawRect(f7, f9, f10, f11, this.f13818);
                                }
                            }
                            canvas3 = canvas2;
                        }
                    }
                    canvas3 = canvas;
                } else {
                    canvas3 = canvas;
                }
                i++;
                canvas = canvas3;
            }
        }
    }

    public final void LlLI1(Canvas canvas) {
        if (this.f29094ill1LI1l == null) {
            return;
        }
        float thumbPosOnTickFloat = getThumbPosOnTickFloat();
        for (int i = 0; i < this.f29094ill1LI1l.length; i++) {
            if (i == getThumbPosOnTick()) {
                this.f13782L11.setColor(this.f13800i1I1I1l);
            } else if (i < thumbPosOnTickFloat) {
                this.f13782L11.setColor(getLeftSideTickTextsColor());
            } else {
                this.f13782L11.setColor(getRightSideTickTextsColor());
            }
            int length = this.f29099lL ? (this.f29094ill1LI1l.length - 1) - i : i;
            if (i == 0) {
                canvas.drawText(this.f29094ill1LI1l[length], this.f13814i11LL[i] + (this.f13803lIIiIlL[length] / 3.0f), this.f13791iIl1il, this.f13782L11);
            } else {
                String[] strArr = this.f29094ill1LI1l;
                if (i == strArr.length - 1) {
                    canvas.drawText(strArr[length], this.f13814i11LL[i] - (this.f13803lIIiIlL[length] / 3.0f), this.f13791iIl1il, this.f13782L11);
                } else {
                    canvas.drawText(strArr[length], this.f13814i11LL[i], this.f13791iIl1il, this.f13782L11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m8869Ll1() {
        int i = this.f29076ILI1Ll;
        if (i < 0 || i > 50) {
            throw new IllegalArgumentException("the Argument: TICK COUNT must be limited between (0-50), Now is " + this.f29076ILI1Ll);
        }
        if (i == 0) {
            return;
        }
        this.f13801iILiiLl = new float[i];
        if (this.f29095l1Lll != 0) {
            this.f13814i11LL = new float[i];
            this.f13803lIIiIlL = new float[i];
        }
        this.f29077L1iI1 = new float[i];
        int i2 = 0;
        while (true) {
            float[] fArr = this.f29077L1iI1;
            if (i2 >= fArr.length) {
                return;
            }
            float f = this.f13787LlLiLL;
            fArr[i2] = f + ((i2 * (this.f29091iI - f)) / (this.f29076ILI1Ll + (-1) > 0 ? r4 - 1 : 1));
            i2++;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final float m8871L11I(float f) {
        this.f29085LLL = this.f13781I;
        float f2 = this.f13787LlLiLL;
        float f3 = f2 + (((this.f29091iI - f2) * (f - this.f13777I1L11L)) / this.f29090i1);
        this.f13781I = f3;
        return f3;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m8872LlLLL() {
        float f = this.f29091iI;
        float f2 = this.f13787LlLiLL;
        if (f < f2) {
            throw new IllegalArgumentException("the Argument: MAX's value must be larger than MIN's.");
        }
        if (this.f13781I < f2) {
            this.f13781I = f2;
        }
        if (this.f13781I > f) {
            this.f13781I = f;
        }
    }

    public float getMax() {
        return this.f29091iI;
    }

    public float getMin() {
        return this.f13787LlLiLL;
    }

    public I1I getOnSeekChangeListener() {
        return this.f13786LlIl;
    }

    public int getProgress() {
        return Math.round(this.f13781I);
    }

    public int getTickCount() {
        return this.f29076ILI1Ll;
    }

    public final String iIlLiL(float f) {
        return this.f13795iiIIi11 ? p197I.ILil.ILil(f, this.f29082LIiiILi) : String.valueOf(Math.round(f));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m8874iILLL1(p197I.IL1Iii iL1Iii) {
        this.f29091iI = iL1Iii.f33038ILil;
        this.f13787LlLiLL = iL1Iii.f33035I1I;
        this.f13781I = iL1Iii.f19195IL;
        this.f13795iiIIi11 = iL1Iii.f33039Ilil;
        this.f13813i11i = iL1Iii.f19208lLi1LL;
        this.f29099lL = iL1Iii.f19202iILLL1;
        this.f13793iILilI = iL1Iii.f19196IiL;
        this.f29075IL1 = iL1Iii.f19209iILLl;
        this.f29072I1 = iL1Iii.f19200L11I;
        this.f13815ili = iL1Iii.f19210il;
        this.f13798iliiL = iL1Iii.f33037ILL;
        this.f13785Li1IL1 = iL1Iii.f19198Ll1;
        this.f29074IIi1II = iL1Iii.f19204lIiI;
        this.f29100lLIL1 = iL1Iii.f19194ILl;
        this.f13776I11IIi = iL1Iii.f19207llL1ii;
        this.f13784LL = iL1Iii.f33034I11li1;
        this.f13788LllI11 = iL1Iii.f33041Lil;
        m8876l1IIi1(iL1Iii.f33044iIlLiL, iL1Iii.f19206lIlii);
        this.f29096lI11lLL = iL1Iii.f33042LlLI1;
        this.f29076ILI1Ll = iL1Iii.f19205lIII;
        this.f13811IillIi = iL1Iii.f33040LL1IL;
        this.f13810ILI = iL1Iii.f19214LLlI1;
        this.f29101li = iL1Iii.f19213;
        this.f13796iil1 = iL1Iii.f33045llI;
        this.f29093iIlL1 = iL1Iii.f19203l1IIi1;
        m8883iILLl(iL1Iii.f19199L1l, iL1Iii.f19197L111);
        this.f29095l1Lll = iL1Iii.f19211lL;
        this.f29080LI11 = iL1Iii.f33046llliI;
        this.f138071 = iL1Iii.f19212l;
        this.f29087LiL1 = iL1Iii.f192151;
        m8863IIi(iL1Iii.f19201LlLLL, iL1Iii.f33033I11L);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final void m8875ill() {
        if (!this.f29099lL) {
            this.f13789iI1L1Ll.left = this.f13777I1L11L;
            if (m8885lL()) {
                this.f13789iI1L1Ll.top = this.f29092iIilII1 + this.f29078L1ii1 + this.f13792iI1LI + lLi1LL.IL1Iii(this.f13799ill, 3.0f);
            } else {
                this.f13789iI1L1Ll.top = this.f29092iIilII1 + this.f29078L1ii1;
            }
            RectF rectF = this.f13789iI1L1Ll;
            float f = this.f13781I;
            float f2 = this.f13787LlLiLL;
            float f3 = (((f - f2) * this.f29090i1) / (this.f29091iI - f2)) + this.f13777I1L11L;
            rectF.right = f3;
            float f4 = rectF.top;
            rectF.bottom = f4;
            RectF rectF2 = this.f13794iLiLI;
            rectF2.left = f3;
            rectF2.top = f4;
            rectF2.right = this.f13806li11 - this.f13780ILLIi;
            rectF2.bottom = f4;
            return;
        }
        this.f13794iLiLI.left = this.f13777I1L11L;
        if (m8885lL()) {
            this.f13794iLiLI.top = this.f29092iIilII1 + this.f29078L1ii1 + this.f13792iI1LI + lLi1LL.IL1Iii(this.f13799ill, 3.0f);
        } else {
            this.f13794iLiLI.top = this.f29092iIilII1 + this.f29078L1ii1;
        }
        RectF rectF3 = this.f13794iLiLI;
        float f5 = this.f13777I1L11L;
        float f6 = this.f29090i1;
        float f7 = this.f13781I;
        float f8 = this.f13787LlLiLL;
        float f9 = f5 + (f6 * (1.0f - ((f7 - f8) / (this.f29091iI - f8))));
        rectF3.right = f9;
        float f10 = rectF3.top;
        rectF3.bottom = f10;
        RectF rectF4 = this.f13789iI1L1Ll;
        rectF4.left = f9;
        rectF4.top = f10;
        rectF4.right = this.f13806li11 - this.f13780ILLIi;
        rectF4.bottom = f10;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m8876l1IIi1(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            this.f13817llI11I = i;
            this.f13816li1Ii1i = i;
            return;
        }
        try {
            int[][] iArr = null;
            int[] iArr2 = null;
            for (Field field : colorStateList.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if ("mStateSpecs".equals(field.getName())) {
                    iArr = (int[][]) field.get(colorStateList);
                }
                if ("mColors".equals(field.getName())) {
                    iArr2 = (int[]) field.get(colorStateList);
                }
            }
            if (iArr == null || iArr2 == null) {
                return;
            }
            if (iArr.length == 1) {
                int i2 = iArr2[0];
                this.f13817llI11I = i2;
                this.f13816li1Ii1i = i2;
            } else {
                if (iArr.length != 2) {
                    throw new IllegalArgumentException("the selector color file you set for the argument: isb_thumb_color is in wrong format.");
                }
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    int[] iArr3 = iArr[i3];
                    if (iArr3.length == 0) {
                        this.f13816li1Ii1i = iArr2[i3];
                    } else {
                        if (iArr3[0] != 16842919) {
                            throw new IllegalArgumentException("the selector color file you set for the argument: isb_thumb_color is in wrong format.");
                        }
                        this.f13817llI11I = iArr2[i3];
                    }
                }
            }
        } catch (Exception unused) {
            throw new RuntimeException("Something wrong happened when parseing thumb selector color.");
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Bitmap m8879lIlii(Drawable drawable, boolean z) {
        int intrinsicHeight;
        if (drawable == null) {
            return null;
        }
        int iIL1Iii = lLi1LL.IL1Iii(this.f13799ill, 30.0f);
        if (drawable.getIntrinsicWidth() > iIL1Iii) {
            int i = z ? this.f13776I11IIi : this.f13810ILI;
            intrinsicHeight = iIi1(drawable, i);
            if (i > iIL1Iii) {
                intrinsicHeight = iIi1(drawable, iIL1Iii);
            } else {
                iIL1Iii = i;
            }
        } else {
            iIL1Iii = drawable.getIntrinsicWidth();
            intrinsicHeight = drawable.getIntrinsicHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIL1Iii, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final void llliI(Context context, AttributeSet attributeSet) {
        p197I.IL1Iii iL1Iii = new p197I.IL1Iii(context);
        if (attributeSet == null) {
            m8874iILLL1(iL1Iii);
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TickSeekBar);
        this.f29091iI = typedArrayObtainStyledAttributes.getFloat(1, iL1Iii.f33038ILil);
        this.f13787LlLiLL = typedArrayObtainStyledAttributes.getFloat(2, iL1Iii.f33035I1I);
        this.f13781I = typedArrayObtainStyledAttributes.getFloat(4, iL1Iii.f19195IL);
        this.f13795iiIIi11 = typedArrayObtainStyledAttributes.getBoolean(5, iL1Iii.f33039Ilil);
        this.f13793iILilI = typedArrayObtainStyledAttributes.getBoolean(31, iL1Iii.f19196IiL);
        this.f29075IL1 = typedArrayObtainStyledAttributes.getBoolean(0, iL1Iii.f19209iILLl);
        this.f29072I1 = typedArrayObtainStyledAttributes.getBoolean(3, iL1Iii.f19200L11I);
        this.f13813i11i = typedArrayObtainStyledAttributes.getBoolean(7, iL1Iii.f19208lLi1LL);
        this.f29099lL = typedArrayObtainStyledAttributes.getBoolean(6, iL1Iii.f19202iILLL1);
        this.f13815ili = typedArrayObtainStyledAttributes.getDimensionPixelSize(27, iL1Iii.f19210il);
        this.f13785Li1IL1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(29, iL1Iii.f19198Ll1);
        this.f13798iliiL = typedArrayObtainStyledAttributes.getColor(26, iL1Iii.f33037ILL);
        this.f29074IIi1II = typedArrayObtainStyledAttributes.getColor(28, iL1Iii.f19204lIiI);
        this.f29100lLIL1 = typedArrayObtainStyledAttributes.getBoolean(30, iL1Iii.f19194ILl);
        this.f13776I11IIi = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, iL1Iii.f19207llL1ii);
        this.f13784LL = typedArrayObtainStyledAttributes.getDrawable(13);
        m8876l1IIi1(typedArrayObtainStyledAttributes.getColorStateList(12), iL1Iii.f19206lIlii);
        this.f29098lIlIl = typedArrayObtainStyledAttributes.getBoolean(11, iL1Iii.f33043iIi1);
        this.f29096lI11lLL = typedArrayObtainStyledAttributes.getInt(8, iL1Iii.f33042LlLI1);
        this.f13788LllI11 = typedArrayObtainStyledAttributes.getColor(15, iL1Iii.f33041Lil);
        this.f29076ILI1Ll = typedArrayObtainStyledAttributes.getInt(25, iL1Iii.f19205lIII);
        this.f13811IillIi = typedArrayObtainStyledAttributes.getInt(9, iL1Iii.f33040LL1IL);
        this.f13810ILI = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, iL1Iii.f19214LLlI1);
        m8883iILLl(typedArrayObtainStyledAttributes.getColorStateList(16), iL1Iii.f19197L111);
        this.f29101li = typedArrayObtainStyledAttributes.getDrawable(17);
        this.f29093iIlL1 = typedArrayObtainStyledAttributes.getBoolean(20, iL1Iii.f19203l1IIi1);
        this.f13796iil1 = typedArrayObtainStyledAttributes.getBoolean(18, iL1Iii.f33045llI);
        this.f29095l1Lll = typedArrayObtainStyledAttributes.getInt(10, 0);
        this.f29080LI11 = typedArrayObtainStyledAttributes.getDimensionPixelSize(23, iL1Iii.f33046llliI);
        m8863IIi(typedArrayObtainStyledAttributes.getColorStateList(22), iL1Iii.f33033I11L);
        this.f138071 = typedArrayObtainStyledAttributes.getTextArray(21);
        m8887(typedArrayObtainStyledAttributes.getInt(24, -1), iL1Iii.f192151);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8880llL1ii(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.tickseekbar.TickSeekBar.m8880llL1ii(android.graphics.Canvas):void");
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final boolean m8882lliiI1() {
        return ((this.f29095l1Lll == 0 || this.f29076ILI1Ll == 0) && this.f29096lI11lLL == 0) ? false : true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        float f = bundle.getFloat("tsb_progress");
        this.f13781I = f;
        setProgress(f);
        super.onRestoreInstanceState(bundle.getParcelable("tsb_instance_state"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("tsb_instance_state", super.onSaveInstanceState());
        bundle.putFloat("tsb_progress", this.f13781I);
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0020  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.f13793iILilI
            r1 = 0
            if (r0 == 0) goto L61
            boolean r0 = r4.isEnabled()
            if (r0 != 0) goto Lc
            goto L61
        Lc:
            int r0 = r5.getAction()
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 == r2) goto L20
            r2 = 2
            if (r0 == r2) goto L1c
            r2 = 3
            if (r0 == r2) goto L20
            goto L5c
        L1c:
            r4.m8873iI1iI(r5)
            goto L5c
        L20:
            丨I.I1I r0 = r4.f13786LlIl
            if (r0 == 0) goto L27
            r0.I1I(r4)
        L27:
            r4.f13783LIl = r1
            boolean r0 = r4.m8864IiL()
            if (r0 != 0) goto L5c
            r4.invalidate()
            goto L5c
        L33:
            r4.performClick()
            float r0 = r5.getX()
            float r3 = r5.getY()
            boolean r3 = r4.m8865L11(r0, r3)
            if (r3 == 0) goto L5c
            boolean r3 = r4.f29072I1
            if (r3 == 0) goto L4f
            boolean r0 = r4.m8868LlIl(r0)
            if (r0 != 0) goto L4f
            return r1
        L4f:
            丨I.I1I r0 = r4.f13786LlIl
            if (r0 == 0) goto L56
            r0.ILil(r4)
        L56:
            r4.f13783LIl = r2
            r4.m8873iI1iI(r5)
            return r2
        L5c:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.tickseekbar.TickSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDecimalScale(int i) {
        this.f29082LIiiILi = i;
    }

    public void setOnSeekChangeListener(@NonNull I1I i1i) {
        this.f13786LlIl = i1i;
    }

    public void setR2L(boolean z) {
        this.f29099lL = z;
        requestLayout();
        invalidate();
    }

    public void setThumbAdjustAuto(boolean z) {
        this.f29098lIlIl = z;
    }

    public void setThumbDrawable(@NonNull Drawable drawable) {
        this.f13784LL = drawable;
        float fMin = Math.min(lLi1LL.IL1Iii(this.f13799ill, 30.0f), this.f13776I11IIi) / 2.0f;
        this.f13779IL11L = fMin;
        this.f29078L1ii1 = fMin;
        this.f13805lliiI1 = Math.max(fMin, this.f29081LII) * 2.0f;
        llI();
        requestLayout();
        invalidate();
    }

    public void setTickMarksDrawable(@NonNull Drawable drawable) {
        this.f29101li = drawable;
        float fMin = Math.min(lLi1LL.IL1Iii(this.f13799ill, 30.0f), this.f13810ILI) / 2.0f;
        this.f29081LII = fMin;
        this.f13805lliiI1 = Math.max(this.f29078L1ii1, fMin) * 2.0f;
        m8870L1l();
        invalidate();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m8883iILLl(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            this.f138081iIl = i;
            this.f13804l = i;
            return;
        }
        try {
            int[][] iArr = null;
            int[] iArr2 = null;
            for (Field field : colorStateList.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if ("mStateSpecs".equals(field.getName())) {
                    iArr = (int[][]) field.get(colorStateList);
                }
                if ("mColors".equals(field.getName())) {
                    iArr2 = (int[]) field.get(colorStateList);
                }
            }
            if (iArr == null || iArr2 == null) {
                return;
            }
            if (iArr.length == 1) {
                int i2 = iArr2[0];
                this.f138081iIl = i2;
                this.f13804l = i2;
            } else {
                if (iArr.length != 2) {
                    throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_marks_color is in wrong format.");
                }
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    int[] iArr3 = iArr[i3];
                    if (iArr3.length == 0) {
                        this.f13804l = iArr2[i3];
                    } else {
                        if (iArr3[0] != 16842913) {
                            throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_marks_color is in wrong format.");
                        }
                        this.f138081iIl = iArr2[i3];
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Something wrong happened when parsing thumb selector color." + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final float m8884il(float f) {
        if (this.f29076ILI1Ll > 2 && !this.f13813i11i) {
            f = this.f13777I1L11L + (this.f13797ili11 * Math.round((f - this.f13777I1L11L) / this.f13797ili11));
        }
        return this.f29099lL ? (this.f29090i1 - f) + (this.f13777I1L11L * 2) : f;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m8885lL() {
        return (this.f29076ILI1Ll != 0 && this.f29095l1Lll == 2) || this.f29096lI11lLL == 2;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m8886l() {
        if (this.f29075IL1) {
            return;
        }
        int iIL1Iii = lLi1LL.IL1Iii(this.f13799ill, 16.0f);
        if (getPaddingLeft() == 0) {
            setPadding(iIL1Iii, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        if (getPaddingRight() == 0) {
            setPadding(getPaddingLeft(), getPaddingTop(), iIL1Iii, getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m8887(int i, Typeface typeface) {
        if (i == 0) {
            this.f29087LiL1 = Typeface.DEFAULT;
            return;
        }
        if (i == 1) {
            this.f29087LiL1 = Typeface.MONOSPACE;
            return;
        }
        if (i == 2) {
            this.f29087LiL1 = Typeface.SANS_SERIF;
            return;
        }
        if (i == 3) {
            this.f29087LiL1 = Typeface.SERIF;
        } else if (typeface == null) {
            this.f29087LiL1 = Typeface.DEFAULT;
        } else {
            this.f29087LiL1 = typeface;
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m8888LLlI1() {
        if (this.f13801iILiiLl == null) {
            return;
        }
        if (this.f29095l1Lll != 0) {
            this.f29094ill1LI1l = new String[this.f29076ILI1Ll];
        }
        for (int i = 0; i < this.f13801iILiiLl.length; i++) {
            if (this.f29095l1Lll != 0) {
                this.f29094ill1LI1l[i] = I11li1(i);
                TextPaint textPaint = this.f13782L11;
                String str = this.f29094ill1LI1l[i];
                textPaint.getTextBounds(str, 0, str.length(), this.f13778IIiI);
                this.f13803lIIiIlL[i] = this.f13778IIiI.width();
                this.f13814i11LL[i] = this.f13777I1L11L + (this.f13797ili11 * i);
            }
            this.f13801iILiiLl[i] = this.f13777I1L11L + (this.f13797ili11 * i);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m88891() {
        int i = this.f29076ILI1Ll;
        if (i < 0 || i > 50) {
            throw new IllegalArgumentException("the Argument: TICK COUNT must be limited between 0-50, Now is " + this.f29076ILI1Ll);
        }
        m8872LlLLL();
        int i2 = this.f13815ili;
        int i3 = this.f13785Li1IL1;
        if (i2 > i3) {
            this.f13815ili = i3;
        }
        if (this.f13784LL == null) {
            float f = this.f13776I11IIi / 2.0f;
            this.f13779IL11L = f;
            this.f29078L1ii1 = f * 1.2f;
        } else {
            float fMin = Math.min(lLi1LL.IL1Iii(this.f13799ill, 30.0f), this.f13776I11IIi) / 2.0f;
            this.f13779IL11L = fMin;
            this.f29078L1ii1 = fMin;
        }
        if (this.f29101li == null) {
            this.f29081LII = this.f13810ILI / 2.0f;
        } else {
            this.f29081LII = Math.min(lLi1LL.IL1Iii(this.f13799ill, 30.0f), this.f13810ILI) / 2.0f;
        }
        this.f13805lliiI1 = Math.max(this.f29078L1ii1, this.f29081LII) * 2.0f;
        LL1IL();
        m8860IIiI();
        this.f29085LLL = this.f13781I;
        m8869Ll1();
        this.f13789iI1L1Ll = new RectF();
        this.f13794iLiLI = new RectF();
        m8886l();
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean m8890() {
        int i = this.f29076ILI1Ll;
        return (i != 0 && this.f29095l1Lll == 2 && this.f29096lI11lLL == 1) || (i != 0 && this.f29095l1Lll == 1 && this.f29096lI11lLL == 2);
    }

    public TickSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13790iI1iI = -1.0f;
        this.f29082LIiiILi = 1;
        this.f13799ill = context;
        llliI(context, attributeSet);
        m88891();
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m8859I1L11L() {
        m8875ill();
        m8867LIll();
        if (this.f13801iILiiLl == null) {
            return;
        }
        m8888LLlI1();
        if (this.f29076ILI1Ll > 2) {
            float f = this.f29077L1iI1[getClosestIndex()];
            this.f13781I = f;
            this.f29085LLL = f;
        }
        m8861ILLIi(this.f13781I);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m8860IIiI() {
        if (m8882lliiI1()) {
            m8866L111();
            this.f13782L11.setTypeface(this.f29087LiL1);
            this.f13782L11.getTextBounds("j", 0, 1, this.f13778IIiI);
            this.f29073I1IILIIL = this.f13778IIiI.height() + lLi1LL.IL1Iii(this.f13799ill, 3.0f);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m8867LIll() {
        if (m8882lliiI1()) {
            this.f13782L11.getTextBounds("j", 0, 1, this.f13778IIiI);
            this.f13792iI1LI = this.f13778IIiI.height();
            if (m8890()) {
                if (this.f29095l1Lll == 1) {
                    this.f13802iLI = this.f29092iIilII1 + Math.round(this.f13792iI1LI - this.f13782L11.descent()) + lLi1LL.IL1Iii(this.f13799ill, 3.0f);
                    this.f13791iIl1il = this.f29073I1IILIIL + this.f29092iIilII1 + this.f13805lliiI1 + Math.round(this.f13792iI1LI - this.f13782L11.descent()) + lLi1LL.IL1Iii(this.f13799ill, 3.0f);
                    return;
                } else {
                    this.f13791iIl1il = this.f29092iIilII1 + Math.round(this.f13792iI1LI - this.f13782L11.descent()) + lLi1LL.IL1Iii(this.f13799ill, 3.0f);
                    this.f13802iLI = this.f29073I1IILIIL + this.f29092iIilII1 + this.f13805lliiI1 + Math.round(this.f13792iI1LI - this.f13782L11.descent()) + lLi1LL.IL1Iii(this.f13799ill, 3.0f);
                    return;
                }
            }
            if (I11L()) {
                this.f13791iIl1il = this.f29092iIilII1 + this.f13805lliiI1 + Math.round(this.f13792iI1LI - this.f13782L11.descent()) + lLi1LL.IL1Iii(this.f13799ill, 3.0f);
            } else if (m8885lL()) {
                this.f13791iIl1il = this.f29092iIilII1 + Math.round(this.f13792iI1LI - this.f13782L11.descent()) + lLi1LL.IL1Iii(this.f13799ill, 3.0f);
            }
            this.f13802iLI = this.f13791iIl1il;
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean m8868LlIl(float f) {
        float touchX = getTouchX();
        int i = this.f13776I11IIi;
        if (touchX - (i / 2.0f) <= f && f <= touchX + (i / 2.0f)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent = getParent();
        if (parent == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        } else {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m8873iI1iI(MotionEvent motionEvent) {
        m8861ILLIi(m8871L11I(m8884il(m8881lLi1LL(motionEvent))));
        setSeekListener(true);
        invalidate();
    }

    public final int iIi1(Drawable drawable, int i) {
        return Math.round(((i * 1.0f) * drawable.getIntrinsicHeight()) / drawable.getIntrinsicWidth());
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m8877lIiI(Canvas canvas) {
        float f;
        float thumbCenterX = getThumbCenterX();
        if (this.f13784LL != null) {
            if (this.f29086Li1l == null || this.f13809IL1iLI == null) {
                llI();
            }
            if (this.f29086Li1l != null && this.f13809IL1iLI != null) {
                this.f13818.setAlpha(255);
                if (this.f13783LIl) {
                    canvas.drawBitmap(this.f13809IL1iLI, thumbCenterX - (r1.getWidth() / 2.0f), this.f13789iI1L1Ll.top - (this.f13809IL1iLI.getHeight() / 2.0f), this.f13818);
                    return;
                } else {
                    canvas.drawBitmap(this.f29086Li1l, thumbCenterX - (r1.getWidth() / 2.0f), this.f13789iI1L1Ll.top - (this.f29086Li1l.getHeight() / 2.0f), this.f13818);
                    return;
                }
            }
            throw new IllegalArgumentException("the format of the selector thumb drawable is wrong!");
        }
        if (this.f13783LIl) {
            this.f13818.setColor(this.f13816li1Ii1i);
        } else {
            this.f13818.setColor(this.f13817llI11I);
        }
        float f2 = this.f13789iI1L1Ll.top;
        if (this.f13783LIl) {
            f = this.f29078L1ii1;
        } else {
            f = this.f13779IL11L;
        }
        canvas.drawCircle(thumbCenterX, f2, f, this.f13818);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m8878lIII() {
        this.f13806li11 = getMeasuredWidth();
        this.f13777I1L11L = getPaddingStart();
        this.f13780ILLIi = getPaddingEnd();
        this.f29092iIilII1 = getPaddingTop();
        float f = (this.f13806li11 - this.f13777I1L11L) - this.f13780ILLIi;
        this.f29090i1 = f;
        int i = this.f29076ILI1Ll;
        int i2 = 1;
        if (i - 1 > 0) {
            i2 = i - 1;
        }
        this.f13797ili11 = f / i2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final float m8881lLi1LL(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        int i = this.f13777I1L11L;
        if (x < i) {
            return i;
        }
        float x2 = motionEvent.getX();
        int i2 = this.f13806li11;
        int i3 = this.f13780ILLIi;
        if (x2 > i2 - i3) {
            return i2 - i3;
        }
        return motionEvent.getX();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iRound = Math.round(this.f13805lliiI1 + getPaddingTop() + getPaddingBottom());
        if (m8890()) {
            setMeasuredDimension(View.resolveSize(lLi1LL.IL1Iii(this.f13799ill, 170.0f), i), iRound + (this.f29073I1IILIIL * 2));
        } else {
            setMeasuredDimension(View.resolveSize(lLi1LL.IL1Iii(this.f13799ill, 170.0f), i), iRound + this.f29073I1IILIIL);
        }
        m8878lIII();
        m8859I1L11L();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new ILil());
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (z == isEnabled()) {
            return;
        }
        super.setEnabled(z);
        if (isEnabled()) {
            setAlpha(1.0f);
        } else {
            setAlpha(0.3f);
        }
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
    }
}
