package com.contrarywind.view;

import I1.I1I;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p099iILilI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class WheelView extends View {

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public static final String[] f4620iil1 = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f24985I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public boolean f24986I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public ScheduledFuture f4621I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ILil f4622IIiI;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public float f24987ILI1Ll;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Paint f4623ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public int f4624I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Handler f4625L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f24988L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int f24989LI11;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public int f24990LII;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public int f24991LIlLi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f4626LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public int f24992LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f24993LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public int f24994LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public int f24995Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public GestureDetector f4627LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f4628LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public p110iiIIi11.IL1Iii f24996i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f24997iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ScheduledExecutorService f4629iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public Paint f24998iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public float f4630iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public int f4631iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public Typeface f4632iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public float f4633iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f4634ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public float f24999ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public DividerType f4635ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public int f4636i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public int f4637iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public float f25000l1Lll;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public int f25001lI1I1;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public float f4638lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public int f25002lL;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public float f25003li;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public long f4639l;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f4640lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Paint f4641li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public int f46421;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public int f46431iIl;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public boolean f4644IillIi;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f4645i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public float f4646i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Context f4647;

    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WheelView.this.f4622IIiI.IL1Iii(WheelView.this.getCurrentItem());
        }
    }

    public WheelView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m4330lLi1LL(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        paint.getTextWidths(str, new float[length]);
        int iCeil = 0;
        for (int i = 0; i < length; i++) {
            iCeil += (int) Math.ceil(r2[i]);
        }
        return iCeil;
    }

    public void setLineSpacingMultiplier(float f) {
        if (f != 0.0f) {
            this.f25000l1Lll = f;
            ILL();
        }
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            int i = (int) (this.f4647.getResources().getDisplayMetrics().density * f);
            this.f4626LIl = i;
            this.f4623ILLIi.setTextSize(i);
            this.f4641li11.setTextSize(this.f4626LIl);
        }
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4640lliiI1 = false;
        this.f24993LLL = true;
        this.f4629iI1iI = Executors.newSingleThreadScheduledExecutor();
        this.f4632iILilI = Typeface.MONOSPACE;
        this.f25000l1Lll = 1.6f;
        this.f24992LL = 11;
        this.f4637iILiiLl = 0;
        this.f24987ILI1Ll = 0.0f;
        this.f4639l = 0L;
        this.f24990LII = 17;
        this.f24991LIlLi = 0;
        this.f25001lI1I1 = 0;
        this.f4644IillIi = false;
        this.f4626LIl = getResources().getDimensionPixelSize(R$dimen.pickerview_textsize);
        float f = getResources().getDisplayMetrics().density;
        if (f < 1.0f) {
            this.f25003li = 2.4f;
        } else if (1.0f <= f && f < 2.0f) {
            this.f25003li = 4.0f;
        } else if (2.0f <= f && f < 3.0f) {
            this.f25003li = 6.0f;
        } else if (f >= 3.0f) {
            this.f25003li = f * 2.5f;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.pickerview, 0, 0);
            this.f24990LII = typedArrayObtainStyledAttributes.getInt(R$styleable.pickerview_wheelview_gravity, 17);
            this.f24985I1 = typedArrayObtainStyledAttributes.getColor(R$styleable.pickerview_wheelview_textColorOut, -5723992);
            this.f4645i11i = typedArrayObtainStyledAttributes.getColor(R$styleable.pickerview_wheelview_textColorCenter, -14013910);
            this.f24988L1iI1 = typedArrayObtainStyledAttributes.getColor(R$styleable.pickerview_wheelview_dividerColor, -2763307);
            this.f25002lL = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.pickerview_wheelview_dividerWidth, 2);
            this.f4626LIl = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.pickerview_wheelview_textSize, this.f4626LIl);
            this.f25000l1Lll = typedArrayObtainStyledAttributes.getFloat(R$styleable.pickerview_wheelview_lineSpacingMultiplier, this.f25000l1Lll);
            typedArrayObtainStyledAttributes.recycle();
        }
        ILL();
        m4326iILLL1(context);
    }

    public final String I1I(Object obj) {
        return obj == null ? "" : obj instanceof Integer ? m4322IL(((Integer) obj).intValue()) : obj.toString();
    }

    public final void ILL() {
        float f = this.f25000l1Lll;
        if (f < 1.0f) {
            this.f25000l1Lll = 1.0f;
        } else if (f > 4.0f) {
            this.f25000l1Lll = 4.0f;
        }
    }

    public void ILil() {
        ScheduledFuture scheduledFuture = this.f4621I1L11L;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.f4621I1L11L.cancel(true);
        this.f4621I1L11L = null;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m4321ILl(String str) {
        String str2;
        Rect rect = new Rect();
        this.f4623ILLIi.getTextBounds(str, 0, str.length(), rect);
        int i = this.f24990LII;
        if (i == 3) {
            this.f25001lI1I1 = 0;
            return;
        }
        if (i == 5) {
            this.f25001lI1I1 = (this.f4631iI1LI - rect.width()) - ((int) this.f25003li);
            return;
        }
        if (i != 17) {
            return;
        }
        if (this.f4640lliiI1 || (str2 = this.f4634ili11) == null || str2.equals("") || !this.f24993LLL) {
            this.f25001lI1I1 = (int) (((double) (this.f4631iI1LI - rect.width())) * 0.5d);
        } else {
            this.f25001lI1I1 = (int) (((double) (this.f4631iI1LI - rect.width())) * 0.25d);
        }
    }

    public final int Ilil(int i) {
        return i < 0 ? Ilil(i + this.f24996i1.IL1Iii()) : i > this.f24996i1.IL1Iii() + (-1) ? Ilil(i - this.f24996i1.IL1Iii()) : i;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String m4322IL(int i) {
        return (i < 0 || i >= 10) ? String.valueOf(i) : f4620iil1[i];
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m4323IiL() {
        Paint paint = new Paint();
        this.f4623ILLIi = paint;
        paint.setColor(this.f24985I1);
        this.f4623ILLIi.setAntiAlias(true);
        this.f4623ILLIi.setTypeface(this.f4632iILilI);
        this.f4623ILLIi.setTextSize(this.f4626LIl);
        Paint paint2 = new Paint();
        this.f4641li11 = paint2;
        paint2.setColor(this.f4645i11i);
        this.f4641li11.setAntiAlias(true);
        this.f4641li11.setTextScaleX(1.1f);
        this.f4641li11.setTypeface(this.f4632iILilI);
        this.f4641li11.setTextSize(this.f4626LIl);
        Paint paint3 = new Paint();
        this.f24998iIilII1 = paint3;
        paint3.setColor(this.f24988L1iI1);
        this.f24998iIilII1.setAntiAlias(true);
        setLayerType(1, null);
    }

    public final void Lil() {
        if (this.f4622IIiI != null) {
            postDelayed(new IL1Iii(), 200L);
        }
    }

    public final void LlLI1() {
        if (this.f24996i1 == null) {
            return;
        }
        m4324Ll1();
        int i = (int) (this.f4633iiIIi11 * (this.f24992LL - 1));
        this.f4636i1I1I1l = (int) (((double) (i * 2)) / 3.141592653589793d);
        this.f46421 = (int) (((double) i) / 3.141592653589793d);
        this.f4631iI1LI = View.MeasureSpec.getSize(this.f46431iIl);
        int i2 = this.f4636i1I1I1l;
        float f = this.f4633iiIIi11;
        this.f24999ill1LI1l = (i2 - f) / 2.0f;
        float f2 = (i2 + f) / 2.0f;
        this.f4638lIIiIlL = f2;
        this.f4646i11LL = (f2 - ((f - this.f4628LlLiLL) / 2.0f)) - this.f25003li;
        if (this.f24989LI11 == -1) {
            if (this.f24986I1IILIIL) {
                this.f24989LI11 = (this.f24996i1.IL1Iii() + 1) / 2;
            } else {
                this.f24989LI11 = 0;
            }
        }
        this.f24995Liil1L1l = this.f24989LI11;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m4324Ll1() {
        Rect rect = new Rect();
        for (int i = 0; i < this.f24996i1.IL1Iii(); i++) {
            String strI1I = I1I(this.f24996i1.getItem(i));
            this.f4641li11.getTextBounds(strI1I, 0, strI1I.length(), rect);
            int iWidth = rect.width();
            if (iWidth > this.f24997iI) {
                this.f24997iI = iWidth;
            }
        }
        this.f4641li11.getTextBounds("星期", 0, 2, rect);
        int iHeight = rect.height() + 2;
        this.f4628LlLiLL = iHeight;
        this.f4633iiIIi11 = this.f25000l1Lll * iHeight;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m4325L11I(boolean z) {
        this.f24993LLL = z;
    }

    public final p110iiIIi11.IL1Iii getAdapter() {
        return this.f24996i1;
    }

    public final int getCurrentItem() {
        int i;
        p110iiIIi11.IL1Iii iL1Iii = this.f24996i1;
        if (iL1Iii == null) {
            return 0;
        }
        return (!this.f24986I1IILIIL || ((i = this.f24994LiL1) >= 0 && i < iL1Iii.IL1Iii())) ? Math.max(0, Math.min(this.f24994LiL1, this.f24996i1.IL1Iii() - 1)) : Math.max(0, Math.min(Math.abs(Math.abs(this.f24994LiL1) - this.f24996i1.IL1Iii()), this.f24996i1.IL1Iii() - 1));
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.f4625L11;
    }

    public int getInitPosition() {
        return this.f24989LI11;
    }

    public float getItemHeight() {
        return this.f4633iiIIi11;
    }

    public int getItemsCount() {
        p110iiIIi11.IL1Iii iL1Iii = this.f24996i1;
        if (iL1Iii != null) {
            return iL1Iii.IL1Iii();
        }
        return 0;
    }

    public float getTotalScrollY() {
        return this.f4630iIl1il;
    }

    public final void iIi1(float f, float f2) {
        int i = this.f4624I;
        this.f4623ILLIi.setTextSkewX((i > 0 ? 1 : i < 0 ? -1 : 0) * (f2 <= 0.0f ? 1 : -1) * 0.5f * f);
        this.f4623ILLIi.setAlpha(this.f4644IillIi ? (int) (((90.0f - Math.abs(f2)) / 90.0f) * 255.0f) : 255);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m4326iILLL1(Context context) {
        this.f4647 = context;
        this.f4625L11 = new I1.ILil(this);
        GestureDetector gestureDetector = new GestureDetector(context, new p099iILilI.IL1Iii(this));
        this.f4627LlIl = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f24986I1IILIIL = true;
        this.f4630iIl1il = 0.0f;
        this.f24989LI11 = -1;
        m4323IiL();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m4327lIiI(String str) {
        String str2;
        Rect rect = new Rect();
        this.f4641li11.getTextBounds(str, 0, str.length(), rect);
        int i = this.f24990LII;
        if (i == 3) {
            this.f24991LIlLi = 0;
            return;
        }
        if (i == 5) {
            this.f24991LIlLi = (this.f4631iI1LI - rect.width()) - ((int) this.f25003li);
            return;
        }
        if (i != 17) {
            return;
        }
        if (this.f4640lliiI1 || (str2 = this.f4634ili11) == null || str2.equals("") || !this.f24993LLL) {
            this.f24991LIlLi = (int) (((double) (this.f4631iI1LI - rect.width())) * 0.5d);
        } else {
            this.f24991LIlLi = (int) (((double) (this.f4631iI1LI - rect.width())) * 0.25d);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m4329llL1ii(String str) {
        Rect rect = new Rect();
        this.f4641li11.getTextBounds(str, 0, str.length(), rect);
        int i = this.f4626LIl;
        for (int iWidth = rect.width(); iWidth > this.f4631iI1LI; iWidth = rect.width()) {
            i--;
            this.f4641li11.setTextSize(i);
            this.f4641li11.getTextBounds(str, 0, str.length(), rect);
        }
        this.f4623ILLIi.setTextSize(i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Object item;
        boolean z;
        float f;
        String strI1I;
        if (this.f24996i1 == null) {
            return;
        }
        boolean z2 = false;
        int iMin = Math.min(Math.max(0, this.f24989LI11), this.f24996i1.IL1Iii() - 1);
        this.f24989LI11 = iMin;
        try {
            this.f24995Liil1L1l = iMin + (((int) (this.f4630iIl1il / this.f4633iiIIi11)) % this.f24996i1.IL1Iii());
        } catch (ArithmeticException unused) {
        }
        if (this.f24986I1IILIIL) {
            if (this.f24995Liil1L1l < 0) {
                this.f24995Liil1L1l = this.f24996i1.IL1Iii() + this.f24995Liil1L1l;
            }
            if (this.f24995Liil1L1l > this.f24996i1.IL1Iii() - 1) {
                this.f24995Liil1L1l -= this.f24996i1.IL1Iii();
            }
        } else {
            if (this.f24995Liil1L1l < 0) {
                this.f24995Liil1L1l = 0;
            }
            if (this.f24995Liil1L1l > this.f24996i1.IL1Iii() - 1) {
                this.f24995Liil1L1l = this.f24996i1.IL1Iii() - 1;
            }
        }
        float f2 = this.f4630iIl1il % this.f4633iiIIi11;
        DividerType dividerType = this.f4635ill;
        if (dividerType == DividerType.WRAP) {
            float f3 = (TextUtils.isEmpty(this.f4634ili11) ? (this.f4631iI1LI - this.f24997iI) / 2 : (this.f4631iI1LI - this.f24997iI) / 4) - 12;
            float f4 = f3 <= 0.0f ? 10.0f : f3;
            float f5 = this.f4631iI1LI - f4;
            float f6 = this.f24999ill1LI1l;
            canvas2 = canvas;
            canvas2.drawLine(f4, f6, f5, f6, this.f24998iIilII1);
            float f7 = this.f4638lIIiIlL;
            canvas2.drawLine(f4, f7, f5, f7, this.f24998iIilII1);
        } else if (dividerType == DividerType.CIRCLE) {
            this.f24998iIilII1.setStyle(Paint.Style.STROKE);
            this.f24998iIilII1.setStrokeWidth(this.f25002lL);
            float f8 = (TextUtils.isEmpty(this.f4634ili11) ? (this.f4631iI1LI - this.f24997iI) / 2.0f : (this.f4631iI1LI - this.f24997iI) / 4.0f) - 12.0f;
            float f9 = f8 > 0.0f ? f8 : 10.0f;
            canvas.drawCircle(this.f4631iI1LI / 2.0f, this.f4636i1I1I1l / 2.0f, Math.max((this.f4631iI1LI - f9) - f9, this.f4633iiIIi11) / 1.8f, this.f24998iIilII1);
            canvas2 = canvas;
        } else {
            float f10 = this.f24999ill1LI1l;
            canvas.drawLine(0.0f, f10, this.f4631iI1LI, f10, this.f24998iIilII1);
            float f11 = this.f4638lIIiIlL;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, f11, this.f4631iI1LI, f11, this.f24998iIilII1);
        }
        if (!TextUtils.isEmpty(this.f4634ili11) && this.f24993LLL) {
            canvas2.drawText(this.f4634ili11, (this.f4631iI1LI - m4330lLi1LL(this.f4641li11, this.f4634ili11)) - this.f25003li, this.f4646i11LL, this.f4641li11);
        }
        int i = 0;
        while (true) {
            int i2 = this.f24992LL;
            if (i >= i2) {
                return;
            }
            int i3 = this.f24995Liil1L1l - ((i2 / 2) - i);
            if (this.f24986I1IILIIL) {
                item = this.f24996i1.getItem(Ilil(i3));
            } else {
                item = "";
                if (i3 >= 0 && i3 <= this.f24996i1.IL1Iii() - 1) {
                    item = this.f24996i1.getItem(i3);
                }
            }
            canvas2.save();
            double d = ((this.f4633iiIIi11 * i) - f2) / this.f46421;
            float f12 = (float) (90.0d - ((d / 3.141592653589793d) * 180.0d));
            if (f12 > 90.0f || f12 < -90.0f) {
                z = z2;
                f = f2;
                canvas2.restore();
            } else {
                if (this.f24993LLL || TextUtils.isEmpty(this.f4634ili11) || TextUtils.isEmpty(I1I(item))) {
                    strI1I = I1I(item);
                } else {
                    strI1I = I1I(item) + this.f4634ili11;
                }
                float fPow = (float) Math.pow(Math.abs(f12) / 90.0f, 2.2d);
                m4329llL1ii(strI1I);
                m4327lIiI(strI1I);
                m4321ILl(strI1I);
                f = f2;
                float fCos = (float) ((((double) this.f46421) - (Math.cos(d) * ((double) this.f46421))) - ((Math.sin(d) * ((double) this.f4628LlLiLL)) / 2.0d));
                canvas2.translate(0.0f, fCos);
                float f13 = this.f24999ill1LI1l;
                if (fCos > f13 || this.f4628LlLiLL + fCos < f13) {
                    float f14 = this.f4638lIIiIlL;
                    if (fCos > f14 || this.f4628LlLiLL + fCos < f14) {
                        if (fCos >= f13) {
                            int i4 = this.f4628LlLiLL;
                            if (i4 + fCos <= f14) {
                                canvas2.drawText(strI1I, this.f24991LIlLi, i4 - this.f25003li, this.f4641li11);
                                this.f24994LiL1 = this.f24995Liil1L1l - ((this.f24992LL / 2) - i);
                            }
                        }
                        canvas2.save();
                        z = false;
                        canvas2.clipRect(0, 0, this.f4631iI1LI, (int) this.f4633iiIIi11);
                        canvas2.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                        iIi1(fPow, f12);
                        canvas2.drawText(strI1I, this.f25001lI1I1 + (this.f4624I * fPow), this.f4628LlLiLL, this.f4623ILLIi);
                        canvas2.restore();
                        canvas2.restore();
                        this.f4641li11.setTextSize(this.f4626LIl);
                    } else {
                        canvas2.save();
                        canvas2.clipRect(0.0f, 0.0f, this.f4631iI1LI, this.f4638lIIiIlL - fCos);
                        canvas2.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                        canvas2.drawText(strI1I, this.f24991LIlLi, this.f4628LlLiLL - this.f25003li, this.f4641li11);
                        canvas2.restore();
                        canvas2.save();
                        canvas2.clipRect(0.0f, this.f4638lIIiIlL - fCos, this.f4631iI1LI, (int) this.f4633iiIIi11);
                        canvas2.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                        iIi1(fPow, f12);
                        canvas2.drawText(strI1I, this.f25001lI1I1, this.f4628LlLiLL, this.f4623ILLIi);
                        canvas2.restore();
                    }
                } else {
                    canvas2.save();
                    canvas2.clipRect(0.0f, 0.0f, this.f4631iI1LI, this.f24999ill1LI1l - fCos);
                    canvas2.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                    iIi1(fPow, f12);
                    canvas2.drawText(strI1I, this.f25001lI1I1, this.f4628LlLiLL, this.f4623ILLIi);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipRect(0.0f, this.f24999ill1LI1l - fCos, this.f4631iI1LI, (int) this.f4633iiIIi11);
                    canvas2.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                    canvas2.drawText(strI1I, this.f24991LIlLi, this.f4628LlLiLL - this.f25003li, this.f4641li11);
                    canvas2.restore();
                }
                z = false;
                canvas2.restore();
                this.f4641li11.setTextSize(this.f4626LIl);
            }
            i++;
            z2 = z;
            f2 = f;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.f46431iIl = i;
        LlLI1();
        setMeasuredDimension(this.f4631iI1LI, this.f4636i1I1I1l);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = this.f4627LlIl.onTouchEvent(motionEvent);
        float f = (-this.f24989LI11) * this.f4633iiIIi11;
        float fIL1Iii = ((this.f24996i1.IL1Iii() - 1) - this.f24989LI11) * this.f4633iiIIi11;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f4639l = System.currentTimeMillis();
            ILil();
            this.f24987ILI1Ll = motionEvent.getRawY();
        } else {
            if (action == 2) {
                float rawY = this.f24987ILI1Ll - motionEvent.getRawY();
                this.f24987ILI1Ll = motionEvent.getRawY();
                float f2 = this.f4630iIl1il + rawY;
                this.f4630iIl1il = f2;
                if (!this.f24986I1IILIIL) {
                    float f3 = this.f4633iiIIi11;
                    if ((f2 - (f3 * 0.25f) < f && rawY < 0.0f) || ((f3 * 0.25f) + f2 > fIL1Iii && rawY > 0.0f)) {
                        this.f4630iIl1il = f2 - rawY;
                    }
                }
                return true;
            }
            if (!zOnTouchEvent) {
                float y = motionEvent.getY();
                int i = this.f46421;
                double dAcos = Math.acos((i - y) / i) * ((double) this.f46421);
                float f4 = this.f4633iiIIi11;
                this.f4637iILiiLl = (int) (((((int) ((dAcos + ((double) (f4 / 2.0f))) / ((double) f4))) - (this.f24992LL / 2)) * f4) - (((this.f4630iIl1il % f4) + f4) % f4));
                if (System.currentTimeMillis() - this.f4639l > 120) {
                    iIlLiL(ACTION.DAGGLE);
                } else {
                    iIlLiL(ACTION.CLICK);
                }
            }
        }
        if (motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    public final void setAdapter(p110iiIIi11.IL1Iii iL1Iii) {
        this.f24996i1 = iL1Iii;
        LlLI1();
        invalidate();
    }

    public void setAlphaGradient(boolean z) {
        this.f4644IillIi = z;
    }

    public final void setCurrentItem(int i) {
        this.f24994LiL1 = i;
        this.f24989LI11 = i;
        this.f4630iIl1il = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean z) {
        this.f24986I1IILIIL = z;
    }

    public void setDividerColor(int i) {
        this.f24988L1iI1 = i;
        this.f24998iIilII1.setColor(i);
    }

    public void setDividerType(DividerType dividerType) {
        this.f4635ill = dividerType;
    }

    public void setDividerWidth(int i) {
        this.f25002lL = i;
        this.f24998iIilII1.setStrokeWidth(i);
    }

    public void setGravity(int i) {
        this.f24990LII = i;
    }

    public void setIsOptions(boolean z) {
        this.f4640lliiI1 = z;
    }

    public void setItemsVisibleCount(int i) {
        if (i % 2 == 0) {
            i++;
        }
        this.f24992LL = i + 2;
    }

    public void setLabel(String str) {
        this.f4634ili11 = str;
    }

    public final void setOnItemSelectedListener(ILil iLil) {
        this.f4622IIiI = iLil;
    }

    public void setTextColorCenter(int i) {
        this.f4645i11i = i;
        this.f4641li11.setColor(i);
    }

    public void setTextColorOut(int i) {
        this.f24985I1 = i;
        this.f4623ILLIi.setColor(i);
    }

    public void setTextXOffset(int i) {
        this.f4624I = i;
        if (i != 0) {
            this.f4641li11.setTextScaleX(1.0f);
        }
    }

    public void setTotalScrollY(float f) {
        this.f4630iIl1il = f;
    }

    public final void setTypeface(Typeface typeface) {
        this.f4632iILilI = typeface;
        this.f4623ILLIi.setTypeface(typeface);
        this.f4641li11.setTypeface(this.f4632iILilI);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m4331il() {
        return this.f24986I1IILIIL;
    }

    public void iIlLiL(ACTION action) {
        ILil();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f = this.f4630iIl1il;
            float f2 = this.f4633iiIIi11;
            int i = (int) (((f % f2) + f2) % f2);
            this.f4637iILiiLl = i;
            if (i > f2 / 2.0f) {
                this.f4637iILiiLl = (int) (f2 - i);
            } else {
                this.f4637iILiiLl = -i;
            }
        }
        this.f4621I1L11L = this.f4629iI1iI.scheduleWithFixedDelay(new I1I(this, this.f4637iILiiLl), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m4328lIlii(float f) {
        ILil();
        this.f4621I1L11L = this.f4629iI1iI.scheduleWithFixedDelay(new I1.IL1Iii(this, f), 0L, 5L, TimeUnit.MILLISECONDS);
    }
}
