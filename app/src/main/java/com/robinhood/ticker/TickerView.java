package com.robinhood.ticker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class TickerView extends View {

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static final Interpolator f13892iILilI = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f13893I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public IL f13894IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f13895ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f13896I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final p229Lilil.ILil f13897L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public long f13898LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final Rect f29137LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ValueAnimator f13899LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public Interpolator f13900LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f29138i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public long f29139iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f13901iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f29140iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public String f13902iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f13903ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Paint f13904ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public IL f13905lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f13906li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final com.robinhood.ticker.I1I f13907;

    public class I1I extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Runnable f13908ill;

        public I1I(Runnable runnable) {
            this.f13908ill = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TickerView.this.f13897L11.m15812lLi1LL();
            TickerView.this.m8932IL();
            TickerView.this.invalidate();
            if (Build.VERSION.SDK_INT >= 26) {
                this.f13908ill.run();
            } else {
                TickerView.this.post(this.f13908ill);
            }
        }
    }

    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
        public IL1Iii() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TickerView.this.f13897L11.m15811iILLL1(valueAnimator.getAnimatedFraction());
            TickerView.this.m8932IL();
            TickerView.this.invalidate();
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TickerView.this.m8937lIiI();
        }
    }

    /* JADX INFO: renamed from: com.robinhood.ticker.TickerView$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long f29141I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f29142IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f29143ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Interpolator f13912IL;

        public /* synthetic */ IL(String str, long j, long j2, Interpolator interpolator, IL1Iii iL1Iii) {
            this(str, j, j2, interpolator);
        }

        public IL(String str, long j, long j2, Interpolator interpolator) {
            this.f29142IL1Iii = str;
            this.f29143ILil = j;
            this.f29141I1I = j2;
            this.f13912IL = interpolator;
        }
    }

    public enum ScrollingDirection {
        ANY,
        UP,
        DOWN
    }

    /* JADX INFO: renamed from: com.robinhood.ticker.TickerView$l丨Li1LL, reason: invalid class name */
    public class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public float f29144I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f29146ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public float f29147Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public float f13913IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public float f13914IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f13915L11I;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public String f13917lLi1LL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f13916iILLL1 = ViewCompat.MEASURED_STATE_MASK;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f29145IL1Iii = 8388611;

        public lLi1LL(Resources resources) {
            this.f13914IiL = TypedValue.applyDimension(2, 12.0f, resources.getDisplayMetrics());
        }

        public void IL1Iii(TypedArray typedArray) {
            this.f29145IL1Iii = typedArray.getInt(R$styleable.TickerView_android_gravity, this.f29145IL1Iii);
            this.f29146ILil = typedArray.getColor(R$styleable.TickerView_android_shadowColor, this.f29146ILil);
            this.f29144I1I = typedArray.getFloat(R$styleable.TickerView_android_shadowDx, this.f29144I1I);
            this.f13913IL = typedArray.getFloat(R$styleable.TickerView_android_shadowDy, this.f13913IL);
            this.f29147Ilil = typedArray.getFloat(R$styleable.TickerView_android_shadowRadius, this.f29147Ilil);
            this.f13917lLi1LL = typedArray.getString(R$styleable.TickerView_android_text);
            this.f13916iILLL1 = typedArray.getColor(R$styleable.TickerView_android_textColor, this.f13916iILLL1);
            this.f13914IiL = typedArray.getDimension(R$styleable.TickerView_android_textSize, this.f13914IiL);
            this.f13915L11I = typedArray.getInt(R$styleable.TickerView_android_textStyle, this.f13915L11I);
        }
    }

    public TickerView(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.f13904ill = textPaint;
        com.robinhood.ticker.I1I i1i = new com.robinhood.ticker.I1I(textPaint);
        this.f13907 = i1i;
        this.f13897L11 = new p229Lilil.ILil(i1i);
        this.f13899LlIl = ValueAnimator.ofFloat(1.0f);
        this.f29137LLL = new Rect();
        m8936iILLL1(context, null, 0, 0);
    }

    private void setTextInternal(String str) {
        this.f13901iI1iI = str;
        this.f13897L11.m15810L11I(str == null ? new char[0] : str.toCharArray());
        setContentDescription(str);
    }

    public final int Ilil() {
        return ((int) this.f13907.ILil()) + getPaddingTop() + getPaddingBottom();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m8932IL() {
        boolean z = this.f13893I1L11L != m8938lLi1LL();
        boolean z2 = this.f13895ILLIi != Ilil();
        if (z || z2) {
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m8933IiL() {
        return this.f13897L11.ILil() != null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m8934Ll1(String str, boolean z) {
        if (TextUtils.equals(str, this.f13901iI1iI)) {
            return;
        }
        if (!z && this.f13899LlIl.isRunning()) {
            this.f13899LlIl.cancel();
            this.f13905lliiI1 = null;
            this.f13894IIiI = null;
        }
        if (z) {
            this.f13905lliiI1 = new IL(str, this.f13898LIl, this.f29139iI, this.f13900LlLiLL, null);
            if (this.f13894IIiI == null) {
                m8937lIiI();
                return;
            }
            return;
        }
        setTextInternal(str);
        this.f13897L11.m15811iILLL1(1.0f);
        this.f13897L11.m15812lLi1LL();
        m8932IL();
        invalidate();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m8935L11I() {
        this.f13907.Ilil();
        m8932IL();
        invalidate();
    }

    public boolean getAnimateMeasurementChange() {
        return this.f13896I;
    }

    public long getAnimationDelay() {
        return this.f13898LIl;
    }

    public long getAnimationDuration() {
        return this.f29139iI;
    }

    public Interpolator getAnimationInterpolator() {
        return this.f13900LlLiLL;
    }

    public int getGravity() {
        return this.f13906li11;
    }

    public String getText() {
        return this.f13901iI1iI;
    }

    public int getTextColor() {
        return this.f29140iIilII1;
    }

    public float getTextSize() {
        return this.f29138i1;
    }

    public Typeface getTypeface() {
        return this.f13904ill.getTypeface();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m8937lIiI() {
        IL il2 = this.f13905lliiI1;
        this.f13894IIiI = il2;
        this.f13905lliiI1 = null;
        if (il2 == null) {
            return;
        }
        setTextInternal(il2.f29142IL1Iii);
        this.f13899LlIl.setStartDelay(il2.f29143ILil);
        this.f13899LlIl.setDuration(il2.f29141I1I);
        this.f13899LlIl.setInterpolator(il2.f13912IL);
        this.f13899LlIl.start();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m8938lLi1LL() {
        return ((int) (this.f13896I ? this.f13897L11.m15808IL() : this.f13897L11.Ilil())) + getPaddingLeft() + getPaddingRight();
    }

    public void setAnimateMeasurementChange(boolean z) {
        this.f13896I = z;
    }

    public void setAnimationDelay(long j) {
        this.f13898LIl = j;
    }

    public void setAnimationDuration(long j) {
        this.f29139iI = j;
    }

    public void setAnimationInterpolator(Interpolator interpolator) {
        this.f13900LlLiLL = interpolator;
    }

    public void setCharacterLists(String... strArr) {
        this.f13897L11.m15809IiL(strArr);
        String str = this.f13902iiIIi11;
        if (str != null) {
            m8934Ll1(str, false);
            this.f13902iiIIi11 = null;
        }
    }

    public void setGravity(int i) {
        if (this.f13906li11 != i) {
            this.f13906li11 = i;
            invalidate();
        }
    }

    public void setPaintFlags(int i) {
        this.f13904ill.setFlags(i);
        m8935L11I();
    }

    public void setPreferredScrollingDirection(ScrollingDirection scrollingDirection) {
        this.f13907.m8924lLi1LL(scrollingDirection);
    }

    public void setText(String str) {
        m8934Ll1(str, !TextUtils.isEmpty(this.f13901iI1iI));
    }

    public void setTextColor(int i) {
        if (this.f29140iIilII1 != i) {
            this.f29140iIilII1 = i;
            this.f13904ill.setColor(i);
            invalidate();
        }
    }

    public void setTextSize(float f) {
        if (this.f29138i1 != f) {
            this.f29138i1 = f;
            this.f13904ill.setTextSize(f);
            m8935L11I();
        }
    }

    public void setTypeface(Typeface typeface) {
        int i = this.f13903ili11;
        if (i == 3) {
            typeface = Typeface.create(typeface, 3);
        } else if (i == 1) {
            typeface = Typeface.create(typeface, 1);
        } else if (i == 2) {
            typeface = Typeface.create(typeface, 2);
        }
        this.f13904ill.setTypeface(typeface);
        m8935L11I();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m8939il(Canvas canvas) {
        ILL(canvas, this.f13906li11, this.f29137LLL, this.f13897L11.m15808IL(), this.f13907.ILil());
    }

    public static void ILL(Canvas canvas, int i, Rect rect, float f, float f2) {
        float f3;
        float f4;
        int iWidth = rect.width();
        int iHeight = rect.height();
        if ((i & 16) == 16) {
            f3 = rect.top + ((iHeight - f2) / 2.0f);
        } else {
            f3 = 0.0f;
        }
        if ((i & 1) == 1) {
            f4 = rect.left + ((iWidth - f) / 2.0f);
        } else {
            f4 = 0.0f;
        }
        if ((i & 48) == 48) {
            f3 = 0.0f;
        }
        if ((i & 80) == 80) {
            f3 = rect.top + (iHeight - f2);
        }
        if ((i & 8388611) == 8388611) {
            f4 = 0.0f;
        }
        if ((i & GravityCompat.END) == 8388613) {
            f4 = rect.left + (iWidth - f);
        }
        canvas.translate(f4, f3);
        canvas.clipRect(0.0f, 0.0f, f, f2);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8936iILLL1(Context context, AttributeSet attributeSet, int i, int i2) {
        lLi1LL lli1ll = new lLi1LL(context.getResources());
        int[] iArr = R$styleable.TickerView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.TickerView_android_textAppearance, -1);
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, iArr);
            lli1ll.IL1Iii(typedArrayObtainStyledAttributes2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        lli1ll.IL1Iii(typedArrayObtainStyledAttributes);
        this.f13900LlLiLL = f13892iILilI;
        this.f29139iI = typedArrayObtainStyledAttributes.getInt(R$styleable.TickerView_ticker_animationDuration, 350);
        this.f13896I = typedArrayObtainStyledAttributes.getBoolean(R$styleable.TickerView_ticker_animateMeasurementChange, false);
        this.f13906li11 = lli1ll.f29145IL1Iii;
        int i3 = lli1ll.f29146ILil;
        if (i3 != 0) {
            this.f13904ill.setShadowLayer(lli1ll.f29147Ilil, lli1ll.f29144I1I, lli1ll.f13913IL, i3);
        }
        int i4 = lli1ll.f13915L11I;
        if (i4 != 0) {
            this.f13903ili11 = i4;
            setTypeface(this.f13904ill.getTypeface());
        }
        setTextColor(lli1ll.f13916iILLL1);
        setTextSize(lli1ll.f13914IiL);
        int i5 = typedArrayObtainStyledAttributes.getInt(R$styleable.TickerView_ticker_defaultCharacterList, 0);
        if (i5 != 1) {
            if (i5 != 2) {
                if (isInEditMode()) {
                    setCharacterLists(p229Lilil.I1I.ILil());
                }
            } else {
                setCharacterLists(p229Lilil.I1I.IL1Iii());
            }
        } else {
            setCharacterLists(p229Lilil.I1I.ILil());
        }
        int i6 = typedArrayObtainStyledAttributes.getInt(R$styleable.TickerView_ticker_defaultPreferredScrollingDirection, 0);
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    this.f13907.m8924lLi1LL(ScrollingDirection.DOWN);
                } else {
                    throw new IllegalArgumentException("Unsupported ticker_defaultPreferredScrollingDirection: " + i6);
                }
            } else {
                this.f13907.m8924lLi1LL(ScrollingDirection.UP);
            }
        } else {
            this.f13907.m8924lLi1LL(ScrollingDirection.ANY);
        }
        if (m8933IiL()) {
            m8934Ll1(lli1ll.f13917lLi1LL, false);
        } else {
            this.f13902iiIIi11 = lli1ll.f13917lLi1LL;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f13899LlIl.addUpdateListener(new IL1Iii());
        this.f13899LlIl.addListener(new I1I(new ILil()));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        m8939il(canvas);
        canvas.translate(0.0f, this.f13907.IL1Iii());
        this.f13897L11.IL1Iii(canvas, this.f13904ill);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.f13893I1L11L = m8938lLi1LL();
        this.f13895ILLIi = Ilil();
        setMeasuredDimension(View.resolveSize(this.f13893I1L11L, i), View.resolveSize(this.f13895ILLIi, i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f29137LLL.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
    }

    public TickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TextPaint textPaint = new TextPaint(1);
        this.f13904ill = textPaint;
        com.robinhood.ticker.I1I i1i = new com.robinhood.ticker.I1I(textPaint);
        this.f13907 = i1i;
        this.f13897L11 = new p229Lilil.ILil(i1i);
        this.f13899LlIl = ValueAnimator.ofFloat(1.0f);
        this.f29137LLL = new Rect();
        m8936iILLL1(context, attributeSet, 0, 0);
    }

    public TickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TextPaint textPaint = new TextPaint(1);
        this.f13904ill = textPaint;
        com.robinhood.ticker.I1I i1i = new com.robinhood.ticker.I1I(textPaint);
        this.f13907 = i1i;
        this.f13897L11 = new p229Lilil.ILil(i1i);
        this.f13899LlIl = ValueAnimator.ofFloat(1.0f);
        this.f29137LLL = new Rect();
        m8936iILLL1(context, attributeSet, i, 0);
    }
}
